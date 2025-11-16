function confirmDelete() {
    return confirm("Yakin ingin menghapus?");
}

document.addEventListener("DOMContentLoaded", function () {
    let err = document.querySelector(".error-text");
    if (err && err.innerText.trim() !== "") {
        err.style.border = "1px solid red";
        err.style.padding = "8px";
        err.style.background = "#ffeaea";
    }
});
