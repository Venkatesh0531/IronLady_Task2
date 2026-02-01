const form = document.getElementById("connectForm");

form.addEventListener("submit", function (e) {
  e.preventDefault();

  let isValid = true;

  const fields = [
    { id: "fullName", message: "Enter a value for this field." },
    { id: "phone", message: "Enter a valid phone number." },
    { id: "email", message: "Enter a valid email address." },
    { id: "program", message: "Please select a program." },
    { id: "message", message: "This field is required." }
  ];

  fields.forEach(field => {
    const input = document.getElementById(field.id);
    const error = input.parentElement.querySelector(".error");

    if (!input.value.trim()) {
      error.textContent = field.message;
      isValid = false;
    } else {
      error.textContent = "";
    }
  });

  if (isValid) {
    alert("Form submitted successfully!");
    form.reset();
  }
});
