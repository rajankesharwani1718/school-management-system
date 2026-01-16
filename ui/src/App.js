import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import './App.css';
import Login from './components/Login';
import Dashboard from './components/Dashboard';
import Students from './components/Students';
import Employees from './components/Employees';
import Attendance from './components/Attendance';
import Library from './components/Library';

function App() {
  return (
    <Router>
      <div className="App">
        <nav className="navbar">
          <h1>School Management System</h1>
          <div className="nav-links">
            <Link to="/">Dashboard</Link>
            <Link to="/students">Students</Link>
            <Link to="/employees">Employees</Link>
            <Link to="/attendance">Attendance</Link>
            <Link to="/library">Library</Link>
          </div>
        </nav>
        <div className="content">
          <Routes>
            <Route path="/login" element={<Login />} />
            <Route path="/" element={<Dashboard />} />
            <Route path="/students" element={<Students />} />
            <Route path="/employees" element={<Employees />} />
            <Route path="/attendance" element={<Attendance />} />
            <Route path="/library" element={<Library />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;
