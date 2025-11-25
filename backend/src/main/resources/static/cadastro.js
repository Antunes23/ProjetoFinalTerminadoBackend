const registerForm = document.getElementById("registerForm");
registerForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const response = await fetch("http://localhost:8080/api/users/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password })
    });

    const message = document.getElementById("message");

    if (response.ok) {
        const data = await response.json();
        message.style.color = "green";
        message.innerText = `Usuário ${data.username} cadastrado com sucesso!`;
    } else {
        const error = await response.text();
        message.style.color = "red";
        message.innerText = `Erro: ${error}`;
    }
});