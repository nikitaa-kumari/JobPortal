// ================================
// DOM Elements
// ================================

const form = document.getElementById("registerForm");

const name = document.getElementById("name");

const email = document.getElementById("email");

const phone = document.getElementById("phone");

const password = document.getElementById("password");

const confirmPassword = document.getElementById("confirmPassword");

const resume = document.getElementById("resume");

const terms = document.getElementById("terms");

const strengthBar = document.querySelector(".strength-bar");

const strengthText = document.getElementById("strengthText");

// ================================
// SHOW / HIDE PASSWORD
// ================================

document.getElementById("togglePassword").addEventListener("click", function () {

    if (password.type === "password") {

        password.type = "text";

        this.classList.remove("fa-eye");

        this.classList.add("fa-eye-slash");

    } else {

        password.type = "password";

        this.classList.remove("fa-eye-slash");

        this.classList.add("fa-eye");

    }

});

document.getElementById("toggleConfirmPassword").addEventListener("click", function () {

    if (confirmPassword.type === "password") {

        confirmPassword.type = "text";

        this.classList.remove("fa-eye");

        this.classList.add("fa-eye-slash");

    } else {

        confirmPassword.type = "password";

        this.classList.remove("fa-eye-slash");

        this.classList.add("fa-eye");

    }

});

// ================================
// PASSWORD STRENGTH
// ================================

password.addEventListener("keyup", function () {

    const value = password.value;

    let strength = 0;

    if (value.length >= 8) strength++;

    if (/[A-Z]/.test(value)) strength++;

    if (/[0-9]/.test(value)) strength++;

    if (/[^A-Za-z0-9]/.test(value)) strength++;

    if (strength == 1) {

        strengthBar.style.width = "25%";

        strengthBar.style.background = "red";

        strengthText.innerHTML = "Weak Password";

    }

    else if (strength == 2) {

        strengthBar.style.width = "50%";

        strengthBar.style.background = "orange";

        strengthText.innerHTML = "Medium Password";

    }

    else if (strength == 3) {

        strengthBar.style.width = "75%";

        strengthBar.style.background = "#f5b301";

        strengthText.innerHTML = "Good Password";

    }

    else if (strength == 4) {

        strengthBar.style.width = "100%";

        strengthBar.style.background = "green";

        strengthText.innerHTML = "Strong Password";

    }

    else {

        strengthBar.style.width = "0";

        strengthText.innerHTML = "Password Strength";

    }

});

// ================================
// FORM VALIDATION
// ================================

form.addEventListener("submit", function (e) {

    e.preventDefault();

    // Name

    if (name.value.trim() === "") {

        alert("Enter Full Name");

        return;

    }

    // Email

    const emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;

    if (!email.value.match(emailPattern)) {

        alert("Enter Valid Email");

        return;

    }

    // Phone

    const phonePattern = /^[0-9]{10}$/;

    if (!phone.value.match(phonePattern)) {

        alert("Enter Valid 10 Digit Mobile Number");

        return;

    }

    // Password Length

    if (password.value.length < 8) {

        alert("Password must be at least 8 characters");

        return;

    }

    // Confirm Password

    if (password.value !== confirmPassword.value) {

        alert("Passwords do not match");

        return;

    }

    // Resume Validation

    if (resume.files.length == 0) {

        alert("Please Upload Resume");

        return;

    }

    const file = resume.files[0];

    const allowed = [

        "application/pdf",

        "application/msword",

        "application/vnd.openxmlformats-officedocument.wordprocessingml.document"

    ];

    if (!allowed.includes(file.type)) {

        alert("Only PDF/DOC/DOCX Allowed");

        return;

    }

    // Terms

    if (!terms.checked) {

        alert("Accept Terms & Conditions");

        return;

    }

    alert("Validation Successful");

    // =============================
    // REST API CALL (Later)
    // =============================

    /*
    fetch("http://localhost:8080/api/auth/register",{

        method:"POST",

        headers:{

            "Content-Type":"application/json"

        },

        body:JSON.stringify({

            name:name.value,

            email:email.value,

            phone:phone.value,

            password:password.value,

            role:document.getElementById("role").value

        })

    })
    .then(res=>res.json())
    .then(data=>{

        alert(data.message);

        window.location.href="login.html";

    })
    .catch(err=>{

        console.log(err);

    });
    */

});