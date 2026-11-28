package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends Je.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9344a;

    public N(long r1) {
            r0 = this;
            r0.<init>()
            r0.f9344a = r1
            return
    }

    @Override // Je.P
    public final int a() {
            r4 = this;
            long r0 = r4.f9344a
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto La
            r4 = 0
            goto Lc
        La:
            r4 = 32
        Lc:
            int r4 = r4 >> 5
            r4 = r4 & 7
            return r4
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(java.lang.Object r3) {
            r2 = this;
            Je.P r3 = (Je.P) r3
            int r0 = r2.a()
            int r1 = r3.a()
            if (r0 == r1) goto L16
            int r2 = r2.a()
            int r3 = r3.a()
            int r2 = r2 - r3
            return r2
        L16:
            Je.N r3 = (Je.N) r3
            long r0 = r2.f9344a
            long r0 = java.lang.Math.abs(r0)
            long r2 = r3.f9344a
            long r2 = java.lang.Math.abs(r2)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L2a
            r2 = -1
            return r2
        L2a:
            if (r2 <= 0) goto L2e
            r2 = 1
            return r2
        L2e:
            r2 = 0
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<Je.N> r3 = Je.N.class
            if (r3 == r2) goto L11
            return r1
        L11:
            Je.N r5 = (Je.N) r5
            long r2 = r4.f9344a
            long r4 = r5.f9344a
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L1c
            return r0
        L1c:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            long r1 = r3.f9344a
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f9344a
            java.lang.String r2 = java.lang.Long.toString(r0)
            return r2
    }
}
