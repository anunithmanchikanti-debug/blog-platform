function addBlog(){

  let title =
  document.getElementById("title").value;

  let content =
  document.getElementById("content").value;

  let blogs =
  document.getElementById("blogs");

  blogs.innerHTML += `

  <div class="blog">

    <h2>${title}</h2>

    <p>${content}</p>

  </div>

  `;
}