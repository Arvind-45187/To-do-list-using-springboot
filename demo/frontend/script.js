// Shared script for login, register, and todos pages
const SERVER_URL = "http://localhost:8080";
const token = localStorage.getItem("token");

// Login page logic
function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch(`${SERVER_URL}/auth/login`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({ email, password })
    })
    .then(response => response.json().then(data => {
        if (!response.ok) {
            throw new Error(data.message || "Login failed");
        }
        return data;
    }))
    .then(data => {
        localStorage.setItem("token", data.token);
        window.location.href = "todos.html";
    })
    .catch(error => {
        alert(error.message);
    });
}

// Register page logic
function register() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch(`${SERVER_URL}/auth/register`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({ email, password })
    })
    .then(response => response.json().then(data => {
        if (!response.ok) {
            throw new Error(data.message || "Registration failed");
        }
        return data;
    }))
    .then(() => {
        alert("Registration successful! Please login again");
        window.location.href = "login.html";
    })
    .catch(error => {
        alert(error.message);
    });
}

// Todos page logic
function createTodoCard(todo) {
    const card = document.createElement("div");
    card.className = "todo-card";

    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.checked = todo.iscompleted;
    checkbox.addEventListener("change", function () {
        const updatedtodo = { ...todo, iscompleted: checkbox.checked };
        updateTodoStatus(updatedtodo);
    });

    const span = document.createElement("span");
    span.textContent = todo.name;
    if (todo.iscompleted) {
        span.style.textDecoration = "line-through";
        span.style.color = "#aaa";
    }

    const deletebtn = document.createElement("button");
    deletebtn.textContent = "delete";
    deletebtn.onclick = function () { deleteTodo(todo.id); };

    card.appendChild(checkbox);
    card.appendChild(span);
    card.appendChild(deletebtn);

    return card;
}

function loadTodos() {
    if (!token) {
        alert("Please login first");
        window.location.href = "login.html";
        return;
    }

    fetch(`${SERVER_URL}/todo`, {
        method: "GET",
        headers: { Authorization: `Bearer ${token}` }
    })
    .then(response => response.json().then(data => {
        if (!response.ok) {
            throw new Error(data.message || "Failed to show todos");
        }
        return data;
    }))
    .then((todos) => {
        const todoList = document.getElementById("todo-list");
        todoList.innerHTML = ""; // clear old content
        if (!todos || todos.length === 0) {
            todoList.innerHTML = `<p id="empty-message">No todos yet. Add new one</p>`;
        } else {
            todos.forEach(todo => {
                todoList.appendChild(createTodoCard(todo));
            });
        }
    })
    .catch(error => {
        alert(error.message);
        document.getElementById("todo-list").innerHTML = `<p style="color:red" id="empty-message">Failed to load todos</p>`;
    });
}

function addTodo() {
    const input = document.getElementById("new-todo");
    const todotext = input.value.trim();
    if (!todotext) {
        alert("Todo text cannot be empty");
        return;
    }

    fetch(`${SERVER_URL}/todo/create`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
        },
        body: JSON.stringify({ name: todotext, iscompleted: false })
    })
    .then(response => response.json().then(data => {
        if (!response.ok) {
            throw new Error(data.message || "Failed to create todo");
        }
        return data;
    }))
    .then(() => {
        input.value = "";
        loadTodos();
    })
    .catch(error => {
        alert(error.message);
    });
}

function updateTodoStatus(todo) {
    fetch(`${SERVER_URL}/todo`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
        },
        body: JSON.stringify(todo)
    })
    .then(response => response.json().then(data => {
        if (!response.ok) {
            throw new Error(data.message || "Failed to update todo");
        }
        return data;
    }))
    .then(() => loadTodos())
    .catch(error => {
        alert(error.message);
    });
}

function deleteTodo(id) {
    fetch(`${SERVER_URL}/todo/${id}`, {
        method: "DELETE",
        headers: { Authorization: `Bearer ${token}` }
    })
    .then(response => {
        if (!response.ok) {
            return response.json().then(data => {
                throw new Error(data.message || "Failed to delete todo");
            });
        }
    })
    .then(() => loadTodos())
    .catch(error => {
        alert(error.message);
    });
}

document.addEventListener("DOMContentLoaded", function () {
    if (document.getElementById("todo-list")) {
        loadTodos();
    }
});
