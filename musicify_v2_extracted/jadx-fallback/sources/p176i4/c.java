package p176i4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59561a;

    public c(long r1) {
            r0 = this;
            r0.<init>()
            r0.f59561a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L1b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<i4.c> r3 = p176i4.c.class
            if (r3 == r2) goto L10
            goto L1b
        L10:
            i4.c r5 = (p176i4.c) r5
            long r2 = r4.f59561a
            long r4 = r5.f59561a
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L1b
            return r0
        L1b:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f59561a
            int r2 = Yf.c.b(r0)
            int r2 = r2 + 527
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThumbnailMetadata: presentationTimeUs="
            r0.<init>(r1)
            long r1 = r3.f59561a
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
