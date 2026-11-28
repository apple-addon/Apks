package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17750j implements InterfaceC17741e0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17748i f56954a;

    /* JADX INFO: renamed from: b */
    public int f56955b;

    /* JADX INFO: renamed from: c */
    public int f56956c;

    /* JADX INFO: renamed from: d */
    public int f56957d = 0;

    public C17750j(AbstractC17748i abstractC17748i) {
        C17776y.m23012a(abstractC17748i, "input");
        this.f56954a = abstractC17748i;
        abstractC17748i.f56924c = this;
    }

    /* JADX INFO: renamed from: S */
    public static void m22850S(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw C17777z.m23020e();
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m22851T(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw C17777z.m23020e();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: A */
    public final int mo22707A() throws IOException {
        int i10 = this.f56957d;
        if (i10 != 0) {
            this.f56955b = i10;
            this.f56957d = 0;
        } else {
            this.f56955b = this.f56954a.mo22830w();
        }
        int i11 = this.f56955b;
        return (i11 == 0 || i11 == this.f56956c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: B */
    public final void mo22708B(List<String> list) throws IOException {
        m22854P(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: C */
    public final void mo22709C(List<Float> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17772u;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 2) {
                int iMo22831x = abstractC17748i.mo22831x();
                m22850S(iMo22831x);
                int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
                do {
                    list.add(Float.valueOf(abstractC17748i.mo22821n()));
                } while (abstractC17748i.mo22811d() < iMo22811d);
                return;
            }
            if (i10 != 5) {
                throw C17777z.m23017b();
            }
            do {
                list.add(Float.valueOf(abstractC17748i.mo22821n()));
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w = abstractC17748i.mo22830w();
                }
            } while (iMo22830w == this.f56955b);
            this.f56957d = iMo22830w;
            return;
        }
        C17772u c17772u = (C17772u) list;
        int i11 = this.f56955b & 7;
        if (i11 == 2) {
            int iMo22831x2 = abstractC17748i.mo22831x();
            m22850S(iMo22831x2);
            int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
            do {
                c17772u.m22995e(abstractC17748i.mo22821n());
            } while (abstractC17748i.mo22811d() < iMo22811d2);
            return;
        }
        if (i11 != 5) {
            throw C17777z.m23017b();
        }
        do {
            c17772u.m22995e(abstractC17748i.mo22821n());
            if (abstractC17748i.mo22812e()) {
                return;
            } else {
                iMo22830w2 = abstractC17748i.mo22830w();
            }
        } while (iMo22830w2 == this.f56955b);
        this.f56957d = iMo22830w2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: D */
    public final boolean mo22710D() throws IOException {
        int i10;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (abstractC17748i.mo22812e() || (i10 = this.f56955b) == this.f56956c) {
            return false;
        }
        return abstractC17748i.mo22833z(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: E */
    public final int mo22711E() throws IOException {
        m22856R(5);
        return this.f56954a.mo22824q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: F */
    public final void mo22712F(List<AbstractC17746h> list) throws IOException {
        int iMo22830w;
        if ((this.f56955b & 7) != 2) {
            throw C17777z.m23017b();
        }
        do {
            list.add(mo22734o());
            AbstractC17748i abstractC17748i = this.f56954a;
            if (abstractC17748i.mo22812e()) {
                return;
            } else {
                iMo22830w = abstractC17748i.mo22830w();
            }
        } while (iMo22830w == this.f56955b);
        this.f56957d = iMo22830w;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: G */
    public final void mo22713G(List<Double> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17756m;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC17748i.mo22817j()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22831x = abstractC17748i.mo22831x();
            m22851T(iMo22831x);
            int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
            do {
                list.add(Double.valueOf(abstractC17748i.mo22817j()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            return;
        }
        C17756m c17756m = (C17756m) list;
        int i11 = this.f56955b & 7;
        if (i11 == 1) {
            do {
                c17756m.m22922e(abstractC17748i.mo22817j());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22831x2 = abstractC17748i.mo22831x();
        m22851T(iMo22831x2);
        int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
        do {
            c17756m.m22922e(abstractC17748i.mo22817j());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: H */
    public final long mo22714H() throws IOException {
        m22856R(0);
        return this.f56954a.mo22823p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: I */
    public final String mo22715I() throws IOException {
        m22856R(2);
        return this.f56954a.mo22829v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: J */
    public final <T> T mo22716J(InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        m22856R(3);
        return (T) m22852N(interfaceC17743f0, c17760o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: K */
    public final <T> void mo22717K(List<T> list, InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        int iMo22830w;
        int i10 = this.f56955b;
        if ((i10 & 7) != 2) {
            throw C17777z.m23017b();
        }
        do {
            list.add(m22853O(interfaceC17743f0, c17760o));
            AbstractC17748i abstractC17748i = this.f56954a;
            if (abstractC17748i.mo22812e() || this.f56957d != 0) {
                return;
            } else {
                iMo22830w = abstractC17748i.mo22830w();
            }
        } while (iMo22830w == i10);
        this.f56957d = iMo22830w;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: L */
    public final <T> T mo22718L(InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        m22856R(2);
        return (T) m22853O(interfaceC17743f0, c17760o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: M */
    public final <T> void mo22719M(List<T> list, InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        int iMo22830w;
        int i10 = this.f56955b;
        if ((i10 & 7) != 3) {
            throw C17777z.m23017b();
        }
        do {
            list.add(m22852N(interfaceC17743f0, c17760o));
            AbstractC17748i abstractC17748i = this.f56954a;
            if (abstractC17748i.mo22812e() || this.f56957d != 0) {
                return;
            } else {
                iMo22830w = abstractC17748i.mo22830w();
            }
        } while (iMo22830w == i10);
        this.f56957d = iMo22830w;
    }

    /* JADX INFO: renamed from: N */
    public final <T> T m22852N(InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        int i10 = this.f56956c;
        this.f56956c = ((this.f56955b >>> 3) << 3) | 4;
        try {
            T tMo22662d = interfaceC17743f0.mo22662d();
            interfaceC17743f0.mo22663e(tMo22662d, this, c17760o);
            interfaceC17743f0.mo22660b(tMo22662d);
            if (this.f56955b != this.f56956c) {
                throw C17777z.m23020e();
            }
            this.f56956c = i10;
            return tMo22662d;
        } catch (Throwable th2) {
            this.f56956c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O */
    public final <T> T m22853O(InterfaceC17743f0<T> interfaceC17743f0, C17760o c17760o) throws IOException {
        AbstractC17748i abstractC17748i = this.f56954a;
        int iMo22831x = abstractC17748i.mo22831x();
        if (abstractC17748i.f56922a >= abstractC17748i.f56923b) {
            throw new C17777z("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iMo22814g = abstractC17748i.mo22814g(iMo22831x);
        T tMo22662d = interfaceC17743f0.mo22662d();
        abstractC17748i.f56922a++;
        interfaceC17743f0.mo22663e(tMo22662d, this, c17760o);
        interfaceC17743f0.mo22660b(tMo22662d);
        abstractC17748i.mo22810a(0);
        abstractC17748i.f56922a--;
        abstractC17748i.mo22813f(iMo22814g);
        return tMo22662d;
    }

    /* JADX INFO: renamed from: P */
    public final void m22854P(List<String> list, boolean z10) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        if ((this.f56955b & 7) != 2) {
            throw C17777z.m23017b();
        }
        boolean z11 = list instanceof InterfaceC17711E;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z11 || z10) {
            do {
                list.add(z10 ? mo22715I() : mo22745z());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w = abstractC17748i.mo22830w();
                }
            } while (iMo22830w == this.f56955b);
            this.f56957d = iMo22830w;
            return;
        }
        InterfaceC17711E interfaceC17711E = (InterfaceC17711E) list;
        do {
            interfaceC17711E.mo22602D0(mo22734o());
            if (abstractC17748i.mo22812e()) {
                return;
            } else {
                iMo22830w2 = abstractC17748i.mo22830w();
            }
        } while (iMo22830w2 == this.f56955b);
        this.f56957d = iMo22830w2;
    }

    /* JADX INFO: renamed from: Q */
    public final void m22855Q(int i10) throws IOException {
        if (this.f56954a.mo22811d() != i10) {
            throw C17777z.m23021f();
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m22856R(int i10) throws IOException {
        if ((this.f56955b & 7) != i10) {
            throw C17777z.m23017b();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: a */
    public final long mo22720a() throws IOException {
        m22856R(1);
        return this.f56954a.mo22820m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: b */
    public final void mo22721b(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 2) {
                int iMo22831x = abstractC17748i.mo22831x();
                m22850S(iMo22831x);
                int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22824q()));
                } while (abstractC17748i.mo22811d() < iMo22811d);
                return;
            }
            if (i10 != 5) {
                throw C17777z.m23017b();
            }
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22824q()));
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w = abstractC17748i.mo22830w();
                }
            } while (iMo22830w == this.f56955b);
            this.f56957d = iMo22830w;
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 2) {
            int iMo22831x2 = abstractC17748i.mo22831x();
            m22850S(iMo22831x2);
            int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
            do {
                c17775x.m23010e(abstractC17748i.mo22824q());
            } while (abstractC17748i.mo22811d() < iMo22811d2);
            return;
        }
        if (i11 != 5) {
            throw C17777z.m23017b();
        }
        do {
            c17775x.m23010e(abstractC17748i.mo22824q());
            if (abstractC17748i.mo22812e()) {
                return;
            } else {
                iMo22830w2 = abstractC17748i.mo22830w();
            }
        } while (iMo22830w2 == this.f56955b);
        this.f56957d = iMo22830w2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: c */
    public final void mo22722c(List<Long> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17713G;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17748i.mo22827t()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Long.valueOf(abstractC17748i.mo22827t()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17713G c17713g = (C17713G) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17713g.m22610e(abstractC17748i.mo22827t());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17713g.m22610e(abstractC17748i.mo22827t());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: d */
    public final boolean mo22723d() throws IOException {
        m22856R(0);
        return this.f56954a.mo22815h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: e */
    public final long mo22724e() throws IOException {
        m22856R(1);
        return this.f56954a.mo22825r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: f */
    public final void mo22725f(List<Long> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17713G;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17748i.mo22832y()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Long.valueOf(abstractC17748i.mo22832y()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17713G c17713g = (C17713G) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17713g.m22610e(abstractC17748i.mo22832y());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17713g.m22610e(abstractC17748i.mo22832y());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: g */
    public final int mo22726g() throws IOException {
        m22856R(0);
        return this.f56954a.mo22831x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    public final int getTag() {
        return this.f56955b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: h */
    public final void mo22727h() throws IOException {
        m22856R(2);
        AbstractC17748i abstractC17748i = this.f56954a;
        abstractC17748i.mo22814g(abstractC17748i.mo22831x());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: i */
    public final void mo22728i(List<Long> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17713G;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17748i.mo22823p()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Long.valueOf(abstractC17748i.mo22823p()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17713G c17713g = (C17713G) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17713g.m22610e(abstractC17748i.mo22823p());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17713g.m22610e(abstractC17748i.mo22823p());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: j */
    public final void mo22729j(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22818k()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22818k()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17775x.m23010e(abstractC17748i.mo22818k());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17775x.m23010e(abstractC17748i.mo22818k());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: k */
    public final int mo22730k() throws IOException {
        m22856R(0);
        return this.f56954a.mo22818k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: l */
    public final int mo22731l() throws IOException {
        m22856R(0);
        return this.f56954a.mo22826s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: m */
    public final void mo22732m(List<Boolean> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17742f;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC17748i.mo22815h()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Boolean.valueOf(abstractC17748i.mo22815h()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17742f c17742f = (C17742f) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17742f.m22746e(abstractC17748i.mo22815h());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17742f.m22746e(abstractC17748i.mo22815h());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: n */
    public final void mo22733n(List<String> list) throws IOException {
        m22854P(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: o */
    public final AbstractC17746h mo22734o() throws IOException {
        m22856R(2);
        return this.f56954a.mo22816i();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: p */
    public final int mo22735p() throws IOException {
        m22856R(0);
        return this.f56954a.mo22822o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: q */
    public final void mo22736q(List<Long> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17713G;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC17748i.mo22820m()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22831x = abstractC17748i.mo22831x();
            m22851T(iMo22831x);
            int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
            do {
                list.add(Long.valueOf(abstractC17748i.mo22820m()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            return;
        }
        C17713G c17713g = (C17713G) list;
        int i11 = this.f56955b & 7;
        if (i11 == 1) {
            do {
                c17713g.m22610e(abstractC17748i.mo22820m());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22831x2 = abstractC17748i.mo22831x();
        m22851T(iMo22831x2);
        int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
        do {
            c17713g.m22610e(abstractC17748i.mo22820m());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: r */
    public final void mo22737r(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22826s()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22826s()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17775x.m23010e(abstractC17748i.mo22826s());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17775x.m23010e(abstractC17748i.mo22826s());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    public final double readDouble() throws IOException {
        m22856R(1);
        return this.f56954a.mo22817j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    public final float readFloat() throws IOException {
        m22856R(5);
        return this.f56954a.mo22821n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: s */
    public final long mo22738s() throws IOException {
        m22856R(0);
        return this.f56954a.mo22832y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: t */
    public final void mo22739t(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22831x()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22831x()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17775x.m23010e(abstractC17748i.mo22831x());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17775x.m23010e(abstractC17748i.mo22831x());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: u */
    public final int mo22740u() throws IOException {
        m22856R(5);
        return this.f56954a.mo22819l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: v */
    public final void mo22741v(List<Long> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17713G;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC17748i.mo22825r()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22831x = abstractC17748i.mo22831x();
            m22851T(iMo22831x);
            int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
            do {
                list.add(Long.valueOf(abstractC17748i.mo22825r()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            return;
        }
        C17713G c17713g = (C17713G) list;
        int i11 = this.f56955b & 7;
        if (i11 == 1) {
            do {
                c17713g.m22610e(abstractC17748i.mo22825r());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22831x2 = abstractC17748i.mo22831x();
        m22851T(iMo22831x2);
        int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
        do {
            c17713g.m22610e(abstractC17748i.mo22825r());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: w */
    public final void mo22742w(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22822o()));
                    if (abstractC17748i.mo22812e()) {
                        return;
                    } else {
                        iMo22830w = abstractC17748i.mo22830w();
                    }
                } while (iMo22830w == this.f56955b);
                this.f56957d = iMo22830w;
                return;
            }
            if (i10 != 2) {
                throw C17777z.m23017b();
            }
            int iMo22811d = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22822o()));
            } while (abstractC17748i.mo22811d() < iMo22811d);
            m22855Q(iMo22811d);
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 0) {
            do {
                c17775x.m23010e(abstractC17748i.mo22822o());
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w2 = abstractC17748i.mo22830w();
                }
            } while (iMo22830w2 == this.f56955b);
            this.f56957d = iMo22830w2;
            return;
        }
        if (i11 != 2) {
            throw C17777z.m23017b();
        }
        int iMo22811d2 = abstractC17748i.mo22811d() + abstractC17748i.mo22831x();
        do {
            c17775x.m23010e(abstractC17748i.mo22822o());
        } while (abstractC17748i.mo22811d() < iMo22811d2);
        m22855Q(iMo22811d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: x */
    public final void mo22743x(List<Integer> list) throws IOException {
        int iMo22830w;
        int iMo22830w2;
        boolean z10 = list instanceof C17775x;
        AbstractC17748i abstractC17748i = this.f56954a;
        if (!z10) {
            int i10 = this.f56955b & 7;
            if (i10 == 2) {
                int iMo22831x = abstractC17748i.mo22831x();
                m22850S(iMo22831x);
                int iMo22811d = abstractC17748i.mo22811d() + iMo22831x;
                do {
                    list.add(Integer.valueOf(abstractC17748i.mo22819l()));
                } while (abstractC17748i.mo22811d() < iMo22811d);
                return;
            }
            if (i10 != 5) {
                throw C17777z.m23017b();
            }
            do {
                list.add(Integer.valueOf(abstractC17748i.mo22819l()));
                if (abstractC17748i.mo22812e()) {
                    return;
                } else {
                    iMo22830w = abstractC17748i.mo22830w();
                }
            } while (iMo22830w == this.f56955b);
            this.f56957d = iMo22830w;
            return;
        }
        C17775x c17775x = (C17775x) list;
        int i11 = this.f56955b & 7;
        if (i11 == 2) {
            int iMo22831x2 = abstractC17748i.mo22831x();
            m22850S(iMo22831x2);
            int iMo22811d2 = abstractC17748i.mo22811d() + iMo22831x2;
            do {
                c17775x.m23010e(abstractC17748i.mo22819l());
            } while (abstractC17748i.mo22811d() < iMo22811d2);
            return;
        }
        if (i11 != 5) {
            throw C17777z.m23017b();
        }
        do {
            c17775x.m23010e(abstractC17748i.mo22819l());
            if (abstractC17748i.mo22812e()) {
                return;
            } else {
                iMo22830w2 = abstractC17748i.mo22830w();
            }
        } while (iMo22830w2 == this.f56955b);
        this.f56957d = iMo22830w2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: y */
    public final long mo22744y() throws IOException {
        m22856R(0);
        return this.f56954a.mo22827t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0
    /* JADX INFO: renamed from: z */
    public final String mo22745z() throws IOException {
        m22856R(2);
        return this.f56954a.mo22828u();
    }
}
