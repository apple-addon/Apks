package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2546a;

    public c(int r1) {
            r0 = this;
            r0.<init>()
            r0.f2546a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof D3.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D3.c r4 = (D3.c) r4
            int r3 = r3.f2546a
            int r4 = r4.f2546a
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f2546a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mp4AlternateGroup: "
            r0.<init>(r1)
            int r2 = r2.f2546a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
