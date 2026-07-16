const form = document.getElementById("loginForm");

const email = document.getElementById("email");
const password = document.getElementById("password");

// Show / Hide Password
document.getElementById("togglePassword").addEventListener("click", function () {

    if (password.type === "password") {

        password.type = "text";
        this.classList.replace("fa-eye", "fa-eye-slash");

    } else {

        password.type = "password";
        this.classList.replace("fa-eye-slash", "fa-eye");

    }

});

// Login
form.addEventListener("submit", async (e) => {
debugger
    e.preventDefault();

    const response = await fetch("/api/auth/login", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({

            email: email.value,
            password: password.value

        })

    });

    const data = await response.json();
    if(data.token){
        localStorage.setItem("token",data.token);
    }

    if (data.role === "ADMIN") {

        window.location.href = "/admin-dashboard.html";

    } else if (data.role === "RECRUITER") {

        window.location.href = "/recruiter-dashboard.html";

    } else {

        window.location.href = "/candidate-dashboard.html";

    }

});