package Ri;

/* JADX INFO: renamed from: Ri.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2031j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18397b;

    public /* synthetic */ C2031j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18396a = r2
            r0.f18397b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f18396a
            switch(r0) {
                case 0: goto L30;
                case 1: goto L24;
                case 2: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f18397b
            yi.p r2 = (p503yi.AbstractC6943p) r2
            Ei.b r2 = r2.r()
            java.util.ArrayList r2 = p503yi.p0.d(r2)
            return r2
        L12:
            java.lang.Object r2 = r2.f18397b
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r2 = r2.getValue()
            V0.y r2 = (V0.C2558y) r2
            long r0 = r2.f23313a
            V0.y r2 = new V0.y
            r2.<init>(r0)
            return r2
        L24:
            java.lang.Object r2 = r2.f18397b
            U5.x r2 = (U5.C2449x) r2
            java.lang.String r0 = "mli_start"
            r2.invoke(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L30:
            java.lang.Object r2 = r2.f18397b
            Ri.n r2 = (Ri.C2035n) r2
            dj.b r0 = p232kj.d.f(r2)
            r1 = 0
            if (r0 == 0) goto L44
            Qi.i r2 = r2.f18414g
            Qi.c r2 = r2.f15907a
            Re.M r2 = r2.w
            r2.getClass()
        L44:
            return r1
    }
}
