package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9103m0<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo12655a(int i10, int i11, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo12656b(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: c */
    public abstract void mo12657c(B b10, int i10, T t9);

    /* JADX INFO: renamed from: d */
    public abstract void mo12658d(B b10, int i10, AbstractC9094i abstractC9094i);

    /* JADX INFO: renamed from: e */
    public abstract void mo12659e(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract C9105n0 mo12660f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract C9105n0 mo12661g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo12662h(T t9);

    /* JADX INFO: renamed from: i */
    public abstract int mo12663i(T t9);

    /* JADX INFO: renamed from: j */
    public abstract void mo12664j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract C9105n0 mo12665k(Object obj, Object obj2);

    /* JADX INFO: renamed from: l */
    public final boolean m12666l(int i10, C9098k c9098k, Object obj) throws IOException {
        int i11 = c9098k.f31797b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            c9098k.m12613v(0);
            mo12659e(i12, c9098k.f31796a.mo12551p(), obj);
            return true;
        }
        if (i13 == 1) {
            c9098k.m12613v(1);
            mo12656b(i12, c9098k.f31796a.mo12548m(), obj);
            return true;
        }
        if (i13 == 2) {
            mo12658d(obj, i12, c9098k.m12596e());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw C9053A.m12377c();
            }
            c9098k.m12613v(5);
            mo12655a(i12, c9098k.f31796a.mo12547l(), obj);
            return true;
        }
        C9105n0 c9105n0Mo12667m = mo12667m();
        int i14 = (i12 << 3) | 4;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c9098k.m12592a() != Integer.MAX_VALUE && m12666l(i15, c9098k, c9105n0Mo12667m)) {
        }
        if (i14 != c9098k.f31797b) {
            throw new C9053A("Protocol message end-group tag did not match expected tag.");
        }
        mo12657c(obj, i12, mo12670p(c9105n0Mo12667m));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public abstract C9105n0 mo12667m();

    /* JADX INFO: renamed from: n */
    public abstract void mo12668n(Object obj, B b10);

    /* JADX INFO: renamed from: o */
    public abstract void mo12669o(Object obj, T t9);

    /* JADX INFO: renamed from: p */
    public abstract C9105n0 mo12670p(Object obj);

    /* JADX INFO: renamed from: q */
    public abstract void mo12671q(T t9, InterfaceC9117t0 interfaceC9117t0) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo12672r(T t9, InterfaceC9117t0 interfaceC9117t0) throws IOException;
}
