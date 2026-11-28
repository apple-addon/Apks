package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9098k {

    /* JADX INFO: renamed from: a */
    public final AbstractC9096j f31796a;

    /* JADX INFO: renamed from: b */
    public int f31797b;

    /* JADX INFO: renamed from: c */
    public int f31798c;

    /* JADX INFO: renamed from: d */
    public int f31799d = 0;

    public C9098k(AbstractC9096j abstractC9096j) {
        C9123z.m12764a(abstractC9096j, "input");
        this.f31796a = abstractC9096j;
        abstractC9096j.f31761d = this;
    }

    /* JADX INFO: renamed from: x */
    public static void m12590x(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw C9053A.m12380f();
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m12591y(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw C9053A.m12380f();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m12592a() throws IOException {
        int i10 = this.f31799d;
        if (i10 != 0) {
            this.f31797b = i10;
            this.f31799d = 0;
        } else {
            this.f31797b = this.f31796a.mo12558w();
        }
        int i11 = this.f31797b;
        return (i11 == 0 || i11 == this.f31798c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m12593b(T t9, InterfaceC9091g0<T> interfaceC9091g0, C9108p c9108p) throws IOException {
        int i10 = this.f31798c;
        this.f31798c = ((this.f31797b >>> 3) << 3) | 4;
        try {
            interfaceC9091g0.mo12446e(t9, this, c9108p);
            if (this.f31797b != this.f31798c) {
                throw C9053A.m12380f();
            }
            this.f31798c = i10;
        } catch (Throwable th2) {
            this.f31798c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T> void m12594c(T t9, InterfaceC9091g0<T> interfaceC9091g0, C9108p c9108p) throws IOException {
        AbstractC9096j abstractC9096j = this.f31796a;
        int iMo12559x = abstractC9096j.mo12559x();
        if (abstractC9096j.f31758a >= abstractC9096j.f31759b) {
            throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo12542g = abstractC9096j.mo12542g(iMo12559x);
        abstractC9096j.f31758a++;
        interfaceC9091g0.mo12446e(t9, this, c9108p);
        abstractC9096j.mo12538a(0);
        abstractC9096j.f31758a--;
        abstractC9096j.mo12541f(iMo12542g);
    }

    /* JADX INFO: renamed from: d */
    public final void m12595d(List<Boolean> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9088f;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC9096j.mo12543h()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Boolean.valueOf(abstractC9096j.mo12543h()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9088f c9088f = (C9088f) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9088f.m12490e(abstractC9096j.mo12543h());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9088f.m12490e(abstractC9096j.mo12543h());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC9094i m12596e() throws IOException {
        m12613v(2);
        return this.f31796a.mo12544i();
    }

    /* JADX INFO: renamed from: f */
    public final void m12597f(List<AbstractC9094i> list) throws IOException {
        int iMo12558w;
        if ((this.f31797b & 7) != 2) {
            throw C9053A.m12377c();
        }
        do {
            list.add(m12596e());
            AbstractC9096j abstractC9096j = this.f31796a;
            if (abstractC9096j.mo12540e()) {
                return;
            } else {
                iMo12558w = abstractC9096j.mo12558w();
            }
        } while (iMo12558w == this.f31797b);
        this.f31799d = iMo12558w;
    }

    /* JADX INFO: renamed from: g */
    public final void m12598g(List<Double> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9104n;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC9096j.mo12545j()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12559x = abstractC9096j.mo12559x();
            m12591y(iMo12559x);
            int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
            do {
                list.add(Double.valueOf(abstractC9096j.mo12545j()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            return;
        }
        C9104n c9104n = (C9104n) list;
        int i11 = this.f31797b & 7;
        if (i11 == 1) {
            do {
                c9104n.m12673e(abstractC9096j.mo12545j());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12559x2 = abstractC9096j.mo12559x();
        m12591y(iMo12559x2);
        int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
        do {
            c9104n.m12673e(abstractC9096j.mo12545j());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
    }

    /* JADX INFO: renamed from: h */
    public final void m12599h(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12546k()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12546k()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9122y.m12761e(abstractC9096j.mo12546k());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9122y.m12761e(abstractC9096j.mo12546k());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: i */
    public final void m12600i(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 2) {
                int iMo12559x = abstractC9096j.mo12559x();
                m12590x(iMo12559x);
                int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12547l()));
                } while (abstractC9096j.mo12539d() < iMo12539d);
                return;
            }
            if (i10 != 5) {
                throw C9053A.m12377c();
            }
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12547l()));
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w = abstractC9096j.mo12558w();
                }
            } while (iMo12558w == this.f31797b);
            this.f31799d = iMo12558w;
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 2) {
            int iMo12559x2 = abstractC9096j.mo12559x();
            m12590x(iMo12559x2);
            int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
            do {
                c9122y.m12761e(abstractC9096j.mo12547l());
            } while (abstractC9096j.mo12539d() < iMo12539d2);
            return;
        }
        if (i11 != 5) {
            throw C9053A.m12377c();
        }
        do {
            c9122y.m12761e(abstractC9096j.mo12547l());
            if (abstractC9096j.mo12540e()) {
                return;
            } else {
                iMo12558w2 = abstractC9096j.mo12558w();
            }
        } while (iMo12558w2 == this.f31797b);
        this.f31799d = iMo12558w2;
    }

    /* JADX INFO: renamed from: j */
    public final void m12601j(List<Long> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9061I;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC9096j.mo12548m()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12559x = abstractC9096j.mo12559x();
            m12591y(iMo12559x);
            int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
            do {
                list.add(Long.valueOf(abstractC9096j.mo12548m()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            return;
        }
        C9061I c9061i = (C9061I) list;
        int i11 = this.f31797b & 7;
        if (i11 == 1) {
            do {
                c9061i.m12391e(abstractC9096j.mo12548m());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12559x2 = abstractC9096j.mo12559x();
        m12591y(iMo12559x2);
        int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
        do {
            c9061i.m12391e(abstractC9096j.mo12548m());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
    }

    /* JADX INFO: renamed from: k */
    public final void m12602k(List<Float> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9119v;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 2) {
                int iMo12559x = abstractC9096j.mo12559x();
                m12590x(iMo12559x);
                int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
                do {
                    list.add(Float.valueOf(abstractC9096j.mo12549n()));
                } while (abstractC9096j.mo12539d() < iMo12539d);
                return;
            }
            if (i10 != 5) {
                throw C9053A.m12377c();
            }
            do {
                list.add(Float.valueOf(abstractC9096j.mo12549n()));
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w = abstractC9096j.mo12558w();
                }
            } while (iMo12558w == this.f31797b);
            this.f31799d = iMo12558w;
            return;
        }
        C9119v c9119v = (C9119v) list;
        int i11 = this.f31797b & 7;
        if (i11 == 2) {
            int iMo12559x2 = abstractC9096j.mo12559x();
            m12590x(iMo12559x2);
            int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
            do {
                c9119v.m12746e(abstractC9096j.mo12549n());
            } while (abstractC9096j.mo12539d() < iMo12539d2);
            return;
        }
        if (i11 != 5) {
            throw C9053A.m12377c();
        }
        do {
            c9119v.m12746e(abstractC9096j.mo12549n());
            if (abstractC9096j.mo12540e()) {
                return;
            } else {
                iMo12558w2 = abstractC9096j.mo12558w();
            }
        } while (iMo12558w2 == this.f31797b);
        this.f31799d = iMo12558w2;
    }

    /* JADX INFO: renamed from: l */
    public final void m12603l(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12550o()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12550o()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9122y.m12761e(abstractC9096j.mo12550o());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9122y.m12761e(abstractC9096j.mo12550o());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: m */
    public final void m12604m(List<Long> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9061I;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC9096j.mo12551p()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Long.valueOf(abstractC9096j.mo12551p()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9061I c9061i = (C9061I) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9061i.m12391e(abstractC9096j.mo12551p());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9061i.m12391e(abstractC9096j.mo12551p());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: n */
    public final void m12605n(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 2) {
                int iMo12559x = abstractC9096j.mo12559x();
                m12590x(iMo12559x);
                int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12552q()));
                } while (abstractC9096j.mo12539d() < iMo12539d);
                return;
            }
            if (i10 != 5) {
                throw C9053A.m12377c();
            }
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12552q()));
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w = abstractC9096j.mo12558w();
                }
            } while (iMo12558w == this.f31797b);
            this.f31799d = iMo12558w;
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 2) {
            int iMo12559x2 = abstractC9096j.mo12559x();
            m12590x(iMo12559x2);
            int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
            do {
                c9122y.m12761e(abstractC9096j.mo12552q());
            } while (abstractC9096j.mo12539d() < iMo12539d2);
            return;
        }
        if (i11 != 5) {
            throw C9053A.m12377c();
        }
        do {
            c9122y.m12761e(abstractC9096j.mo12552q());
            if (abstractC9096j.mo12540e()) {
                return;
            } else {
                iMo12558w2 = abstractC9096j.mo12558w();
            }
        } while (iMo12558w2 == this.f31797b);
        this.f31799d = iMo12558w2;
    }

    /* JADX INFO: renamed from: o */
    public final void m12606o(List<Long> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9061I;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC9096j.mo12553r()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12559x = abstractC9096j.mo12559x();
            m12591y(iMo12559x);
            int iMo12539d = abstractC9096j.mo12539d() + iMo12559x;
            do {
                list.add(Long.valueOf(abstractC9096j.mo12553r()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            return;
        }
        C9061I c9061i = (C9061I) list;
        int i11 = this.f31797b & 7;
        if (i11 == 1) {
            do {
                c9061i.m12391e(abstractC9096j.mo12553r());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12559x2 = abstractC9096j.mo12559x();
        m12591y(iMo12559x2);
        int iMo12539d2 = abstractC9096j.mo12539d() + iMo12559x2;
        do {
            c9061i.m12391e(abstractC9096j.mo12553r());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
    }

    /* JADX INFO: renamed from: p */
    public final void m12607p(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12554s()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12554s()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9122y.m12761e(abstractC9096j.mo12554s());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9122y.m12761e(abstractC9096j.mo12554s());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: q */
    public final void m12608q(List<Long> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9061I;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC9096j.mo12555t()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Long.valueOf(abstractC9096j.mo12555t()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9061I c9061i = (C9061I) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9061i.m12391e(abstractC9096j.mo12555t());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9061i.m12391e(abstractC9096j.mo12555t());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: r */
    public final void m12609r(List<String> list, boolean z10) throws IOException {
        String strMo12556u;
        int iMo12558w;
        int iMo12558w2;
        if ((this.f31797b & 7) != 2) {
            throw C9053A.m12377c();
        }
        boolean z11 = list instanceof InterfaceC9057E;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (z11 && !z10) {
            InterfaceC9057E interfaceC9057E = (InterfaceC9057E) list;
            do {
                m12596e();
                interfaceC9057E.m12387z();
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        do {
            if (z10) {
                m12613v(2);
                strMo12556u = abstractC9096j.mo12557v();
            } else {
                m12613v(2);
                strMo12556u = abstractC9096j.mo12556u();
            }
            list.add(strMo12556u);
            if (abstractC9096j.mo12540e()) {
                return;
            } else {
                iMo12558w = abstractC9096j.mo12558w();
            }
        } while (iMo12558w == this.f31797b);
        this.f31799d = iMo12558w;
    }

    /* JADX INFO: renamed from: s */
    public final void m12610s(List<Integer> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9122y;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC9096j.mo12559x()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Integer.valueOf(abstractC9096j.mo12559x()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9122y c9122y = (C9122y) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9122y.m12761e(abstractC9096j.mo12559x());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9122y.m12761e(abstractC9096j.mo12559x());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: t */
    public final void m12611t(List<Long> list) throws IOException {
        int iMo12558w;
        int iMo12558w2;
        boolean z10 = list instanceof C9061I;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (!z10) {
            int i10 = this.f31797b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC9096j.mo12560y()));
                    if (abstractC9096j.mo12540e()) {
                        return;
                    } else {
                        iMo12558w = abstractC9096j.mo12558w();
                    }
                } while (iMo12558w == this.f31797b);
                this.f31799d = iMo12558w;
                return;
            }
            if (i10 != 2) {
                throw C9053A.m12377c();
            }
            int iMo12539d = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
            do {
                list.add(Long.valueOf(abstractC9096j.mo12560y()));
            } while (abstractC9096j.mo12539d() < iMo12539d);
            m12612u(iMo12539d);
            return;
        }
        C9061I c9061i = (C9061I) list;
        int i11 = this.f31797b & 7;
        if (i11 == 0) {
            do {
                c9061i.m12391e(abstractC9096j.mo12560y());
                if (abstractC9096j.mo12540e()) {
                    return;
                } else {
                    iMo12558w2 = abstractC9096j.mo12558w();
                }
            } while (iMo12558w2 == this.f31797b);
            this.f31799d = iMo12558w2;
            return;
        }
        if (i11 != 2) {
            throw C9053A.m12377c();
        }
        int iMo12539d2 = abstractC9096j.mo12539d() + abstractC9096j.mo12559x();
        do {
            c9061i.m12391e(abstractC9096j.mo12560y());
        } while (abstractC9096j.mo12539d() < iMo12539d2);
        m12612u(iMo12539d2);
    }

    /* JADX INFO: renamed from: u */
    public final void m12612u(int i10) throws IOException {
        if (this.f31796a.mo12539d() != i10) {
            throw C9053A.m12381g();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m12613v(int i10) throws IOException {
        if ((this.f31797b & 7) != i10) {
            throw C9053A.m12377c();
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m12614w() throws IOException {
        int i10;
        AbstractC9096j abstractC9096j = this.f31796a;
        if (abstractC9096j.mo12540e() || (i10 = this.f31797b) == this.f31798c) {
            return false;
        }
        return abstractC9096j.mo12561z(i10);
    }
}
