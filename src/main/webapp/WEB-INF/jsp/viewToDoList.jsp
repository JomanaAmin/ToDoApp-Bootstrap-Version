<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <head>
        <title>To-Do List</title>
        <style>
                    ul li{
                        display:inline;
                        margin: 15px;
                        text
                    }
                    ul{
                        list-style:none;
                        margin:5px;
                    }
                </style>
    </head>
    <body>

        <h2>Here are your logged tasks: </h4>
        <hr />
        <table class="table">
            <thead>
                <tr>
                    <th>Name</th>
                    <th>Target Date</th>
                    <th>Description</th>
                    <th>Status</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach items="${list}" var="todo">
                    <tr>
                        <td>${todo.name}</td>
                        <td>${todo.targetDate}</td>
                        <td>${todo.description}</td>
                        <td>${todo.done}</td>

                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <ul>
            <li>View To Do List</li>
            <li>Add To-Do</li>
            <li>Edit To-Do List</li>
        </ul>
    </body>
</html>