<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<style>
    body {
        font-family: Arial;
        background: #f5f5f5;
    }

    h2 {
        text-align: center;
    }

    .container {
        width: 60%;
        margin: auto;
    }

    .card {
        padding: 15px;
        margin: 10px 0;
        border: 1px solid #ccc;
        background: white;
        border-radius: 8px;
        box-shadow: 0 2px 5px rgba(0,0,0,0.1);
    }

    .btn {
        display: inline-block;
        padding: 5px 10px;
        background: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 5px;
        margin-top: 5px;
    }

    .btn:hover {
        background: #0056b3;
    }

    .add-btn {
        display: block;
        width: fit-content;
        margin: 10px auto;
    }
</style>

<div class="container">

    <h2>Students</h2>

    <a href="/add" class="btn add-btn">Add Student</a>

    <c:forEach var="s" items="${students}">
        <div class="card">
            <b>Name:</b> ${s.name} <br/>
            <b>Email:</b> ${s.email} <br/>

            <!-- 🔥 JOIN DISPLAY (important for marks) -->
            <b>Courses:</b>
            <c:forEach var="c" items="${s.courses}">
                ${c.title}
            </c:forEach>
            <br/>

            <a href="/edit/${s.id}" class="btn">Edit</a>
        </div>
    </c:forEach>

</div>