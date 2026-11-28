package ek;

import kotlin.jvm.internal.l;
import p082de.AbstractC4927f;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    byte A0();

    int B();

    long I();

    int O(e eVar);

    short U();

    float V();

    double X();

    AbstractC4927f a();

    default <T> T a0(p044bk.b<? extends T> deserializer) {
        l.g(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    boolean d0();

    a e(e eVar);

    char e0();

    String p0();

    c s0(e eVar);

    boolean t0();
}
