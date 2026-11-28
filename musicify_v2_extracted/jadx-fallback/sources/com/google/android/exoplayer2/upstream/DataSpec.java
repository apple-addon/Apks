package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DataSpec {
    public static final int FLAG_ALLOW_CACHE_FRAGMENTATION = 4;
    public static final int FLAG_ALLOW_GZIP = 1;
    public static final int FLAG_DONT_CACHE_IF_LENGTH_UNKNOWN = 2;
    public static final int HTTP_METHOD_GET = 1;
    public static final int HTTP_METHOD_HEAD = 3;
    public static final int HTTP_METHOD_POST = 2;
    public final long absoluteStreamPosition;
    public final int flags;
    public final byte[] httpBody;
    public final int httpMethod;
    public final java.util.Map<java.lang.String, java.lang.String> httpRequestHeaders;
    public final java.lang.String key;
    public final long length;
    public final long position;
    public final android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface HttpMethod {
    }

    public DataSpec(android.net.Uri r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public DataSpec(android.net.Uri r9, int r10) {
            r8 = this;
            r4 = -1
            r6 = 0
            r2 = 0
            r0 = r8
            r1 = r9
            r7 = r10
            r0.<init>(r1, r2, r4, r6, r7)
            return
    }

    public DataSpec(android.net.Uri r14, int r15, byte[] r16, long r17, long r19, long r21, java.lang.String r23, int r24) {
            r13 = this;
            java.util.Map r12 = java.util.Collections.EMPTY_MAP
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r19
            r8 = r21
            r10 = r23
            r11 = r24
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12)
            return
    }

    public DataSpec(android.net.Uri r12, int r13, byte[] r14, long r15, long r17, long r19, java.lang.String r21, int r22, java.util.Map<java.lang.String, java.lang.String> r23) {
            r11 = this;
            r0 = r15
            r2 = r17
            r4 = r19
            r11.<init>()
            r6 = 0
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r9 = 0
            r10 = 1
            if (r8 < 0) goto L12
            r8 = r10
            goto L13
        L12:
            r8 = r9
        L13:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r8)
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 < 0) goto L1c
            r8 = r10
            goto L1d
        L1c:
            r8 = r9
        L1d:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r8)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L2a
            r6 = -1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L2b
        L2a:
            r9 = r10
        L2b:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r9)
            r11.uri = r12
            r11.httpMethod = r13
            if (r14 == 0) goto L38
            int r12 = r14.length
            if (r12 == 0) goto L38
            goto L39
        L38:
            r14 = 0
        L39:
            r11.httpBody = r14
            r11.absoluteStreamPosition = r0
            r11.position = r2
            r11.length = r4
            r12 = r21
            r11.key = r12
            r12 = r22
            r11.flags = r12
            java.util.HashMap r12 = new java.util.HashMap
            r13 = r23
            r12.<init>(r13)
            java.util.Map r12 = java.util.Collections.unmodifiableMap(r12)
            r11.httpRequestHeaders = r12
            return
    }

    public DataSpec(android.net.Uri r12, long r13, long r15, long r17, java.lang.String r19, int r20) {
            r11 = this;
            r2 = 0
            r0 = r11
            r1 = r12
            r3 = r13
            r5 = r15
            r7 = r17
            r9 = r19
            r10 = r20
            r0.<init>(r1, r2, r3, r5, r7, r9, r10)
            return
    }

    public DataSpec(android.net.Uri r11, long r12, long r14, java.lang.String r16) {
            r10 = this;
            r9 = 0
            r4 = r12
            r0 = r10
            r1 = r11
            r2 = r12
            r6 = r14
            r8 = r16
            r0.<init>(r1, r2, r4, r6, r8, r9)
            return
    }

    public DataSpec(android.net.Uri r11, long r12, long r14, java.lang.String r16, int r17) {
            r10 = this;
            r4 = r12
            r0 = r10
            r1 = r11
            r2 = r12
            r6 = r14
            r8 = r16
            r9 = r17
            r0.<init>(r1, r2, r4, r6, r8, r9)
            return
    }

    public DataSpec(android.net.Uri r15, long r16, long r18, java.lang.String r20, int r21, java.util.Map<java.lang.String, java.lang.String> r22) {
            r14 = this;
            r0 = 0
            int r3 = inferHttpMethod(r0)
            r4 = 0
            r7 = r16
            r1 = r14
            r2 = r15
            r5 = r16
            r9 = r18
            r11 = r20
            r12 = r21
            r13 = r22
            r1.<init>(r2, r3, r4, r5, r7, r9, r11, r12, r13)
            return
    }

    public DataSpec(android.net.Uri r13, byte[] r14, long r15, long r17, long r19, java.lang.String r21, int r22) {
            r12 = this;
            int r2 = inferHttpMethod(r14)
            r0 = r12
            r1 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r8 = r19
            r10 = r21
            r11 = r22
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11)
            return
    }

    public static java.lang.String getStringForHttpMethod(int r1) {
            r0 = 1
            if (r1 == r0) goto L15
            r0 = 2
            if (r1 == r0) goto L12
            r0 = 3
            if (r1 != r0) goto Lc
            java.lang.String r1 = "HEAD"
            return r1
        Lc:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r1)
            throw r0
        L12:
            java.lang.String r1 = "POST"
            return r1
        L15:
            java.lang.String r1 = "GET"
            return r1
    }

    private static int inferHttpMethod(byte[] r0) {
            if (r0 == 0) goto L4
            r0 = 2
            return r0
        L4:
            r0 = 1
            return r0
    }

    public final java.lang.String getHttpMethodString() {
            r0 = this;
            int r0 = r0.httpMethod
            java.lang.String r0 = getStringForHttpMethod(r0)
            return r0
    }

    public boolean isFlagSet(int r1) {
            r0 = this;
            int r0 = r0.flags
            r0 = r0 & r1
            if (r0 != r1) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public com.google.android.exoplayer2.upstream.DataSpec subrange(long r6) {
            r5 = this;
            long r0 = r5.length
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L9
            goto Lb
        L9:
            long r2 = r0 - r6
        Lb:
            com.google.android.exoplayer2.upstream.DataSpec r5 = r5.subrange(r6, r2)
            return r5
    }

    public com.google.android.exoplayer2.upstream.DataSpec subrange(long r15, long r17) {
            r14 = this;
            r0 = 0
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 != 0) goto Ld
            long r0 = r14.length
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 != 0) goto Ld
            return r14
        Ld:
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r2 = r14.uri
            int r3 = r14.httpMethod
            byte[] r4 = r14.httpBody
            long r5 = r14.absoluteStreamPosition
            long r5 = r5 + r15
            long r7 = r14.position
            long r7 = r7 + r15
            java.lang.String r11 = r14.key
            int r12 = r14.flags
            java.util.Map<java.lang.String, java.lang.String> r13 = r14.httpRequestHeaders
            r9 = r17
            r1.<init>(r2, r3, r4, r5, r7, r9, r11, r12, r13)
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataSpec["
            r0.<init>(r1)
            java.lang.String r1 = r4.getHttpMethodString()
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            android.net.Uri r1 = r4.uri
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            byte[] r2 = r4.httpBody
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r0.append(r1)
            long r2 = r4.absoluteStreamPosition
            r0.append(r2)
            r0.append(r1)
            long r2 = r4.position
            r0.append(r2)
            r0.append(r1)
            long r2 = r4.length
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r4.key
            r0.append(r2)
            r0.append(r1)
            int r4 = r4.flags
            java.lang.String r1 = "]"
            java.lang.String r4 = G8.m.b(r4, r1, r0)
            return r4
    }

    public com.google.android.exoplayer2.upstream.DataSpec withAdditionalHeaders(java.util.Map<java.lang.String, java.lang.String> r14) {
            r13 = this;
            java.util.HashMap r12 = new java.util.HashMap
            java.util.Map<java.lang.String, java.lang.String> r0 = r13.httpRequestHeaders
            r12.<init>(r0)
            r12.putAll(r14)
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r1 = r13.uri
            int r2 = r13.httpMethod
            byte[] r3 = r13.httpBody
            long r4 = r13.absoluteStreamPosition
            long r6 = r13.position
            long r8 = r13.length
            java.lang.String r10 = r13.key
            int r11 = r13.flags
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12)
            return r0
    }

    public com.google.android.exoplayer2.upstream.DataSpec withRequestHeaders(java.util.Map<java.lang.String, java.lang.String> r14) {
            r13 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r1 = r13.uri
            int r2 = r13.httpMethod
            byte[] r3 = r13.httpBody
            long r4 = r13.absoluteStreamPosition
            long r6 = r13.position
            long r8 = r13.length
            java.lang.String r10 = r13.key
            int r11 = r13.flags
            r12 = r14
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12)
            return r0
    }

    public com.google.android.exoplayer2.upstream.DataSpec withUri(android.net.Uri r14) {
            r13 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            int r2 = r13.httpMethod
            byte[] r3 = r13.httpBody
            long r4 = r13.absoluteStreamPosition
            long r6 = r13.position
            long r8 = r13.length
            java.lang.String r10 = r13.key
            int r11 = r13.flags
            java.util.Map<java.lang.String, java.lang.String> r12 = r13.httpRequestHeaders
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12)
            return r0
    }
}
