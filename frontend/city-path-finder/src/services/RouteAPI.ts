/*
export async function getRoute(start: string, end: string){
    const response = await fetch(`http://localhost:8080/route/shortest?start=${start}&end=${end}`)
    return response.json()
}
*/
export async function getRoute(start: string, end: string) {
    const response = await fetch(
        `http://localhost:8080/route/shortest?start=${encodeURIComponent(start)}&end=${encodeURIComponent(end)}`

    );

    if (!response.ok) {
        throw new Error(`Backend error: ${response.status}`);
    }

    return response.text();
}