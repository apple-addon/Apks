package p242la;

/* JADX INFO: renamed from: la.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5345i1 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p242la.U0 f64013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f64014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64016d;

    public C5345i1(p242la.U0 r1, boolean r2, boolean r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f64013a = r1
            r0.f64014b = r2
            r0.f64015c = r3
            r0.f64016d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L37
        L20:
            la.U0 r2 = r1.f64013a
            java.lang.String r2 = r2.f63753b
            boolean r4 = r1.f64015c
            float r0 = r1.f64016d
            if (r4 == 0) goto L2e
            float r4 = p242la.C5360n1.f64093g
            float r0 = r0 - r4
            goto L31
        L2e:
            float r4 = p242la.C5360n1.f64092f
            float r0 = r0 + r4
        L31:
            boolean r1 = r1.f64014b
            r4 = 0
            p242la.C5360n1.e(r2, r1, r0, r3, r4)
        L37:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
