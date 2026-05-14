import { useState } from "react";
import "./App.css";
import {getRoute} from "./services/RouteAPI.ts";

function App() {
  const [startCity, setStartCity] = useState("");
  const [endCity, setEndCity] = useState("");
  const [result, setResult] = useState("Your route result will appear here.");

  async function findRoute() {
    if (!startCity || !endCity) {
      setResult("Please enter both cities.");
      return;
    }
    try{
        const route = await getRoute(startCity,endCity)
        setResult(JSON.stringify(route))
    }catch (e) {
        console.log(e);
        setResult("Failed to fetch route.")
    }
  }


  return (
      <div className="page">
        <div className="animal shark">🦈</div>
        <div className="animal bear">🐻</div>
        <div className="animal crocodile">🐊</div>
        <div className="animal crow">🐦</div>

        <div className="container">
          <h1>Route Finder</h1>
          <p>Enter two cities and calculate a route.</p>

          <input
              type="text"
              placeholder="Starting City"
              value={startCity}
              onChange={(e) => setStartCity(e.target.value)}
          />

          <input
              type="text"
              placeholder="Destination City"
              value={endCity}
              onChange={(e) => setEndCity(e.target.value)}
          />

          <button onClick={findRoute}>Find Route</button>

          <div className="output">{result}</div>
        </div>
      </div>
  );
}

export default App;