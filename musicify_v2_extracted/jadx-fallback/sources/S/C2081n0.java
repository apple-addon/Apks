package S;

/* JADX INFO: renamed from: S.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2081n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18823d;

    public C2081n0(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f18820a = r1
            r0.f18821b = r2
            r0.f18822c = r3
            r0.f18823d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.C2081n0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.n0 r5 = (S.C2081n0) r5
            int r1 = r5.f18820a
            int r3 = r4.f18820a
            if (r3 != r1) goto L25
            int r1 = r4.f18821b
            int r3 = r5.f18821b
            if (r1 != r3) goto L25
            int r1 = r4.f18822c
            int r3 = r5.f18822c
            if (r1 != r3) goto L25
            int r4 = r4.f18823d
            int r5 = r5.f18823d
            if (r4 != r5) goto L25
            return r0
        L25:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f18820a
            int r0 = r0 * 31
            int r1 = r2.f18821b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f18822c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f18823d
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsetsValues(left="
            r0.<init>(r1)
            int r1 = r2.f18820a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            int r1 = r2.f18821b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            int r1 = r2.f18822c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            int r2 = r2.f18823d
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
