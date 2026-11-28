package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class z implements java.lang.Comparable<p020ai.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29130a;

    public /* synthetic */ z(long r1) {
            r0 = this;
            r0.<init>()
            r0.f29130a = r1
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p020ai.z r5) {
            r4 = this;
            ai.z r5 = (p020ai.z) r5
            long r0 = r5.f29130a
            long r4 = r4.f29130a
            r2 = -9223372036854775808
            long r4 = r4 ^ r2
            long r0 = r0 ^ r2
            int r4 = kotlin.jvm.internal.l.i(r4, r0)
            return r4
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p020ai.z
            if (r0 != 0) goto L5
            goto Lf
        L5:
            ai.z r3 = (p020ai.z) r3
            long r0 = r3.f29130a
            long r2 = r2.f29130a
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
            long r0 = r2.f29130a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            r0 = 10
            long r1 = r3.f29130a
            java.lang.String r3 = E1.M.u(r0, r1)
            return r3
    }
}
