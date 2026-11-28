package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.F f58931a = null;

    static {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = "kotlinx.serialization.json.JsonUnquotedLiteral"
            fk.F r0 = com.google.android.gms.internal.measurement.C4625j2.b(r0, r1)
            gk.m.f58931a = r0
            return
    }

    public static final gk.B a(java.lang.Boolean r3) {
            if (r3 != 0) goto L5
            gk.w r3 = gk.w.INSTANCE
            return r3
        L5:
            gk.t r0 = new gk.t
            r1 = 0
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    public static final gk.B b(java.lang.Number r3) {
            if (r3 != 0) goto L5
            gk.w r3 = gk.w.INSTANCE
            return r3
        L5:
            gk.t r0 = new gk.t
            r1 = 0
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    public static final gk.B c(java.lang.String r3) {
            if (r3 != 0) goto L5
            gk.w r3 = gk.w.INSTANCE
            return r3
        L5:
            gk.t r0 = new gk.t
            r1 = 0
            r2 = 1
            r0.<init>(r3, r2, r1)
            return r0
    }

    public static final void d(gk.l r3, java.lang.String r4) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Element "
            r1.<init>(r2)
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r2.b(r3)
            r1.append(r3)
            java.lang.String r3 = " is not a "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final boolean e(gk.B r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r1 = r3.d()
            java.lang.String[] r2 = hk.Y.f59328a
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "true"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L25
        L19:
            java.lang.String r0 = "false"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L24
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 == 0) goto L2c
            boolean r3 = r0.booleanValue()
            return r3
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = " does not represent a Boolean"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final java.lang.Boolean f(gk.B r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r2.d()
            java.lang.String[] r1 = hk.Y.f59328a
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "true"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L19
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L19:
            java.lang.String r0 = "false"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L24
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L24:
            r2 = 0
            return r2
    }

    public static final java.lang.String g(gk.B r1) {
            boolean r0 = r1 instanceof gk.w
            if (r0 == 0) goto L6
            r1 = 0
            return r1
        L6:
            java.lang.String r1 = r1.d()
            return r1
    }

    public static final int h(gk.B r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            long r0 = o(r4)     // Catch: hk.C5038u -> L34
            r2 = -2147483648(0xffffffff80000000, double:NaN)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L19
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L19
            int r4 = (int) r0
            return r4
        L19:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r4.d()
            r1.append(r4)
            java.lang.String r4 = " is not an Int"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        L34:
            r4 = move-exception
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
    }

    public static final java.lang.Integer i(gk.B r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
            long r1 = o(r5)     // Catch: hk.C5038u -> Lf
            java.lang.Long r5 = java.lang.Long.valueOf(r1)     // Catch: hk.C5038u -> Lf
            goto L10
        Lf:
            r5 = r0
        L10:
            if (r5 == 0) goto L2a
            long r1 = r5.longValue()
            r3 = -2147483648(0xffffffff80000000, double:NaN)
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L2a
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L2a
            int r5 = (int) r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
        L2a:
            return r0
    }

    public static final gk.C5006d j(gk.l r2) {
            boolean r0 = r2 instanceof gk.C5006d
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            gk.d r0 = (gk.C5006d) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Ld
            return r0
        Ld:
            java.lang.String r0 = "JsonArray"
            d(r2, r0)
            throw r1
    }

    public static final gk.y k(gk.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof gk.y
            r1 = 0
            if (r0 == 0) goto Le
            r0 = r2
            gk.y r0 = (gk.y) r0
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L12
            return r0
        L12:
            java.lang.String r0 = "JsonObject"
            d(r2, r0)
            throw r1
    }

    public static final gk.B l(gk.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof gk.B
            r1 = 0
            if (r0 == 0) goto Le
            r0 = r2
            gk.B r0 = (gk.B) r0
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L12
            return r0
        L12:
            java.lang.String r0 = "JsonPrimitive"
            d(r2, r0)
            throw r1
    }

    public static final long m(gk.B r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            long r0 = o(r2)     // Catch: hk.C5038u -> La
            return r0
        La:
            r2 = move-exception
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r2 = r2.getMessage()
            r0.<init>(r2)
            throw r0
    }

    public static final java.lang.Long n(gk.B r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            long r0 = o(r2)     // Catch: hk.C5038u -> Le
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: hk.C5038u -> Le
            return r2
        Le:
            r2 = 0
            return r2
    }

    public static final long o(gk.B r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            hk.X r0 = new hk.X
            java.lang.String r4 = r4.d()
            r0.<init>(r4)
            long r1 = r0.i()
            byte r4 = r0.f()
            r3 = 10
            if (r4 == r3) goto L42
            int r4 = r0.f59330a
            int r1 = r4 + (-1)
            java.lang.String r2 = r0.f59327e
            int r3 = r2.length()
            if (r4 == r3) goto L32
            if (r1 >= 0) goto L29
            goto L32
        L29:
            char r4 = r2.charAt(r1)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            goto L34
        L32:
            java.lang.String r4 = "EOF"
        L34:
            java.lang.String r2 = "Expected input to contain a single valid number, but got '"
            java.lang.String r3 = "' after it"
            java.lang.String r4 = F9.j.c(r2, r4, r3)
            r2 = 4
            r3 = 0
            hk.AbstractC5019a.r(r0, r4, r1, r3, r2)
            throw r3
        L42:
            return r1
    }
}
