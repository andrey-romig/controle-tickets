import React from 'react'
import { Routes, Route, Link } from 'react-router-dom'
import Login from './pages/Login'
import Register from './pages/Register'
import Home from './pages/Home'
import TicketDetails from './pages/TicketDetails'
import Admin from './pages/Admin'

export default function App(){
  return (
    <div className="container">
      <header className="header">
        <h1>TCC - Sistema de Tickets</h1>
        <nav className="nav">
          <Link to="/">Home</Link>
          <Link to="/admin">Admin</Link>
          <Link to="/login">Login</Link>
        </nav>
      </header>

      <Routes>
        <Route path="/" element={<Home/>} />
        <Route path="/ticket/:id" element={<TicketDetails/>} />
        <Route path="/admin" element={<Admin/>} />
        <Route path="/login" element={<Login/>} />
        <Route path="/register" element={<Register/>} />
      </Routes>
    </div>
  )
}
