package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class j extends Jc.a {
    public static double f(double r1, double r3, double r5) {
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto Lf
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L9
            return r3
        L9:
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 <= 0) goto Le
            return r5
        Le:
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot coerce value to an empty range: maximum "
            r2.<init>(r0)
            r2.append(r5)
            java.lang.String r5 = " is less than minimum "
            r2.append(r5)
            r2.append(r3)
            r3 = 46
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static float g(float r2, float r3, float r4) {
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 > 0) goto Lf
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 >= 0) goto L9
            return r3
        L9:
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 <= 0) goto Le
            return r4
        Le:
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot coerce value to an empty range: maximum "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is less than minimum "
            r0.append(r4)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static int h(int r2, int r3, int r4) {
            if (r3 > r4) goto L9
            if (r2 >= r3) goto L5
            return r3
        L5:
            if (r2 <= r4) goto L8
            return r4
        L8:
            return r2
        L9:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot coerce value to an empty range: maximum "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is less than minimum "
            r0.append(r4)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static int i(int r2, p425ui.f r3) {
            java.lang.String r0 = "range"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof p425ui.b
            if (r0 == 0) goto L1a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            ui.b r3 = (p425ui.b) r3
            java.lang.Comparable r2 = k(r2, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            return r2
        L1a:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L4a
            int r0 = r3.f76976a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r1 = r1.intValue()
            if (r2 >= r1) goto L35
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r2 = r2.intValue()
            return r2
        L35:
            int r3 = r3.f76977b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            int r0 = r0.intValue()
            if (r2 <= r0) goto L49
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            int r2 = r2.intValue()
        L49:
            return r2
        L4a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot coerce value to an empty range: "
            r0.<init>(r1)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static long j(long r1, long r3, long r5) {
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto Lf
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L9
            return r3
        L9:
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 <= 0) goto Le
            return r5
        Le:
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot coerce value to an empty range: maximum "
            java.lang.String r0 = " is less than minimum "
            java.lang.StringBuilder r2 = H.C1151a.g(r5, r2, r0)
            r2.append(r3)
            r3 = 46
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static <T extends java.lang.Comparable<? super T>> T k(T r2, p425ui.b<T> r3) {
            java.lang.String r0 = "range"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L3d
            java.lang.Comparable r0 = r3.e()
            boolean r0 = r3.d(r2, r0)
            if (r0 == 0) goto L24
            java.lang.Comparable r0 = r3.e()
            boolean r0 = r3.d(r0, r2)
            if (r0 != 0) goto L24
            java.lang.Comparable r2 = r3.e()
            return r2
        L24:
            java.lang.Comparable r0 = r3.f()
            boolean r0 = r3.d(r0, r2)
            if (r0 == 0) goto L3c
            java.lang.Comparable r0 = r3.f()
            boolean r0 = r3.d(r2, r0)
            if (r0 != 0) goto L3c
            java.lang.Comparable r2 = r3.f()
        L3c:
            return r2
        L3d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot coerce value to an empty range: "
            r0.<init>(r1)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static java.lang.Comparable l(java.lang.Integer r2, java.lang.Integer r3, java.lang.Integer r4) {
            if (r3 == 0) goto L39
            if (r4 == 0) goto L39
            int r0 = r3.compareTo(r4)
            if (r0 > 0) goto L18
            int r0 = r2.compareTo(r3)
            if (r0 >= 0) goto L11
            return r3
        L11:
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L4b
            return r4
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot coerce value to an empty range: maximum "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is less than minimum "
            r0.append(r4)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L39:
            if (r3 == 0) goto L42
            int r0 = r2.compareTo(r3)
            if (r0 >= 0) goto L42
            return r3
        L42:
            if (r4 == 0) goto L4b
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L4b
            return r4
        L4b:
            return r2
    }

    public static p425ui.d m(int r2, p425ui.f r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r2 <= 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            if (r0 == 0) goto L20
            int r0 = r3.f76978c
            if (r0 <= 0) goto L15
            goto L16
        L15:
            int r2 = -r2
        L16:
            ui.d r0 = new ui.d
            int r1 = r3.f76976a
            int r3 = r3.f76977b
            r0.<init>(r1, r3, r2)
            return r0
        L20:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Step must be positive, was: "
            r3.<init>(r0)
            r3.append(r1)
            r0 = 46
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static p425ui.f n(int r2, int r3) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 > r0) goto L9
            ui.f r2 = p425ui.f.f76983d
            ui.f r2 = p425ui.f.f76983d
            return r2
        L9:
            ui.f r0 = new ui.f
            r1 = 1
            int r3 = r3 - r1
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static p425ui.i o(long r5) {
            r0 = -9223372036854775808
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L9
            ui.i r5 = p425ui.i.f76991d
            return r5
        L9:
            ui.i r0 = new ui.i
            r1 = 0
            long r1 = (long) r1
            r3 = 1
            long r5 = r5 - r3
            r0.<init>(r1, r5)
            return r0
    }
}
