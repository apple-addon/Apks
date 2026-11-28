package ek;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    byte A0();

    int B();

    long I();

    int O(p088dk.e r1);

    short U();

    float V();

    double X();

    p082de.AbstractC4927f a();

    default <T> T a0(p044bk.b<? extends T> r2) {
            r1 = this;
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r2.deserialize(r1)
            return r1
    }

    boolean d0();

    ek.a e(p088dk.e r1);

    char e0();

    java.lang.String p0();

    ek.c s0(p088dk.e r1);

    boolean t0();
}
