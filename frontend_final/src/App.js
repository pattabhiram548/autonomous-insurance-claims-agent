import { useState } from "react";
import FileUpload from "./components/FileUpload";
import ResultView from "./components/ResultView";

function App() {
  const [result, setResult] = useState(null);

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-gray-100 p-8">
      <div className="max-w-3xl mx-auto">
        <h1 className="text-3xl font-bold text-center text-blue-700 mb-8">
          Autonomous Insurance Claims Agent
        </h1>

        <FileUpload onResult={setResult} />
        <ResultView result={result} />
      </div>
    </div>
  );
}

export default App;
