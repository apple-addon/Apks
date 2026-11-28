package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class x implements java.lang.Comparable<p020ai.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29126a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.<init>()
            r0.f29126a = r1
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p020ai.x r2) {
            r1 = this;
            ai.x r2 = (p020ai.x) r2
            int r2 = r2.f29126a
            int r1 = r1.f29126a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 ^ r0
            r2 = r2 ^ r0
            int r1 = kotlin.jvm.internal.l.h(r1, r2)
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.x
            if (r0 != 0) goto L5
            goto Ld
        L5:
            ai.x r2 = (p020ai.x) r2
            int r2 = r2.f29126a
            int r1 = r1.f29126a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f29126a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            int r4 = r4.f29126a
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            java.lang.String r4 = java.lang.String.valueOf(r0)
            return r4
    }
}
