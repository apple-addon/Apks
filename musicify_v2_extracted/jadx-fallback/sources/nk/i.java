package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.n implements p308oi.a<java.util.List<? extends java.security.cert.X509Certificate>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nk.g f66223a;

    public i(nk.g r1) {
            r0 = this;
            r0.f66223a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.util.List<? extends java.security.cert.X509Certificate> invoke() {
            r3 = this;
            nk.g r3 = r3.f66223a
            jk.s r3 = r3.f66207e
            kotlin.jvm.internal.l.d(r3)
            java.util.List r3 = r3.a()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L1c:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r3.next()
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
            java.lang.String r2 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r1, r2)
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            r0.add(r1)
            goto L1c
        L33:
            return r0
    }
}
