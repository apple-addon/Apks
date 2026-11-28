package p507z1;

/* JADX INFO: renamed from: z1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7022j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7021i f86376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86378c;

    public C7022j(p507z1.C7021i r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f86376a = r1
            r0.f86377b = r2
            r0.f86378c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p507z1.C7022j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.j r5 = (p507z1.C7022j) r5
            z1.i r1 = r5.f86376a
            z1.i r3 = r4.f86376a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f86377b
            int r3 = r5.f86377b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r4 = r4.f86378c
            int r5 = r5.f86378c
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            z1.i r0 = r3.f86376a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f86377b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f86378c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BulletSpanWithLevel(bullet="
            r0.<init>(r1)
            z1.i r1 = r2.f86376a
            r0.append(r1)
            java.lang.String r1 = ", indentationLevel="
            r0.append(r1)
            int r1 = r2.f86377b
            r0.append(r1)
            java.lang.String r1 = ", start="
            r0.append(r1)
            int r2 = r2.f86378c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
