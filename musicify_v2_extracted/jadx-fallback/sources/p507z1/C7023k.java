package p507z1;

/* JADX INFO: renamed from: z1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7023k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.P f86379a;

    public C7023k(p507z1.P r1) {
            r0 = this;
            r0.<init>()
            r0.f86379a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L6b
        L4:
            boolean r0 = r3 instanceof p507z1.C7023k
            if (r0 != 0) goto La
            goto L6d
        La:
            z1.P r2 = r2.f86379a
            z1.k r3 = (p507z1.C7023k) r3
            z1.P r0 = r3.f86379a
            z1.c r1 = r2.f86303a
            z1.c r0 = r0.f86303a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L1b
            goto L6d
        L1b:
            z1.P r3 = r3.f86379a
            z1.X r0 = r2.f86304b
            z1.X r1 = r3.f86304b
            boolean r0 = r0.c(r1)
            if (r0 != 0) goto L28
            goto L6d
        L28:
            java.util.List<z1.c$d<z1.A>> r0 = r2.f86305c
            java.util.List<z1.c$d<z1.A>> r1 = r3.f86305c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L33
            goto L6d
        L33:
            int r0 = r2.f86306d
            int r1 = r3.f86306d
            if (r0 == r1) goto L3a
            goto L6d
        L3a:
            boolean r0 = r2.f86307e
            boolean r1 = r3.f86307e
            if (r0 == r1) goto L41
            goto L6d
        L41:
            int r0 = r2.f86308f
            int r1 = r3.f86308f
            if (r0 != r1) goto L6d
            O1.c r0 = r2.f86309g
            O1.c r1 = r3.f86309g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L52
            goto L6d
        L52:
            O1.n r0 = r2.f86310h
            O1.n r1 = r3.f86310h
            if (r0 == r1) goto L59
            goto L6d
        L59:
            D1.f$a r0 = r2.f86311i
            D1.f$a r1 = r3.f86311i
            if (r0 == r1) goto L60
            goto L6d
        L60:
            long r0 = r2.f86312j
            long r2 = r3.f86312j
            boolean r2 = O1.a.b(r0, r2)
            if (r2 != 0) goto L6b
            goto L6d
        L6b:
            r2 = 1
            return r2
        L6d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r8 = this;
            z1.P r8 = r8.f86379a
            z1.c r0 = r8.f86303a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r8.f86304b
            z1.L r3 = r2.f86331a
            r3.getClass()
            O1.r[] r4 = O1.p.f14408b
            long r4 = r3.f86282b
            int r4 = java.lang.Long.hashCode(r4)
            int r4 = r4 * r1
            r5 = 0
            D1.p r6 = r3.f86283c
            if (r6 == 0) goto L23
            int r6 = r6.f2521a
            goto L24
        L23:
            r6 = r5
        L24:
            int r4 = r4 + r6
            int r4 = r4 * r1
            D1.n r6 = r3.f86284d
            if (r6 == 0) goto L31
            int r6 = r6.f2513a
            int r6 = java.lang.Integer.hashCode(r6)
            goto L32
        L31:
            r6 = r5
        L32:
            int r4 = r4 + r6
            int r4 = r4 * r1
            D1.o r6 = r3.f86285e
            if (r6 == 0) goto L3f
            int r6 = r6.f2514a
            int r6 = java.lang.Integer.hashCode(r6)
            goto L40
        L3f:
            r6 = r5
        L40:
            int r4 = r4 + r6
            int r4 = r4 * r1
            D1.f r6 = r3.f86286f
            if (r6 == 0) goto L4b
            int r6 = r6.hashCode()
            goto L4c
        L4b:
            r6 = r5
        L4c:
            int r4 = r4 + r6
            int r4 = r4 * r1
            java.lang.String r6 = r3.f86287g
            if (r6 == 0) goto L57
            int r6 = r6.hashCode()
            goto L58
        L57:
            r6 = r5
        L58:
            int r4 = r4 + r6
            int r4 = r4 * r1
            long r6 = r3.f86288h
            int r4 = F9.h.b(r4, r1, r6)
            K1.a r6 = r3.f86289i
            if (r6 == 0) goto L6b
            float r6 = r6.f9856a
            int r6 = java.lang.Float.hashCode(r6)
            goto L6c
        L6b:
            r6 = r5
        L6c:
            int r4 = r4 + r6
            int r4 = r4 * r1
            K1.l r6 = r3.f86290j
            if (r6 == 0) goto L77
            int r6 = r6.hashCode()
            goto L78
        L77:
            r6 = r5
        L78:
            int r4 = r4 + r6
            int r4 = r4 * r1
            G1.c r6 = r3.f86291k
            if (r6 == 0) goto L85
            java.util.List<G1.b> r6 = r6.f4538a
            int r6 = r6.hashCode()
            goto L86
        L85:
            r6 = r5
        L86:
            int r4 = r4 + r6
            int r4 = r4 * r1
            int r6 = V0.C2558y.f23312j
            long r6 = r3.l
            int r4 = F9.h.b(r4, r1, r6)
            z1.C r3 = r3.f86294o
            if (r3 == 0) goto L99
            int r3 = r3.hashCode()
            goto L9a
        L99:
            r3 = r5
        L9a:
            int r4 = r4 + r3
            int r4 = r4 * r1
            z1.y r3 = r2.f86332b
            int r3 = r3.hashCode()
            int r3 = r3 + r4
            int r3 = r3 * r1
            z1.D r2 = r2.f86333c
            if (r2 == 0) goto Lac
            int r5 = r2.hashCode()
        Lac:
            int r3 = r3 + r5
            int r3 = r3 + r0
            int r3 = r3 * r1
            java.util.List<z1.c$d<z1.A>> r0 = r8.f86305c
            int r0 = F9.i.d(r3, r1, r0)
            int r2 = r8.f86306d
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r8.f86307e
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r8.f86308f
            int r0 = I.W.a(r2, r0, r1)
            O1.c r2 = r8.f86309g
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            O1.n r0 = r8.f86310h
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            D1.f$a r2 = r8.f86311i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r0 = r8.f86312j
            int r8 = java.lang.Long.hashCode(r0)
            int r8 = r8 + r2
            return r8
    }
}
