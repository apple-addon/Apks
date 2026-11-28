package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private static final java.lang.String SCHEME_ASSET = "asset";
    private static final java.lang.String SCHEME_CONTENT = "content";
    private static final java.lang.String SCHEME_RAW = "rawresource";
    private static final java.lang.String SCHEME_RTMP = "rtmp";
    private static final java.lang.String SCHEME_UDP = "udp";
    private static final java.lang.String TAG = "DefaultDataSource";
    private com.google.android.exoplayer2.upstream.DataSource assetDataSource;
    private final com.google.android.exoplayer2.upstream.DataSource baseDataSource;
    private com.google.android.exoplayer2.upstream.DataSource contentDataSource;
    private final android.content.Context context;
    private com.google.android.exoplayer2.upstream.DataSource dataSchemeDataSource;
    private com.google.android.exoplayer2.upstream.DataSource dataSource;
    private com.google.android.exoplayer2.upstream.DataSource fileDataSource;
    private com.google.android.exoplayer2.upstream.DataSource rawResourceDataSource;
    private com.google.android.exoplayer2.upstream.DataSource rtmpDataSource;
    private final java.util.List<com.google.android.exoplayer2.upstream.TransferListener> transferListeners;
    private com.google.android.exoplayer2.upstream.DataSource udpDataSource;

    public DefaultDataSource(android.content.Context r1, com.google.android.exoplayer2.upstream.DataSource r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.context = r1
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.upstream.DataSource r1 = (com.google.android.exoplayer2.upstream.DataSource) r1
            r0.baseDataSource = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.transferListeners = r1
            return
    }

    public DefaultDataSource(android.content.Context r7, java.lang.String r8, int r9, int r10, boolean r11) {
            r6 = this;
            com.google.android.exoplayer2.upstream.DefaultHttpDataSource r0 = new com.google.android.exoplayer2.upstream.DefaultHttpDataSource
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r6.<init>(r7, r0)
            return
    }

    public DefaultDataSource(android.content.Context r7, java.lang.String r8, boolean r9) {
            r6 = this;
            r3 = 8000(0x1f40, float:1.121E-41)
            r4 = 8000(0x1f40, float:1.121E-41)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private void addListenersToDataSource(com.google.android.exoplayer2.upstream.DataSource r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.List<com.google.android.exoplayer2.upstream.TransferListener> r1 = r2.transferListeners
            int r1 = r1.size()
            if (r0 >= r1) goto L17
            java.util.List<com.google.android.exoplayer2.upstream.TransferListener> r1 = r2.transferListeners
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.upstream.TransferListener r1 = (com.google.android.exoplayer2.upstream.TransferListener) r1
            r3.addTransferListener(r1)
            int r0 = r0 + 1
            goto L1
        L17:
            return
    }

    private com.google.android.exoplayer2.upstream.DataSource getAssetDataSource() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.assetDataSource
            if (r0 != 0) goto L10
            com.google.android.exoplayer2.upstream.AssetDataSource r0 = new com.google.android.exoplayer2.upstream.AssetDataSource
            android.content.Context r1 = r2.context
            r0.<init>(r1)
            r2.assetDataSource = r0
            r2.addListenersToDataSource(r0)
        L10:
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.assetDataSource
            return r2
    }

    private com.google.android.exoplayer2.upstream.DataSource getContentDataSource() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.contentDataSource
            if (r0 != 0) goto L10
            com.google.android.exoplayer2.upstream.ContentDataSource r0 = new com.google.android.exoplayer2.upstream.ContentDataSource
            android.content.Context r1 = r2.context
            r0.<init>(r1)
            r2.contentDataSource = r0
            r2.addListenersToDataSource(r0)
        L10:
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.contentDataSource
            return r2
    }

    private com.google.android.exoplayer2.upstream.DataSource getDataSchemeDataSource() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.dataSchemeDataSource
            if (r0 != 0) goto Le
            com.google.android.exoplayer2.upstream.DataSchemeDataSource r0 = new com.google.android.exoplayer2.upstream.DataSchemeDataSource
            r0.<init>()
            r1.dataSchemeDataSource = r0
            r1.addListenersToDataSource(r0)
        Le:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.dataSchemeDataSource
            return r1
    }

    private com.google.android.exoplayer2.upstream.DataSource getFileDataSource() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.fileDataSource
            if (r0 != 0) goto Le
            com.google.android.exoplayer2.upstream.FileDataSource r0 = new com.google.android.exoplayer2.upstream.FileDataSource
            r0.<init>()
            r1.fileDataSource = r0
            r1.addListenersToDataSource(r0)
        Le:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.fileDataSource
            return r1
    }

    private com.google.android.exoplayer2.upstream.DataSource getRawResourceDataSource() {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.rawResourceDataSource
            if (r0 != 0) goto L10
            com.google.android.exoplayer2.upstream.RawResourceDataSource r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource
            android.content.Context r1 = r2.context
            r0.<init>(r1)
            r2.rawResourceDataSource = r0
            r2.addListenersToDataSource(r0)
        L10:
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.rawResourceDataSource
            return r2
    }

    private com.google.android.exoplayer2.upstream.DataSource getRtmpDataSource() {
            r3 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r3.rtmpDataSource
            if (r0 != 0) goto L37
            java.lang.String r0 = "com.google.android.exoplayer2.ext.rtmp.RtmpDataSource"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            java.lang.reflect.Constructor r0 = r0.getConstructor(r2)     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            com.google.android.exoplayer2.upstream.DataSource r0 = (com.google.android.exoplayer2.upstream.DataSource) r0     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            r3.rtmpDataSource = r0     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            r3.addListenersToDataSource(r0)     // Catch: java.lang.Exception -> L1f java.lang.ClassNotFoundException -> L28
            goto L2f
        L1f:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Error instantiating RTMP extension"
            r0.<init>(r1, r3)
            throw r0
        L28:
            java.lang.String r0 = "DefaultDataSource"
            java.lang.String r1 = "Attempting to play RTMP stream without depending on the RTMP extension"
            com.google.android.exoplayer2.util.Log.w(r0, r1)
        L2f:
            com.google.android.exoplayer2.upstream.DataSource r0 = r3.rtmpDataSource
            if (r0 != 0) goto L37
            com.google.android.exoplayer2.upstream.DataSource r0 = r3.baseDataSource
            r3.rtmpDataSource = r0
        L37:
            com.google.android.exoplayer2.upstream.DataSource r3 = r3.rtmpDataSource
            return r3
    }

    private com.google.android.exoplayer2.upstream.DataSource getUdpDataSource() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.udpDataSource
            if (r0 != 0) goto Le
            com.google.android.exoplayer2.upstream.UdpDataSource r0 = new com.google.android.exoplayer2.upstream.UdpDataSource
            r0.<init>()
            r1.udpDataSource = r0
            r1.addListenersToDataSource(r0)
        Le:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.udpDataSource
            return r1
    }

    private void maybeAddListenerToDataSource(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.TransferListener r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.addTransferListener(r2)
        L5:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.baseDataSource
            r0.addTransferListener(r2)
            java.util.List<com.google.android.exoplayer2.upstream.TransferListener> r0 = r1.transferListeners
            r0.add(r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.fileDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.assetDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.contentDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.rtmpDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.udpDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.dataSchemeDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.rawResourceDataSource
            r1.maybeAddListenerToDataSource(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.dataSource
            if (r0 == 0) goto Lf
            r1 = 0
            r0.close()     // Catch: java.lang.Throwable -> Lb
            r2.dataSource = r1
            return
        Lb:
            r0 = move-exception
            r2.dataSource = r1
            throw r0
        Lf:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            if (r0 != 0) goto L7
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
        L7:
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r3) throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.dataSource
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            android.net.Uri r0 = r3.uri
            java.lang.String r0 = r0.getScheme()
            android.net.Uri r1 = r3.uri
            boolean r1 = com.google.android.exoplayer2.util.Util.isLocalFileUri(r1)
            if (r1 == 0) goto L36
            android.net.Uri r0 = r3.uri
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto L2f
            java.lang.String r1 = "/android_asset/"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L2f
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getAssetDataSource()
            r2.dataSource = r0
            goto L94
        L2f:
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getFileDataSource()
            r2.dataSource = r0
            goto L94
        L36:
            java.lang.String r1 = "asset"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L45
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getAssetDataSource()
            r2.dataSource = r0
            goto L94
        L45:
            java.lang.String r1 = "content"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L54
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getContentDataSource()
            r2.dataSource = r0
            goto L94
        L54:
            java.lang.String r1 = "rtmp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L63
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getRtmpDataSource()
            r2.dataSource = r0
            goto L94
        L63:
            java.lang.String r1 = "udp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L72
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getUdpDataSource()
            r2.dataSource = r0
            goto L94
        L72:
            java.lang.String r1 = "data"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L81
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getDataSchemeDataSource()
            r2.dataSource = r0
            goto L94
        L81:
            java.lang.String r1 = "rawresource"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L90
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.getRawResourceDataSource()
            r2.dataSource = r0
            goto L94
        L90:
            com.google.android.exoplayer2.upstream.DataSource r0 = r2.baseDataSource
            r2.dataSource = r0
        L94:
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.dataSource
            long r2 = r2.open(r3)
            return r2
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.dataSource
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.upstream.DataSource r0 = (com.google.android.exoplayer2.upstream.DataSource) r0
            int r0 = r0.read(r1, r2, r3)
            return r0
    }
}
