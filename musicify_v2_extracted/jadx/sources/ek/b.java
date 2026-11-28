package ek;

import fk.e0;
import kotlin.jvm.internal.l;
import p044bk.j;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void D(e eVar, int i10, float f10);

    void L(e0 e0Var, int i10, short s10);

    void N(e eVar, int i10, double d10);

    void S(e eVar, int i10, long j10);

    void Y(int i10, int i11, e eVar);

    <T> void Z(e eVar, int i10, j<? super T> jVar, T t9);

    void c(e eVar);

    void j0(e0 e0Var, int i10, char c10);

    d o0(e0 e0Var, int i10);

    default boolean u0(e descriptor) {
        l.g(descriptor, "descriptor");
        return true;
    }

    <T> void v(e eVar, int i10, j<? super T> jVar, T t9);

    void w0(e eVar, int i10, String str);

    void y(e eVar, int i10, boolean z10);

    void y0(e0 e0Var, int i10, byte b10);
}
