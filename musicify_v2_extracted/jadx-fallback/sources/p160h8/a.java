package p160h8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59084c;

    public a(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f59082a = r2
            r0.f59083b = r1
            r0.f59084c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p160h8.a
            if (r0 != 0) goto L5
            goto L1b
        L5:
            h8.a r3 = (p160h8.a) r3
            int r0 = r3.f59082a
            int r1 = r2.f59082a
            if (r1 != r0) goto L1b
            int r0 = r2.f59083b
            int r1 = r3.f59083b
            if (r0 != r1) goto L1b
            int r2 = r2.f59084c
            int r3 = r3.f59084c
            if (r2 != r3) goto L1b
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f59082a
            int r0 = r0 * 31
            int r1 = r2.f59083b
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r2 = r2.f59084c
            int r2 = r2 * 31
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.f59082a
            r0.append(r1)
            java.lang.String r1 = ","
            r0.append(r1)
            int r2 = r3.f59083b
            r0.append(r2)
            r0.append(r1)
            int r3 = r3.f59084c
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
