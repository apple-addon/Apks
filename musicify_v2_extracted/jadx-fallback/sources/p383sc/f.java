package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p383sc.k> f75607a;

    public f(java.util.List<p383sc.k> r1) {
            r0 = this;
            r0.<init>()
            r0.f75607a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            r3 = r11
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r11 = r11 & 3
            r12 = 2
            if (r11 != r12) goto L19
            boolean r11 = r3.j()
            if (r11 != 0) goto L15
            goto L19
        L15:
            r3.I()
            goto L49
        L19:
            float r11 = p302oc.b.f67307C
            float r0 = p302oc.b.f67343m
            float r12 = (float) r12
            float r0 = r0 * r12
            float r0 = r0 + r11
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r11, r12)
            float r5 = p302oc.b.f67341j
            r6 = 0
            r9 = 2
            r7 = r5
            r8 = r5
            O0.i r11 = S.O0.j(r4, r5, r6, r7, r8, r9)
            sc.e r12 = new sc.e
            java.util.List<sc.k> r10 = r10.f75607a
            r12.<init>(r0, r10)
            r10 = -860929686(0xffffffffccaf416a, float:-9.188437E7)
            r0 = 1
            H0.h r2 = H0.i.c(r10, r0, r12, r3)
            r4 = 3078(0xc06, float:4.313E-42)
            r5 = 6
            r1 = 0
            r0 = r11
            S.C2093u.a(r0, r1, r2, r3, r4, r5)
        L49:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
