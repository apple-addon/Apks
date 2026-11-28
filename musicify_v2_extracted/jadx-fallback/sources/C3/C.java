package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C {
    public static /* bridge */ /* synthetic */ int a(android.media.AudioProfile r0) {
            int r0 = r0.getEncapsulationType()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.media.metrics.PlaybackErrorEvent.Builder b(android.media.metrics.PlaybackErrorEvent.Builder r0, long r1) {
            android.media.metrics.PlaybackErrorEvent$Builder r0 = r0.setTimeSinceCreatedMillis(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(android.telephony.TelephonyManager r0, java.util.concurrent.Executor r1, C3.E r2) {
            r0.registerTelephonyCallback(r1, r2)
            return
    }
}
