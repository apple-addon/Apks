package p627ek;

import de.AbstractC18125f;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;

/* JADX INFO: renamed from: ek.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18340c {
    /* JADX INFO: renamed from: A0 */
    byte mo1924A0();

    /* JADX INFO: renamed from: B */
    int mo1925B();

    /* JADX INFO: renamed from: I */
    long mo1929I();

    /* JADX INFO: renamed from: O */
    int mo1932O(InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: U */
    short mo1935U();

    /* JADX INFO: renamed from: V */
    float mo1936V();

    /* JADX INFO: renamed from: X */
    double mo1937X();

    /* JADX INFO: renamed from: a */
    AbstractC18125f mo24450a();

    /* JADX INFO: renamed from: a0 */
    default <T> T mo24453a0(InterfaceC10090b<? extends T> deserializer) {
        C19981l.m26525g(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    /* JADX INFO: renamed from: d0 */
    boolean mo1940d0();

    /* JADX INFO: renamed from: e */
    InterfaceC18338a mo24117e(InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: e0 */
    char mo1941e0();

    /* JADX INFO: renamed from: p0 */
    String mo1954p0();

    /* JADX INFO: renamed from: s0 */
    InterfaceC18340c mo1958s0(InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: t0 */
    boolean mo24120t0();
}
