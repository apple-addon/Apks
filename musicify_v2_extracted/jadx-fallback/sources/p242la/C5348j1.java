package p242la;

/* JADX INFO: renamed from: la.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5348j1 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p242la.U0 f64024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.C7015c f64025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64026c;

    public C5348j1(p242la.U0 r1, p507z1.C7015c r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f64024a = r1
            r0.f64025b = r2
            r0.f64026c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            java.lang.String r10 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r10)
            r8 = r9 & 17
            r9 = 16
            if (r8 != r9) goto L21
            boolean r8 = r5.j()
            if (r8 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L3b
        L21:
            r8 = 1
            r9 = 0
            long r2 = Rb.C1872a.g(r9, r5, r8)
            boolean r8 = r7.f64026c
            if (r8 == 0) goto L30
            float r8 = p242la.C5360n1.f64094h
        L2e:
            r4 = r8
            goto L33
        L30:
            float r8 = p014ac.c.f28974a
            goto L2e
        L33:
            la.U0 r0 = r7.f64024a
            z1.c r1 = r7.f64025b
            r6 = 0
            p242la.C5360n1.b(r0, r1, r2, r4, r5, r6)
        L3b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
