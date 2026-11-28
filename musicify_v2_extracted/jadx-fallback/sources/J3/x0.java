package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 {
    public static /* bridge */ /* synthetic */ int a() {
            int r0 = android.os.Build.VERSION.MEDIA_PERFORMANCE_CLASS
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(android.media.metrics.PlaybackSession r0, android.media.metrics.PlaybackStateEvent r1) {
            r0.reportPlaybackStateEvent(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void c(android.net.NetworkRequest.Builder r1) {
            r0 = 1
            r1.setIncludeOtherUidNetworks(r0)
            return
    }

    public static /* bridge */ /* synthetic */ int[] d(android.net.NetworkRequest r0) {
            int[] r0 = r0.getCapabilities()
            return r0
    }
}
