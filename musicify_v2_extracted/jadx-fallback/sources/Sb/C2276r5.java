package Sb;

/* JADX INFO: renamed from: Sb.r5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2276r5 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.C2214i5 f20444a;

    public C2276r5(Sb.C2214i5 r1) {
            r0 = this;
            r0.<init>()
            r0.f20444a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r3 = this;
            Sb.i5 r3 = r3.f20444a
            z0.C0 r0 = r3.f20220e
            r1 = 0
            r0.setValue(r1)
            Sb.l5 r0 = r3.f20221f
            if (r0 == 0) goto Lf
            com.apple.android.music.download.controller.a.u(r0)
        Lf:
            r3.f20221f = r1
            android.os.Handler r0 = r3.f20227m
            if (r0 == 0) goto L18
            r0.removeCallbacksAndMessages(r1)
        L18:
            r3.f20227m = r1
            Nj.J0 r0 = r3.f20226k
            if (r0 == 0) goto L21
            r0.a(r1)
        L21:
            r3.f20226k = r1
            Nj.J0 r0 = r3.l
            if (r0 == 0) goto L2a
            r0.a(r1)
        L2a:
            r3.l = r1
            r0 = 0
            lh.b r2 = p248lh.b.b()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            boolean r2 = r2.e(r3)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r2 == 0) goto L41
            lh.b r2 = p248lh.b.b()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r2.l(r3)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            goto L41
        L3f:
            r1 = move-exception
            goto L44
        L41:
            r3.f20222g = r0
            goto L47
        L44:
            r3.f20222g = r0
            throw r1
        L47:
            Nj.J0 r0 = r3.f20225j
            if (r0 == 0) goto L4e
            r0.a(r1)
        L4e:
            r3.f20225j = r1
            Uj.d r0 = r3.f20224i
            if (r0 == 0) goto L57
            Nj.H.d(r0, r1)
        L57:
            r3.f20224i = r1
            return
    }
}
