package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v extends p042bi.s {
    public static <T> T A0(java.lang.Iterable<? extends T> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L1a
            java.util.List r3 = (java.util.List) r3
            int r0 = r3.size()
            r2 = 1
            if (r0 != r2) goto L19
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            return r3
        L19:
            return r1
        L1a:
            java.util.Iterator r3 = r3.iterator()
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto L25
            return r1
        L25:
            java.lang.Object r0 = r3.next()
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L30
            return r1
        L30:
            return r0
    }

    public static <T> T B0(java.util.List<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.size()
            r1 = 1
            if (r0 != r1) goto L12
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            return r2
        L12:
            r2 = 0
            return r2
    }

    public static <T> java.util.List<T> C0(java.util.List<? extends T> r1, p425ui.f r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "indices"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            bi.x r1 = p042bi.x.f36258a
            return r1
        L13:
            int r0 = r2.f76977b
            int r0 = r0 + 1
            int r2 = r2.f76976a
            java.util.List r1 = r1.subList(r2, r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = M0(r1)
            return r1
    }

    public static <T extends java.lang.Comparable<? super T>> java.util.List<T> D0(java.lang.Iterable<? extends T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r1 = r4 instanceof java.util.Collection
            if (r1 == 0) goto L30
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r1.size()
            r3 = 1
            if (r2 > r3) goto L18
            java.util.List r4 = M0(r4)
            return r4
        L18:
            r4 = 0
            java.lang.Comparable[] r4 = new java.lang.Comparable[r4]
            java.lang.Object[] r4 = r1.toArray(r4)
            r1 = r4
            java.lang.Comparable[] r1 = (java.lang.Comparable[]) r1
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 <= r3) goto L2b
            java.util.Arrays.sort(r1)
        L2b:
            java.util.List r4 = p242la.C5335f0.d(r4)
            return r4
        L30:
            java.util.List r4 = P0(r4)
            p042bi.s.O(r4)
            return r4
    }

    public static <T> java.util.List<T> E0(java.lang.Iterable<? extends T> r3, java.util.Comparator<? super T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L27
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r1 = r0.size()
            r2 = 1
            if (r1 > r2) goto L18
            java.util.List r3 = M0(r3)
            return r3
        L18:
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            p242la.C5335f0.H(r3, r4)
            java.util.List r3 = p242la.C5335f0.d(r3)
            return r3
        L27:
            java.util.List r3 = P0(r3)
            p042bi.s.P(r3, r4)
            return r3
    }

    public static <T> java.util.Set<T> F0(java.lang.Iterable<? extends T> r1, java.lang.Iterable<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set r1 = Q0(r1)
            java.util.Collection r2 = p042bi.s.G(r2)
            r1.removeAll(r2)
            return r1
    }

    public static <T> java.util.List<T> G0(java.lang.Iterable<? extends T> r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 < 0) goto L49
            if (r5 != 0) goto Lc
            bi.x r4 = p042bi.x.f36258a
            return r4
        Lc:
            boolean r0 = r4 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L2a
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            if (r5 < r0) goto L1f
            java.util.List r4 = M0(r4)
            return r4
        L1f:
            if (r5 != r1) goto L2a
            java.lang.Object r4 = a0(r4)
            java.util.List r4 = Bd.c.l(r4)
            return r4
        L2a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
            r2 = 0
        L34:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r4.next()
            r0.add(r3)
            int r2 = r2 + r1
            if (r2 != r5) goto L34
        L44:
            java.util.List r4 = p042bi.o.w(r0)
            return r4
        L49:
            java.lang.String r4 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r4 = J3.C1358q.d(r5, r4, r0)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static java.util.List H0(int r3, java.util.List r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r3 < 0) goto L50
            if (r3 != 0) goto Lc
            bi.x r3 = p042bi.x.f36258a
            return r3
        Lc:
            int r0 = r4.size()
            if (r3 < r0) goto L19
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r3 = M0(r4)
            return r3
        L19:
            r1 = 1
            if (r3 != r1) goto L25
            java.lang.Object r3 = l0(r4)
            java.util.List r3 = Bd.c.l(r3)
            return r3
        L25:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            boolean r2 = r4 instanceof java.util.RandomAccess
            if (r2 == 0) goto L3c
            int r3 = r0 - r3
        L30:
            if (r3 >= r0) goto L4f
            java.lang.Object r2 = r4.get(r3)
            r1.add(r2)
            int r3 = r3 + 1
            goto L30
        L3c:
            int r0 = r0 - r3
            java.util.ListIterator r3 = r4.listIterator(r0)
        L41:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r3.next()
            r1.add(r4)
            goto L41
        L4f:
            return r1
        L50:
            java.lang.String r4 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r3 = J3.C1358q.d(r3, r4, r0)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static boolean[] I0(java.util.Collection<java.lang.Boolean> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.size()
            boolean[] r0 = new boolean[r0]
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        L10:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r4.next()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            int r3 = r1 + 1
            r0[r1] = r2
            r1 = r3
            goto L10
        L26:
            return r0
    }

    public static void J0(java.lang.Iterable r1, java.util.AbstractCollection r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r1.next()
            r2.add(r0)
            goto L9
        L17:
            return
    }

    public static float[] K0(java.util.Collection<java.lang.Float> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.size()
            float[] r0 = new float[r0]
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        L10:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r4.next()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = r1 + 1
            r0[r1] = r2
            r1 = r3
            goto L10
        L26:
            return r0
    }

    public static int[] L0(java.util.Collection<java.lang.Integer> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.size()
            int[] r0 = new int[r0]
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        L10:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r4.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r3 = r1 + 1
            r0[r1] = r2
            r1 = r3
            goto L10
        L26:
            return r0
    }

    public static <T> java.util.List<T> M0(java.lang.Iterable<? extends T> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L36
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r1 = r0.size()
            if (r1 == 0) goto L33
            r2 = 1
            if (r1 == r2) goto L1a
            java.util.ArrayList r3 = O0(r0)
            return r3
        L1a:
            boolean r1 = r3 instanceof java.util.List
            if (r1 == 0) goto L26
            java.util.List r3 = (java.util.List) r3
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            goto L2e
        L26:
            java.util.Iterator r3 = r0.iterator()
            java.lang.Object r3 = r3.next()
        L2e:
            java.util.List r3 = Bd.c.l(r3)
            return r3
        L33:
            bi.x r3 = p042bi.x.f36258a
            return r3
        L36:
            java.util.List r3 = P0(r3)
            java.util.List r3 = p042bi.o.w(r3)
            return r3
    }

    public static long[] N0(java.util.Collection<java.lang.Long> r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.size()
            long[] r0 = new long[r0]
            java.util.Iterator r5 = r5.iterator()
            r1 = 0
        L10:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r5.next()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            int r4 = r1 + 1
            r0[r1] = r2
            r1 = r4
            goto L10
        L26:
            return r0
    }

    public static java.util.ArrayList O0(java.util.Collection r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            return r0
    }

    public static <T> java.util.List<T> P0(java.lang.Iterable<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L10
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = O0(r1)
            return r1
        L10:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            J0(r1, r0)
            return r0
    }

    public static p042bi.u Q(java.lang.Iterable r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.u r0 = new bi.u
            r0.<init>(r1)
            return r0
    }

    public static <T> java.util.Set<T> Q0(java.lang.Iterable<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L11
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            java.util.Collection r1 = (java.util.Collection) r1
            r0.<init>(r1)
            return r0
        L11:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            J0(r1, r0)
            return r0
    }

    public static double R(java.util.ArrayList r5) {
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
            r2 = 0
        L7:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r5.next()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            double r3 = (double) r3
            double r0 = r0 + r3
            int r2 = r2 + 1
            if (r2 < 0) goto L1e
            goto L7
        L1e:
            p042bi.o.y()
            r5 = 0
            throw r5
        L23:
            if (r2 != 0) goto L28
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            return r0
        L28:
            double r2 = (double) r2
            double r0 = r0 / r2
            return r0
    }

    public static <T> java.util.Set<T> R0(java.lang.Iterable<? extends T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof java.util.Collection
            bi.z r1 = p042bi.z.f36260a
            r2 = 1
            if (r0 == 0) goto L41
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            int r3 = r0.size()
            if (r3 == 0) goto L5f
            if (r3 == r2) goto L28
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            int r0 = r0.size()
            int r0 = p042bi.G.n(r0)
            r1.<init>(r0)
            J0(r4, r1)
            return r1
        L28:
            boolean r1 = r4 instanceof java.util.List
            if (r1 == 0) goto L34
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            goto L3c
        L34:
            java.util.Iterator r4 = r0.iterator()
            java.lang.Object r4 = r4.next()
        L3c:
            java.util.Set r4 = G.b.m(r4)
            return r4
        L41:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            J0(r4, r0)
            int r4 = r0.size()
            if (r4 == 0) goto L5f
            if (r4 == r2) goto L52
            return r0
        L52:
            java.util.Iterator r4 = r0.iterator()
            java.lang.Object r4 = r4.next()
            java.util.Set r4 = G.b.m(r4)
            return r4
        L5f:
            return r1
    }

    public static java.util.ArrayList S(java.lang.Iterable r8, int r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            E.a.c(r9, r9)
            boolean r0 = r8 instanceof java.util.RandomAccess
            if (r0 == 0) goto L4b
            boolean r0 = r8 instanceof java.util.List
            if (r0 == 0) goto L4b
            java.util.List r8 = (java.util.List) r8
            int r0 = r8.size()
            int r1 = r0 / r9
            int r2 = r0 % r9
            r3 = 0
            if (r2 != 0) goto L1f
            r2 = r3
            goto L20
        L1f:
            r2 = 1
        L20:
            int r1 = r1 + r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r1 = r3
        L27:
            if (r1 < 0) goto L4a
            if (r1 >= r0) goto L4a
            int r4 = r0 - r1
            if (r9 <= r4) goto L30
            goto L31
        L30:
            r4 = r9
        L31:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r4)
            r6 = r3
        L37:
            if (r6 >= r4) goto L45
            int r7 = r6 + r1
            java.lang.Object r7 = r8.get(r7)
            r5.add(r7)
            int r6 = r6 + 1
            goto L37
        L45:
            r2.add(r5)
            int r1 = r1 + r9
            goto L27
        L4a:
            return r2
        L4b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
            java.lang.String r1 = "iterator"
            kotlin.jvm.internal.l.g(r8, r1)
            boolean r1 = r8.hasNext()
            if (r1 != 0) goto L62
            bi.w r8 = p042bi.w.f36257a
            goto L6c
        L62:
            bi.M r1 = new bi.M
            r2 = 0
            r1.<init>(r9, r9, r8, r2)
            Fj.j r8 = com.apple.android.music.library3.librarypin.q.l(r1)
        L6c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = r8.next()
            java.util.List r9 = (java.util.List) r9
            r0.add(r9)
            goto L6c
        L7c:
            return r0
    }

    public static java.util.Set S0(java.util.Set r1, java.util.Set r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set r1 = Q0(r1)
            p042bi.s.D(r2, r1)
            return r1
    }

    public static <T> boolean T(java.lang.Iterable<? extends T> r3, T r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L10
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.contains(r4)
            return r3
        L10:
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L1c
            java.util.List r3 = (java.util.List) r3
            int r3 = r3.indexOf(r4)
            goto L3e
        L1c:
            java.util.Iterator r3 = r3.iterator()
            r0 = r1
        L21:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r3.next()
            if (r0 < 0) goto L38
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L35
            r3 = r0
            goto L3e
        L35:
            int r0 = r0 + 1
            goto L21
        L38:
            p042bi.o.z()
            r3 = 0
            throw r3
        L3d:
            r3 = -1
        L3e:
            if (r3 < 0) goto L42
            r3 = 1
            return r3
        L42:
            return r1
    }

    public static p042bi.B T0(java.lang.Iterable r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            bi.B r0 = new bi.B
            Fj.m r1 = new Fj.m
            r2 = 6
            r1.<init>(r3, r2)
            r3 = 0
            r0.<init>(r1, r3)
            return r0
    }

    public static <T> java.util.List<T> U(java.lang.Iterable<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Set r1 = Q0(r1)
            java.util.List r1 = M0(r1)
            return r1
    }

    public static java.util.ArrayList U0(java.lang.Iterable r4, java.lang.Iterable r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Iterator r0 = r4.iterator()
            java.util.Iterator r1 = r5.iterator()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r4 = p042bi.p.A(r4, r3)
            int r5 = p042bi.p.A(r5, r3)
            int r4 = java.lang.Math.min(r4, r5)
            r2.<init>(r4)
        L25:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L42
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L42
            java.lang.Object r4 = r0.next()
            java.lang.Object r5 = r1.next()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r4, r5)
            r2.add(r3)
            goto L25
        L42:
            return r2
    }

    public static <T> java.util.List<T> V(java.lang.Iterable<? extends T> r3, int r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 < 0) goto L81
            if (r4 != 0) goto Le
            java.util.List r3 = M0(r3)
            return r3
        Le:
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L5f
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            int r0 = r0 - r4
            if (r0 > 0) goto L1f
            bi.x r3 = p042bi.x.f36258a
            return r3
        L1f:
            r1 = 1
            if (r0 != r1) goto L2b
            java.lang.Object r3 = k0(r3)
            java.util.List r3 = Bd.c.l(r3)
            return r3
        L2b:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto L64
            boolean r0 = r3 instanceof java.util.RandomAccess
            if (r0 == 0) goto L4a
            java.util.List r3 = (java.util.List) r3
            int r0 = r3.size()
        L3e:
            if (r4 >= r0) goto L5e
            java.lang.Object r2 = r3.get(r4)
            r1.add(r2)
            int r4 = r4 + 1
            goto L3e
        L4a:
            java.util.List r3 = (java.util.List) r3
            java.util.ListIterator r3 = r3.listIterator(r4)
        L50:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5e
            java.lang.Object r4 = r3.next()
            r1.add(r4)
            goto L50
        L5e:
            return r1
        L5f:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L64:
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L69:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L7c
            java.lang.Object r2 = r3.next()
            if (r0 < r4) goto L79
            r1.add(r2)
            goto L69
        L79:
            int r0 = r0 + 1
            goto L69
        L7c:
            java.util.List r3 = p042bi.o.w(r1)
            return r3
        L81:
            java.lang.String r3 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r3 = J3.C1358q.d(r4, r3, r0)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static java.util.List W(java.util.List r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = r1
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            int r1 = r1.size()
            int r1 = r1 + (-1)
            if (r1 >= 0) goto L11
            r1 = 0
        L11:
            java.util.List r1 = G0(r0, r1)
            return r1
    }

    public static java.lang.Object X(int r5, java.util.Collection r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6 instanceof java.util.List
            if (r0 == 0) goto L10
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r6.get(r5)
            return r5
        L10:
            bi.t r1 = new bi.t
            r1.<init>(r5)
            r2 = 0
            if (r0 == 0) goto L2f
            java.util.List r6 = (java.util.List) r6
            if (r5 < 0) goto L27
            int r0 = r6.size()
            if (r5 >= r0) goto L27
            java.lang.Object r5 = r6.get(r5)
            return r5
        L27:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.invoke(r5)
            throw r2
        L2f:
            if (r5 < 0) goto L4f
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        L36:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r6.next()
            int r4 = r0 + 1
            if (r5 != r0) goto L45
            return r3
        L45:
            r0 = r4
            goto L36
        L47:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.invoke(r5)
            throw r2
        L4f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.invoke(r5)
            throw r2
    }

    public static <T> T Y(java.lang.Iterable<? extends T> r3, int r4) {
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto Lb
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = e0(r4, r3)
            return r3
        Lb:
            if (r4 >= 0) goto Le
            goto L24
        Le:
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r3.next()
            int r2 = r0 + 1
            if (r4 != r0) goto L22
            return r1
        L22:
            r0 = r2
            goto L13
        L24:
            r3 = 0
            return r3
    }

    public static java.util.ArrayList Z(java.lang.Iterable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r2.next()
            if (r1 == 0) goto Le
            r0.add(r1)
            goto Le
        L1e:
            return r0
    }

    public static <T> T a0(java.lang.Iterable<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L10
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = b0(r1)
            return r1
        L10:
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r1 = r1.next()
            return r1
        L1f:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection is empty."
            r1.<init>(r0)
            throw r1
    }

    public static <T> T b0(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static <T> T c0(java.lang.Iterable<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L19
            java.util.List r2 = (java.util.List) r2
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            return r1
        L13:
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            return r2
        L19:
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L24
            return r1
        L24:
            java.lang.Object r2 = r2.next()
            return r2
    }

    public static <T> T d0(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r1 = 0
            return r1
        Ld:
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            return r1
    }

    public static java.lang.Object e0(int r1, java.util.List r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto L12
            int r0 = r2.size()
            if (r1 >= r0) goto L12
            java.lang.Object r1 = r2.get(r1)
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static <T> java.util.Set<T> f0(java.lang.Iterable<? extends T> r1, java.lang.Iterable<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set r1 = Q0(r1)
            java.util.Collection r2 = p042bi.s.G(r2)
            r1.retainAll(r2)
            return r1
    }

    public static final void g0(java.lang.Iterable r2, java.lang.StringBuilder r3, java.lang.CharSequence r4, java.lang.CharSequence r5, java.lang.CharSequence r6, p308oi.l r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "buffer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.l.g(r6, r0)
            r3.append(r5)
            java.util.Iterator r2 = r2.iterator()
            r5 = 0
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r2.next()
            r1 = 1
            int r5 = r5 + r1
            if (r5 <= r1) goto L32
            r3.append(r4)
        L32:
            Gj.r.b(r3, r0, r7)
            goto L21
        L36:
            r3.append(r6)
            return
    }

    public static /* synthetic */ void h0(java.lang.Iterable r2, java.lang.StringBuilder r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, p308oi.l r7, int r8) {
            r0 = r8 & 4
            java.lang.String r1 = ""
            if (r0 == 0) goto L7
            r5 = r1
        L7:
            r0 = r8 & 8
            if (r0 == 0) goto Lc
            r6 = r1
        Lc:
            r8 = r8 & 64
            if (r8 == 0) goto L11
            r7 = 0
        L11:
            g0(r2, r3, r4, r5, r6, r7)
            return
    }

    public static java.lang.String i0(java.lang.Iterable r7, java.lang.CharSequence r8, java.lang.CharSequence r9, java.lang.CharSequence r10, p308oi.l r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            g0(r1, r2, r3, r4, r5, r6)
            java.lang.String r7 = r2.toString()
            return r7
    }

    public static /* synthetic */ java.lang.String j0(java.lang.Iterable r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, p308oi.l r6, int r7) {
            r0 = r7 & 1
            if (r0 == 0) goto L6
            java.lang.String r3 = ", "
        L6:
            r0 = r7 & 2
            java.lang.String r1 = ""
            if (r0 == 0) goto Ld
            r4 = r1
        Ld:
            r0 = r7 & 4
            if (r0 == 0) goto L12
            r5 = r1
        L12:
            r7 = r7 & 32
            if (r7 == 0) goto L17
            r6 = 0
        L17:
            java.lang.String r2 = i0(r2, r3, r4, r5, r6)
            return r2
    }

    public static <T> T k0(java.lang.Iterable<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof java.util.List
            if (r0 == 0) goto L10
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r2 = l0(r2)
            return r2
        L10:
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r2.next()
        L1e:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r0 = r2.next()
            goto L1e
        L29:
            return r0
        L2a:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection is empty."
            r2.<init>(r0)
            throw r2
    }

    public static <T> T l0(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L14
            int r0 = p042bi.o.s(r1)
            java.lang.Object r1 = r1.get(r0)
            return r1
        L14:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static <T> T m0(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r1 = 0
            return r1
        Ld:
            r0 = 1
            java.lang.Object r1 = J3.C1366x.b(r0, r1)
            return r1
    }

    public static <T extends java.lang.Comparable<? super T>> T n0(java.lang.Iterable<? extends T> r3) {
            java.util.Iterator r3 = r3.iterator()
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto Lc
            r3 = 0
            return r3
        Lc:
            java.lang.Object r0 = r3.next()
            java.lang.Comparable r0 = (java.lang.Comparable) r0
        L12:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r3.next()
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r2 = r0.compareTo(r1)
            if (r2 >= 0) goto L12
            r0 = r1
            goto L12
        L26:
            return r0
    }

    public static java.lang.Float o0(java.lang.Iterable<java.lang.Float> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L11
            r2 = 0
            return r2
        L11:
            java.lang.Object r0 = r2.next()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L1b:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r2.next()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r0 = java.lang.Math.max(r0, r1)
            goto L1b
        L30:
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            return r2
    }

    public static java.lang.Float p0(java.lang.Iterable<java.lang.Float> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L11
            r2 = 0
            return r2
        L11:
            java.lang.Object r0 = r2.next()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L1b:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r2.next()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r0 = java.lang.Math.min(r0, r1)
            goto L1b
        L30:
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            return r2
    }

    public static java.util.ArrayList q0(java.util.List r6, java.lang.Object r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
            r2 = r1
        L16:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r6.next()
            r4 = 1
            if (r2 != 0) goto L2b
            boolean r5 = kotlin.jvm.internal.l.c(r3, r7)
            if (r5 == 0) goto L2b
            r2 = r4
            r4 = r1
        L2b:
            if (r4 == 0) goto L16
            r0.add(r3)
            goto L16
        L31:
            return r0
    }

    public static <T> java.util.List<T> r0(java.lang.Iterable<? extends T> r3, java.lang.Iterable<? extends T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.Collection r4 = p042bi.s.G(r4)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L19
            java.util.List r3 = M0(r3)
            return r3
        L19:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L22:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r3.next()
            boolean r2 = r4.contains(r1)
            if (r2 != 0) goto L22
            r0.add(r1)
            goto L22
        L36:
            return r0
    }

    public static java.util.ArrayList s0(java.lang.Iterable r1, java.lang.Iterable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L10
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = u0(r2, r1)
            return r1
        L10:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p042bi.s.D(r1, r0)
            p042bi.s.D(r2, r0)
            return r0
    }

    public static java.util.ArrayList t0(java.lang.Iterable r1, java.lang.Object r2) {
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lb
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = v0(r2, r1)
            return r1
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p042bi.s.D(r1, r0)
            r0.add(r2)
            return r0
    }

    public static java.util.ArrayList u0(java.lang.Iterable r3, java.util.Collection r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L25
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            java.util.Collection r3 = (java.util.Collection) r3
            int r2 = r3.size()
            int r2 = r2 + r1
            r0.<init>(r2)
            r0.addAll(r4)
            r0.addAll(r3)
            return r0
        L25:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            p042bi.s.D(r3, r0)
            return r0
    }

    public static java.util.ArrayList v0(java.lang.Object r2, java.util.Collection r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            int r1 = r1 + 1
            r0.<init>(r1)
            r0.addAll(r3)
            r0.add(r2)
            return r0
    }

    public static java.lang.Object w0(java.util.Collection r1, si.c.a r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "random"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L24
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            int r1 = r1.size()
            si.a r0 = p387si.c.f75703b
            int r1 = r0.e(r1)
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object r1 = X(r1, r2)
            return r1
        L24:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Collection is empty."
            r1.<init>(r2)
            throw r1
    }

    public static <T> java.util.List<T> x0(java.lang.Iterable<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L18
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 1
            if (r0 > r1) goto L18
            java.util.List r2 = M0(r2)
            return r2
        L18:
            java.util.List r2 = P0(r2)
            java.util.Collections.reverse(r2)
            return r2
    }

    public static <T> T y0(java.lang.Iterable<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L10
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = z0(r1)
            return r1
        L10:
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r1.next()
            boolean r1 = r1.hasNext()
            if (r1 != 0) goto L25
            return r0
        L25:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Collection has more than one element."
            r1.<init>(r0)
            throw r1
        L2d:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection is empty."
            r1.<init>(r0)
            throw r1
    }

    public static <T> T z0(java.util.List<? extends T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.size()
            if (r0 == 0) goto L1c
            r1 = 1
            if (r0 != r1) goto L14
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            return r2
        L14:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "List has more than one element."
            r2.<init>(r0)
            throw r2
        L1c:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r2.<init>(r0)
            throw r2
    }
}
