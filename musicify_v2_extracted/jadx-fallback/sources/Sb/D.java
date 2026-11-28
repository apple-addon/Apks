package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19397b;

    public D(long r1, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f19396a = r3
            r0.f19397b = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L67
        L19:
            O0.i$a r9 = O0.i.a.f14365a
            O0.e r0 = O0.c.a.f14343e
            O0.i r2 = S.C2062f1.w(r9, r0, r10)
            r10 = 1315713652(0x4e6c3274, float:9.906824E8)
            r5.P(r10)
            boolean r10 = r8.f19396a
            if (r10 == 0) goto L35
            r0 = 2131232599(0x7f080757, float:1.8081312E38)
            r1 = 54
            b1.d r0 = p411u1.f.b(r0, r5, r1)
            goto L39
        L35:
            b1.d r0 = p350r0.a.a()
        L39:
            r5.J()
            if (r10 == 0) goto L4a
            r10 = 2132699650(0x7f1e6a02, float:2.1056845E38)
            r1 = 2132017713(0x7f140231, float:1.9673712E38)
            java.lang.String r10 = C3.C0993k.b(r5, r10, r1, r5)
        L48:
            r1 = r10
            goto L55
        L4a:
            r10 = 2132784621(0x7f1fb5ed, float:2.1229186E38)
            r1 = 2132017761(0x7f140261, float:1.967381E38)
            java.lang.String r10 = C3.C0993k.b(r5, r10, r1, r5)
            goto L48
        L55:
            long r3 = r8.f19397b
            r6 = 384(0x180, float:5.38E-43)
            r7 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            r8 = 25
            float r8 = (float) r8
            O0.i r8 = S.C2062f1.s(r9, r8)
            E1.M.c(r8, r5)
        L67:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
