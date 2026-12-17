"use strict";

const demoRequests = [
    {
        id: 1,
        volunteer: "Ananya Sharma",
        email: "ananya@example.com",
        home: "Sunshine Old Age Home",
        date: "2026-12-20",
        status: "Pending"
    },
    {
        id: 2,
        volunteer: "Rahul Kumar",
        email: "rahul@example.com",
        home: "Peace Haven Senior Care",
        date: "2026-12-22",
        status: "Approved"
    },
    {
        id: 3,
        volunteer: "Priya Reddy",
        email: "priya@example.com",
        home: "Golden Years Home",
        date: "2026-12-25",
        status: "Pending"
    }
];

let requests = demoRequests.map(request => ({ ...request }));

document.addEventListener("DOMContentLoaded", () => {

    const tableBody = document.getElementById("requestTableBody");
    const searchInput = document.getElementById("searchInput");
    const statusFilter = document.getElementById("statusFilter");

    const totalVolunteers = document.getElementById("totalVolunteers");
    const totalHomes = document.getElementById("totalHomes");
    const pendingRequests = document.getElementById("pendingRequests");
    const approvedRequests = document.getElementById("approvedRequests");

    const successMessage = document.getElementById("successMessage");

    function updateStats() {
        totalVolunteers.textContent =
            new Set(requests.map(r => r.email)).size;

        totalHomes.textContent =
            new Set(requests.map(r => r.home)).size;

        pendingRequests.textContent =
            requests.filter(r => r.status === "Pending").length;

        approvedRequests.textContent =
            requests.filter(r => r.status === "Approved").length;
    }

    function displayRequests() {

        const search = searchInput.value.toLowerCase();
        const status = statusFilter.value.toLowerCase();

        const filtered = requests.filter(request => {
            const matchesSearch =
                request.volunteer.toLowerCase().includes(search) ||
                request.email.toLowerCase().includes(search) ||
                request.home.toLowerCase().includes(search);

            const matchesStatus =
                status === "all" ||
                request.status.toLowerCase() === status;

            return matchesSearch && matchesStatus;
        });

        tableBody.replaceChildren();

        if (filtered.length === 0) {
            tableBody.innerHTML =
                '<tr><td colspan="6" class="empty-message">No requests found.</td></tr>';
            return;
        }

        filtered.forEach(request => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>#${request.id}</td>
                <td>
                    <div class="volunteer-name">${request.volunteer}</div>
                    <div class="sub-text">${request.email}</div>
                </td>
                <td>${request.home}</td>
                <td>${request.date}</td>
                <td>
                    <span class="status ${request.status.toLowerCase()}">
                        ${request.status}
                    </span>
                </td>
                <td>
                    ${
                        request.status === "Pending"
                        ? `<div class="actions">
                            <button class="btn approve-btn" data-id="${request.id}" data-status="Approved">Approve</button>
                            <button class="btn reject-btn" data-id="${request.id}" data-status="Rejected">Reject</button>
                           </div>`
                        : `<button class="btn disabled-btn" disabled>Completed</button>`
                    }
                </td>
            `;

            tableBody.appendChild(row);
        });
    }

    tableBody.addEventListener("click", event => {

        const button = event.target.closest("button[data-status]");

        if (!button) return;

        const id = Number(button.dataset.id);
        const newStatus = button.dataset.status;

        if (!confirm(`Are you sure you want to ${newStatus.toLowerCase()} this request?`)) {
            return;
        }

        const request = requests.find(r => r.id === id);

        if (request) {
            request.status = newStatus;
            successMessage.textContent =
                `Request #${id} ${newStatus.toLowerCase()} successfully (demo only).`;
            successMessage.style.display = "block";

            updateStats();
            displayRequests();
        }
    });

    searchInput.addEventListener("input", displayRequests);
    statusFilter.addEventListener("change", displayRequests);

    updateStats();
    displayRequests();

});