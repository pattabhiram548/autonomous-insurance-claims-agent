export const processClaim = async (file) => {
  const formData = new FormData();
  formData.append("file", file);
  const res = await fetch("http://localhost:8080/api/claims/process", {
    method: "POST",
    body: formData
  });
  return res.json();
};
