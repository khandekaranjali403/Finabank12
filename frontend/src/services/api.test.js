describe('API base URL', () => {
  const originalBaseUrl = process.env.REACT_APP_API_BASE_URL;

  afterEach(() => {
    if (originalBaseUrl === undefined) {
      delete process.env.REACT_APP_API_BASE_URL;
    } else {
      process.env.REACT_APP_API_BASE_URL = originalBaseUrl;
    }
    jest.restoreAllMocks();
  });

  it.each([
    [undefined, 'http://localhost:8080/api/auth/signup'],
    ['https://backend.example.com/', 'https://backend.example.com/api/auth/signup'],
  ])('sends signup requests to the configured backend', async (baseUrl, expectedUrl) => {
    if (baseUrl === undefined) {
      delete process.env.REACT_APP_API_BASE_URL;
    } else {
      process.env.REACT_APP_API_BASE_URL = baseUrl;
    }
    jest.resetModules();
    const { api } = require('./api');
    const fetchMock = jest.spyOn(window, 'fetch').mockResolvedValue({
      ok: true,
      status: 204,
    });

    await api.signup({ name: 'Test' });

    expect(fetchMock).toHaveBeenCalledWith(expectedUrl, expect.objectContaining({ method: 'POST' }));
  });
});
