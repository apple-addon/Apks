package ek;

import kotlin.jvm.internal.l;
import p044bk.j;
import p082de.AbstractC4927f;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    void D0(String str);

    void G(e eVar, int i10);

    d H(e eVar);

    /* JADX WARN: Multi-variable type inference failed */
    default <T> void P(j<? super T> serializer, T t9) {
        l.g(serializer, "serializer");
        serializer.serialize(this, t9);
    }

    void T(long j10);

    AbstractC4927f a();

    void b0();

    /* JADX INFO: renamed from: e */
    b mo562e(e eVar);

    void f0(short s10);

    void h0(boolean z10);

    void k0(float f10);

    void l0(char c10);

    void r(double d10);

    default b t(e descriptor) {
        l.g(descriptor, "descriptor");
        return mo562e(descriptor);
    }

    void w(byte b10);

    default <T> void x(j<? super T> serializer, T t9) {
        l.g(serializer, "serializer");
        if (serializer.getDescriptor().b()) {
            P(serializer, t9);
        } else if (t9 == null) {
            b0();
        } else {
            m0();
            P(serializer, t9);
        }
    }

    void x0(int i10);

    default void m0() {
    }
}
