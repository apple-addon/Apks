package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p383sc.q f75641f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0.C2558y f75645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0.C2558y f75646e;

    static {
            sc.q r0 = new sc.q
            long r1 = p036bc.h.f35793t0
            long r3 = p036bc.h.f35797v0
            r8 = 0
            r7 = 0
            r5 = r1
            r0.<init>(r1, r3, r5, r7, r8)
            p383sc.q.f75641f = r0
            return
    }

    public q(long r1, long r3, long r5, V0.C2558y r7, V0.C2558y r8) {
            r0 = this;
            r0.<init>()
            r0.f75642a = r1
            r0.f75643b = r3
            r0.f75644c = r5
            r0.f75645d = r7
            r0.f75646e = r8
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p383sc.q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            sc.q r8 = (p383sc.q) r8
            long r3 = r8.f75642a
            long r5 = r7.f75642a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f75643b
            long r5 = r8.f75643b
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f75644c
            long r5 = r8.f75644c
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            V0.y r1 = r7.f75645d
            V0.y r3 = r8.f75645d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            V0.y r7 = r7.f75646e
            V0.y r8 = r8.f75646e
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r5.f75642a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r5.f75643b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f75644c
            int r0 = F9.h.b(r0, r1, r2)
            r2 = 0
            V0.y r3 = r5.f75645d
            if (r3 != 0) goto L1e
            r3 = r2
            goto L24
        L1e:
            long r3 = r3.f23313a
            int r3 = java.lang.Long.hashCode(r3)
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r1
            V0.y r5 = r5.f75646e
            if (r5 != 0) goto L2b
            goto L31
        L2b:
            long r1 = r5.f23313a
            int r2 = java.lang.Long.hashCode(r1)
        L31:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f75642a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r6.f75643b
            java.lang.String r1 = V0.C2558y.i(r1)
            long r2 = r6.f75644c
            java.lang.String r2 = V0.C2558y.i(r2)
            java.lang.String r3 = "WidgetPreviewColors(primaryText="
            java.lang.String r4 = ", secondaryText="
            java.lang.String r5 = ", accent="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", background="
            r0.append(r1)
            V0.y r1 = r6.f75645d
            r0.append(r1)
            java.lang.String r1 = ", shield="
            r0.append(r1)
            V0.y r6 = r6.f75646e
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
