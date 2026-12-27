export type WalkStatus = 'GOOD' | 'CAUTION' | 'AVOID';

export interface WalkWeatherResponse {
    temperature: number;
    precipitation: number;
    windSpeed: number;
    status: WalkStatus;
    reason: string;
}

export interface WalkLogResponse {
    id: number;
    walkedAt: string;
    durationMinutes: number;
    weatherStatus: WalkStatus;
    walker: string;
    memo: string;
}

export interface WalkLogCreateRequest {
    durationMinutes: number;
    weatherStatus: WalkStatus;
    walker: string;
    memo: string;
}