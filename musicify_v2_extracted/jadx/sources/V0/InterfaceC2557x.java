package V0;

/* JADX INFO: renamed from: V0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2557x {
    void a(float f10, float f11);

    void b(float f10, float f11);

    void c(float f10, float f11, float f12, float f13, W w);

    void d(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, W w);

    void e(O o10, long j10, long j11, long j12, long j13, W w);

    void f(float f10, float f11, float f12, float f13, int i10);

    void g();

    void h(O o10, long j10, W w);

    void i();

    void j(X x10, int i10);

    void k(float f10, float f11, float f12, float f13, float f14, float f15, W w);

    void l(long j10, long j11, W w);

    void m(float f10);

    void n(U0.d dVar, W w);

    void o(X x10, W w);

    void p();

    void q(float[] fArr);

    default void r(U0.d dVar) {
        f(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d, 1);
    }

    default void s(U0.d dVar, W w) {
        c(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d, w);
    }

    void save();

    void t(float f10, long j10, W w);

    void u(float f10, float f11, float f12, float f13, W w);
}
