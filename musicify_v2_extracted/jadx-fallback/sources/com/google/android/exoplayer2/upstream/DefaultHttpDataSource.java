package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultHttpDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource implements com.google.android.exoplayer2.upstream.HttpDataSource {
    private static final java.util.regex.Pattern CONTENT_RANGE_HEADER = null;
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    private static final int HTTP_STATUS_PERMANENT_REDIRECT = 308;
    private static final int HTTP_STATUS_TEMPORARY_REDIRECT = 307;
    private static final long MAX_BYTES_TO_DRAIN = 2048;
    private static final int MAX_REDIRECTS = 20;
    private static final java.lang.String TAG = "DefaultHttpDataSource";
    private static final java.util.concurrent.atomic.AtomicReference<byte[]> skipBufferReference = null;
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesSkipped;
    private long bytesToRead;
    private long bytesToSkip;
    private final int connectTimeoutMillis;
    private java.net.HttpURLConnection connection;
    private com.google.android.exoplayer2.util.Predicate<java.lang.String> contentTypePredicate;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties defaultRequestProperties;
    private java.io.InputStream inputStream;
    private boolean opened;
    private final int readTimeoutMillis;
    private final com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties requestProperties;
    private int responseCode;
    private final java.lang.String userAgent;

    static {
            java.lang.String r0 = "^bytes (\\d+)-(\\d+)/(\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.upstream.DefaultHttpDataSource.CONTENT_RANGE_HEADER = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            com.google.android.exoplayer2.upstream.DefaultHttpDataSource.skipBufferReference = r0
            return
    }

    public DefaultHttpDataSource(java.lang.String r2) {
            r1 = this;
            r0 = 8000(0x1f40, float:1.121E-41)
            r1.<init>(r2, r0, r0)
            return
    }

    public DefaultHttpDataSource(java.lang.String r7, int r8, int r9) {
            r6 = this;
            r4 = 0
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public DefaultHttpDataSource(java.lang.String r2, int r3, int r4, boolean r5, com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties r6) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            java.lang.String r2 = com.google.android.exoplayer2.util.Assertions.checkNotEmpty(r2)
            r1.userAgent = r2
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r2 = new com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties
            r2.<init>()
            r1.requestProperties = r2
            r1.connectTimeoutMillis = r3
            r1.readTimeoutMillis = r4
            r1.allowCrossProtocolRedirects = r5
            r1.defaultRequestProperties = r6
            return
    }

    @java.lang.Deprecated
    public DefaultHttpDataSource(java.lang.String r2, com.google.android.exoplayer2.util.Predicate<java.lang.String> r3) {
            r1 = this;
            r0 = 8000(0x1f40, float:1.121E-41)
            r1.<init>(r2, r3, r0, r0)
            return
    }

    @java.lang.Deprecated
    public DefaultHttpDataSource(java.lang.String r8, com.google.android.exoplayer2.util.Predicate<java.lang.String> r9, int r10, int r11) {
            r7 = this;
            r5 = 0
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public DefaultHttpDataSource(java.lang.String r2, com.google.android.exoplayer2.util.Predicate<java.lang.String> r3, int r4, int r5, boolean r6, com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties r7) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            java.lang.String r2 = com.google.android.exoplayer2.util.Assertions.checkNotEmpty(r2)
            r1.userAgent = r2
            r1.contentTypePredicate = r3
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r2 = new com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties
            r2.<init>()
            r1.requestProperties = r2
            r1.connectTimeoutMillis = r4
            r1.readTimeoutMillis = r5
            r1.allowCrossProtocolRedirects = r6
            r1.defaultRequestProperties = r7
            return
    }

    private void closeConnectionQuietly() {
            r3 = this;
            java.net.HttpURLConnection r0 = r3.connection
            if (r0 == 0) goto L13
            r0.disconnect()     // Catch: java.lang.Exception -> L8
            goto L10
        L8:
            r0 = move-exception
            java.lang.String r1 = "DefaultHttpDataSource"
            java.lang.String r2 = "Unexpected error while disconnecting"
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
        L10:
            r0 = 0
            r3.connection = r0
        L13:
            return
    }

    private static long getContentLength(java.net.HttpURLConnection r11) {
            java.lang.String r0 = "Inconsistent headers ["
            java.lang.String r1 = "Content-Length"
            java.lang.String r1 = r11.getHeaderField(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r3 = "]"
            java.lang.String r4 = "DefaultHttpDataSource"
            if (r2 != 0) goto L2b
            long r5 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L17
            goto L2d
        L17:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Unexpected Content-Length ["
            r2.<init>(r5)
            r2.append(r1)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.e(r4, r2)
        L2b:
            r5 = -1
        L2d:
            java.lang.String r2 = "Content-Range"
            java.lang.String r11 = r11.getHeaderField(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 != 0) goto L9a
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.upstream.DefaultHttpDataSource.CONTENT_RANGE_HEADER
            java.util.regex.Matcher r2 = r2.matcher(r11)
            boolean r7 = r2.find()
            if (r7 == 0) goto L9a
            r7 = 2
            java.lang.String r7 = r2.group(r7)     // Catch: java.lang.NumberFormatException -> L86
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.NumberFormatException -> L86
            r9 = 1
            java.lang.String r2 = r2.group(r9)     // Catch: java.lang.NumberFormatException -> L86
            long r9 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L86
            long r7 = r7 - r9
            r9 = 1
            long r7 = r7 + r9
            r9 = 0
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 >= 0) goto L63
            r5 = r7
            goto L9a
        L63:
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L9a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L86
            r2.<init>(r0)     // Catch: java.lang.NumberFormatException -> L86
            r2.append(r1)     // Catch: java.lang.NumberFormatException -> L86
            java.lang.String r0 = "] ["
            r2.append(r0)     // Catch: java.lang.NumberFormatException -> L86
            r2.append(r11)     // Catch: java.lang.NumberFormatException -> L86
            r2.append(r3)     // Catch: java.lang.NumberFormatException -> L86
            java.lang.String r0 = r2.toString()     // Catch: java.lang.NumberFormatException -> L86
            com.google.android.exoplayer2.util.Log.w(r4, r0)     // Catch: java.lang.NumberFormatException -> L86
            long r5 = java.lang.Math.max(r5, r7)     // Catch: java.lang.NumberFormatException -> L86
            goto L9a
        L86:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected Content-Range ["
            r0.<init>(r1)
            r0.append(r11)
            r0.append(r3)
            java.lang.String r11 = r0.toString()
            com.google.android.exoplayer2.util.Log.e(r4, r11)
        L9a:
            return r5
    }

    private static java.net.URL handleRedirect(java.net.URL r1, java.lang.String r2) throws java.io.IOException {
            if (r2 == 0) goto L29
            java.net.URL r0 = new java.net.URL
            r0.<init>(r1, r2)
            java.lang.String r1 = r0.getProtocol()
            java.lang.String r2 = "https"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L28
            java.lang.String r2 = "http"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L1c
            goto L28
        L1c:
            java.net.ProtocolException r2 = new java.net.ProtocolException
            java.lang.String r0 = "Unsupported protocol redirect: "
            java.lang.String r1 = A.b.e(r0, r1)
            r2.<init>(r1)
            throw r2
        L28:
            return r0
        L29:
            java.net.ProtocolException r1 = new java.net.ProtocolException
            java.lang.String r2 = "Null location redirect"
            r1.<init>(r2)
            throw r1
    }

    private static boolean isCompressed(java.net.HttpURLConnection r1) {
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r1 = r1.getHeaderField(r0)
            java.lang.String r0 = "gzip"
            boolean r1 = r0.equalsIgnoreCase(r1)
            return r1
    }

    private java.net.HttpURLConnection makeConnection(com.google.android.exoplayer2.upstream.DataSpec r19) throws java.io.IOException {
            r18 = this;
            r0 = r19
            java.net.URL r1 = new java.net.URL
            android.net.Uri r2 = r0.uri
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            int r2 = r0.httpMethod
            byte[] r3 = r0.httpBody
            long r4 = r0.position
            long r6 = r0.length
            r15 = 1
            boolean r8 = r0.isFlagSet(r15)
            r9 = r18
            boolean r10 = r9.allowCrossProtocolRedirects
            if (r10 != 0) goto L2a
            r9 = 1
            java.util.Map<java.lang.String, java.lang.String> r10 = r0.httpRequestHeaders
            r0 = r18
            java.net.HttpURLConnection r0 = r0.makeConnection(r1, r2, r3, r4, r6, r8, r9, r10)
            return r0
        L2a:
            r9 = 0
        L2b:
            int r10 = r9 + 1
            r11 = 20
            if (r9 > r11) goto L9a
            r13 = 0
            java.util.Map<java.lang.String, java.lang.String> r14 = r0.httpRequestHeaders
            r12 = r8
            r8 = r4
            r4 = r18
            r5 = r1
            r1 = r10
            r10 = r6
            r6 = r2
            r7 = r3
            java.net.HttpURLConnection r2 = r4.makeConnection(r5, r6, r7, r8, r10, r12, r13, r14)
            r3 = r5
            r4 = r8
            r8 = r12
            r9 = r6
            r16 = r10
            r10 = r7
            r6 = r16
            int r11 = r2.getResponseCode()
            java.lang.String r12 = "Location"
            java.lang.String r12 = r2.getHeaderField(r12)
            r13 = 301(0x12d, float:4.22E-43)
            r14 = 300(0x12c, float:4.2E-43)
            if (r9 == r15) goto L5d
            r15 = 3
            if (r9 != r15) goto L72
        L5d:
            if (r11 == r14) goto L8c
            if (r11 == r13) goto L8c
            r15 = 302(0x12e, float:4.23E-43)
            if (r11 == r15) goto L8c
            r15 = 303(0x12f, float:4.25E-43)
            if (r11 == r15) goto L8c
            r15 = 307(0x133, float:4.3E-43)
            if (r11 == r15) goto L8c
            r15 = 308(0x134, float:4.32E-43)
            if (r11 != r15) goto L72
            goto L8c
        L72:
            r10 = 2
            if (r9 != r10) goto L8b
            if (r11 == r14) goto L81
            if (r11 == r13) goto L81
            r15 = 302(0x12e, float:4.23E-43)
            if (r11 == r15) goto L81
            r15 = 303(0x12f, float:4.25E-43)
            if (r11 != r15) goto L8b
        L81:
            r2.disconnect()
            java.net.URL r2 = handleRedirect(r3, r12)
            r3 = 0
            r9 = 1
            goto L94
        L8b:
            return r2
        L8c:
            r2.disconnect()
            java.net.URL r2 = handleRedirect(r3, r12)
            r3 = r10
        L94:
            r15 = r9
            r9 = r1
            r1 = r2
            r2 = r15
            r15 = 1
            goto L2b
        L9a:
            r1 = r10
            java.net.NoRouteToHostException r0 = new java.net.NoRouteToHostException
            java.lang.String r2 = "Too many redirects: "
            java.lang.String r1 = F9.c.a(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    private java.net.HttpURLConnection makeConnection(java.net.URL r4, int r5, byte[] r6, long r7, long r9, boolean r11, boolean r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
            r3 = this;
            java.net.HttpURLConnection r4 = r3.openConnection(r4)
            int r0 = r3.connectTimeoutMillis
            r4.setConnectTimeout(r0)
            int r0 = r3.readTimeoutMillis
            r4.setReadTimeout(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r1 = r3.defaultRequestProperties
            if (r1 == 0) goto L1e
            java.util.Map r1 = r1.getSnapshot()
            r0.putAll(r1)
        L1e:
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r1 = r3.requestProperties
            java.util.Map r1 = r1.getSnapshot()
            r0.putAll(r1)
            r0.putAll(r13)
            java.util.Set r13 = r0.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L32:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r13.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r4.setRequestProperty(r1, r0)
            goto L32
        L4e:
            r0 = 0
            int r13 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r0 = -1
            if (r13 != 0) goto L5a
            int r13 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r13 == 0) goto L85
        L5a:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r2 = "bytes="
            r13.<init>(r2)
            r13.append(r7)
            java.lang.String r2 = "-"
            r13.append(r2)
            java.lang.String r13 = r13.toString()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L80
            java.lang.StringBuilder r13 = G3.f.c(r13)
            long r7 = r7 + r9
            r9 = 1
            long r7 = r7 - r9
            r13.append(r7)
            java.lang.String r13 = r13.toString()
        L80:
            java.lang.String r7 = "Range"
            r4.setRequestProperty(r7, r13)
        L85:
            java.lang.String r7 = "User-Agent"
            java.lang.String r3 = r3.userAgent
            r4.setRequestProperty(r7, r3)
            if (r11 == 0) goto L91
            java.lang.String r3 = "gzip"
            goto L93
        L91:
            java.lang.String r3 = "identity"
        L93:
            java.lang.String r7 = "Accept-Encoding"
            r4.setRequestProperty(r7, r3)
            r4.setInstanceFollowRedirects(r12)
            if (r6 == 0) goto L9f
            r3 = 1
            goto La0
        L9f:
            r3 = 0
        La0:
            r4.setDoOutput(r3)
            java.lang.String r3 = com.google.android.exoplayer2.upstream.DataSpec.getStringForHttpMethod(r5)
            r4.setRequestMethod(r3)
            if (r6 == 0) goto Lbe
            int r3 = r6.length
            r4.setFixedLengthStreamingMode(r3)
            r4.connect()
            java.io.OutputStream r3 = r4.getOutputStream()
            r3.write(r6)
            r3.close()
            return r4
        Lbe:
            r4.connect()
            return r4
    }

    private static void maybeTerminateInputStream(java.net.HttpURLConnection r2, long r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 19
            if (r0 == r1) goto Lb
            r1 = 20
            if (r0 == r1) goto Lb
            goto L56
        Lb:
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Exception -> L56
            r0 = -1
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L1d
            int r3 = r2.read()     // Catch: java.lang.Exception -> L56
            r4 = -1
            if (r3 != r4) goto L24
            goto L56
        L1d:
            r0 = 2048(0x800, double:1.012E-320)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 > 0) goto L24
            goto L56
        L24:
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L56
            java.lang.String r4 = "com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream"
            boolean r4 = r4.equals(r3)     // Catch: java.lang.Exception -> L56
            if (r4 != 0) goto L3c
            java.lang.String r4 = "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream"
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Exception -> L56
            if (r3 == 0) goto L56
        L3c:
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Exception -> L56
            java.lang.Class r3 = r3.getSuperclass()     // Catch: java.lang.Exception -> L56
            java.lang.String r4 = "unexpectedEndOfInput"
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L56
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r1)     // Catch: java.lang.Exception -> L56
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.Exception -> L56
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L56
            r3.invoke(r2, r4)     // Catch: java.lang.Exception -> L56
        L56:
            return
    }

    private int readInternal(byte[] r9, int r10, int r11) throws java.io.IOException {
            r8 = this;
            if (r11 != 0) goto L4
            r8 = 0
            return r8
        L4:
            long r0 = r8.bytesToRead
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = -1
            if (r4 == 0) goto L1d
            long r6 = r8.bytesRead
            long r0 = r0 - r6
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 != 0) goto L17
            return r5
        L17:
            long r6 = (long) r11
            long r0 = java.lang.Math.min(r6, r0)
            int r11 = (int) r0
        L1d:
            java.io.InputStream r0 = r8.inputStream
            int r9 = r0.read(r9, r10, r11)
            if (r9 != r5) goto L32
            long r8 = r8.bytesToRead
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 != 0) goto L2c
            return r5
        L2c:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>()
            throw r8
        L32:
            long r10 = r8.bytesRead
            long r0 = (long) r9
            long r10 = r10 + r0
            r8.bytesRead = r10
            r8.bytesTransferred(r9)
            return r9
    }

    private void skipInternal() throws java.io.IOException {
            r6 = this;
            long r0 = r6.bytesSkipped
            long r2 = r6.bytesToSkip
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = com.google.android.exoplayer2.upstream.DefaultHttpDataSource.skipBufferReference
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            byte[] r0 = (byte[]) r0
            if (r0 != 0) goto L18
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]
        L18:
            long r1 = r6.bytesSkipped
            long r3 = r6.bytesToSkip
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L52
            long r3 = r3 - r1
            int r1 = r0.length
            long r1 = (long) r1
            long r1 = java.lang.Math.min(r3, r1)
            int r1 = (int) r1
            java.io.InputStream r2 = r6.inputStream
            r3 = 0
            int r1 = r2.read(r0, r3, r1)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            boolean r2 = r2.isInterrupted()
            if (r2 != 0) goto L4c
            r2 = -1
            if (r1 == r2) goto L46
            long r2 = r6.bytesSkipped
            long r4 = (long) r1
            long r2 = r2 + r4
            r6.bytesSkipped = r2
            r6.bytesTransferred(r1)
            goto L18
        L46:
            java.io.EOFException r6 = new java.io.EOFException
            r6.<init>()
            throw r6
        L4c:
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException
            r6.<init>()
            throw r6
        L52:
            java.util.concurrent.atomic.AtomicReference<byte[]> r6 = com.google.android.exoplayer2.upstream.DefaultHttpDataSource.skipBufferReference
            r6.set(r0)
            return
    }

    public final long bytesRead() {
            r2 = this;
            long r0 = r2.bytesRead
            return r0
    }

    public final long bytesRemaining() {
            r4 = this;
            long r0 = r4.bytesToRead
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L9
            return r0
        L9:
            long r2 = r4.bytesRead
            long r0 = r0 - r2
            return r0
    }

    public final long bytesSkipped() {
            r2 = this;
            long r0 = r2.bytesSkipped
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void clearAllRequestProperties() {
            r0 = this;
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.requestProperties
            r0.clear()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void clearRequestProperty(java.lang.String r1) {
            r0 = this;
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.requestProperties
            r0.remove(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException {
            r6 = this;
            r0 = 0
            r1 = 0
            java.io.InputStream r2 = r6.inputStream     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L21
            java.net.HttpURLConnection r2 = r6.connection     // Catch: java.lang.Throwable -> L15
            long r3 = r6.bytesRemaining()     // Catch: java.lang.Throwable -> L15
            maybeTerminateInputStream(r2, r3)     // Catch: java.lang.Throwable -> L15
            java.io.InputStream r2 = r6.inputStream     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L17
            r2.close()     // Catch: java.lang.Throwable -> L15 java.io.IOException -> L17
            goto L21
        L15:
            r2 = move-exception
            goto L30
        L17:
            r2 = move-exception
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r3 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.upstream.DataSpec r4 = r6.dataSpec     // Catch: java.lang.Throwable -> L15
            r5 = 3
            r3.<init>(r2, r4, r5)     // Catch: java.lang.Throwable -> L15
            throw r3     // Catch: java.lang.Throwable -> L15
        L21:
            r6.inputStream = r1
            r6.closeConnectionQuietly()
            boolean r1 = r6.opened
            if (r1 == 0) goto L2f
            r6.opened = r0
            r6.transferEnded()
        L2f:
            return
        L30:
            r6.inputStream = r1
            r6.closeConnectionQuietly()
            boolean r1 = r6.opened
            if (r1 == 0) goto L3e
            r6.opened = r0
            r6.transferEnded()
        L3e:
            throw r2
    }

    public final java.net.HttpURLConnection getConnection() {
            r0 = this;
            java.net.HttpURLConnection r0 = r0.connection
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public int getResponseCode() {
            r1 = this;
            java.net.HttpURLConnection r0 = r1.connection
            if (r0 == 0) goto La
            int r1 = r1.responseCode
            if (r1 > 0) goto L9
            goto La
        L9:
            return r1
        La:
            r1 = -1
            return r1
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
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.net.URL r0 = r0.getURL()
            java.lang.String r0 = r0.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            boolean r0 = r0.opened
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r8) throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException {
            r7 = this;
            java.lang.String r0 = "Unable to connect to "
            r7.dataSpec = r8
            r1 = 0
            r7.bytesRead = r1
            r7.bytesSkipped = r1
            r7.transferInitializing(r8)
            r3 = 1
            java.net.HttpURLConnection r4 = r7.makeConnection(r8)     // Catch: java.io.IOException -> Lde
            r7.connection = r4     // Catch: java.io.IOException -> Lde
            int r4 = r4.getResponseCode()     // Catch: java.io.IOException -> Lc2
            r7.responseCode = r4     // Catch: java.io.IOException -> Lc2
            java.net.HttpURLConnection r4 = r7.connection     // Catch: java.io.IOException -> Lc2
            java.lang.String r0 = r4.getResponseMessage()     // Catch: java.io.IOException -> Lc2
            int r4 = r7.responseCode
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 < r5) goto La2
            r6 = 299(0x12b, float:4.19E-43)
            if (r4 <= r6) goto L2c
            goto La2
        L2c:
            java.net.HttpURLConnection r0 = r7.connection
            java.lang.String r0 = r0.getContentType()
            com.google.android.exoplayer2.util.Predicate<java.lang.String> r4 = r7.contentTypePredicate
            if (r4 == 0) goto L46
            boolean r4 = r4.evaluate(r0)
            if (r4 == 0) goto L3d
            goto L46
        L3d:
            r7.closeConnectionQuietly()
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException r7 = new com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
            r7.<init>(r0, r8)
            throw r7
        L46:
            int r0 = r7.responseCode
            if (r0 != r5) goto L51
            long r4 = r8.position
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L51
            r1 = r4
        L51:
            r7.bytesToSkip = r1
            java.net.HttpURLConnection r0 = r7.connection
            boolean r0 = isCompressed(r0)
            if (r0 != 0) goto L77
            long r1 = r8.length
            r4 = -1
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 == 0) goto L66
            r7.bytesToRead = r1
            goto L7b
        L66:
            java.net.HttpURLConnection r1 = r7.connection
            long r1 = getContentLength(r1)
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 == 0) goto L74
            long r4 = r7.bytesToSkip
            long r4 = r1 - r4
        L74:
            r7.bytesToRead = r4
            goto L7b
        L77:
            long r1 = r8.length
            r7.bytesToRead = r1
        L7b:
            java.net.HttpURLConnection r1 = r7.connection     // Catch: java.io.IOException -> L8f
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.io.IOException -> L8f
            r7.inputStream = r1     // Catch: java.io.IOException -> L8f
            if (r0 == 0) goto L91
            java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> L8f
            java.io.InputStream r1 = r7.inputStream     // Catch: java.io.IOException -> L8f
            r0.<init>(r1)     // Catch: java.io.IOException -> L8f
            r7.inputStream = r0     // Catch: java.io.IOException -> L8f
            goto L91
        L8f:
            r0 = move-exception
            goto L99
        L91:
            r7.opened = r3
            r7.transferStarted(r8)
            long r7 = r7.bytesToRead
            return r7
        L99:
            r7.closeConnectionQuietly()
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r7 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            r7.<init>(r0, r8, r3)
            throw r7
        La2:
            java.net.HttpURLConnection r1 = r7.connection
            java.util.Map r1 = r1.getHeaderFields()
            r7.closeConnectionQuietly()
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r2 = new com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
            int r3 = r7.responseCode
            r2.<init>(r3, r0, r1, r8)
            int r7 = r7.responseCode
            r8 = 416(0x1a0, float:5.83E-43)
            if (r7 != r8) goto Lc1
            com.google.android.exoplayer2.upstream.DataSourceException r7 = new com.google.android.exoplayer2.upstream.DataSourceException
            r8 = 0
            r7.<init>(r8)
            r2.initCause(r7)
        Lc1:
            throw r2
        Lc2:
            r1 = move-exception
            r7.closeConnectionQuietly()
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r7 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            android.net.Uri r0 = r8.uri
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r7.<init>(r0, r1, r8, r3)
            throw r7
        Lde:
            r7 = move-exception
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r1 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            android.net.Uri r0 = r8.uri
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0, r7, r8, r3)
            throw r1
    }

    public java.net.HttpURLConnection openConnection(java.net.URL r1) throws java.io.IOException {
            r0 = this;
            java.net.URLConnection r0 = r1.openConnection()
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r1, int r2, int r3) throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException {
            r0 = this;
            r0.skipInternal()     // Catch: java.io.IOException -> L8
            int r0 = r0.readInternal(r1, r2, r3)     // Catch: java.io.IOException -> L8
            return r0
        L8:
            r1 = move-exception
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r2 = new com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            r3 = 2
            r2.<init>(r1, r0, r3)
            throw r2
    }

    public void setContentTypePredicate(com.google.android.exoplayer2.util.Predicate<java.lang.String> r1) {
            r0 = this;
            r0.contentTypePredicate = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void setRequestProperty(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.requestProperties
            r0.set(r1, r2)
            return
    }
}
