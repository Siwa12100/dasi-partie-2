async function parseJsonSafe(httpResponse) {
    try {
        return await httpResponse.json();
    } catch {
        return null;
    }
}

function buildHttpError(method, status, jsonResponse) {
    return new Error("HTTP " + method + " error " + status + ": " + (jsonResponse?.message ?? "Erreur inconnue"));
}

async function postRequest(url, body, genericErrorMessage, silentError) {
    return fetch(url, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(body)
    }).then(
        async function(httpResponse) {
            const jsonResponse = await parseJsonSafe(httpResponse);
            if (!httpResponse.ok || jsonResponse?.succes === false) {
                throw buildHttpError('POST', httpResponse.status, jsonResponse);
            }
            return jsonResponse;
        }
    ).catch(
        function(error) {
            if (!silentError) {
                swal("Oups !", genericErrorMessage + " " + error, "error");
            }
            return null;
        }
    );
}

async function getRequest(url, genericErrorMessage, silentError) {
    return fetch(url, {
        method: 'GET'
    }).then(
        async function(httpResponse) {
            const jsonResponse = await parseJsonSafe(httpResponse);
            if (!httpResponse.ok || jsonResponse?.succes === false) {
                throw buildHttpError('GET', httpResponse.status, jsonResponse);
            }
            return jsonResponse;
        }
    ).catch(
        function(error) {
            if (!silentError) {
                swal("Oups !", genericErrorMessage + " " + error, "error");
            }
            return null;
        }
    );
}

async function getRequestWithFallback(urls, genericErrorMessage) {
    for (const url of urls) {
        const jsonResponse = await getRequest(url, genericErrorMessage, true);
        if (jsonResponse !== null) {
            return jsonResponse;
        }
    }

    swal("Oups !", genericErrorMessage, "error");
    return null;
}

async function postRequestWithFallback(urls, body, genericErrorMessage) {
    for (const url of urls) {
        const jsonResponse = await postRequest(url, body, genericErrorMessage, true);
        if (jsonResponse !== null) {
            return jsonResponse;
        }
    }

    swal("Oups !", genericErrorMessage, "error");
    return null;
}
