package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PriorityDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private final int priority;
    private final com.google.android.exoplayer2.util.PriorityTaskManager priorityTaskManager;
    private final com.google.android.exoplayer2.upstream.DataSource upstream;

    public PriorityDataSource(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.util.PriorityTaskManager r2, int r3) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.upstream.DataSource r1 = (com.google.android.exoplayer2.upstream.DataSource) r1
            r0.upstream = r1
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.util.PriorityTaskManager r1 = (com.google.android.exoplayer2.util.PriorityTaskManager) r1
            r0.priorityTaskManager = r1
            r0.priority = r3
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            r0.addTransferListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            r0.close()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r0.upstream
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r3) throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r2.priorityTaskManager
            int r1 = r2.priority
            r0.proceedOrThrow(r1)
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.upstream
            long r2 = r2.open(r3)
            return r2
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r2.priorityTaskManager
            int r1 = r2.priority
            r0.proceedOrThrow(r1)
            com.google.android.exoplayer2.upstream.DataSource r2 = r2.upstream
            int r2 = r2.read(r3, r4, r5)
            return r2
    }
}
