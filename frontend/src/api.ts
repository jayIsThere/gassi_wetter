import type {
    WalkLogCreateRequest,
    WalkLogResponse,
    WalkWeatherResponse,
} from './types';

const API_BASE_URL = import.meta.env.DEV
    ? 'http://localhost:8081/api'
    : '/api';

export async function fetchCurrentWeather(): Promise<WalkWeatherResponse> {
    const response = await fetch(`${API_BASE_URL}/weather/current`);
    if (!response.ok) {
        throw new Error(`Wetterdaten konnten nicht geladen werden (HTTP ${response.status})`);
    }
    return response.json();
}

export async function fetchWalkLogs(): Promise<WalkLogResponse[]> {
    const response = await fetch(`${API_BASE_URL}/walks`);
    if (!response.ok) {
        throw new Error(`Gassi-Einträge konnten nicht geladen werden (HTTP ${response.status})`);
    }
    return response.json();
}

export async function createWalkLog(
    payload: WalkLogCreateRequest
): Promise<WalkLogResponse> {
    const response = await fetch(`${API_BASE_URL}/walks`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
    });
    if (!response.ok) {
        throw new Error(`Eintrag konnte nicht gespeichert werden (HTTP ${response.status})`);
    }
    return response.json();
}

export async function deleteWalkLog(id: number): Promise<void> {
    const response = await fetch(`${API_BASE_URL}/walks/${id}`, {
        method: 'DELETE',
    });
    if (!response.ok) {
        throw new Error(`Eintrag konnte nicht gelöscht werden (HTTP ${response.status})`);
    }
}