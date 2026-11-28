package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I {
    public static /* bridge */ /* synthetic */ int a(android.media.AudioFormat r0, android.media.AudioAttributes r1) {
            int r0 = android.media.AudioManager.getPlaybackOffloadSupport(r0, r1)
            return r0
    }

    public static /* synthetic */ android.view.translation.ViewTranslationRequest.Builder b(android.view.autofill.AutofillId r1, long r2) {
            android.view.translation.ViewTranslationRequest$Builder r0 = new android.view.translation.ViewTranslationRequest$Builder
            r0.<init>(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(android.view.ContentInfo.Builder r0, int r1) {
            r0.setFlags(r1)
            return
    }
}
