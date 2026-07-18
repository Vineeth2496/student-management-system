import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import heroImg from './assets/hero.png'
import './App.css'

function App() {
  const [count, setCount] = useState(0);
  const [user, setUser] = useState("");
  
  const name = "Micheal";
  const age = 22;

  return (
    <>
      <h1>Welcome to React App</h1>
      <p>This my first App</p> 
      <h3>Welcome, {name} </h3>
      <p>Your's age is: {age}</p>
      10 + 20 <br />
      {10+20}

      <div style={
        {
        border: "1px solid black",
        padding: "20px",
        width: "300px",
        margin: "20px auto",
        borderRadius: "10px",
        textAlign: "center"
      }
      }>
        <h3>Student Profile</h3>
        <h2>James Bond</h2>
        <p>Brach: CSE</p>
        <p>Course: JAVA FULL STACK</p>
        <button>View Details</button>
      </div>

      <h2>{count}</h2> 

      <button onClick={()=>setCount(count+1)}>
        Increment
      </button>
      <button onClick={()=>setCount(count-1)}>
        Decerement
      </button>


      <h3>Hello, {user}</h3>
      <input 
        type="text"
        value={user}
        onChange={(e)=>setUser(e.target.value)}
      />
    </>
    
  )
}

export default App
