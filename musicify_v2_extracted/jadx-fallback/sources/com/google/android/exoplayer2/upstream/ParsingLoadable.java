package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ParsingLoadable<T> implements com.google.android.exoplayer2.upstream.Loader.Loadable {
    private final com.google.android.exoplayer2.upstream.StatsDataSource dataSource;
    public final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<? extends T> parser;
    private volatile T result;
    public final int type;

    /* JADX INFO: compiled from: MusicApp */
    public interface Parser<T> {
        T parse(android.net.Uri r1, java.io.InputStream r2) throws java.io.IOException;

        default void setDedicateDownloadedPlaylist(java.lang.String r1) {
                r0 = this;
                return
        }
    }

    public ParsingLoadable(com.google.android.exoplayer2.upstream.DataSource r3, android.net.Uri r4, int r5, com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<? extends T> r6) {
            r2 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            r1 = 1
            r0.<init>(r4, r1)
            r2.<init>(r3, r0, r5, r6)
            return
    }

    public ParsingLoadable(com.google.android.exoplayer2.upstream.DataSource r2, com.google.android.exoplayer2.upstream.DataSpec r3, int r4, com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<? extends T> r5) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = new com.google.android.exoplayer2.upstream.StatsDataSource
            r0.<init>(r2)
            r1.dataSource = r0
            r1.dataSpec = r3
            r1.type = r4
            r1.parser = r5
            return
    }

    public static <T> T load(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<? extends T> r2, android.net.Uri r3, int r4) throws java.io.IOException {
            com.google.android.exoplayer2.upstream.ParsingLoadable r0 = new com.google.android.exoplayer2.upstream.ParsingLoadable
            r0.<init>(r1, r3, r4, r2)
            r0.load()
            java.lang.Object r1 = r0.getResult()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            return r1
    }

    public static <T> T load(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.ParsingLoadable.Parser<? extends T> r2, com.google.android.exoplayer2.upstream.DataSpec r3, int r4) throws java.io.IOException {
            com.google.android.exoplayer2.upstream.ParsingLoadable r0 = new com.google.android.exoplayer2.upstream.ParsingLoadable
            r0.<init>(r1, r3, r4, r2)
            r0.load()
            java.lang.Object r1 = r0.getResult()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            return r1
    }

    public long bytesLoaded() {
            r2 = this;
            com.google.android.exoplayer2.upstream.StatsDataSource r2 = r2.dataSource
            long r0 = r2.getBytesRead()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
            r0 = this;
            return
    }

    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = r0.dataSource
            java.util.Map r0 = r0.getLastResponseHeaders()
            return r0
    }

    public final T getResult() {
            r0 = this;
            T r0 = r0.result
            return r0
    }

    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.StatsDataSource r0 = r0.dataSource
            android.net.Uri r0 = r0.getLastOpenedUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void load() throws java.io.IOException {
            r3 = this;
            com.google.android.exoplayer2.upstream.DataSourceInputStream r0 = new com.google.android.exoplayer2.upstream.DataSourceInputStream
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = r3.dataSource
            com.google.android.exoplayer2.upstream.DataSpec r2 = r3.dataSpec
            r0.<init>(r1, r2)
            r0.open()     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.upstream.StatsDataSource r1 = r3.dataSource     // Catch: java.lang.Throwable -> L24
            android.net.Uri r1 = r1.getUri()     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L24
            android.net.Uri r1 = (android.net.Uri) r1     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.upstream.ParsingLoadable$Parser<? extends T> r2 = r3.parser     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r2.parse(r1, r0)     // Catch: java.lang.Throwable -> L24
            r3.result = r1     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            return
        L24:
            r3 = move-exception
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            throw r3
    }
}
