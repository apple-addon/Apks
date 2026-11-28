package J4;

/* JADX INFO: renamed from: J4.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1413i3 {
    public static /* synthetic */ void a() {
            android.view.translation.ViewTranslationRequest$Builder r0 = new android.view.translation.ViewTranslationRequest$Builder
            return
    }

    public static /* bridge */ /* synthetic */ void b(android.view.ContentInfo.Builder r0, android.net.Uri r1) {
            r0.setLinkUri(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean c(android.media.MediaDrm r0, java.lang.String r1, int r2) {
            boolean r0 = r0.requiresSecureDecoder(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean d(java.lang.Throwable r0) {
            boolean r0 = r0 instanceof android.app.ForegroundServiceStartNotAllowedException
            return r0
    }
}
