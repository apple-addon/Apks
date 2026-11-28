package X3;

/* JADX INFO: renamed from: X3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2710d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25579b;

    public /* synthetic */ RunnableC2710d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f25578a = r2
            r0.f25579b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f25578a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f25579b
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r1 = (com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest) r1
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.m(r1)
            return
        Ld:
            java.lang.Object r1 = r1.f25579b
            X3.e r1 = (X3.C2711e) r1
            X3.J$a r1 = r1.f25587h
            r1.b()
            return
    }
}
