package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17993j implements InterfaceC18024y0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17991i f57369a;

    /* JADX INFO: renamed from: b */
    public int f57370b;

    /* JADX INFO: renamed from: c */
    public int f57371c;

    /* JADX INFO: renamed from: d */
    public int f57372d = 0;

    public C17993j(AbstractC17991i abstractC17991i) {
        C17949K.m23276a(abstractC17991i, "input");
        this.f57369a = abstractC17991i;
        abstractC17991i.f57344d = this;
    }

    /* JADX INFO: renamed from: T */
    public static void m23512T(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw C17951L.m23289g();
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m23513U(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw C17951L.m23289g();
        }
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: A */
    public final int mo23514A() throws IOException {
        int i10 = this.f57372d;
        if (i10 != 0) {
            this.f57370b = i10;
            this.f57372d = 0;
        } else {
            this.f57370b = this.f57369a.mo23461F();
        }
        int i11 = this.f57370b;
        return (i11 == 0 || i11 == this.f57371c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: B */
    public final void mo23515B(List<String> list) throws IOException {
        m23530Q(list, false);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: C */
    public final void mo23516C(List<Float> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17939F;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 2) {
                int iMo23462G = abstractC17991i.mo23462G();
                m23512T(iMo23462G);
                int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
                do {
                    list.add(Float.valueOf(abstractC17991i.mo23478r()));
                } while (abstractC17991i.mo23468f() < iMo23468f);
                return;
            }
            if (i10 != 5) {
                throw C17951L.m23286d();
            }
            do {
                list.add(Float.valueOf(abstractC17991i.mo23478r()));
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F = abstractC17991i.mo23461F();
                }
            } while (iMo23461F == this.f57370b);
            this.f57372d = iMo23461F;
            return;
        }
        C17939F c17939f = (C17939F) list;
        int i11 = this.f57370b & 7;
        if (i11 == 2) {
            int iMo23462G2 = abstractC17991i.mo23462G();
            m23512T(iMo23462G2);
            int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
            do {
                c17939f.m23216e(abstractC17991i.mo23478r());
            } while (abstractC17991i.mo23468f() < iMo23468f2);
            return;
        }
        if (i11 != 5) {
            throw C17951L.m23286d();
        }
        do {
            c17939f.m23216e(abstractC17991i.mo23478r());
            if (abstractC17991i.mo23469g()) {
                return;
            } else {
                iMo23461F2 = abstractC17991i.mo23461F();
            }
        } while (iMo23461F2 == this.f57370b);
        this.f57372d = iMo23461F2;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: D */
    public final boolean mo23517D() throws IOException {
        int i10;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (abstractC17991i.mo23469g() || (i10 = this.f57370b) == this.f57371c) {
            return false;
        }
        return abstractC17991i.mo23464I(i10);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: E */
    public final int mo23518E() throws IOException {
        m23532S(5);
        return this.f57369a.mo23485z();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: F */
    public final void mo23519F(List<AbstractC17989h> list) throws IOException {
        int iMo23461F;
        if ((this.f57370b & 7) != 2) {
            throw C17951L.m23286d();
        }
        do {
            list.add(mo23547o());
            AbstractC17991i abstractC17991i = this.f57369a;
            if (abstractC17991i.mo23469g()) {
                return;
            } else {
                iMo23461F = abstractC17991i.mo23461F();
            }
        } while (iMo23461F == this.f57370b);
        this.f57372d = iMo23461F;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: G */
    public final void mo23520G(List<Double> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C18009r;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC17991i.mo23474n()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23462G = abstractC17991i.mo23462G();
            m23513U(iMo23462G);
            int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
            do {
                list.add(Double.valueOf(abstractC17991i.mo23474n()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            return;
        }
        C18009r c18009r = (C18009r) list;
        int i11 = this.f57370b & 7;
        if (i11 == 1) {
            do {
                c18009r.m23979e(abstractC17991i.mo23474n());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23462G2 = abstractC17991i.mo23462G();
        m23513U(iMo23462G2);
        int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
        do {
            c18009r.m23979e(abstractC17991i.mo23474n());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: H */
    public final long mo23521H() throws IOException {
        m23532S(0);
        return this.f57369a.mo23481u();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: I */
    public final String mo23522I() throws IOException {
        m23532S(2);
        return this.f57369a.mo23460E();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    @Deprecated
    /* JADX INFO: renamed from: J */
    public final <T> void mo23523J(List<T> list, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        int iMo23461F;
        int i10 = this.f57370b;
        if ((i10 & 7) != 3) {
            throw C17951L.m23286d();
        }
        do {
            T tMo23088d = interfaceC17930A0.mo23088d();
            m23528O(tMo23088d, interfaceC17930A0, c18021x);
            interfaceC17930A0.mo23086b(tMo23088d);
            list.add(tMo23088d);
            AbstractC17991i abstractC17991i = this.f57369a;
            if (abstractC17991i.mo23469g() || this.f57372d != 0) {
                return;
            } else {
                iMo23461F = abstractC17991i.mo23461F();
            }
        } while (iMo23461F == i10);
        this.f57372d = iMo23461F;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: K */
    public final <T> void mo23524K(List<T> list, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        int iMo23461F;
        int i10 = this.f57370b;
        if ((i10 & 7) != 2) {
            throw C17951L.m23286d();
        }
        do {
            T tMo23088d = interfaceC17930A0.mo23088d();
            m23529P(tMo23088d, interfaceC17930A0, c18021x);
            interfaceC17930A0.mo23086b(tMo23088d);
            list.add(tMo23088d);
            AbstractC17991i abstractC17991i = this.f57369a;
            if (abstractC17991i.mo23469g() || this.f57372d != 0) {
                return;
            } else {
                iMo23461F = abstractC17991i.mo23461F();
            }
        } while (iMo23461F == i10);
        this.f57372d = iMo23461F;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: L */
    public final <T> void mo23525L(T t9, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        m23532S(3);
        m23528O(t9, interfaceC17930A0, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: M */
    public final <T> void mo23526M(T t9, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        m23532S(2);
        m23529P(t9, interfaceC17930A0, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: N */
    public final void mo23527N() {
        this.f57369a.getClass();
    }

    /* JADX INFO: renamed from: O */
    public final <T> void m23528O(T t9, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        int i10 = this.f57371c;
        this.f57371c = ((this.f57370b >>> 3) << 3) | 4;
        try {
            interfaceC17930A0.mo23091g(t9, this, c18021x);
            if (this.f57370b != this.f57371c) {
                throw C17951L.m23289g();
            }
            this.f57371c = i10;
        } catch (Throwable th2) {
            this.f57371c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: P */
    public final <T> void m23529P(T t9, InterfaceC17930A0<T> interfaceC17930A0, C18021x c18021x) throws IOException {
        AbstractC17991i abstractC17991i = this.f57369a;
        int iMo23462G = abstractC17991i.mo23462G();
        if (abstractC17991i.f57341a >= abstractC17991i.f57342b) {
            throw new C17951L("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iMo23471k = abstractC17991i.mo23471k(iMo23462G);
        abstractC17991i.f57341a++;
        interfaceC17930A0.mo23091g(t9, this, c18021x);
        abstractC17991i.mo23465a(0);
        abstractC17991i.f57341a--;
        abstractC17991i.mo23470j(iMo23471k);
    }

    /* JADX INFO: renamed from: Q */
    public final void m23530Q(List<String> list, boolean z10) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        if ((this.f57370b & 7) != 2) {
            throw C17951L.m23286d();
        }
        boolean z11 = list instanceof InterfaceC17961Q;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z11 || z10) {
            do {
                list.add(z10 ? mo23522I() : mo23558z());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F = abstractC17991i.mo23461F();
                }
            } while (iMo23461F == this.f57370b);
            this.f57372d = iMo23461F;
            return;
        }
        InterfaceC17961Q interfaceC17961Q = (InterfaceC17961Q) list;
        do {
            interfaceC17961Q.mo23336G(mo23547o());
            if (abstractC17991i.mo23469g()) {
                return;
            } else {
                iMo23461F2 = abstractC17991i.mo23461F();
            }
        } while (iMo23461F2 == this.f57370b);
        this.f57372d = iMo23461F2;
    }

    /* JADX INFO: renamed from: R */
    public final void m23531R(int i10) throws IOException {
        if (this.f57369a.mo23468f() != i10) {
            throw C17951L.m23290h();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m23532S(int i10) throws IOException {
        if ((this.f57370b & 7) != i10) {
            throw C17951L.m23286d();
        }
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: a */
    public final long mo23533a() throws IOException {
        m23532S(1);
        return this.f57369a.mo23477q();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: b */
    public final void mo23534b(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 2) {
                int iMo23462G = abstractC17991i.mo23462G();
                m23512T(iMo23462G);
                int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23485z()));
                } while (abstractC17991i.mo23468f() < iMo23468f);
                return;
            }
            if (i10 != 5) {
                throw C17951L.m23286d();
            }
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23485z()));
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F = abstractC17991i.mo23461F();
                }
            } while (iMo23461F == this.f57370b);
            this.f57372d = iMo23461F;
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 2) {
            int iMo23462G2 = abstractC17991i.mo23462G();
            m23512T(iMo23462G2);
            int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
            do {
                c17947j.m23273e(abstractC17991i.mo23485z());
            } while (abstractC17991i.mo23468f() < iMo23468f2);
            return;
        }
        if (i11 != 5) {
            throw C17951L.m23286d();
        }
        do {
            c17947j.m23273e(abstractC17991i.mo23485z());
            if (abstractC17991i.mo23469g()) {
                return;
            } else {
                iMo23461F2 = abstractC17991i.mo23461F();
            }
        } while (iMo23461F2 == this.f57370b);
        this.f57372d = iMo23461F2;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: c */
    public final void mo23535c(List<Long> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17966T;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17991i.mo23458C()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Long.valueOf(abstractC17991i.mo23458C()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17966T c17966t = (C17966T) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17966t.m23399e(abstractC17991i.mo23458C());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17966t.m23399e(abstractC17991i.mo23458C());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: d */
    public final boolean mo23536d() throws IOException {
        m23532S(0);
        return this.f57369a.mo23472l();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: e */
    public final long mo23537e() throws IOException {
        m23532S(1);
        return this.f57369a.mo23456A();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: f */
    public final void mo23538f(List<Long> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17966T;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17991i.mo23463H()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Long.valueOf(abstractC17991i.mo23463H()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17966T c17966t = (C17966T) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17966t.m23399e(abstractC17991i.mo23463H());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17966t.m23399e(abstractC17991i.mo23463H());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: g */
    public final int mo23539g() throws IOException {
        m23532S(0);
        return this.f57369a.mo23462G();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    public final int getTag() {
        return this.f57370b;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: h */
    public final void mo23540h() throws IOException {
        m23532S(2);
        AbstractC17991i abstractC17991i = this.f57369a;
        abstractC17991i.mo23471k(abstractC17991i.mo23462G());
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: i */
    public final void mo23541i(List<Long> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17966T;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC17991i.mo23481u()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Long.valueOf(abstractC17991i.mo23481u()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17966T c17966t = (C17966T) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17966t.m23399e(abstractC17991i.mo23481u());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17966t.m23399e(abstractC17991i.mo23481u());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: j */
    public final void mo23542j(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23475o()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23475o()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17947j.m23273e(abstractC17991i.mo23475o());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17947j.m23273e(abstractC17991i.mo23475o());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: k */
    public final int mo23543k() throws IOException {
        m23532S(0);
        return this.f57369a.mo23475o();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: l */
    public final int mo23544l() throws IOException {
        m23532S(0);
        return this.f57369a.mo23457B();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: m */
    public final void mo23545m(List<Boolean> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17985f;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC17991i.mo23472l()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Boolean.valueOf(abstractC17991i.mo23472l()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17985f c17985f = (C17985f) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17985f.m23431e(abstractC17991i.mo23472l());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17985f.m23431e(abstractC17991i.mo23472l());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: n */
    public final void mo23546n(List<String> list) throws IOException {
        m23530Q(list, true);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: o */
    public final AbstractC17989h mo23547o() throws IOException {
        m23532S(2);
        return this.f57369a.mo23473m();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: p */
    public final int mo23548p() throws IOException {
        m23532S(0);
        return this.f57369a.mo23480t();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: q */
    public final void mo23549q(List<Long> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17966T;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC17991i.mo23477q()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23462G = abstractC17991i.mo23462G();
            m23513U(iMo23462G);
            int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
            do {
                list.add(Long.valueOf(abstractC17991i.mo23477q()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            return;
        }
        C17966T c17966t = (C17966T) list;
        int i11 = this.f57370b & 7;
        if (i11 == 1) {
            do {
                c17966t.m23399e(abstractC17991i.mo23477q());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23462G2 = abstractC17991i.mo23462G();
        m23513U(iMo23462G2);
        int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
        do {
            c17966t.m23399e(abstractC17991i.mo23477q());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: r */
    public final void mo23550r(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23457B()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23457B()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17947j.m23273e(abstractC17991i.mo23457B());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17947j.m23273e(abstractC17991i.mo23457B());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    public final double readDouble() throws IOException {
        m23532S(1);
        return this.f57369a.mo23474n();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    public final float readFloat() throws IOException {
        m23532S(5);
        return this.f57369a.mo23478r();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: s */
    public final long mo23551s() throws IOException {
        m23532S(0);
        return this.f57369a.mo23463H();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: t */
    public final void mo23552t(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23462G()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23462G()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17947j.m23273e(abstractC17991i.mo23462G());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17947j.m23273e(abstractC17991i.mo23462G());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: u */
    public final int mo23553u() throws IOException {
        m23532S(5);
        return this.f57369a.mo23476p();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: v */
    public final void mo23554v(List<Long> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17966T;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC17991i.mo23456A()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23462G = abstractC17991i.mo23462G();
            m23513U(iMo23462G);
            int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
            do {
                list.add(Long.valueOf(abstractC17991i.mo23456A()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            return;
        }
        C17966T c17966t = (C17966T) list;
        int i11 = this.f57370b & 7;
        if (i11 == 1) {
            do {
                c17966t.m23399e(abstractC17991i.mo23456A());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23462G2 = abstractC17991i.mo23462G();
        m23513U(iMo23462G2);
        int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
        do {
            c17966t.m23399e(abstractC17991i.mo23456A());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: w */
    public final void mo23555w(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23480t()));
                    if (abstractC17991i.mo23469g()) {
                        return;
                    } else {
                        iMo23461F = abstractC17991i.mo23461F();
                    }
                } while (iMo23461F == this.f57370b);
                this.f57372d = iMo23461F;
                return;
            }
            if (i10 != 2) {
                throw C17951L.m23286d();
            }
            int iMo23468f = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23480t()));
            } while (abstractC17991i.mo23468f() < iMo23468f);
            m23531R(iMo23468f);
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 0) {
            do {
                c17947j.m23273e(abstractC17991i.mo23480t());
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F2 = abstractC17991i.mo23461F();
                }
            } while (iMo23461F2 == this.f57370b);
            this.f57372d = iMo23461F2;
            return;
        }
        if (i11 != 2) {
            throw C17951L.m23286d();
        }
        int iMo23468f2 = abstractC17991i.mo23468f() + abstractC17991i.mo23462G();
        do {
            c17947j.m23273e(abstractC17991i.mo23480t());
        } while (abstractC17991i.mo23468f() < iMo23468f2);
        m23531R(iMo23468f2);
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: x */
    public final void mo23556x(List<Integer> list) throws IOException {
        int iMo23461F;
        int iMo23461F2;
        boolean z10 = list instanceof C17947J;
        AbstractC17991i abstractC17991i = this.f57369a;
        if (!z10) {
            int i10 = this.f57370b & 7;
            if (i10 == 2) {
                int iMo23462G = abstractC17991i.mo23462G();
                m23512T(iMo23462G);
                int iMo23468f = abstractC17991i.mo23468f() + iMo23462G;
                do {
                    list.add(Integer.valueOf(abstractC17991i.mo23476p()));
                } while (abstractC17991i.mo23468f() < iMo23468f);
                return;
            }
            if (i10 != 5) {
                throw C17951L.m23286d();
            }
            do {
                list.add(Integer.valueOf(abstractC17991i.mo23476p()));
                if (abstractC17991i.mo23469g()) {
                    return;
                } else {
                    iMo23461F = abstractC17991i.mo23461F();
                }
            } while (iMo23461F == this.f57370b);
            this.f57372d = iMo23461F;
            return;
        }
        C17947J c17947j = (C17947J) list;
        int i11 = this.f57370b & 7;
        if (i11 == 2) {
            int iMo23462G2 = abstractC17991i.mo23462G();
            m23512T(iMo23462G2);
            int iMo23468f2 = abstractC17991i.mo23468f() + iMo23462G2;
            do {
                c17947j.m23273e(abstractC17991i.mo23476p());
            } while (abstractC17991i.mo23468f() < iMo23468f2);
            return;
        }
        if (i11 != 5) {
            throw C17951L.m23286d();
        }
        do {
            c17947j.m23273e(abstractC17991i.mo23476p());
            if (abstractC17991i.mo23469g()) {
                return;
            } else {
                iMo23461F2 = abstractC17991i.mo23461F();
            }
        } while (iMo23461F2 == this.f57370b);
        this.f57372d = iMo23461F2;
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: y */
    public final long mo23557y() throws IOException {
        m23532S(0);
        return this.f57369a.mo23458C();
    }

    @Override // com.google.protobuf.InterfaceC18024y0
    /* JADX INFO: renamed from: z */
    public final String mo23558z() throws IOException {
        m23532S(2);
        return this.f57369a.mo23459D();
    }
}
