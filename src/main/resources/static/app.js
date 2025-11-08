const apiBase = "http://localhost:8080";

// ----------- CARGAR SELECTS -----------
async function loadSelects() {
  // Usuarios
  const users = await fetch(`${apiBase}/users`).then(res => res.json());
  const passengerSelect = document.getElementById("passenger-select");
  passengerSelect.innerHTML = '<option value="">Seleccionar Usuario</option>';
  users.forEach(u => {
    passengerSelect.innerHTML += `<option value="${u.id}">${u.name}</option>`;
  });

  // Conductores
  const drivers = await fetch(`${apiBase}/drivers`).then(res => res.json());
  const driverSelect = document.getElementById("driver-select");
  driverSelect.innerHTML = '<option value="">Seleccionar Conductor</option>';
  drivers.forEach(d => {
    driverSelect.innerHTML += `<option value="${d.id}">${d.name} (${d.vehicle})</option>`;
  });

  // Viajes (para pagos)
  const rides = await fetch(`${apiBase}/rides`).then(res => res.json());
  const rideSelect = document.getElementById("ride-select");
  rideSelect.innerHTML = '<option value="">Seleccionar Viaje</option>';
  rides.forEach(r => {
    rideSelect.innerHTML += `<option value="${r.id}">Viaje #${r.id} - ${r.origin} → ${r.destination}</option>`;
  });
}

// ----------- VIAJES -----------
document.getElementById("ride-form").addEventListener("submit", async (e) => {
  e.preventDefault();
  const ride = {
    origin: document.getElementById("origin").value,
    destination: document.getElementById("destination").value,
    passengerId: document.getElementById("passenger-select").value,
    driverId: document.getElementById("driver-select").value,
  };

  await fetch(`${apiBase}/rides`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(ride)
  });

  e.target.reset();
  loadAll();
});

// ----------- PAGOS -----------
document.getElementById("payment-form").addEventListener("submit", async (e) => {
  e.preventDefault();
  const payment = {
    rideId: document.getElementById("ride-select").value,
    amount: document.getElementById("amount").value,
    method: document.getElementById("method").value
  };

  await fetch(`${apiBase}/payments`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payment)
  });

  e.target.reset();
  loadAll();
});

// ----------- LISTADOS -----------
async function loadAll() {
  const rides = await fetch(`${apiBase}/rides`).then(res => res.json());
  const payments = await fetch(`${apiBase}/payments`).then(res => res.json());

  const ridesList = document.getElementById("rides-list");
  ridesList.innerHTML = "<h3>Viajes Registrados</h3>";
  rides.forEach(r => {
    ridesList.innerHTML += `<div>🚗 #${r.id}: ${r.origin} → ${r.destination} | Conductor: ${r.driverId} | Usuario: ${r.passengerId} | Estado: ${r.status}</div>`;
  });

  const paymentsList = document.getElementById("payments-list");
  paymentsList.innerHTML = "<h3>Pagos Registrados</h3>";
  payments.forEach(p => {
    paymentsList.innerHTML += `<div>💰 #${p.id} | Viaje: ${p.rideId} | ${p.amount} (${p.method})</div>`;
  });

  loadSelects();
}

loadAll();
