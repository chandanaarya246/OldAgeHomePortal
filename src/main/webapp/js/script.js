
/* =====================================================
   OLD-AGE HOME VOLUNTEER PORTAL
   Member 4 - JavaScript Validation and Testing
===================================================== */


/* =====================================================
   1. REGISTRATION FORM VALIDATION
===================================================== */

function validateRegistrationForm(form) {

    const name = form.querySelector('[name="name"]');
    const email = form.querySelector('[name="email"]');
    const phone = form.querySelector('[name="phone"]');
    const password = form.querySelector('[name="password"]');
    const confirmPassword = form.querySelector(
        '[name="confirmPassword"]'
    );
    const skills = form.querySelector('[name="skills"]');

    if (name && name.value.trim().length < 2) {
        return {
            valid: false,
            message: "Please enter your full name."
        };
    }

    if (
        email &&
        !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.value.trim())
    ) {
        return {
            valid: false,
            message: "Please enter a valid email address."
        };
    }

    if (phone && !/^[0-9]{10}$/.test(phone.value.trim())) {
        return {
            valid: false,
            message: "Please enter a valid 10-digit phone number."
        };
    }

    if (password && password.value.length < 8) {
        return {
            valid: false,
            message: "Password must contain at least 8 characters."
        };
    }

    if (
        password &&
        confirmPassword &&
        password.value !== confirmPassword.value
    ) {
        return {
            valid: false,
            message: "Password and confirm password do not match."
        };
    }

    if (skills && !skills.value) {
        return {
            valid: false,
            message: "Please select your area of interest."
        };
    }

    return {
        valid: true,
        message: "Registration form validation successful."
    };
}


/* =====================================================
   2. VISIT BOOKING FORM VALIDATION
===================================================== */

function validateVisitBookingForm(form) {

    const homeId = form.querySelector('[name="homeId"]');
    const visitDate = form.querySelector('[name="visitDate"]');
    const visitTime = form.querySelector('[name="visitTime"]');
    const activity = form.querySelector('[name="activity"]');

    if (
        homeId &&
        (
            !homeId.value ||
            !Number.isInteger(Number(homeId.value)) ||
            Number(homeId.value) < 1
        )
    ) {
        return {
            valid: false,
            message: "Please enter a valid old-age home ID."
        };
    }

    if (visitDate && visitDate.value) {

        const selectedDate = new Date(
            visitDate.value + "T00:00:00"
        );

        const today = new Date();

        today.setHours(0, 0, 0, 0);

        if (
            Number.isNaN(selectedDate.getTime()) ||
            selectedDate < today
        ) {
            return {
                valid: false,
                message: "Please select today or a future visit date."
            };
        }
    }

    if (visitTime && !visitTime.value) {
        return {
            valid: false,
            message: "Please select a visit time."
        };
    }

    if (activity && activity.value.trim().length < 5) {
        return {
            valid: false,
            message: "Please describe your planned activity in more detail."
        };
    }

    return {
        valid: true,
        message: "Visit booking form validation successful."
    };
}


/* =====================================================
   3. DISPLAY FORM MESSAGES
===================================================== */

function displayFormMessage(form, message, isError) {

    let messageBox = form.querySelector(".form-message");

    if (!messageBox) {

        messageBox = document.createElement("p");

        messageBox.className = "form-message";

        messageBox.setAttribute("role", "alert");

        messageBox.setAttribute("aria-live", "polite");

        form.prepend(messageBox);
    }

    messageBox.textContent = message;

    messageBox.style.color = isError ? "#b91c1c" : "#15803d";

    messageBox.style.marginTop = "12px";
}


/* =====================================================
   4. CONNECT FORM VALIDATION
===================================================== */

function connectFormValidation() {

    const forms = document.querySelectorAll("form[data-validate]");

    forms.forEach(function (form) {

        form.addEventListener("submit", function (event) {

            const validationType = form.dataset.validate;

            let result;

            if (validationType === "registration") {

                result = validateRegistrationForm(form);

            } else if (validationType === "visit") {

                result = validateVisitBookingForm(form);

            } else {

                return;
            }

            if (!result.valid) {

                event.preventDefault();

                displayFormMessage(
                    form,
                    result.message,
                    true
                );

                return;
            }

            const messageBox = form.querySelector(".form-message");

            if (messageBox) {
                messageBox.textContent = "";
            }

        });

    });
}


/* =====================================================
   5. PREVENT PAST VISIT DATES
===================================================== */

function setMinimumVisitDate() {

    const visitDate = document.querySelector(
        'input[name="visitDate"]'
    );

    if (!visitDate) {
        return;
    }

    const today = new Date();

    const year = today.getFullYear();

    const month = String(today.getMonth() + 1).padStart(2, "0");

    const day = String(today.getDate()).padStart(2, "0");

    const formattedDate = `${year}-${month}-${day}`;

    visitDate.min = formattedDate;
}


/* =====================================================
   6. INITIALIZE APPLICATION
===================================================== */

document.addEventListener("DOMContentLoaded", function () {

    connectFormValidation();

    setMinimumVisitDate();

});


/* =====================================================
   7. MAKE VALIDATION FUNCTIONS AVAILABLE
===================================================== */

window.PortalValidation = {

    validateRegistrationForm,

    validateVisitBookingForm

};
