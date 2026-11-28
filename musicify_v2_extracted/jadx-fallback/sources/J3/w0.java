package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 {
    public static /* bridge */ /* synthetic */ void a(android.media.metrics.PlaybackSession r0, android.media.metrics.PlaybackErrorEvent r1) {
            r0.reportPlaybackErrorEvent(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int[] b(android.net.NetworkRequest r0) {
            int[] r0 = r0.getTransportTypes()
            return r0
    }
}
