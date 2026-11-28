package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l0<T, B> {
    public abstract void a(int i10, int i11, Object obj);

    public abstract void b(int i10, long j10, Object obj);

    public abstract void c(B b10, int i10, T t9);

    public abstract void d(B b10, int i10, AbstractC4857h abstractC4857h);

    public abstract void e(int i10, long j10, Object obj);

    public abstract m0 f(Object obj);

    public abstract m0 g(Object obj);

    public abstract int h(T t9);

    public abstract int i(T t9);

    public abstract void j(Object obj);

    public abstract m0 k(Object obj, Object obj2);

    public final boolean l(B b10, e0 e0Var) throws IOException {
        int tag = e0Var.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            e(i10, e0Var.H(), b10);
            return true;
        }
        if (i11 == 1) {
            b(i10, e0Var.a(), b10);
            return true;
        }
        if (i11 == 2) {
            d(b10, i10, e0Var.o());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw C4874z.b();
            }
            a(i10, e0Var.u(), b10);
            return true;
        }
        m0 m0VarM = m();
        int i12 = (i10 << 3) | 4;
        while (e0Var.A() != Integer.MAX_VALUE && l(m0VarM, e0Var)) {
        }
        if (i12 != e0Var.getTag()) {
            throw new C4874z("Protocol message end-group tag did not match expected tag.");
        }
        c(b10, i10, p(m0VarM));
        return true;
    }

    public abstract m0 m();

    public abstract void n(Object obj, B b10);

    public abstract void o(AbstractC4871w abstractC4871w, Object obj);

    public abstract m0 p(Object obj);

    public abstract void q(T t9, t0 t0Var) throws IOException;

    public abstract void r(T t9, t0 t0Var) throws IOException;
}
