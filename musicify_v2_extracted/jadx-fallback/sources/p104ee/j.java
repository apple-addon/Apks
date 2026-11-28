package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f57265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f57266b;

    public j(p139g7.e r1, android.content.Context r2) {
            r0 = this;
            r0.<init>()
            r0.f57265a = r1
            r0.f57266b = r2
            return
    }

    public j(p265me.a r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L7
            r1 = 0
            goto L9
        L7:
            android.net.Uri r1 = r1.f65467b
        L9:
            r0.f57265a = r1
            return
    }

    public byte[] a(byte[] r9) {
            r8 = this;
            java.lang.String r0 = "<this>"
            java.lang.Object r1 = r8.f57265a
            g7.e r1 = (p139g7.e) r1
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r8 = r8.f57266b
            android.content.Context r8 = (android.content.Context) r8
            java.util.concurrent.Semaphore r0 = new java.util.concurrent.Semaphore
            r1 = 0
            r0.<init>(r1)
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r3 = new com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest
            Y9.h r4 = new Y9.h
            r5 = 3
            r4.<init>(r2, r5, r0)
            r3.<init>(r8, r9, r4)
            r3.generateChallenge()
            r0.acquire()
            T r0 = r2.f62969a
            if (r0 == 0) goto L32
            byte[] r0 = (byte[]) r0
            int r0 = r0.length
            if (r0 != 0) goto L6d
        L32:
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion
            java.lang.Exception r4 = new java.lang.Exception
            T r5 = r2.f62969a
            byte[] r5 = (byte[]) r5
            if (r5 == 0) goto L42
            int r5 = r5.length
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L43
        L42:
            r5 = 0
        L43:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Invalid license challenge size: "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.Exception r3 = r3.getLastFailure()
            r4.<init>(r5, r3)
            rg.b$a r3 = new rg.b$a
            r3.<init>()
            byte[] r9 = com.apple.android.music.storeapi.bplist.e.b(r9)
            java.lang.String r9 = Gj.w.w(r9)
            java.lang.String r5 = "pssh"
            r3.c(r5, r9)
            r0.recordNonFatal(r8, r4, r3)
        L6d:
            T r8 = r2.f62969a
            if (r8 == 0) goto L75
            r9 = r8
            byte[] r9 = (byte[]) r9
            int r9 = r9.length
        L75:
            byte[] r8 = (byte[]) r8
            if (r8 == 0) goto L81
            byte[] r9 = com.apple.android.music.storeapi.bplist.e.b(r8)
            Gj.w.w(r9)
            return r8
        L81:
            byte[] r8 = new byte[r1]
            return r8
    }
}
