package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultDownloaderFactory implements com.google.android.exoplayer2.offline.DownloaderFactory {
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> DASH_DOWNLOADER_CONSTRUCTOR = null;
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> HLS_DOWNLOADER_CONSTRUCTOR = null;
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> SS_DOWNLOADER_CONSTRUCTOR = null;
    private final com.google.android.exoplayer2.offline.DownloaderConstructorHelper downloaderConstructorHelper;

    static {
            r0 = 0
            java.lang.String r1 = "com.google.android.exoplayer2.source.dash.offline.DashDownloader"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> Lc
            java.lang.reflect.Constructor r1 = getDownloaderConstructor(r1)     // Catch: java.lang.ClassNotFoundException -> Lc
            goto Ld
        Lc:
            r1 = r0
        Ld:
            com.google.android.exoplayer2.offline.DefaultDownloaderFactory.DASH_DOWNLOADER_CONSTRUCTOR = r1
            java.lang.Class<com.google.android.exoplayer2.source.hls.offline.HlsDownloader> r1 = com.google.android.exoplayer2.source.hls.offline.HlsDownloader.class
            java.lang.reflect.Constructor r1 = getDownloaderConstructor(r1)     // Catch: java.lang.ClassNotFoundException -> L16
            goto L17
        L16:
            r1 = r0
        L17:
            com.google.android.exoplayer2.offline.DefaultDownloaderFactory.HLS_DOWNLOADER_CONSTRUCTOR = r1
            java.lang.String r1 = "com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L23
            java.lang.reflect.Constructor r0 = getDownloaderConstructor(r1)     // Catch: java.lang.ClassNotFoundException -> L23
        L23:
            com.google.android.exoplayer2.offline.DefaultDownloaderFactory.SS_DOWNLOADER_CONSTRUCTOR = r0
            return
    }

    public DefaultDownloaderFactory(com.google.android.exoplayer2.offline.DownloaderConstructorHelper r1) {
            r0 = this;
            r0.<init>()
            r0.downloaderConstructorHelper = r1
            return
    }

    private com.google.android.exoplayer2.offline.Downloader createDownloader(com.google.android.exoplayer2.offline.DownloadRequest r3, java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> r4) {
            r2 = this;
            if (r4 == 0) goto L2a
            android.net.Uri r0 = r3.uri     // Catch: java.lang.Exception -> L13
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r3.streamKeys     // Catch: java.lang.Exception -> L13
            com.google.android.exoplayer2.offline.DownloaderConstructorHelper r2 = r2.downloaderConstructorHelper     // Catch: java.lang.Exception -> L13
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}     // Catch: java.lang.Exception -> L13
            java.lang.Object r2 = r4.newInstance(r2)     // Catch: java.lang.Exception -> L13
            com.google.android.exoplayer2.offline.Downloader r2 = (com.google.android.exoplayer2.offline.Downloader) r2     // Catch: java.lang.Exception -> L13
            return r2
        L13:
            r2 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to instantiate downloader for: "
            r0.<init>(r1)
            java.lang.String r3 = r3.type
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3, r2)
            throw r4
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Module missing for: "
            r4.<init>(r0)
            java.lang.String r3 = r3.type
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
    }

    private static java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> getDownloaderConstructor(java.lang.Class<?> r3) {
            java.lang.Class<com.google.android.exoplayer2.offline.Downloader> r0 = com.google.android.exoplayer2.offline.Downloader.class
            java.lang.Class r3 = r3.asSubclass(r0)     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Class<com.google.android.exoplayer2.offline.DownloaderConstructorHelper> r2 = com.google.android.exoplayer2.offline.DownloaderConstructorHelper.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2}     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.reflect.Constructor r3 = r3.getConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L15
            return r3
        L15:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Downloader constructor missing"
            r0.<init>(r1, r3)
            throw r0
    }

    @Override // com.google.android.exoplayer2.offline.DownloaderFactory
    public com.google.android.exoplayer2.offline.Downloader createDownloader(com.google.android.exoplayer2.offline.DownloadRequest r4) {
            r3 = this;
            java.lang.String r0 = r4.type
            r0.getClass()
            r1 = -1
            int r2 = r0.hashCode()
            switch(r2) {
                case 3680: goto L2f;
                case 103407: goto L24;
                case 3075986: goto L19;
                case 1131547531: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L39
        Le:
            java.lang.String r2 = "progressive"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L17
            goto L39
        L17:
            r1 = 3
            goto L39
        L19:
            java.lang.String r2 = "dash"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L22
            goto L39
        L22:
            r1 = 2
            goto L39
        L24:
            java.lang.String r2 = "hls"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2d
            goto L39
        L2d:
            r1 = 1
            goto L39
        L2f:
            java.lang.String r2 = "ss"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L38
            goto L39
        L38:
            r1 = 0
        L39:
            switch(r1) {
                case 0: goto L6c;
                case 1: goto L65;
                case 2: goto L5e;
                case 3: goto L52;
                default: goto L3c;
            }
        L3c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported type: "
            r0.<init>(r1)
            java.lang.String r4 = r4.type
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L52:
            com.google.android.exoplayer2.offline.ProgressiveDownloader r0 = new com.google.android.exoplayer2.offline.ProgressiveDownloader
            android.net.Uri r1 = r4.uri
            java.lang.String r4 = r4.customCacheKey
            com.google.android.exoplayer2.offline.DownloaderConstructorHelper r3 = r3.downloaderConstructorHelper
            r0.<init>(r1, r4, r3)
            return r0
        L5e:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> r0 = com.google.android.exoplayer2.offline.DefaultDownloaderFactory.DASH_DOWNLOADER_CONSTRUCTOR
            com.google.android.exoplayer2.offline.Downloader r3 = r3.createDownloader(r4, r0)
            return r3
        L65:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> r0 = com.google.android.exoplayer2.offline.DefaultDownloaderFactory.HLS_DOWNLOADER_CONSTRUCTOR
            com.google.android.exoplayer2.offline.Downloader r3 = r3.createDownloader(r4, r0)
            return r3
        L6c:
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.offline.Downloader> r0 = com.google.android.exoplayer2.offline.DefaultDownloaderFactory.SS_DOWNLOADER_CONSTRUCTOR
            com.google.android.exoplayer2.offline.Downloader r3 = r3.createDownloader(r4, r0)
            return r3
    }
}
