package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63837d;

    public Z(int r1, N8.d r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f63834a = r2
            r0.f63835b = r3
            r0.f63836c = r1
            r0.f63837d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L2d
        L21:
            java.lang.String r3 = r6.f63837d
            r5 = 0
            N8.d r0 = r6.f63834a
            java.lang.String r1 = r6.f63835b
            int r2 = r6.f63836c
            p242la.I.f(r0, r1, r2, r3, r4, r5)
        L2d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
