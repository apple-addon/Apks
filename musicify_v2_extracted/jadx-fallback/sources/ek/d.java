package ek;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    void D0(java.lang.String r1);

    void G(p088dk.e r1, int r2);

    ek.d H(p088dk.e r1);

    default <T> void P(p044bk.j<? super T> r2, T r3) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.serialize(r1, r3)
            return
    }

    void T(long r1);

    p082de.AbstractC4927f a();

    void b0();

    /* JADX INFO: renamed from: e */
    ek.b mo562e(p088dk.e r1);

    void f0(short r1);

    void h0(boolean r1);

    void k0(float r1);

    void l0(char r1);

    default void m0() {
            r0 = this;
            return
    }

    void r(double r1);

    default ek.b t(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            ek.b r1 = r1.mo562e(r2)
            return r1
    }

    void w(byte r1);

    default <T> void x(p044bk.j<? super T> r2, T r3) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = r2.getDescriptor()
            boolean r0 = r0.b()
            if (r0 == 0) goto L13
            r1.P(r2, r3)
            return
        L13:
            if (r3 != 0) goto L19
            r1.b0()
            return
        L19:
            r1.m0()
            r1.P(r2, r3)
            return
    }

    void x0(int r1);
}
