package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2679b;

    public b(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f2678a = r1
            r0.f2679b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D7.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D7.b r5 = (D7.b) r5
            java.lang.String r1 = r5.f2678a
            java.lang.String r3 = r4.f2678a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r4 = r4.f2679b
            int r5 = r5.f2679b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f2678a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f2679b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WorkRun(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f2678a
            r0.append(r1)
            java.lang.String r1 = ", ordinal="
            r0.append(r1)
            int r2 = r2.f2679b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
