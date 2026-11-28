package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends kotlin.jvm.internal.n implements p308oi.q<p506z0.j1<p291o1.InterfaceC5563g>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f64842a;

    public K(O0.i r1) {
            r0 = this;
            r0.f64842a = r1
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p506z0.j1<p291o1.InterfaceC5563g> r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r2 = this;
            z0.j1 r3 = (p506z0.j1) r3
            z0.n r3 = r3.f86041a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            long r0 = r4.m()
            int r5 = java.lang.Long.hashCode(r0)
            O0.i r2 = r2.f64842a
            O0.i r2 = O0.h.c(r2, r4)
            r4 = 509942095(0x1e65194f, float:1.2128393E-20)
            r3.z(r4)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r4, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r2, r4)
            r3.N()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
