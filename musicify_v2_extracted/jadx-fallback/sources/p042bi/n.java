package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class n extends p242la.C5335f0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.lang.Iterable<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object[] f36252a;

        public a(java.lang.Object[] r1) {
                r0 = this;
                r0.<init>()
                r0.f36252a = r1
                return
        }

        @Override // java.lang.Iterable
        public final java.util.Iterator<T> iterator() {
                r0 = this;
                java.lang.Object[] r0 = r0.f36252a
                kotlin.jvm.internal.b r0 = D1.c.s(r0)
                return r0
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Fj.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object[] f36253a;

        public b(java.lang.Object[] r1) {
                r0 = this;
                r0.<init>()
                r0.f36253a = r1
                return
        }

        @Override // Fj.i
        public final java.util.Iterator<T> iterator() {
                r0 = this;
                java.lang.Object[] r0 = r0.f36253a
                kotlin.jvm.internal.b r0 = D1.c.s(r0)
                return r0
        }
    }

    public static <T> java.lang.Iterable<T> K(T[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 != 0) goto Lb
            bi.x r1 = p042bi.x.f36258a
            return r1
        Lb:
            bi.n$a r0 = new bi.n$a
            r0.<init>(r1)
            return r0
    }

    public static <T> Fj.i<T> L(T[] r1) {
            int r0 = r1.length
            if (r0 != 0) goto L6
            Fj.d r1 = Fj.d.f4468a
            return r1
        L6:
            bi.n$b r0 = new bi.n$b
            r0.<init>(r1)
            return r0
    }

    public static boolean M(int r1, int[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = X(r1, r2)
            if (r1 < 0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public static <T> boolean N(T[] r1, T r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = Y(r1, r2)
            if (r1 < 0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public static java.util.List O(int r3, java.lang.Object[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = "Requested element count "
            if (r3 < 0) goto L4a
            int r2 = r4.length
            int r2 = r2 - r3
            if (r2 >= 0) goto L10
            r2 = 0
        L10:
            if (r2 < 0) goto L3c
            if (r2 != 0) goto L17
            bi.x r3 = p042bi.x.f36258a
            return r3
        L17:
            int r3 = r4.length
            if (r2 < r3) goto L1f
            java.util.List r3 = m0(r4)
            return r3
        L1f:
            r0 = 1
            if (r2 != r0) goto L2a
            int r3 = r3 - r0
            r3 = r4[r3]
            java.util.List r3 = Bd.c.l(r3)
            return r3
        L2a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            int r1 = r3 - r2
        L31:
            if (r1 >= r3) goto L3b
            r2 = r4[r1]
            r0.add(r2)
            int r1 = r1 + 1
            goto L31
        L3b:
            return r0
        L3c:
            java.lang.String r3 = J3.C1358q.d(r2, r1, r0)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L4a:
            java.lang.String r3 = J3.C1358q.d(r3, r1, r0)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static <T> java.util.List<T> P(T[] r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r4.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L13
            r3 = r4[r2]
            if (r3 == 0) goto L10
            r0.add(r3)
        L10:
            int r2 = r2 + 1
            goto L7
        L13:
            return r0
    }

    public static <T> T Q(T[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 == 0) goto Lc
            r0 = 0
            r1 = r1[r0]
            return r1
        Lc:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Array is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Float R(float[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            r0 = 0
            r1 = r1[r0]
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
    }

    public static <T> T S(T[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            r0 = 0
            r1 = r1[r0]
            return r1
    }

    public static p425ui.f T(int[] r3) {
            ui.f r0 = new ui.f
            int r3 = r3.length
            r1 = 1
            int r3 = r3 - r1
            r2 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static int U(long[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.length
            int r1 = r1 + (-1)
            return r1
    }

    public static java.lang.Integer V(int r1, int[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto L11
            int r0 = r2.length
            if (r1 >= r0) goto L11
            r1 = r2[r1]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L11:
            r1 = 0
            return r1
    }

    public static java.lang.Object W(int r1, java.lang.Object[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto Ld
            int r0 = r2.length
            if (r1 >= r0) goto Ld
            r1 = r2[r1]
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public static int X(int r3, int[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r4[r1]
            if (r3 != r2) goto Le
            return r1
        Le:
            int r1 = r1 + 1
            goto L7
        L11:
            r3 = -1
            return r3
    }

    public static <T> int Y(T[] r3, T r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            if (r4 != 0) goto L13
            int r4 = r3.length
        L9:
            if (r0 >= r4) goto L22
            r1 = r3[r0]
            if (r1 != 0) goto L10
            return r0
        L10:
            int r0 = r0 + 1
            goto L9
        L13:
            int r1 = r3.length
        L14:
            if (r0 >= r1) goto L22
            r2 = r3[r0]
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1f
            return r0
        L1f:
            int r0 = r0 + 1
            goto L14
        L22:
            r3 = -1
            return r3
    }

    public static final void Z(java.lang.Object[] r3, java.lang.StringBuilder r4, java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, java.lang.CharSequence r8, p308oi.l r9) {
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r3, r8)
            r4.append(r6)
            int r6 = r3.length
            r8 = 0
            r0 = r8
        Lb:
            if (r8 >= r6) goto L1c
            r1 = r3[r8]
            r2 = 1
            int r0 = r0 + r2
            if (r0 <= r2) goto L16
            r4.append(r5)
        L16:
            Gj.r.b(r4, r1, r9)
            int r8 = r8 + 1
            goto Lb
        L1c:
            r4.append(r7)
            return
    }

    public static java.lang.String a0(byte[] r6, java.lang.String r7, K.C1552p r8, int r9) {
            r0 = r9 & 2
            java.lang.String r1 = ""
            if (r0 == 0) goto L8
            r0 = r1
            goto La
        L8:
            java.lang.String r0 = "["
        La:
            r2 = r9 & 4
            if (r2 == 0) goto Lf
            goto L11
        Lf:
            java.lang.String r1 = "]"
        L11:
            r9 = r9 & 32
            if (r9 == 0) goto L16
            r8 = 0
        L16:
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.l.g(r6, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            int r0 = r6.length
            r2 = 0
            r3 = r2
        L26:
            if (r2 >= r0) goto L4b
            r4 = r6[r2]
            r5 = 1
            int r3 = r3 + r5
            if (r3 <= r5) goto L31
            r9.append(r7)
        L31:
            if (r8 == 0) goto L41
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)
            java.lang.Object r4 = r8.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r9.append(r4)
            goto L48
        L41:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r9.append(r4)
        L48:
            int r2 = r2 + 1
            goto L26
        L4b:
            r9.append(r1)
            java.lang.String r6 = r9.toString()
            return r6
    }

    public static java.lang.String b0(java.lang.Object[] r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, p308oi.l r11, int r12) {
            r0 = r12 & 1
            if (r0 == 0) goto L6
            java.lang.String r8 = ", "
        L6:
            r2 = r8
            r8 = r12 & 2
            java.lang.String r0 = ""
            if (r8 == 0) goto Lf
            r3 = r0
            goto L10
        Lf:
            r3 = r9
        L10:
            r8 = r12 & 4
            if (r8 == 0) goto L16
            r4 = r0
            goto L17
        L16:
            r4 = r10
        L17:
            r8 = r12 & 32
            if (r8 == 0) goto L1c
            r11 = 0
        L1c:
            r6 = r11
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r7, r8)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "..."
            r0 = r7
            Z(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r7 = r1.toString()
            return r7
    }

    public static <T> T c0(T[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 == 0) goto Le
            int r0 = r1.length
            int r0 = r0 + (-1)
            r1 = r1[r0]
            return r1
        Le:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Array is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Float d0(float[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            int r0 = r1.length
            int r0 = r0 + (-1)
            r1 = r1[r0]
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
    }

    public static char e0(char[] r2) {
            int r0 = r2.length
            if (r0 == 0) goto L12
            r1 = 1
            if (r0 != r1) goto La
            r0 = 0
            char r2 = r2[r0]
            return r2
        La:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Array has more than one element."
            r2.<init>(r0)
            throw r2
        L12:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = "Array is empty."
            r2.<init>(r0)
            throw r2
    }

    public static <T> T f0(T[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            if (r0 == 0) goto L17
            r1 = 1
            if (r0 != r1) goto Lf
            r0 = 0
            r2 = r2[r0]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Array has more than one element."
            r2.<init>(r0)
            throw r2
        L17:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = "Array is empty."
            r2.<init>(r0)
            throw r2
    }

    public static <T> java.util.List<T> g0(T[] r1, p425ui.f r2) {
            java.lang.String r0 = "indices"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Le
            bi.x r1 = p042bi.x.f36258a
            return r1
        Le:
            int r0 = r2.f76977b
            int r0 = r0 + 1
            int r2 = r2.f76976a
            java.lang.Object[] r1 = p242la.C5335f0.n(r1, r2, r0)
            java.util.List r1 = p242la.C5335f0.d(r1)
            return r1
    }

    public static final void h0(java.lang.Object[] r3, java.util.AbstractSet r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r3[r1]
            r4.add(r2)
            int r1 = r1 + 1
            goto L7
        L11:
            return
    }

    public static java.util.List<java.lang.Byte> i0(byte[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            if (r0 == 0) goto L2d
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r4.length
            r0.<init>(r2)
            int r2 = r4.length
        L13:
            if (r1 >= r2) goto L21
            r3 = r4[r1]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r0.add(r3)
            int r1 = r1 + 1
            goto L13
        L21:
            return r0
        L22:
            r4 = r4[r1]
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)
            java.util.List r4 = Bd.c.l(r4)
            return r4
        L2d:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    public static java.util.List<java.lang.Float> j0(float[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            if (r0 == 0) goto L2d
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r4.length
            r0.<init>(r2)
            int r2 = r4.length
        L13:
            if (r1 >= r2) goto L21
            r3 = r4[r1]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r0.add(r3)
            int r1 = r1 + 1
            goto L13
        L21:
            return r0
        L22:
            r4 = r4[r1]
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.util.List r4 = Bd.c.l(r4)
            return r4
        L2d:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    public static java.util.List<java.lang.Integer> k0(int[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            if (r0 == 0) goto L1c
            r1 = 1
            if (r0 == r1) goto L10
            java.util.ArrayList r2 = o0(r2)
            return r2
        L10:
            r0 = 0
            r2 = r2[r0]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L1c:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    public static java.util.List<java.lang.Long> l0(long[] r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.length
            if (r0 == 0) goto L2d
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r5.length
            r0.<init>(r2)
            int r2 = r5.length
        L13:
            if (r1 >= r2) goto L21
            r3 = r5[r1]
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r0.add(r3)
            int r1 = r1 + 1
            goto L13
        L21:
            return r0
        L22:
            r0 = r5[r1]
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            java.util.List r5 = Bd.c.l(r5)
            return r5
        L2d:
            bi.x r5 = p042bi.x.f36258a
            return r5
    }

    public static <T> java.util.List<T> m0(T[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 == r1) goto L10
            java.util.ArrayList r2 = p0(r2)
            return r2
        L10:
            r0 = 0
            r2 = r2[r0]
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L18:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    public static java.util.List<java.lang.Boolean> n0(boolean[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            if (r0 == 0) goto L2d
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r4.length
            r0.<init>(r2)
            int r2 = r4.length
        L13:
            if (r1 >= r2) goto L21
            boolean r3 = r4[r1]
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0.add(r3)
            int r1 = r1 + 1
            goto L13
        L21:
            return r0
        L22:
            boolean r4 = r4[r1]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.util.List r4 = Bd.c.l(r4)
            return r4
        L2d:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    public static java.util.ArrayList o0(int[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.length
            r0.<init>(r1)
            int r1 = r4.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L1b
            r3 = r4[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto Ld
        L1b:
            return r0
    }

    public static java.util.ArrayList p0(java.lang.Object[] r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            bi.k r1 = new bi.k
            r2 = 0
            r1.<init>(r3, r2)
            r0.<init>(r1)
            return r0
    }

    public static <T> java.util.Set<T> q0(T[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            if (r0 == 0) goto L21
            r1 = 1
            if (r0 == r1) goto L19
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            h0(r2, r0)
            return r0
        L19:
            r0 = 0
            r2 = r2[r0]
            java.util.Set r2 = G.b.m(r2)
            return r2
        L21:
            bi.z r2 = p042bi.z.f36260a
            return r2
    }

    public static p042bi.B r0(java.lang.Object[] r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            bi.B r0 = new bi.B
            Ck.h0 r1 = new Ck.h0
            r2 = 3
            r1.<init>(r3, r2)
            r3 = 0
            r0.<init>(r1, r3)
            return r0
    }

    public static java.util.ArrayList s0(java.lang.Object[] r6, java.lang.Object[] r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r6.length
            int r1 = r7.length
            int r0 = java.lang.Math.min(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L16:
            if (r2 >= r0) goto L27
            r3 = r6[r2]
            r4 = r7[r2]
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r4)
            r1.add(r5)
            int r2 = r2 + 1
            goto L16
        L27:
            return r1
    }
}
