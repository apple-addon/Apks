package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f12646b;

    public d(int r1, D0.n r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.f12645a = r1
            r0.f12646b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof N0.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            N0.d r5 = (N0.d) r5
            int r1 = r5.f12645a
            int r3 = r4.f12645a
            if (r3 == r1) goto L13
            return r2
        L13:
            r1 = 0
            r3 = 0
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1c
            return r2
        L1c:
            java.lang.Integer r4 = r4.f12646b
            java.lang.Integer r5 = r5.f12646b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L27
            return r2
        L27:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f12645a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r2 = r2.f12646b
            if (r2 != 0) goto L11
            goto L15
        L11:
            int r1 = r2.hashCode()
        L15:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComposeStackTraceFrame(groupKey="
            r0.<init>(r1)
            int r1 = r2.f12645a
            r0.append(r1)
            java.lang.String r1 = ", sourceInfo="
            r0.append(r1)
            r1 = 0
            r0.append(r1)
            java.lang.String r1 = ", groupOffset="
            r0.append(r1)
            java.lang.Integer r2 = r2.f12646b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
