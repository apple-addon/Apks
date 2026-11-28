package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8939l0<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo11979a(int i10, int i11, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo11980b(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: c */
    public abstract void mo11981c(B b10, int i10, T t9);

    /* JADX INFO: renamed from: d */
    public abstract void mo11982d(B b10, int i10, AbstractC8930h abstractC8930h);

    /* JADX INFO: renamed from: e */
    public abstract void mo11983e(int i10, long j10, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract C8941m0 mo11984f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract C8941m0 mo11985g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo11986h(T t9);

    /* JADX INFO: renamed from: i */
    public abstract int mo11987i(T t9);

    /* JADX INFO: renamed from: j */
    public abstract void mo11988j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract C8941m0 mo11989k(Object obj, Object obj2);

    /* JADX INFO: renamed from: l */
    public final boolean m11990l(int i10, C8934j c8934j, Object obj) throws IOException {
        int i11 = c8934j.f31167b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            c8934j.m11933w(0);
            mo11983e(i12, c8934j.f31166a.mo11869n(), obj);
            return true;
        }
        if (i13 == 1) {
            c8934j.m11933w(1);
            mo11980b(i12, c8934j.f31166a.mo11866k(), obj);
            return true;
        }
        if (i13 == 2) {
            mo11982d(obj, i12, c8934j.m11915e());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw C8960z.m12086b();
            }
            c8934j.m11933w(5);
            mo11979a(i12, c8934j.f31166a.mo11865j(), obj);
            return true;
        }
        C8941m0 c8941m0Mo11991m = mo11991m();
        int i14 = (i12 << 3) | 4;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C8960z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c8934j.m11911a() != Integer.MAX_VALUE && m11990l(i15, c8934j, c8941m0Mo11991m)) {
        }
        if (i14 != c8934j.f31167b) {
            throw new C8960z("Protocol message end-group tag did not match expected tag.");
        }
        mo11981c(obj, i12, mo11994p(c8941m0Mo11991m));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public abstract C8941m0 mo11991m();

    /* JADX INFO: renamed from: n */
    public abstract void mo11992n(Object obj, B b10);

    /* JADX INFO: renamed from: o */
    public abstract void mo11993o(Object obj, T t9);

    /* JADX INFO: renamed from: p */
    public abstract C8941m0 mo11994p(Object obj);

    /* JADX INFO: renamed from: q */
    public abstract void mo11995q(T t9, InterfaceC8953s0 interfaceC8953s0) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo11996r(T t9, InterfaceC8953s0 interfaceC8953s0) throws IOException;
}
