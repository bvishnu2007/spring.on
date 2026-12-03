
const form = document.getElementById("studentForm");

form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const student = {
        id: Number(document.getElementById("id").value),
        name: document.getElementById("name").value,
        department: document.getElementById("department").value,
        age: Number(document.getElementById("age").value)
    };

    const message = document.getElementById("message");
    const button = document.getElementById("submitBtn");

    button.disabled = true;
    button.innerText = "Adding...";

    try {

        const response = await fetch("http://localhost:8080/add", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(student)

        });

        if (!response.ok) {
            throw new Error("Failed to add student. Status: " + response.status);
        }

        const result = await response.json();

        message.style.color = "green";
        message.innerText = "Student Added Successfully!";

        console.log("Server Response:", result);

        form.reset();

    } catch (error) {

        message.style.color = "red";
        message.innerText = error.message;

        console.error(error);

    } finally {

        button.disabled = false;
        button.innerText = "Add Student";

    }

});
