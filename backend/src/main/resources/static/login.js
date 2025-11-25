const loginForm = document.getElementById("loginForm");

loginForm.addEventListener("submit", async (e) => {
    e.preventDefault();
	
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
	
    const response = await fetch("http://localhost:8080/api/users/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password })
    });
	
    const message = document.getElementById("message");
	
    if (response.ok) {
        const text = await response.text();
        message.style.color = "green"; 
        message.innerText = text;
    } else {
        const error = await response.text();
        message.style.color = "red"; 
        message.innerText = error;
    }
});
