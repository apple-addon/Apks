package jk;

/* JADX INFO: renamed from: jk.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5169h extends kotlin.jvm.internal.n implements p308oi.a<java.util.List<? extends java.security.cert.X509Certificate>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.C5168g f61380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.security.cert.Certificate> f61381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f61382c;

    public C5169h(jk.C5168g r1, java.util.List<? extends java.security.cert.Certificate> r2, java.lang.String r3) {
            r0 = this;
            r0.f61380a = r1
            r0.f61381b = r2
            r0.f61382c = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.util.List<? extends java.security.cert.X509Certificate> invoke() {
            r3 = this;
            jk.g r0 = r3.f61380a
            vk.c r0 = r0.f61379b
            java.util.List<java.security.cert.Certificate> r1 = r3.f61381b
            if (r0 == 0) goto Le
            java.lang.String r3 = r3.f61382c
            java.util.List r1 = r0.a(r3, r1)
        Le:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
            java.lang.String r2 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r1, r2)
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            r3.add(r1)
            goto L1f
        L36:
            return r3
    }
}
