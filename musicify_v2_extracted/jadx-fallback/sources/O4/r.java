package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O4.N<java.lang.Object> f14716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f14719d;

    public r(O4.N r2, boolean r3, java.lang.Object r4, boolean r5) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.f14687a
            if (r0 != 0) goto L1e
            if (r3 != 0) goto La
            goto L1e
        La:
            java.lang.String r1 = r2.b()
            java.lang.String r2 = " does not allow nullable values"
            java.lang.String r1 = r1.concat(r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L1e:
            if (r3 != 0) goto L46
            if (r5 == 0) goto L46
            if (r4 == 0) goto L25
            goto L46
        L25:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Argument with type "
            r1.<init>(r3)
            java.lang.String r2 = r2.b()
            r1.append(r2)
            java.lang.String r2 = " has null value but is not nullable."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L46:
            r1.f14716a = r2
            r1.f14717b = r3
            r1.f14719d = r4
            r1.f14718c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L39
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<O4.r> r3 = O4.r.class
            if (r3 == r2) goto L10
            goto L39
        L10:
            O4.r r5 = (O4.r) r5
            boolean r2 = r4.f14717b
            boolean r3 = r5.f14717b
            if (r2 == r3) goto L19
            return r1
        L19:
            boolean r2 = r4.f14718c
            boolean r3 = r5.f14718c
            if (r2 == r3) goto L20
            return r1
        L20:
            O4.N<java.lang.Object> r2 = r4.f14716a
            O4.N<java.lang.Object> r3 = r5.f14716a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            java.lang.Object r5 = r5.f14719d
            java.lang.Object r4 = r4.f14719d
            if (r4 == 0) goto L36
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            return r4
        L36:
            if (r5 != 0) goto L39
            return r0
        L39:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            O4.N<java.lang.Object> r0 = r2.f14716a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.f14717b
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.f14718c
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r2 = r2.f14719d
            if (r2 == 0) goto L1b
            int r2 = r2.hashCode()
            goto L1c
        L1b:
            r2 = 0
        L1c:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<O4.r> r2 = O4.r.class
            vi.d r1 = r1.b(r2)
            java.lang.String r1 = r1.i()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " Type: "
            r1.<init>(r2)
            O4.N<java.lang.Object> r2 = r3.f14716a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " Nullable: "
            r1.<init>(r2)
            boolean r2 = r3.f14717b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            boolean r1 = r3.f14718c
            if (r1 == 0) goto L51
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " DefaultValue: "
            r1.<init>(r2)
            java.lang.Object r3 = r3.f14719d
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
        L51:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }
}
