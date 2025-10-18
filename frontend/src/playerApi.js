const BASE_URL = import.meta.env.VITE_API_URL;

export async function getLast15MatchHistory(playerName, modeAll) {
    let res;
    if(modeAll) {
        res = await fetch(BASE_URL + '/statsAllMatchHistory/' + playerName);
    } else {
        res = await fetch(BASE_URL + '/statsMatchHistory/' + playerName);
    }

    if (!res.ok) throw new Error('Fehler beim Laden der Daten');
    return await res.json();
}