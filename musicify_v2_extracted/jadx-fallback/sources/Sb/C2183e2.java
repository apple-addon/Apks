package Sb;

/* JADX INFO: renamed from: Sb.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2183e2 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f20136b;

    public C2183e2(java.lang.String r1, java.util.List<Ba.C.d> r2) {
            r0 = this;
            r0.<init>()
            r0.f20135a = r1
            r0.f20136b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r3 = r8
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r3.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r3.I()
            goto L37
        L21:
            Ba.C r0 = Ba.C.f988a
            java.util.List<Ba.C$d> r7 = r6.f20136b
            if (r7 == 0) goto L2d
            int r7 = r7.size()
        L2b:
            r2 = r7
            goto L2f
        L2d:
            r7 = 0
            goto L2b
        L2f:
            r5 = 0
            java.lang.String r1 = r6.f20135a
            r4 = 384(0x180, float:5.38E-43)
            r0.d(r1, r2, r3, r4, r5)
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
