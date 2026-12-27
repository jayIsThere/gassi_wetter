import { useEffect, useState, type FormEvent } from 'react';
import {
    createWalkLog,
    deleteWalkLog,
    fetchCurrentWeather,
    fetchWalkLogs,
} from './api';
import type { WalkLogResponse, WalkStatus, WalkWeatherResponse } from './types';
import './App.css';

const WALKER_OPTIONS = ['Jaehan', 'Philip', 'Beide'] as const;
const REFRESH_INTERVAL_MS = 10 * 60 * 1000; // 10분마다 자동 갱신

const STATUS_LABEL: Record<WalkStatus, string> = {
    GOOD: 'Gut zum Gassi gehen',
    CAUTION: 'Mit Vorsicht raus',
    AVOID: 'Besser drinnen bleiben',
};

const STATUS_SHORT: Record<WalkStatus, string> = {
    GOOD: 'Gut',
    CAUTION: 'Vorsicht',
    AVOID: 'Vermeiden',
};

function formatWalkedAt(isoString: string): string {
    return new Date(isoString).toLocaleString('de-DE', {
        day: '2-digit',
        month: 'short',
        hour: '2-digit',
        minute: '2-digit',
    });
}

function formatTime(date: Date): string {
    return date.toLocaleTimeString('de-DE', {
        hour: '2-digit',
        minute: '2-digit',
    });
}

