
/* ElderCare Connect - Frontend JavaScript */

document.addEventListener("DOMContentLoaded", function () {

    // Prevent selection of past visit dates
    const visitDate = document.querySelector('input[type="date"]');

    if (visitDate) {
        const today = new Date();

        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, "0");
        const day = String(today.getDate()).padStart(2, "0");

        visitDate.min = `${year}-${month}-${day}`;
    }

});

/* End of JavaScript */