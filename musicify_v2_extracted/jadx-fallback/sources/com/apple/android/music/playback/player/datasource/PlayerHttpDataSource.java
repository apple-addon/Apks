package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerHttpDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private static final java.util.regex.Pattern CONTENT_RANGE_PATTERN = null;
    public static final int DEFAULT_CONNECT_TIMEOUT = 4000;
    public static final int DEFAULT_READ_TIMEOUT = 2000;
    public static final java.lang.String LOCATION_HEADER = "Location";
    public static final int MAX_HTTP_REDIRECTS_ALLOWED = 5;
    private static final java.lang.String TAG = "PlayerHttpDataSource";
    private static final java.util.concurrent.atomic.AtomicReference<byte[]> skipBufferReference = null;
    private final int connectTimeoutMs;
    private java.net.HttpURLConnection connection;
    private final java.net.CookieManager cookieManager;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final int dataType;
    private java.io.InputStream inputStream;
    private int numOfRedirects;
    private final java.util.UUID playbackSessionId;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final int readTimeoutMs;
    private long skipByteCount;
    private long totalByteCount;
    private long totalBytesRead;
    private long totalBytesSkipped;
    private final com.google.android.exoplayer2.upstream.TransferListener transferListener;
    private final java.lang.String userAgent;


    static {
            java.lang.String r0 = "^bytes (\\d+)-(\\d+)/(\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.player.datasource.PlayerHttpDataSource.CONTENT_RANGE_PATTERN = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.apple.android.music.playback.player.datasource.PlayerHttpDataSource.skipBufferReference = r0
            return
    }

    public PlayerHttpDataSource(int r10, java.lang.String r11, com.apple.android.music.playback.player.MediaPlayerContext r12, java.net.CookieManager r13, java.util.UUID r14, com.google.android.exoplayer2.upstream.TransferListener r15) {
            r9 = this;
            r7 = 4000(0xfa0, float:5.605E-42)
            r8 = 2000(0x7d0, float:2.803E-42)
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public PlayerHttpDataSource(int r1, java.lang.String r2, com.apple.android.music.playback.player.MediaPlayerContext r3, java.net.CookieManager r4, java.util.UUID r5, com.google.android.exoplayer2.upstream.TransferListener r6, int r7, int r8) {
            r0 = this;
            r0.<init>()
            r0.dataType = r1
            r0.userAgent = r2
            r0.playerContext = r3
            r0.cookieManager = r4
            r0.playbackSessionId = r5
            r0.transferListener = r6
            r0.connectTimeoutMs = r7
            r0.readTimeoutMs = r8
            r1 = 0
            r0.numOfRedirects = r1
            return
    }

    private boolean canRedirect() {
            r1 = this;
            int r1 = r1.numOfRedirects
            r0 = 5
            if (r1 >= r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    private void closeConnection(java.net.HttpURLConnection r1) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.disconnect()     // Catch: java.lang.Exception -> L5
        L5:
            return
    }

    private void convertCookiesToRFC2109(com.google.android.exoplayer2.upstream.DataSpec r4) {
            r3 = this;
            java.net.CookieManager r3 = r3.cookieManager
            java.net.CookieStore r3 = r3.getCookieStore()
            android.net.Uri r4 = r4.uri
            java.lang.String r4 = r4.toString()
            java.net.URI r4 = java.net.URI.create(r4)
            java.util.List r0 = r3.get(r4)
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            java.net.HttpCookie r1 = (java.net.HttpCookie) r1
            int r2 = r1.getVersion()
            if (r2 <= 0) goto L18
            r2 = 0
            r1.setVersion(r2)
            r3.add(r4, r1)
            goto L18
        L32:
            return
    }

    private static javax.net.ssl.SSLSocketFactory createSslSocketFactory() throws java.lang.Exception {
            com.apple.android.music.playback.player.datasource.PlayerHttpDataSource$1 r0 = new com.apple.android.music.playback.player.datasource.PlayerHttpDataSource$1
            r0.<init>()
            r1 = 1
            javax.net.ssl.TrustManager[] r1 = new javax.net.ssl.TrustManager[r1]
            r2 = 0
            r1[r2] = r0
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)
            java.security.SecureRandom r2 = new java.security.SecureRandom
            r2.<init>()
            r3 = 0
            r0.init(r3, r1, r2)
            javax.net.ssl.SSLSocketFactory r0 = r0.getSocketFactory()
            return r0
    }

    private static java.lang.String getAcceptLanguage() {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = r0.getLanguage()
            java.lang.String r0 = r0.getCountry()
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L13
            return r1
        L13:
            java.lang.String r2 = "-"
            java.lang.String r0 = J3.C1334e.a(r1, r2, r0)
            return r0
    }

    private static long getContentLength(java.net.HttpURLConnection r6) {
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r6.getHeaderField(r0)
            if (r0 == 0) goto L13
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L13
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L13
            goto L15
        L13:
            r0 = -1
        L15:
            java.lang.String r2 = "Content-Range"
            java.lang.String r6 = r6.getHeaderField(r2)
            if (r6 == 0) goto L51
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto L51
            java.util.regex.Pattern r2 = com.apple.android.music.playback.player.datasource.PlayerHttpDataSource.CONTENT_RANGE_PATTERN
            java.util.regex.Matcher r6 = r2.matcher(r6)
            boolean r2 = r6.find()
            if (r2 == 0) goto L51
            r2 = 2
            java.lang.String r2 = r6.group(r2)     // Catch: java.lang.NumberFormatException -> L51
            long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L51
            r4 = 1
            java.lang.String r6 = r6.group(r4)     // Catch: java.lang.NumberFormatException -> L51
            long r4 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L51
            long r2 = r2 - r4
            r4 = 1
            long r2 = r2 + r4
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 >= 0) goto L4d
            r0 = r2
            goto L51
        L4d:
            long r0 = java.lang.Math.max(r0, r2)     // Catch: java.lang.NumberFormatException -> L51
        L51:
            return r0
    }

    private java.lang.String getRedirectLocation(java.net.HttpURLConnection r1) {
            r0 = this;
            java.util.Map r0 = r1.getHeaderFields()
            java.lang.String r1 = "Location"
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L1c
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1c
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L1c:
            r0 = 0
            return r0
    }

    private java.net.HttpURLConnection handleRedirectLocation(java.net.HttpURLConnection r4) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = r3.getRedirectLocation(r4)     // Catch: java.io.IOException -> L9
            java.net.HttpURLConnection r3 = r3.openRedirectConnection(r0)     // Catch: java.io.IOException -> L9
            return r3
        L9:
            r0 = move-exception
            r3.closeConnection(r4)
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r4 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error connecting to "
            r1.<init>(r2)
            com.google.android.exoplayer2.upstream.DataSpec r2 = r3.dataSpec
            android.net.Uri r2 = r2.uri
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.upstream.DataSpec r3 = r3.dataSpec
            r2 = 1
            r4.<init>(r1, r0, r3, r2)
            throw r4
    }

    private boolean hasRedirectLocation(java.net.HttpURLConnection r1) {
            r0 = this;
            java.lang.String r0 = r0.getRedirectLocation(r1)
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    private boolean isRedirect(int r1) {
            r0 = this;
            r0 = 300(0x12c, float:4.2E-43)
            if (r1 < r0) goto La
            r0 = 400(0x190, float:5.6E-43)
            if (r1 >= r0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    private java.net.HttpURLConnection openConnection(com.google.android.exoplayer2.upstream.DataSpec r10) throws java.io.IOException {
            r9 = this;
            java.net.URL r0 = new java.net.URL
            android.net.Uri r1 = r10.uri
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            lb.a r1 = Oc.c.h()
            r1.n()
            java.net.URLConnection r0 = r0.openConnection()
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0
            boolean r1 = r0 instanceof javax.net.ssl.HttpsURLConnection
            if (r1 == 0) goto L2b
            r1 = r0
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1
            javax.net.ssl.SSLSocketFactory r2 = createSslSocketFactory()     // Catch: java.lang.Exception -> L27
            r1.setSSLSocketFactory(r2)     // Catch: java.lang.Exception -> L27
            goto L2b
        L27:
            r1 = move-exception
            r1.printStackTrace()
        L2b:
            int r1 = r9.connectTimeoutMs
            r0.setConnectTimeout(r1)
            int r1 = r9.readTimeoutMs
            r0.setReadTimeout(r1)
            int r1 = r9.dataType
            boolean r1 = shouldUseHttpCache(r1)
            r0.setUseCaches(r1)
            java.lang.String r1 = "Accept"
            java.lang.String r2 = "*/*"
            r0.setRequestProperty(r1, r2)
            java.lang.String r1 = "Accept-Language"
            java.lang.String r2 = getAcceptLanguage()
            r0.setRequestProperty(r1, r2)
            java.lang.String r1 = "User-Agent"
            java.lang.String r2 = r9.userAgent
            r0.setRequestProperty(r1, r2)
            java.util.UUID r1 = r9.playbackSessionId
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "X-Playback-Session-Id"
            r0.setRequestProperty(r2, r1)
            r9.convertCookiesToRFC2109(r10)
            r9 = 1
            r0.setInstanceFollowRedirects(r9)
            boolean r1 = r10.isFlagSet(r9)
            if (r1 != 0) goto L74
            java.lang.String r1 = "Accept-Encoding"
            java.lang.String r2 = "identity"
            r0.setRequestProperty(r1, r2)
        L74:
            long r1 = r10.position
            long r3 = r10.length
            r5 = 0
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r6 = -1
            if (r5 != 0) goto L84
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 == 0) goto La4
        L84:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "bytes="
            r5.<init>(r8)
            r5.append(r1)
            r8 = 45
            r5.append(r8)
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 == 0) goto L9b
            long r3 = r3 + r1
            r5.append(r3)
        L9b:
            java.lang.String r1 = "Range"
            java.lang.String r2 = r5.toString()
            r0.setRequestProperty(r1, r2)
        La4:
            byte[] r10 = r10.httpBody
            if (r10 == 0) goto Lc9
            java.lang.String r1 = "POST"
            r0.setRequestMethod(r1)
            r0.setDoOutput(r9)
            int r9 = r10.length
            if (r9 != 0) goto Lb7
            r0.connect()
            goto Lcc
        Lb7:
            int r9 = r10.length
            r0.setFixedLengthStreamingMode(r9)
            r0.connect()
            java.io.OutputStream r9 = r0.getOutputStream()
            r9.write(r10)
            r9.close()
            goto Lcc
        Lc9:
            r0.connect()
        Lcc:
            return r0
    }

    private java.net.HttpURLConnection openRedirectConnection(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            r0 = 0
        L1:
            boolean r1 = r4.canRedirect()
            if (r1 == 0) goto L51
            int r1 = r4.numOfRedirects
            r2 = 1
            int r1 = r1 + r2
            r4.numOfRedirects = r1
            com.google.android.exoplayer2.upstream.DataSpec r1 = r4.dataSpec
            android.net.Uri r5 = android.net.Uri.parse(r5)
            com.google.android.exoplayer2.upstream.DataSpec r5 = r1.withUri(r5)
            java.net.HttpURLConnection r0 = r4.openConnection(r5)     // Catch: java.io.IOException -> L33
            int r5 = r0.getResponseCode()     // Catch: java.io.IOException -> L33
            boolean r5 = r4.isRedirect(r5)
            if (r5 == 0) goto L32
            boolean r5 = r4.hasRedirectLocation(r0)
            if (r5 == 0) goto L32
            java.net.HttpURLConnection r5 = r4.connection
            java.lang.String r5 = r4.getRedirectLocation(r5)
            goto L1
        L32:
            return r0
        L33:
            r1 = move-exception
            r4.closeConnection(r0)
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r4 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Error connecting to "
            r0.<init>(r3)
            android.net.Uri r3 = r5.uri
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r1, r5, r2)
            throw r4
        L51:
            return r0
    }

    private static boolean shouldUseHttpCache(int r1) {
            r0 = 4
            if (r1 != r0) goto L5
            r1 = 1
            return r1
        L5:
            r1 = 0
            return r1
    }

    private void skip() throws java.io.IOException {
            r6 = this;
            long r0 = r6.totalBytesSkipped
            long r2 = r6.skipByteCount
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = com.apple.android.music.playback.player.datasource.PlayerHttpDataSource.skipBufferReference
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            byte[] r0 = (byte[]) r0
            if (r0 != 0) goto L18
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]
        L18:
            long r1 = r6.totalBytesSkipped
            long r3 = r6.skipByteCount
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L55
            long r3 = r3 - r1
            int r1 = r0.length
            long r1 = (long) r1
            long r1 = java.lang.Math.min(r3, r1)
            int r1 = (int) r1
            java.io.InputStream r2 = r6.inputStream
            r3 = 0
            int r1 = r2.read(r0, r3, r1)
            boolean r2 = java.lang.Thread.interrupted()
            if (r2 != 0) goto L4f
            r2 = -1
            if (r1 == r2) goto L49
            long r2 = r6.totalBytesSkipped
            long r4 = (long) r1
            long r2 = r2 + r4
            r6.totalBytesSkipped = r2
            com.google.android.exoplayer2.upstream.TransferListener r2 = r6.transferListener
            if (r2 == 0) goto L18
            com.google.android.exoplayer2.upstream.DataSpec r3 = r6.dataSpec
            r4 = 1
            r2.onBytesTransferred(r6, r3, r4, r1)
            goto L18
        L49:
            java.io.EOFException r6 = new java.io.EOFException
            r6.<init>()
            throw r6
        L4f:
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException
            r6.<init>()
            throw r6
        L55:
            java.util.concurrent.atomic.AtomicReference<byte[]> r6 = com.apple.android.music.playback.player.datasource.PlayerHttpDataSource.skipBufferReference
            r6.set(r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r4 = this;
            java.io.InputStream r0 = r4.inputStream
            r1 = 1
            if (r0 == 0) goto L7
            r2 = r1
            goto L8
        L7:
            r2 = 0
        L8:
            r3 = 0
            if (r0 == 0) goto L33
            r0.close()     // Catch: java.lang.Throwable -> Lf java.lang.Error -> L11 java.lang.IllegalStateException -> L16 java.io.IOException -> L1b
            goto L33
        Lf:
            r0 = move-exception
            goto L20
        L11:
            r0 = move-exception
            r0.getMessage()     // Catch: java.lang.Throwable -> Lf
            goto L33
        L16:
            r0 = move-exception
            r0.getMessage()     // Catch: java.lang.Throwable -> Lf
            goto L33
        L1b:
            r0 = move-exception
            r0.getMessage()     // Catch: java.lang.Throwable -> Lf
            goto L33
        L20:
            r4.inputStream = r3
            java.net.HttpURLConnection r3 = r4.connection
            r4.closeConnection(r3)
            if (r2 == 0) goto L32
            com.google.android.exoplayer2.upstream.TransferListener r2 = r4.transferListener
            if (r2 == 0) goto L32
            com.google.android.exoplayer2.upstream.DataSpec r3 = r4.dataSpec
            r2.onTransferEnd(r4, r3, r1)
        L32:
            throw r0
        L33:
            r4.inputStream = r3
            java.net.HttpURLConnection r0 = r4.connection
            r4.closeConnection(r0)
            if (r2 == 0) goto L45
            com.google.android.exoplayer2.upstream.TransferListener r0 = r4.transferListener
            if (r0 == 0) goto L45
            com.google.android.exoplayer2.upstream.DataSpec r2 = r4.dataSpec
            r0.onTransferEnd(r4, r2, r1)
        L45:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            java.net.HttpURLConnection r0 = r0.connection
            if (r0 != 0) goto L7
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
        L7:
            java.util.Map r0 = r0.getHeaderFields()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            java.net.HttpURLConnection r0 = r0.connection
            if (r0 == 0) goto L11
            java.net.URL r0 = r0.getURL()
            java.lang.String r0 = r0.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        L11:
            android.net.Uri r0 = android.net.Uri.EMPTY
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            java.io.InputStream r0 = r0.inputStream
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r7) throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "Error connecting to "
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            boolean r1 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r1 == 0) goto L105
            android.net.Uri r1 = r7.uri
            if (r1 == 0) goto Lfd
            java.lang.String r1 = r1.toString()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Lfd
            java.net.CookieManager r1 = r6.cookieManager
            java.net.CookieHandler.setDefault(r1)
            r6.dataSpec = r7
            r1 = 0
            r6.totalByteCount = r1
            r6.skipByteCount = r1
            r6.totalBytesRead = r1
            r6.totalBytesSkipped = r1
            r3 = 1
            r7.toString()     // Catch: java.io.IOException -> Ldf
            java.net.HttpURLConnection r4 = r6.openConnection(r7)     // Catch: java.io.IOException -> Ldf
            r6.connection = r4     // Catch: java.io.IOException -> Ldf
            int r4 = r4.getResponseCode()     // Catch: java.io.IOException -> Ldf
            boolean r5 = r6.isRedirect(r4)
            if (r5 == 0) goto L77
            java.net.HttpURLConnection r5 = r6.connection
            boolean r5 = r6.hasRedirectLocation(r5)
            if (r5 == 0) goto L77
            boolean r5 = r6.canRedirect()
            if (r5 == 0) goto L77
            java.net.HttpURLConnection r4 = r6.connection
            java.net.HttpURLConnection r4 = r6.handleRedirectLocation(r4)
            if (r4 == 0) goto L5f
            java.net.HttpURLConnection r0 = r6.connection
            r6.closeConnection(r0)
            r6.connection = r4
            int r4 = r4.getResponseCode()
            goto L77
        L5f:
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r6 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            android.net.Uri r0 = r7.uri
            java.lang.String r0 = r0.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.<init>(r0, r7, r3)
            throw r6
        L77:
            r0 = 200(0xc8, float:2.8E-43)
            if (r4 < r0) goto Lce
            r5 = 299(0x12b, float:4.19E-43)
            if (r4 > r5) goto Lce
            if (r4 != r0) goto L89
            long r4 = r7.position
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L89
            r6.skipByteCount = r4
        L89:
            java.net.HttpURLConnection r0 = r6.connection     // Catch: java.io.IOException -> Lc2
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.io.IOException -> Lc2
            r6.inputStream = r0     // Catch: java.io.IOException -> Lc2
            boolean r0 = r7.isFlagSet(r3)
            if (r0 == 0) goto L9c
            long r0 = r7.length
            r6.totalByteCount = r0
            goto Lb8
        L9c:
            long r0 = r7.length
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto La7
            r6.totalByteCount = r0
            goto Lb8
        La7:
            java.net.HttpURLConnection r0 = r6.connection
            long r0 = getContentLength(r0)
            r6.totalByteCount = r0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto Lb8
            long r4 = r6.skipByteCount
            long r0 = r0 - r4
            r6.totalByteCount = r0
        Lb8:
            com.google.android.exoplayer2.upstream.TransferListener r0 = r6.transferListener
            if (r0 == 0) goto Lbf
            r0.onTransferStart(r6, r7, r3)
        Lbf:
            long r6 = r6.totalByteCount
            return r6
        Lc2:
            r0 = move-exception
            java.net.HttpURLConnection r1 = r6.connection
            r6.closeConnection(r1)
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r6 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            r6.<init>(r0, r7, r3)
            throw r6
        Lce:
            java.net.HttpURLConnection r0 = r6.connection
            java.util.Map r0 = r0.getHeaderFields()
            java.net.HttpURLConnection r1 = r6.connection
            r6.closeConnection(r1)
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r6 = new com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
            r6.<init>(r4, r0, r7)
            throw r6
        Ldf:
            r1 = move-exception
            java.net.HttpURLConnection r2 = r6.connection
            r6.closeConnection(r2)
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r6 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            android.net.Uri r0 = r7.uri
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r6.<init>(r0, r1, r7, r3)
            throw r6
        Lfd:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "ERROR invalid dataSpec Uri"
            r6.<init>(r7)
            throw r6
        L105:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r6 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r7 = "Network unreachable with current settings"
            r6.<init>(r7)
            throw r6
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r7, int r8, int r9) throws java.io.IOException {
            r6 = this;
            if (r9 != 0) goto L4
            r6 = 0
            return r6
        L4:
            r6.skip()
            long r0 = r6.totalByteCount
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L20
            long r4 = r6.totalBytesRead
            long r0 = r0 - r4
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L1a
            return r3
        L1a:
            long r4 = (long) r9
            long r0 = java.lang.Math.min(r4, r0)
            int r9 = (int) r0
        L20:
            java.io.InputStream r0 = r6.inputStream     // Catch: java.io.IOException -> L3a
            int r7 = r0.read(r7, r8, r9)     // Catch: java.io.IOException -> L3a
            if (r7 != r3) goto L29
            return r3
        L29:
            long r8 = r6.totalBytesRead     // Catch: java.io.IOException -> L3a
            long r0 = (long) r7     // Catch: java.io.IOException -> L3a
            long r8 = r8 + r0
            r6.totalBytesRead = r8     // Catch: java.io.IOException -> L3a
            com.google.android.exoplayer2.upstream.TransferListener r8 = r6.transferListener     // Catch: java.io.IOException -> L3a
            if (r8 == 0) goto L3c
            com.google.android.exoplayer2.upstream.DataSpec r9 = r6.dataSpec     // Catch: java.io.IOException -> L3a
            r0 = 1
            r8.onBytesTransferred(r6, r9, r0, r7)     // Catch: java.io.IOException -> L3a
            return r7
        L3a:
            r7 = move-exception
            goto L3d
        L3c:
            return r7
        L3d:
            com.google.android.exoplayer2.upstream.DataSpec r8 = r6.dataSpec
            java.lang.String r8 = r8.key
            r7.toString()
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r8 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            com.google.android.exoplayer2.upstream.DataSpec r6 = r6.dataSpec
            r9 = 2
            r8.<init>(r7, r6, r9)
            throw r8
    }
}
