package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U {
    public static /* bridge */ /* synthetic */ android.content.ClipData a(android.view.ContentInfo r0) {
            android.content.ClipData r0 = r0.getClip()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.translation.ViewTranslationRequest b(android.view.translation.ViewTranslationRequest.Builder r0) {
            android.view.translation.ViewTranslationRequest r0 = r0.build()
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List c(android.media.AudioDeviceInfo r0) {
            java.util.List r0 = r0.getAudioProfiles()
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(android.media.MediaDrm.PlaybackComponent r0, android.media.metrics.LogSessionId r1) {
            r0.setLogSessionId(r1)
            return
    }
}
