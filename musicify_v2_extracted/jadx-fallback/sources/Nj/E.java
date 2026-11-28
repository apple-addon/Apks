package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {
    public static final void a(p108ei.e r3, java.lang.Throwable r4) {
            boolean r0 = r4 instanceof Nj.U
            if (r0 == 0) goto L8
            Nj.U r4 = (Nj.U) r4
            java.lang.Throwable r4 = r4.f13588a
        L8:
            Nj.D$a r0 = Nj.D.a.f13561a     // Catch: java.lang.Throwable -> L16
            ei.e$a r0 = r3.get(r0)     // Catch: java.lang.Throwable -> L16
            Nj.D r0 = (Nj.D) r0     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            r0.handleException(r3, r4)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r0 = move-exception
            goto L1c
        L18:
            Uj.w.b(r3, r4)
            return
        L1c:
            if (r4 != r0) goto L1f
            goto L2a
        L1f:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Exception while trying to handle coroutine exception"
            r1.<init>(r2, r0)
            L0.a.g(r1, r4)
            r4 = r1
        L2a:
            Uj.w.b(r3, r4)
            return
    }
}
