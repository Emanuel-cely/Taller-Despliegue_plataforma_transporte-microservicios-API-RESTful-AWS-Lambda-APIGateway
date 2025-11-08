const apiBase = "http://localhost:8080";

// -------------- USERS --------------
async function loadUsers() {
  const res = await fetch(`${apiBase}/users`);
  const users = await res.json();

  const container = document.getElementById("users-list");
  container.innerHTML = "<h3>Lista de Usuarios</h3>";
  users.forEach(u => {
    const div = document.createElement("div");
    div.className = "item";
    div.innerHTML = `<strong>ID:</strong> ${u.id} | ${u.name} (${u.email})`;
    container.appendChild(div);
  });
}

document.getElementById("user-form").addEventListener("submit", async (e) => {
  e.preventDefault();
  const user = {
    name: document.getElementById("user-name").value,
    email: document.getElementById("user-email").value
  };

  await fetch(`${apiBase}/users`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user)
  });

  e.target.reset();
  loadUsers();
});

// -------------- DRIVERS --------------
async function loadDrivers() {
  const res = await fetch(`${apiBase}/drivers`);
  const drivers = await res.json();

  const container = document.getElementById("drivers-list");
  container.innerHTML = "<h3>Lista de Conductores</h3>";
  drivers.forEach(d => {
    const div = document.createElement("div");
    div.className = "item";
    div.innerHTML = `<strong>ID:</strong> ${d.id} | ${d.name} (Vehículo: ${d.vehicle})`;
    container.appendChild(div);
  });
}

document.getElementById("driver-form").addEventListener("submit", async (e) => {
  e.preventDefault();
  const driver = {
    name: document.getElementById("driver-name").value,
    vehicle: document.getElementById("driver-vehicle").value
  };

  await fetch(`${apiBase}/drivers`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(driver)
  });

  e.target.reset();
  loadDrivers();
});

// -------------- INIT --------------
loadUsers();
loadDrivers();
