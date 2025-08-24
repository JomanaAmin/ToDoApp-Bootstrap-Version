<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <head>
        <title>Welcome!</title>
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
        <h1>Welcome, ${username}</h1>
        <h3>To the sacred place where your mind can get a rest. <br> Please choose what you would like to do.</h3>
        <h4>Choose an action: </h4>
        <ul>
            <li><a href="view-to-do-list">View To Do List</a></li>
            <li>Add To-Do</li>
            <li>Edit To-Do List</li>
        </ul>
    </body>
</html>