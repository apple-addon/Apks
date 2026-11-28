package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class s extends p042bi.r {
    public static final int B(int r4, java.util.List r5) {
            if (r4 < 0) goto Le
            int r0 = p042bi.o.s(r5)
            if (r4 > r0) goto Le
            int r5 = p042bi.o.s(r5)
            int r5 = r5 - r4
            return r5
        Le:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Element index "
            java.lang.String r2 = " must be in range ["
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            ui.f r1 = new ui.f
            int r5 = p042bi.o.s(r5)
            r2 = 1
            r3 = 0
            r1.<init>(r3, r5, r2)
            r4.append(r1)
            java.lang.String r5 = "]."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public static final int C(int r4, java.util.List r5) {
            if (r4 < 0) goto Le
            int r0 = r5.size()
            if (r4 > r0) goto Le
            int r5 = r5.size()
            int r5 = r5 - r4
            return r5
        Le:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Position index "
            java.lang.String r2 = " must be in range ["
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            ui.f r1 = new ui.f
            int r5 = r5.size()
            r2 = 1
            r3 = 0
            r1.<init>(r3, r5, r2)
            r4.append(r1)
            java.lang.String r5 = "]."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public static void D(java.lang.Iterable r1, java.util.Collection r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L14
            java.util.Collection r1 = (java.util.Collection) r1
            r2.addAll(r1)
            return
        L14:
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()
            r2.add(r0)
            goto L18
        L26:
            return
    }

    public static void E(java.util.Collection r1, java.lang.Object[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r2 = p242la.C5335f0.d(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r1.addAll(r2)
            return
    }

    public static p042bi.J F(java.util.List r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.J r0 = new bi.J
            r0.<init>(r1)
            return r0
    }

    public static final java.util.Collection G(java.lang.Iterable r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lc
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
        Lc:
            java.util.List r1 = p042bi.v.M0(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    public static final boolean H(java.lang.Iterable r2, p308oi.l r3, boolean r4) {
            java.util.Iterator r2 = r2.iterator()
            r0 = 0
        L5:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r2.next()
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != r4) goto L5
            r2.remove()
            r0 = 1
            goto L5
        L20:
            return r0
    }

    public static final boolean I(java.util.List r6, p308oi.l r7, boolean r8) {
            boolean r0 = r6 instanceof java.util.RandomAccess
            if (r0 != 0) goto L2b
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>"
            kotlin.jvm.internal.l.e(r6, r0)
            boolean r0 = r6 instanceof p328pi.a
            if (r0 == 0) goto L19
            boolean r0 = r6 instanceof p328pi.b
            if (r0 == 0) goto L12
            goto L19
        L12:
            java.lang.String r7 = "kotlin.collections.MutableIterable"
            kotlin.jvm.internal.J.h(r6, r7)
            r6 = 0
            throw r6
        L19:
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.ClassCastException -> L20
            boolean r6 = H(r6, r7, r8)
            return r6
        L20:
            r6 = move-exception
            java.lang.Class<kotlin.jvm.internal.J> r7 = kotlin.jvm.internal.J.class
            java.lang.String r7 = r7.getName()
            kotlin.jvm.internal.l.k(r6, r7)
            throw r6
        L2b:
            int r0 = p042bi.o.s(r6)
            r1 = 0
            if (r0 < 0) goto L51
            r2 = r1
            r3 = r2
        L34:
            java.lang.Object r4 = r6.get(r2)
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != r8) goto L45
            goto L4c
        L45:
            if (r3 == r2) goto L4a
            r6.set(r3, r4)
        L4a:
            int r3 = r3 + 1
        L4c:
            if (r2 == r0) goto L52
            int r2 = r2 + 1
            goto L34
        L51:
            r3 = r1
        L52:
            int r7 = r6.size()
            if (r3 >= r7) goto L68
            int r7 = p042bi.o.s(r6)
            if (r3 > r7) goto L66
        L5e:
            r6.remove(r7)
            if (r7 == r3) goto L66
            int r7 = r7 + (-1)
            goto L5e
        L66:
            r6 = 1
            return r6
        L68:
            return r1
    }

    public static void J(java.lang.Iterable r1, p308oi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            H(r1, r2, r0)
            return
    }

    public static boolean K(java.util.List r1, p308oi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            boolean r1 = I(r1, r2, r0)
            return r1
    }

    public static java.lang.Object L(java.util.List r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Object r1 = r1.remove(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Object M(java.util.List r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L14
            int r0 = p042bi.o.s(r1)
            java.lang.Object r1 = r1.remove(r0)
            return r1
        L14:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Object N(java.util.AbstractList r1) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            int r0 = p042bi.o.s(r1)
            java.lang.Object r1 = r1.remove(r0)
            return r1
    }

    public static void O(java.util.List r2) {
            int r0 = r2.size()
            r1 = 1
            if (r0 <= r1) goto La
            java.util.Collections.sort(r2)
        La:
            return
    }

    public static void P(java.util.List r2, java.util.Comparator r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.size()
            r1 = 1
            if (r0 <= r1) goto L14
            java.util.Collections.sort(r2, r3)
        L14:
            return
    }
}
