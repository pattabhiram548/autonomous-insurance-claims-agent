export default function ResultView({ result }) {
  if (!result) return null;

  return (
    <div className="mt-6 bg-gray-50 border border-gray-200 rounded-xl shadow-md p-6">
      <h3 className="text-xl font-semibold text-gray-800 mb-4">
        Claim Processing Result
      </h3>

      {/* Route Badge */}
      <div className="mb-4">
        <span className="inline-block px-4 py-1 rounded-full text-sm font-semibold 
          bg-green-100 text-green-700">
          {result.recommendedRoute}
        </span>
      </div>

      {/* Reason */}
      <p className="text-gray-700 mb-4">
        <strong>Reason:</strong> {result.reasoning}
      </p>

      {/* Missing Fields */}
      {result.missingFields?.length > 0 && (
        <div className="mb-4">
          <h4 className="font-semibold text-red-600 mb-2">
            Missing Fields
          </h4>
          <ul className="list-disc list-inside text-red-500">
            {result.missingFields.map((f, i) => (
              <li key={i}>{f}</li>
            ))}
          </ul>
        </div>
      )}

      {/* Extracted Fields */}
      <div>
        <h4 className="font-semibold text-gray-800 mb-2">
          Extracted Fields
        </h4>
        <pre className="bg-black text-green-400 text-sm p-4 rounded-lg overflow-x-auto">
          {JSON.stringify(result.extractedFields, null, 2)}
        </pre>
      </div>
    </div>
  );
}
