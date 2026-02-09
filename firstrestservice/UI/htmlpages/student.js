let n1=document.getElementById("n1");
function f1()
{
    const url="http://localhost:7004/c1/student";
    var data;
    fetch(url, { method: "GET"})
    .then(response => response.json())
    .then(result => {
    var s1="<table border='1'><tr><th>Student Id</th><th>Fname</th></tr>"
    result.forEach(element => {
        s1+=`<tr><td>${element.studentid}</td><td>${element.firstname}</td></tr>`;
    });
    s1+="</table>";
      n1.innerHTML=s1;
     })
   
    .catch(error => { console.error("Error:", error); });
}