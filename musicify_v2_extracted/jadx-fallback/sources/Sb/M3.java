package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M3 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19638c;

    public M3(O0.i r1, java.lang.String r2, p308oi.a r3) {
            r0 = this;
            r0.<init>()
            r0.f19636a = r1
            r0.f19637b = r2
            r0.f19638c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            U.d r9 = (U.InterfaceC2404d) r9
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.lang.String r11 = "$this$item"
            kotlin.jvm.internal.l.g(r9, r11)
            r9 = r10 & 17
            r10 = 16
            if (r9 != r10) goto L21
            boolean r9 = r5.j()
            if (r9 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L35
        L21:
            oi.a<kotlin.Unit> r4 = r8.f19638c
            if (r4 == 0) goto L28
            r9 = 1
        L26:
            r3 = r9
            goto L2a
        L28:
            r9 = 0
            goto L26
        L2a:
            O0.i r0 = r8.f19636a
            java.lang.String r1 = r8.f19637b
            r6 = 0
            r7 = 8
            r2 = 0
            Sb.Z3.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L35:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
