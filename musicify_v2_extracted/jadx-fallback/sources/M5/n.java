package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12273b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12272a = r2
            r0.f12273b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f12272a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f12273b
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r1 = (com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest) r1
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.l(r1)
            return
        Ld:
            java.lang.Object r1 = r1.f12273b
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L17
            r0 = 0
            r1.a(r0)
        L17:
            return
    }
}
