package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B7.a f925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f926b;

    public b(B7.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f925a = r1
            r0.f926b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof B7.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            B7.b r5 = (B7.b) r5
            B7.a r1 = r5.f925a
            B7.a r3 = r4.f925a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r4 = r4.f926b
            boolean r5 = r5.f926b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            B7.a r0 = r1.f925a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f926b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionArtworkData(content="
            r0.<init>(r1)
            B7.a r1 = r2.f925a
            r0.append(r1)
            java.lang.String r1 = ", titleInImage="
            r0.append(r1)
            boolean r2 = r2.f926b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
