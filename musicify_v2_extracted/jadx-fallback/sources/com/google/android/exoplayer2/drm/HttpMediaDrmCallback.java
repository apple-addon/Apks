package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(18)
public final class HttpMediaDrmCallback implements com.google.android.exoplayer2.drm.MediaDrmCallback {
    private static final int MAX_MANUAL_REDIRECTS = 5;
    private final com.google.android.exoplayer2.upstream.HttpDataSource.Factory dataSourceFactory;
    private final java.lang.String defaultLicenseUrl;
    private final boolean forceDefaultLicenseUrl;
    private final java.util.Map<java.lang.String, java.lang.String> keyRequestProperties;

    public HttpMediaDrmCallback(java.lang.String r2, com.google.android.exoplayer2.upstream.HttpDataSource.Factory r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0, r3)
            return
    }

    public HttpMediaDrmCallback(java.lang.String r1, boolean r2, com.google.android.exoplayer2.upstream.HttpDataSource.Factory r3) {
            r0 = this;
            r0.<init>()
            r0.dataSourceFactory = r3
            r0.defaultLicenseUrl = r1
            r0.forceDefaultLicenseUrl = r2
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.keyRequestProperties = r1
            return
    }

    private static byte[] executePost(com.google.android.exoplayer2.upstream.HttpDataSource.Factory r16, java.lang.String r17, byte[] r18, java.util.Map<java.lang.String, java.lang.String> r19) throws java.io.IOException {
            com.google.android.exoplayer2.upstream.HttpDataSource r1 = r16.createDataSource()
            if (r19 == 0) goto L2a
            java.util.Set r0 = r19.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r1.setRequestProperty(r3, r2)
            goto Le
        L2a:
            r2 = 0
            r0 = r17
            r3 = r2
        L2e:
            com.google.android.exoplayer2.upstream.DataSpec r4 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r5 = android.net.Uri.parse(r0)
            r14 = 0
            r15 = 1
            r6 = 2
            r8 = 0
            r10 = 0
            r12 = -1
            r7 = r18
            r4.<init>(r5, r6, r7, r8, r10, r12, r14, r15)
            com.google.android.exoplayer2.upstream.DataSourceInputStream r5 = new com.google.android.exoplayer2.upstream.DataSourceInputStream
            r5.<init>(r1, r4)
            byte[] r0 = com.google.android.exoplayer2.util.Util.toByteArray(r5)     // Catch: java.lang.Throwable -> L4f com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException -> L51
            com.google.android.exoplayer2.util.Util.closeQuietly(r5)
            return r0
        L4f:
            r0 = move-exception
            goto L79
        L51:
            r0 = move-exception
            int r4 = r0.responseCode     // Catch: java.lang.Throwable -> L4f
            r6 = 307(0x133, float:4.3E-43)
            if (r4 == r6) goto L5e
            int r4 = r0.responseCode     // Catch: java.lang.Throwable -> L4f
            r6 = 308(0x134, float:4.32E-43)
            if (r4 != r6) goto L66
        L5e:
            int r4 = r3 + 1
            r6 = 5
            if (r3 >= r6) goto L65
            r3 = 1
            goto L68
        L65:
            r3 = r4
        L66:
            r4 = r3
            r3 = r2
        L68:
            if (r3 == 0) goto L6f
            java.lang.String r3 = getRedirectUrl(r0)     // Catch: java.lang.Throwable -> L4f
            goto L70
        L6f:
            r3 = 0
        L70:
            if (r3 == 0) goto L78
            com.google.android.exoplayer2.util.Util.closeQuietly(r5)
            r0 = r3
            r3 = r4
            goto L2e
        L78:
            throw r0     // Catch: java.lang.Throwable -> L4f
        L79:
            com.google.android.exoplayer2.util.Util.closeQuietly(r5)
            throw r0
    }

    private static java.lang.String getRedirectUrl(com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException r1) {
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1 = r1.headerFields
            if (r1 == 0) goto L1c
            java.lang.String r0 = "Location"
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L1c
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L1c
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    public void clearAllKeyRequestProperties() {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.keyRequestProperties
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.keyRequestProperties     // Catch: java.lang.Throwable -> La
            r1.clear()     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            return
        La:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r1
    }

    public void clearKeyRequestProperty(java.lang.String r2) {
            r1 = this;
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.keyRequestProperties
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.keyRequestProperties     // Catch: java.lang.Throwable -> Ld
            r1.remove(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    public byte[] executeKeyRequest(java.util.UUID r6, com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest r7) throws java.lang.Exception {
            r5 = this;
            java.lang.String r0 = r7.getLicenseServerUrl()
            boolean r1 = r5.forceDefaultLicenseUrl
            if (r1 != 0) goto Le
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L10
        Le:
            java.lang.String r0 = r5.defaultLicenseUrl
        L10:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.UUID r2 = com.google.android.exoplayer2.C.PLAYREADY_UUID
            boolean r3 = r2.equals(r6)
            if (r3 == 0) goto L20
            java.lang.String r3 = "text/xml"
            goto L2d
        L20:
            java.util.UUID r3 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L2b
            java.lang.String r3 = "application/json"
            goto L2d
        L2b:
            java.lang.String r3 = "application/octet-stream"
        L2d:
            java.lang.String r4 = "Content-Type"
            r1.put(r4, r3)
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L3f
            java.lang.String r6 = "SOAPAction"
            java.lang.String r2 = "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense"
            r1.put(r6, r2)
        L3f:
            java.util.Map<java.lang.String, java.lang.String> r6 = r5.keyRequestProperties
            monitor-enter(r6)
            java.util.Map<java.lang.String, java.lang.String> r2 = r5.keyRequestProperties     // Catch: java.lang.Throwable -> L53
            r1.putAll(r2)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L53
            com.google.android.exoplayer2.upstream.HttpDataSource$Factory r5 = r5.dataSourceFactory
            byte[] r6 = r7.getData()
            byte[] r5 = executePost(r5, r0, r6, r1)
            return r5
        L53:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L53
            throw r5
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    public byte[] executeProvisionRequest(java.util.UUID r2, com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest r3) throws java.io.IOException {
            r1 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = r3.getDefaultUrl()
            r2.append(r0)
            java.lang.String r0 = "&signedRequest="
            r2.append(r0)
            byte[] r3 = r3.getData()
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.upstream.HttpDataSource$Factory r1 = r1.dataSourceFactory
            r3 = 0
            byte[] r1 = executePost(r1, r2, r3, r3)
            return r1
    }

    public void setKeyRequestProperty(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.keyRequestProperties
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.keyRequestProperties     // Catch: java.lang.Throwable -> L10
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }
}
