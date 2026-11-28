package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17952L0<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo23292a(int i10, int i11, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo23293b(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: c */
    public abstract void mo23294c(B b10, int i10, T t9);

    /* JADX INFO: renamed from: d */
    public abstract void mo23295d(B b10, int i10, AbstractC17989h abstractC17989h);

    /* JADX INFO: renamed from: e */
    public abstract void mo23296e(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract B mo23297f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract T mo23298g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo23299h(T t9);

    /* JADX INFO: renamed from: i */
    public abstract int mo23300i(T t9);

    /* JADX INFO: renamed from: j */
    public abstract void mo23301j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract T mo23302k(T t9, T t10);

    /* JADX INFO: renamed from: l */
    public final boolean m23303l(B b10, InterfaceC18024y0 interfaceC18024y0) throws IOException {
        int tag = interfaceC18024y0.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            mo23296e(i10, interfaceC18024y0.mo23521H(), b10);
            return true;
        }
        if (i11 == 1) {
            mo23293b(i10, interfaceC18024y0.mo23533a(), b10);
            return true;
        }
        if (i11 == 2) {
            mo23295d(b10, i10, interfaceC18024y0.mo23547o());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw C17951L.m23286d();
            }
            mo23292a(i10, interfaceC18024y0.mo23553u(), b10);
            return true;
        }
        B bMo23304m = mo23304m();
        int i12 = (i10 << 3) | 4;
        while (interfaceC18024y0.mo23514A() != Integer.MAX_VALUE && m23303l(bMo23304m, interfaceC18024y0)) {
        }
        if (i12 != interfaceC18024y0.getTag()) {
            throw C17951L.m23283a();
        }
        mo23294c(b10, i10, mo23308q(bMo23304m));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public abstract B mo23304m();

    /* JADX INFO: renamed from: n */
    public abstract void mo23305n(Object obj, B b10);

    /* JADX INFO: renamed from: o */
    public abstract void mo23306o(Object obj, T t9);

    /* JADX INFO: renamed from: p */
    public abstract boolean mo23307p(InterfaceC18024y0 interfaceC18024y0);

    /* JADX INFO: renamed from: q */
    public abstract T mo23308q(B b10);

    /* JADX INFO: renamed from: r */
    public abstract void mo23309r(T t9, InterfaceC17969U0 interfaceC17969U0) throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo23310s(T t9, InterfaceC17969U0 interfaceC17969U0) throws IOException;
}
