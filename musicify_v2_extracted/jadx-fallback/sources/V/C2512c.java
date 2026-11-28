package V;

/* JADX INFO: renamed from: V.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2512c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23115a;

    public /* synthetic */ C2512c(long r1) {
            r0 = this;
            r0.<init>()
            r0.f23115a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof V.C2512c
            if (r0 != 0) goto L5
            goto Lf
        L5:
            V.c r3 = (V.C2512c) r3
            long r0 = r3.f23115a
            long r2 = r2.f23115a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f23115a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GridItemSpan(packedValue="
            r0.<init>(r1)
            long r1 = r3.f23115a
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
