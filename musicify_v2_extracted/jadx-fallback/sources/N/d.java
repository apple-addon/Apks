package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12599e;

    public d(long r1, long r3, long r5, long r7, long r9) {
            r0 = this;
            r0.<init>()
            r0.f12595a = r1
            r0.f12596b = r3
            r0.f12597c = r5
            r0.f12598d = r7
            r0.f12599e = r9
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L46
            boolean r2 = r7 instanceof N.d
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            N.d r7 = (N.d) r7
            long r2 = r7.f12595a
            long r4 = r6.f12595a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f12596b
            long r4 = r7.f12596b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f12597c
            long r4 = r7.f12597c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f12598d
            long r4 = r7.f12598d
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f12599e
            long r6 = r7.f12599e
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L45
            return r1
        L45:
            return r0
        L46:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f12595a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f12596b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f12597c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f12598d
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f12599e
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextMenuColors(backgroundColor="
            r0.<init>(r1)
            long r1 = r4.f12595a
            java.lang.String r3 = ", textColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f12596b
            java.lang.String r3 = ", iconColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f12597c
            java.lang.String r3 = ", disabledTextColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f12598d
            java.lang.String r3 = ", disabledIconColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f12599e
            java.lang.String r4 = V0.C2558y.i(r1)
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
