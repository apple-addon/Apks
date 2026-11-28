package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackBandwidthMonitor extends android.content.BroadcastReceiver implements com.google.android.exoplayer2.upstream.TransferListener {
    public static final long BITRATE_UNKNOWN = -1;
    private static final int MAX_BANDWIDTH_HISTORY = 10;
    private static final float SMOOTHING_ALPHA = 0.75f;
    private static final java.lang.String TAG = "BandwidthMonitor";
    private final java.util.Map<com.google.android.exoplayer2.upstream.DataSource, com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData> activeDataSources;
    private final android.content.Context applicationContext;
    private final java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData> bandwidthHistory;

    /* JADX INFO: compiled from: MusicApp */
    public static class BandwidthData {
        long bytesTransferred;
        long endTime;
        final long startTime;

        public BandwidthData() {
                r2 = this;
                r2.<init>()
                long r0 = android.os.SystemClock.elapsedRealtime()
                r2.startTime = r0
                return
        }

        public long getBitrate() {
                r8 = this;
                long r0 = r8.endTime
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto Lc
                long r0 = android.os.SystemClock.elapsedRealtime()
            Lc:
                long r4 = r8.startTime
                long r0 = r0 - r4
                r4 = 1000(0x3e8, double:4.94E-321)
                long r0 = r0 / r4
                int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r6 != 0) goto L17
                return r2
            L17:
                long r2 = r8.bytesTransferred
                r6 = 8
                long r2 = r2 * r6
                long r2 = r2 / r4
                long r2 = r2 / r0
                return r2
        }
    }

    public PlaybackBandwidthMonitor(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            android.content.Context r3 = r3.getApplicationContext()
            r2.applicationContext = r3
            F.a r0 = new F.a
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            r2.activeDataSources = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            r0.<init>(r1)
            java.util.List r0 = java.util.Collections.synchronizedList(r0)
            r2.bandwidthHistory = r0
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
            r0.<init>(r1)
            r3.registerReceiver(r2, r0)
            return
    }

    public long getAverageBitrate() {
            r10 = this;
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r10.bandwidthHistory
            monitor-enter(r0)
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r1 = r10.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            r1 = -1
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r10 = move-exception
            goto L55
        L11:
            r2 = 1
            if (r1 != r2) goto L23
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r10 = r10.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            java.lang.Object r10 = r10.get(r1)     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r10 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r10     // Catch: java.lang.Throwable -> Lf
            long r1 = r10.getBitrate()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        L23:
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r2 = r10.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            int r3 = r1 + (-1)
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r2 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r2     // Catch: java.lang.Throwable -> Lf
            long r2 = r2.getBitrate()     // Catch: java.lang.Throwable -> Lf
            int r4 = r1 + (-2)
            r6 = r4
            r4 = r2
        L35:
            if (r6 < 0) goto L51
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r7 = r10.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r7 = r7.get(r6)     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r7 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r7     // Catch: java.lang.Throwable -> Lf
            long r7 = r7.getBitrate()     // Catch: java.lang.Throwable -> Lf
            r9 = 1061158912(0x3f400000, float:0.75)
            float r7 = (float) r7     // Catch: java.lang.Throwable -> Lf
            float r7 = r7 * r9
            r8 = 1048576000(0x3e800000, float:0.25)
            float r4 = (float) r4     // Catch: java.lang.Throwable -> Lf
            float r4 = r4 * r8
            float r4 = r4 + r7
            long r4 = (long) r4     // Catch: java.lang.Throwable -> Lf
            long r2 = r2 + r4
            int r6 = r6 + (-1)
            goto L35
        L51:
            long r4 = (long) r1     // Catch: java.lang.Throwable -> Lf
            long r2 = r2 / r4
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r2
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r10
    }

    public long getCurrentBitrate() {
            r8 = this;
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r8.bandwidthHistory
            monitor-enter(r0)
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r1 = r8.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lf
            r2 = -1
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r2
        Lf:
            r8 = move-exception
            goto L2e
        L11:
            int r1 = r1 + (-1)
        L13:
            if (r1 < 0) goto L2c
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r4 = r8.bandwidthHistory     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r4 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r4     // Catch: java.lang.Throwable -> Lf
            long r4 = r4.getBitrate()     // Catch: java.lang.Throwable -> Lf
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L29
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r4
        L29:
            int r1 = r1 + (-1)
            goto L13
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r2
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r8
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onBytesTransferred(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3, int r4) {
            r0 = this;
            java.util.Map<com.google.android.exoplayer2.upstream.DataSource, com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r0.activeDataSources
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r0 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r0
            if (r0 == 0) goto L10
            long r1 = r0.bytesTransferred
            long r3 = (long) r4
            long r1 = r1 + r3
            r0.bytesTransferred = r1
        L10:
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r1, android.content.Intent r2) {
            r0 = this;
            java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
            java.lang.String r2 = r2.getAction()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L11
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r0.bandwidthHistory
            r0.clear()
        L11:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferEnd(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            java.util.Map<com.google.android.exoplayer2.upstream.DataSource, com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r0.activeDataSources
            java.lang.Object r0 = r0.remove(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r0 = (com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor.BandwidthData) r0
            if (r0 == 0) goto L10
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.endTime = r1
        L10:
            return
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferStart(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2, boolean r3) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData r2 = new com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData
            r2.<init>()
            java.util.Map<com.google.android.exoplayer2.upstream.DataSource, com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r3 = r0.activeDataSources
            r3.put(r1, r2)
        La:
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r1 = r0.bandwidthHistory
            int r1 = r1.size()
            r3 = 10
            if (r1 < r3) goto L1b
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r1 = r0.bandwidthHistory
            r3 = 0
            r1.remove(r3)
            goto La
        L1b:
            java.util.List<com.apple.android.music.playback.player.mediasource.PlaybackBandwidthMonitor$BandwidthData> r0 = r0.bandwidthHistory
            r0.add(r2)
            return
    }

    public void release() {
            r1 = this;
            android.content.Context r0 = r1.applicationContext
            r0.unregisterReceiver(r1)
            return
    }
}