function App() {
    const [walker, setWalker] = useState<string>('Jaehan');
    const [weather, setWeather] = useState<WalkWeatherResponse | null>(null);
    const [lastUpdated, setLastUpdated] = useState<Date | null>(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    const [walks, setWalks] = useState<WalkLogResponse[]>([]);
    const [walkError, setWalkError] = useState<string | null>(null);
    const [durationMinutes, setDurationMinutes] = useState(30);
    const [memo, setMemo] = useState('');
    const [submitting, setSubmitting] = useState(false);

    const loadWeather = async () => {
        try {
            setLoading(true);
            setError(null);
            const data = await fetchCurrentWeather();
            setWeather(data);
            setLastUpdated(new Date());
        } catch (err) {
            setError(err instanceof Error ? err.message : 'Ein unbekannter Fehler ist aufgetreten.');
        } finally {
            setLoading(false);
        }
    };

    const loadWalks = async () => {
        try {
            setWalkError(null);
            const data = await fetchWalkLogs();
            setWalks(data);
        } catch (err) {
            setWalkError(err instanceof Error ? err.message : 'Gassi-Einträge konnten nicht geladen werden.');
        }
    };

    useEffect(() => {
        loadWeather();
        loadWalks();

        const intervalId = window.setInterval(() => {
            loadWeather();
        }, REFRESH_INTERVAL_MS);

        return () => window.clearInterval(intervalId);
    }, []);

    const handleSubmit = async (e: FormEvent) => {
        e.preventDefault();
        if (!weather) return;

        try {
            setSubmitting(true);
            setWalkError(null);
            const created = await createWalkLog({
                durationMinutes,
                weatherStatus: weather.status,
                walker,
                memo: memo.trim(),
            });
            setWalks((prev) => [created, ...prev]);
            setMemo('');
            setDurationMinutes(30);
        } catch (err) {
            setWalkError(err instanceof Error ? err.message : 'Speichern fehlgeschlagen.');
        } finally {
            setSubmitting(false);
        }
    };

    const handleDelete = async (id: number) => {
        try {
            setWalkError(null);
            await deleteWalkLog(id);
            setWalks((prev) => prev.filter((walk) => walk.id !== id));
        } catch (err) {
            setWalkError(err instanceof Error ? err.message : 'Löschen fehlgeschlagen.');
        }
    };

    return (
        <main className="container">
            <h1>Lunas Gassi-Wetter</h1>

            <section className="card">
                <div className="card-header">
                    <div>
                        <h2>Aktuelles Wetter in Marl</h2>
                        {lastUpdated && (
                            <span className="updated-at">
                Stand: {formatTime(lastUpdated)} Uhr
              </span>
                        )}
                    </div>
                    <button onClick={loadWeather} disabled={loading}>
                        {loading ? 'Lädt...' : 'Aktualisieren'}
                    </button>
                </div>

                {error && <p className="error">{error}</p>}

                {weather && (
                    <div className="weather-body">
            <span className={`badge badge-${weather.status.toLowerCase()}`}>
              {STATUS_LABEL[weather.status]}
            </span>
                        <p className="reason">{weather.reason}</p>

                        <div className="metrics">
                            <div className="metric-item">
                                <span className="label">Temperatur</span>
                                <strong>{weather.temperature} °C</strong>
                            </div>
                            <div className="metric-item">
                                <span className="label">Niederschlag</span>
                                <strong>{weather.precipitation} mm</strong>
                            </div>
                            <div className="metric-item">
                                <span className="label">Wind</span>
                                <strong>{weather.windSpeed} km/h</strong>
                            </div>
                        </div>
                    </div>
                )}
            </section>

            <section className="card">
                <h2>Gassi-Runde eintragen</h2>
                <form className="walk-form" onSubmit={handleSubmit}>
                    <div className="form-row">
                        <label>
                            <span>Dauer (Min.)</span>
                            <input
                                type="number"
                                min={1}
                                max={300}
                                value={durationMinutes}
                                onChange={(e) => setDurationMinutes(Number(e.target.value))}
                                required
                            />
                        </label>

                        <div className="readonly-field">
                            <span>Wetterstatus (automatisch)</span>
                            <div className="readonly-box">
                                {weather ? (
                                    <span className={`badge badge-sm badge-${weather.status.toLowerCase()}`}>
                    {STATUS_SHORT[weather.status]}
                  </span>
                                ) : (
                                    <span className="empty">Lädt...</span>
                                )}
                            </div>
                        </div>
                    </div>

                    <div className="readonly-field">
                        <span>Wer war unterwegs?</span>
                        <div className="walker-group">
                            {WALKER_OPTIONS.map((name) => (
                                <button
                                    key={name}
                                    type="button"
                                    className={`walker-btn ${walker === name ? 'active' : ''}`}
                                    onClick={() => setWalker(name)}
                                >
                                    {name}
                                </button>
                            ))}
                        </div>
                    </div>

                    <label>
                        <span>Notiz</span>
                        <input
                            type="text"
                            placeholder="z. B. Abendrunde mit Luna, gut drauf"
                            value={memo}
                            onChange={(e) => setMemo(e.target.value)}
                        />
                    </label>

                    <button type="submit" className="submit-btn" disabled={submitting || !weather}>
                        {submitting ? 'Speichert...' : 'Speichern'}
                    </button>
                </form>
            </section>

            <section className="card">
                <h2>Letzte Gassi-Runden ({walks.length})</h2>
                {walkError && <p className="error">{walkError}</p>}

                {walks.length === 0 ? (
                    <p className="empty">Noch keine Gassi-Runden eingetragen.</p>
                ) : (
                    <ul className="walk-list">
                        {walks.map((walk) => (
                            <li key={walk.id} className="walk-item">
                                <div className="walk-info">
                                    <div className="walk-meta">
                    <span className={`badge badge-sm badge-${walk.weatherStatus.toLowerCase()}`}>
                      {STATUS_SHORT[walk.weatherStatus]}
                    </span>
                                        <strong>{walk.durationMinutes} Min.</strong>
                                        <span className="walk-walker">{walk.walker}</span>
                                        <span className="walk-date">{formatWalkedAt(walk.walkedAt)}</span>
                                    </div>
                                    {walk.memo && <p className="walk-memo">{walk.memo}</p>}
                                </div>
                                <button
                                    className="delete-btn"
                                    onClick={() => handleDelete(walk.id)}
                                >
                                    Löschen
                                </button>
                            </li>
                        ))}
                    </ul>
                )}
            </section>
        </main>
    );
}

export default App;