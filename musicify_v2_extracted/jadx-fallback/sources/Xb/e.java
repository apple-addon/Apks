package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f26228a;

    public e(long r1) {
            r0 = this;
            r0.<init>()
            r0.f26228a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            java.lang.String r8 = (java.lang.String) r8
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r8, r10)
            r8 = r9 & 17
            r9 = 16
            if (r8 != r9) goto L21
            boolean r8 = r4.j()
            if (r8 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L42
        L21:
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 0
            r10 = 3
            O0.i r2 = S.C2062f1.w(r8, r9, r10)
            r8 = 2131232384(0x7f080680, float:1.8080876E38)
            r9 = 54
            b1.d r0 = p411u1.f.b(r8, r4, r9)
            V0.r r3 = new V0.r
            long r7 = r7.f26228a
            r9 = 5
            r3.<init>(r7, r9)
            r5 = 28080(0x6db0, float:3.9348E-41)
            r6 = 32
            r1 = 0
            K.A0.b(r0, r1, r2, r3, r4, r5, r6)
        L42:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
