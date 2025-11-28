<!DOCTYPE html>
<html>
<head>
    <title>Course List Application</title>
    <style>
        ul {
            width: 250px;
            padding: 0;
            list-style: none;
        }
        li {
            padding: 10px;
            margin: 5px 0;
            background: lightblue;
            cursor: move;
        }
    </style>
</head>

<body>

<h3>Course List</h3>

<ul id="courseList">
    <li draggable="true">Data Structures</li>
    <li draggable="true">Operating Systems</li>
    <li draggable="true">DBMS</li>
    <li draggable="true">Computer Networks</li>
    <li draggable="true">Software Engineering</li>
</ul>

<h4>Updated Order:</h4>
<p id="result"></p>

<script>
    let draggedItem = null;

    document.querySelectorAll("#courseList li").forEach(item => {

        item.addEventListener("dragstart", function () {
            draggedItem = this;
        });

        item.addEventListener("dragover", function (e) {
            e.preventDefault();
        });

        item.addEventListener("drop", function () {
            if (draggedItem !== this) {
                let list = document.getElementById("courseList");
                list.insertBefore(draggedItem, this);
                displayOrder();
            }
        });

    });

    function displayOrder() {
        let items = document.querySelectorAll("#courseList li");
        let result = [];
        items.forEach(i => result.push(i.innerText));
        document.getElementById("result").innerText = result.join(" , ");
    }

</script>

</body>
</html>
