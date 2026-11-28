package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17755l0<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo22904a(int i10, int i11, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo22905b(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: c */
    public abstract void mo22906c(B b10, int i10, T t9);

    /* JADX INFO: renamed from: d */
    public abstract void mo22907d(B b10, int i10, AbstractC17746h abstractC17746h);

    /* JADX INFO: renamed from: e */
    public abstract void mo22908e(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract C17757m0 mo22909f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract C17757m0 mo22910g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo22911h(T t9);

    /* JADX INFO: renamed from: i */
    public abstract int mo22912i(T t9);

    /* JADX INFO: renamed from: j */
    public abstract void mo22913j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract C17757m0 mo22914k(Object obj, Object obj2);

    /* JADX INFO: renamed from: l */
    public final boolean m22915l(B b10, InterfaceC17741e0 interfaceC17741e0) throws IOException {
        int tag = interfaceC17741e0.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            mo22908e(i10, interfaceC17741e0.mo22714H(), b10);
            return true;
        }
        if (i11 == 1) {
            mo22905b(i10, interfaceC17741e0.mo22720a(), b10);
            return true;
        }
        if (i11 == 2) {
            mo22907d(b10, i10, interfaceC17741e0.mo22734o());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw C17777z.m23017b();
            }
            mo22904a(i10, interfaceC17741e0.mo22740u(), b10);
            return true;
        }
        C17757m0 c17757m0Mo22916m = mo22916m();
        int i12 = (i10 << 3) | 4;
        while (interfaceC17741e0.mo22707A() != Integer.MAX_VALUE && m22915l(c17757m0Mo22916m, interfaceC17741e0)) {
        }
        if (i12 != interfaceC17741e0.getTag()) {
            throw new C17777z("Protocol message end-group tag did not match expected tag.");
        }
        mo22906c(b10, i10, mo22919p(c17757m0Mo22916m));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public abstract C17757m0 mo22916m();

    /* JADX INFO: renamed from: n */
    public abstract void mo22917n(Object obj, B b10);

    /* JADX INFO: renamed from: o */
    public abstract void mo22918o(AbstractC17774w abstractC17774w, Object obj);

    /* JADX INFO: renamed from: p */
    public abstract C17757m0 mo22919p(Object obj);

    /* JADX INFO: renamed from: q */
    public abstract void mo22920q(T t9, InterfaceC17771t0 interfaceC17771t0) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo22921r(T t9, InterfaceC17771t0 interfaceC17771t0) throws IOException;
}
