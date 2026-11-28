package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f86303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f86304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f86305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f86307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O1.c f86309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O1.n f86310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D1.f.a f86311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f86312j;

    public P() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public P(p507z1.C7015c r1, p507z1.X r2, java.util.List r3, int r4, boolean r5, int r6, O1.c r7, O1.n r8, D1.f.a r9, long r10) {
            r0 = this;
            r0.<init>()
            r0.f86303a = r1
            r0.f86304b = r2
            r0.f86305c = r3
            r0.f86306d = r4
            r0.f86307e = r5
            r0.f86308f = r6
            r0.f86309g = r7
            r0.f86310h = r8
            r0.f86311i = r9
            r0.f86312j = r10
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L69
        L4:
            boolean r0 = r3 instanceof p507z1.P
            if (r0 != 0) goto La
            goto L6b
        La:
            z1.P r3 = (p507z1.P) r3
            z1.c r0 = r3.f86303a
            z1.c r1 = r2.f86303a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L17
            goto L6b
        L17:
            z1.X r0 = r2.f86304b
            z1.X r1 = r3.f86304b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
            goto L6b
        L22:
            java.util.List<z1.c$d<z1.A>> r0 = r2.f86305c
            java.util.List<z1.c$d<z1.A>> r1 = r3.f86305c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2d
            goto L6b
        L2d:
            int r0 = r2.f86306d
            int r1 = r3.f86306d
            if (r0 == r1) goto L34
            goto L6b
        L34:
            boolean r0 = r2.f86307e
            boolean r1 = r3.f86307e
            if (r0 == r1) goto L3b
            goto L6b
        L3b:
            int r0 = r2.f86308f
            int r1 = r3.f86308f
            if (r0 != r1) goto L6b
            O1.c r0 = r2.f86309g
            O1.c r1 = r3.f86309g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4c
            goto L6b
        L4c:
            O1.n r0 = r2.f86310h
            O1.n r1 = r3.f86310h
            if (r0 == r1) goto L53
            goto L6b
        L53:
            D1.f$a r0 = r2.f86311i
            D1.f$a r1 = r3.f86311i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L5e
            goto L6b
        L5e:
            long r0 = r2.f86312j
            long r2 = r3.f86312j
            boolean r2 = O1.a.b(r0, r2)
            if (r2 != 0) goto L69
            goto L6b
        L69:
            r2 = 1
            return r2
        L6b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            z1.c r0 = r3.f86303a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r3.f86304b
            int r0 = J3.C.c(r0, r1, r2)
            java.util.List<z1.c$d<z1.A>> r2 = r3.f86305c
            int r0 = F9.i.d(r0, r1, r2)
            int r2 = r3.f86306d
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f86307e
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f86308f
            int r0 = I.W.a(r2, r0, r1)
            O1.c r2 = r3.f86309g
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            O1.n r0 = r3.f86310h
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            D1.f$a r2 = r3.f86311i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r0 = r3.f86312j
            int r3 = java.lang.Long.hashCode(r0)
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutInput(text="
            r0.<init>(r1)
            z1.c r1 = r3.f86303a
            r0.append(r1)
            java.lang.String r1 = ", style="
            r0.append(r1)
            z1.X r1 = r3.f86304b
            r0.append(r1)
            java.lang.String r1 = ", placeholders="
            r0.append(r1)
            java.util.List<z1.c$d<z1.A>> r1 = r3.f86305c
            r0.append(r1)
            java.lang.String r1 = ", maxLines="
            r0.append(r1)
            int r1 = r3.f86306d
            r0.append(r1)
            java.lang.String r1 = ", softWrap="
            r0.append(r1)
            boolean r1 = r3.f86307e
            r0.append(r1)
            java.lang.String r1 = ", overflow="
            r0.append(r1)
            int r1 = r3.f86308f
            java.lang.String r1 = K1.o.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            O1.c r1 = r3.f86309g
            r0.append(r1)
            java.lang.String r1 = ", layoutDirection="
            r0.append(r1)
            O1.n r1 = r3.f86310h
            r0.append(r1)
            java.lang.String r1 = ", fontFamilyResolver="
            r0.append(r1)
            D1.f$a r1 = r3.f86311i
            r0.append(r1)
            java.lang.String r1 = ", constraints="
            r0.append(r1)
            long r1 = r3.f86312j
            java.lang.String r3 = O1.a.k(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
