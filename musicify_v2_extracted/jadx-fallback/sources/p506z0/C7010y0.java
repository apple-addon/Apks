package p506z0;

/* JADX INFO: renamed from: z0.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7010y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f86217a;

    public C7010y0(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f86217a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p506z0.C7010y0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.y0 r4 = (p506z0.C7010y0) r4
            java.lang.String r3 = r3.f86217a
            java.lang.String r4 = r4.f86217a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f86217a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OpaqueKey(key="
            r0.<init>(r1)
            java.lang.String r2 = r2.f86217a
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
