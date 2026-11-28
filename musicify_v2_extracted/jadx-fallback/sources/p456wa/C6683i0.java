package p456wa;

/* JADX INFO: renamed from: wa.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6683i0 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p456wa.B0 f82084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f82085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.d f82086c;

    public C6683i0(p456wa.B0 r1, java.lang.Integer r2, N8.d r3) {
            r0 = this;
            r0.<init>()
            r0.f82084a = r1
            r0.f82085b = r2
            r0.f82086c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r3 = this;
            U.d r4 = (U.InterfaceC2404d) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r4, r0)
            r4 = r6 & 17
            r6 = 16
            if (r4 != r6) goto L20
            boolean r4 = r5.j()
            if (r4 != 0) goto L1c
            goto L20
        L1c:
            r5.I()
            goto L5c
        L20:
            java.lang.Integer r4 = r3.f82085b
            int r4 = r4.intValue()
            r6 = 0
            r0 = 0
            wa.B0 r1 = r3.f82084a
            Vb.X.d(r0, r1, r4, r5, r6)
            java.lang.String r4 = r1.getId()
            r6 = 811273648(0x305b0db0, float:7.9691187E-10)
            r5.P(r6)
            boolean r6 = r5.C(r1)
            N8.d r3 = r3.f82086c
            boolean r2 = r5.C(r3)
            r6 = r6 | r2
            java.lang.Object r2 = r5.A()
            if (r6 != 0) goto L4c
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r6) goto L54
        L4c:
            wa.h0 r2 = new wa.h0
            r2.<init>(r1, r3, r0)
            r5.t(r2)
        L54:
            oi.p r2 = (p308oi.p) r2
            r5.J()
            p506z0.V.g(r4, r2, r5)
        L5c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
