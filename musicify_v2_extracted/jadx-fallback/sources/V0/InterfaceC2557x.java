package V0;

/* JADX INFO: renamed from: V0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2557x {
    void a(float r1, float r2);

    void b(float r1, float r2);

    void c(float r1, float r2, float r3, float r4, V0.W r5);

    void d(float r1, float r2, float r3, float r4, float r5, float r6, boolean r7, V0.W r8);

    void e(V0.O r1, long r2, long r4, long r6, long r8, V0.W r10);

    void f(float r1, float r2, float r3, float r4, int r5);

    void g();

    void h(V0.O r1, long r2, V0.W r4);

    void i();

    void j(V0.X r1, int r2);

    void k(float r1, float r2, float r3, float r4, float r5, float r6, V0.W r7);

    void l(long r1, long r3, V0.W r5);

    void m(float r1);

    void n(U0.d r1, V0.W r2);

    void o(V0.X r1, V0.W r2);

    void p();

    void q(float[] r1);

    default void r(U0.d r7) {
            r6 = this;
            float r1 = r7.f21745a
            float r3 = r7.f21747c
            float r4 = r7.f21748d
            float r2 = r7.f21746b
            r5 = 1
            r0 = r6
            r0.f(r1, r2, r3, r4, r5)
            return
    }

    default void s(U0.d r7, V0.W r8) {
            r6 = this;
            float r3 = r7.f21747c
            float r4 = r7.f21748d
            float r1 = r7.f21745a
            float r2 = r7.f21746b
            r0 = r6
            r5 = r8
            r0.c(r1, r2, r3, r4, r5)
            return
    }

    void save();

    void t(float r1, long r2, V0.W r4);

    void u(float r1, float r2, float r3, float r4, V0.W r5);
}
