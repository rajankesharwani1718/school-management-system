import React from 'react';

function Dashboard() {
  return (
    <div>
      <h2>Dashboard</h2>
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '1rem' }}>
        <div className="card">
          <h3>Total Students</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>1,234</p>
        </div>
        <div className="card">
          <h3>Total Employees</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>156</p>
        </div>
        <div className="card">
          <h3>Library Books</h3>
          <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>5,678</p>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
