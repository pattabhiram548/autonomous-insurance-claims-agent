import { useState } from "react";
import { processClaim } from "../api";

export default function FileUpload({ onResult }) {
  const [loading, setLoading] = useState(false);
  const [fileName, setFileName] = useState("");

  const handleChange = async (e) => {
    const file = e.target.files[0];
    if (!file) return;

    setFileName(file.name);
    setLoading(true);

    try {
      const result = await processClaim(file);
      onResult(result);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-white shadow-lg rounded-xl p-6 border border-gray-200">
      <h3 className="text-lg font-semibold text-gray-800 mb-4">
        Upload FNOL Document
      </h3>

      <label className="flex flex-col items-center justify-center w-full h-32 border-2 border-dashed border-blue-400 rounded-lg cursor-pointer hover:bg-blue-50 transition">
        <span className="text-blue-600 font-medium">
          Click to upload PDF / TXT
        </span>
        <span className="text-sm text-gray-500 mt-1">
          {fileName || "No file selected"}
        </span>

        <input
          type="file"
          accept=".pdf,.txt"
          className="hidden"
          onChange={handleChange}
        />
      </label>

      {loading && (
        <p className="mt-4 text-blue-600 font-medium animate-pulse">
          Processing claim...
        </p>
      )}
    </div>
  );
}
