package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D {
    public static /* bridge */ /* synthetic */ int a(android.media.AudioProfile r0) {
            int r0 = r0.getFormat()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Bitmap b(android.graphics.Bitmap r0) {
            android.graphics.Bitmap r0 = r0.asShared()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.media.metrics.PlaybackErrorEvent.Builder c(android.media.metrics.PlaybackErrorEvent.Builder r0, int r1) {
            android.media.metrics.PlaybackErrorEvent$Builder r0 = r0.setErrorCode(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(android.app.job.JobInfo.Builder r1) {
            r0 = 1
            r1.setExpedited(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void e(android.telephony.TelephonyManager r0, C3.E r1) {
            r0.unregisterTelephonyCallback(r1)
            return
    }
}
