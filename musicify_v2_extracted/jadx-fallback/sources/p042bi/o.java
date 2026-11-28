package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o extends Bd.c {
    public static <T> java.util.ArrayList<T> p(T... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L9
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            bi.k r1 = new bi.k
            r2 = 1
            r1.<init>(r3, r2)
            r0.<init>(r1)
            return r0
    }

    public static int q(java.util.ArrayList r4, java.lang.Comparable r5) {
            int r0 = r4.size()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r4, r1)
            int r1 = r4.size()
            x(r1, r0)
            int r0 = r0 + (-1)
            r1 = 0
        L13:
            if (r1 > r0) goto L2e
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r3 = com.apple.android.music.library3.librarypin.o.g(r3, r5)
            if (r3 >= 0) goto L28
            int r1 = r2 + 1
            goto L13
        L28:
            if (r3 <= 0) goto L2d
            int r0 = r2 + (-1)
            goto L13
        L2d:
            return r2
        L2e:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static p425ui.f r(java.util.Collection<?> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            ui.f r0 = new ui.f
            int r3 = r3.size()
            r1 = 1
            int r3 = r3 - r1
            r2 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static <T> int s(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.size()
            int r1 = r1 + (-1)
            return r1
    }

    public static <T> java.util.List<T> t(T... r1) {
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 <= 0) goto Ld
            java.util.List r1 = p242la.C5335f0.d(r1)
            return r1
        Ld:
            bi.x r1 = p042bi.x.f36258a
            return r1
    }

    public static <T> java.util.List<T> u(T r0) {
            if (r0 == 0) goto L7
            java.util.List r0 = Bd.c.l(r0)
            return r0
        L7:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public static java.util.ArrayList v(java.lang.Object... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L9
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            bi.k r1 = new bi.k
            r2 = 1
            r1.<init>(r3, r2)
            r0.<init>(r1)
            return r0
    }

    public static final <T> java.util.List<T> w(java.util.List<? extends T> r2) {
            int r0 = r2.size()
            if (r0 == 0) goto L14
            r1 = 1
            if (r0 == r1) goto La
            return r2
        La:
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L14:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    public static final void x(int r4, int r5) {
            java.lang.String r0 = ")."
            if (r5 < 0) goto L15
            if (r5 > r4) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "toIndex ("
            java.lang.String r3 = ") is greater than size ("
            java.lang.String r4 = B3.b.a(r2, r5, r3, r4, r0)
            r1.<init>(r4)
            throw r1
        L15:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "fromIndex (0) is greater than toIndex ("
            java.lang.String r5 = J3.C1358q.d(r5, r1, r0)
            r4.<init>(r5)
            throw r4
    }

    public static void y() {
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Count overflow has happened."
            r0.<init>(r1)
            throw r0
    }

    public static void z() {
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Index overflow has happened."
            r0.<init>(r1)
            throw r0
    }
}
