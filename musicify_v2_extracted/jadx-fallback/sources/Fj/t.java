package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class t extends Fj.p {
    public static <T> Fj.i<T> A(Fj.i<? extends T> r1, int r2) {
            if (r2 < 0) goto L16
            if (r2 != 0) goto L5
            return r1
        L5:
            boolean r0 = r1 instanceof Fj.c
            if (r0 == 0) goto L10
            Fj.c r1 = (Fj.c) r1
            Fj.i r1 = r1.a(r2)
            return r1
        L10:
            Fj.b r0 = new Fj.b
            r0.<init>(r1, r2)
            return r0
        L16:
            java.lang.String r1 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = J3.C1358q.d(r2, r1, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static <T> T B(Fj.i<? extends T> r5, int r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 46
            java.lang.String r1 = "Sequence doesn't contain element at index "
            if (r6 < 0) goto L36
            java.util.Iterator r5 = r5.iterator()
            r2 = 0
        L10:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r5.next()
            int r4 = r2 + 1
            if (r6 != r2) goto L1f
            return r3
        L1f:
            r2 = r4
            goto L10
        L21:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r6)
            r2.append(r0)
            java.lang.String r6 = r2.toString()
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r6)
            r2.append(r0)
            java.lang.String r6 = r2.toString()
            r5.<init>(r6)
            throw r5
    }

    public static Fj.e C(Fj.i r2, p308oi.l r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.l.g(r3, r0)
            Fj.e r0 = new Fj.e
            r1 = 0
            r0.<init>(r2, r1, r3)
            return r0
    }

    public static <T> T D(Fj.i<? extends T> r1) {
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.next()
            return r1
        Lf:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Sequence is empty."
            r1.<init>(r0)
            throw r1
    }

    public static <T> T E(Fj.i<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 != 0) goto L11
            r1 = 0
            return r1
        L11:
            java.lang.Object r1 = r1.next()
            return r1
    }

    public static java.lang.String F(Fj.i r4, java.lang.String r5, com.apple.android.music.data.emoji.db.dao.d r6, int r7) {
            r0 = r7 & 1
            if (r0 == 0) goto L6
            java.lang.String r5 = ", "
        L6:
            r7 = r7 & 32
            if (r7 == 0) goto Lb
            r6 = 0
        Lb:
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r4, r7)
            java.lang.String r7 = "separator"
            kotlin.jvm.internal.l.g(r5, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = ""
            r7.append(r0)
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        L24:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r4.next()
            r3 = 1
            int r1 = r1 + r3
            if (r1 <= r3) goto L35
            r7.append(r5)
        L35:
            Gj.r.b(r7, r2, r6)
            goto L24
        L39:
            r7.append(r0)
            java.lang.String r4 = r7.toString()
            return r4
    }

    public static <T> T G(Fj.i<? extends T> r2) {
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
        Le:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r0 = r2.next()
            goto Le
        L19:
            return r0
        L1a:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = "Sequence is empty."
            r2.<init>(r0)
            throw r2
    }

    public static Fj.x H(Fj.i r1, p308oi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.l.g(r2, r0)
            Fj.x r0 = new Fj.x
            r0.<init>(r1, r2)
            return r0
    }

    public static Fj.e I(Fj.i r1, p308oi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Fj.x r0 = new Fj.x
            r0.<init>(r1, r2)
            Fj.q r1 = new Fj.q
            r2 = 0
            r1.<init>(r2)
            Fj.e r1 = C(r0, r1)
            return r1
    }

    public static Fj.f J(Fj.i r2, Fj.i r3) {
            r0 = 2
            Fj.i[] r0 = new Fj.i[r0]
            r1 = 0
            r0[r1] = r2
            r2 = 1
            r0[r2] = r3
            Fj.i r3 = p042bi.n.L(r0)
            Ec.a r0 = new Ec.a
            r0.<init>(r2)
            Fj.f r2 = Fj.p.v(r3, r0)
            return r2
    }

    public static Fj.f K(Fj.i r3, java.lang.Object r4) {
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            Fj.i r4 = p042bi.n.L(r4)
            r1 = 2
            Fj.i[] r1 = new Fj.i[r1]
            r2 = 0
            r1[r2] = r3
            r1[r0] = r4
            Fj.i r3 = p042bi.n.L(r1)
            Ec.a r4 = new Ec.a
            r4.<init>(r0)
            Fj.f r3 = Fj.p.v(r3, r4)
            return r3
    }

    public static <T> Fj.i<T> L(Fj.i<? extends T> r1, int r2) {
            if (r2 < 0) goto L18
            if (r2 != 0) goto L7
            Fj.d r1 = Fj.d.f4468a
            return r1
        L7:
            boolean r0 = r1 instanceof Fj.c
            if (r0 == 0) goto L12
            Fj.c r1 = (Fj.c) r1
            Fj.i r1 = r1.b(r2)
            return r1
        L12:
            Fj.v r0 = new Fj.v
            r0.<init>(r1, r2)
            return r0
        L18:
            java.lang.String r1 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = J3.C1358q.d(r2, r1, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static <T> java.util.List<T> M(Fj.i<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L12
            bi.x r2 = p042bi.x.f36258a
            return r2
        L12:
            java.lang.Object r0 = r2.next()
            boolean r1 = r2.hasNext()
            if (r1 != 0) goto L21
            java.util.List r2 = Bd.c.l(r0)
            return r2
        L21:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto L29
        L37:
            return r1
    }

    public static <T> java.util.Set<T> N(Fj.i<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L12
            bi.z r2 = p042bi.z.f36260a
            return r2
        L12:
            java.lang.Object r0 = r2.next()
            boolean r1 = r2.hasNext()
            if (r1 != 0) goto L21
            java.util.Set r2 = G.b.m(r0)
            return r2
        L21:
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r1.add(r0)
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto L29
        L37:
            return r1
    }

    public static <T> boolean y(Fj.i<? extends T> r3, T r4) {
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
            r1 = r0
        L6:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r3.next()
            if (r1 < 0) goto L1c
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L19
            goto L22
        L19:
            int r1 = r1 + 1
            goto L6
        L1c:
            p042bi.o.z()
            r3 = 0
            throw r3
        L21:
            r1 = -1
        L22:
            if (r1 < 0) goto L26
            r3 = 1
            return r3
        L26:
            return r0
    }

    public static <T> int z(Fj.i<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
            r0 = 0
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1d
            r2.next()
            int r0 = r0 + 1
            if (r0 < 0) goto L18
            goto La
        L18:
            p042bi.o.y()
            r2 = 0
            throw r2
        L1d:
            return r0
    }
}
