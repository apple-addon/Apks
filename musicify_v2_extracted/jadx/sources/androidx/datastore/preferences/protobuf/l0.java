package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0<T, B> {
    public abstract void a(int i10, int i11, Object obj);

    public abstract void b(int i10, long j10, Object obj);

    public abstract void c(B b10, int i10, T t9);

    public abstract void d(B b10, int i10, AbstractC2835h abstractC2835h);

    public abstract void e(int i10, long j10, Object obj);

    public abstract m0 f(Object obj);

    public abstract m0 g(Object obj);

    public abstract int h(T t9);

    public abstract int i(T t9);

    public abstract void j(Object obj);

    public abstract m0 k(Object obj, Object obj2);

    public final boolean l(int i10, C2837j c2837j, Object obj) throws IOException {
        int i11 = c2837j.f30711b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            c2837j.w(0);
            e(i12, c2837j.f30710a.n(), obj);
            return true;
        }
        if (i13 == 1) {
            c2837j.w(1);
            b(i12, c2837j.f30710a.k(), obj);
            return true;
        }
        if (i13 == 2) {
            d(obj, i12, c2837j.e());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw C2852z.b();
            }
            c2837j.w(5);
            a(i12, c2837j.f30710a.j(), obj);
            return true;
        }
        m0 m0VarM = m();
        int i14 = (i12 << 3) | 4;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C2852z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c2837j.a() != Integer.MAX_VALUE && l(i15, c2837j, m0VarM)) {
        }
        if (i14 != c2837j.f30711b) {
            throw new C2852z("Protocol message end-group tag did not match expected tag.");
        }
        c(obj, i12, p(m0VarM));
        return true;
    }

    public abstract m0 m();

    public abstract void n(Object obj, B b10);

    public abstract void o(Object obj, T t9);

    public abstract m0 p(Object obj);

    public abstract void q(T t9, s0 s0Var) throws IOException;

    public abstract void r(T t9, s0 s0Var) throws IOException;
}
