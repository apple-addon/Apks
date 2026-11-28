package U5;

/* JADX INFO: renamed from: U5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2439m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f22145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22147c;

    public C2439m(java.lang.String r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f22145a = r2
            r1.f22146b = r3
            r1.f22147c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof U5.C2439m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U5.m r5 = (U5.C2439m) r5
            java.lang.String r1 = r5.f22145a
            java.lang.String r3 = r4.f22145a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f22146b
            int r3 = r5.f22146b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r4 = r4.f22147c
            int r5 = r5.f22147c
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f22145a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f22146b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f22147c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SystemIdInfo(workSpecId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f22145a
            r0.append(r1)
            java.lang.String r1 = ", generation="
            r0.append(r1)
            int r1 = r2.f22146b
            r0.append(r1)
            java.lang.String r1 = ", systemId="
            r0.append(r1)
            int r2 = r2.f22147c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
