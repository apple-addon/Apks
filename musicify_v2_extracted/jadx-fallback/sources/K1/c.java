package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements K1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9859a;

    public c(long r3) {
            r2 = this;
            r2.<init>()
            r2.f9859a = r3
            r0 = 16
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 == 0) goto Lc
            return
        Lc:
            java.lang.String r2 = "ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead."
            F1.a.a(r2)
            return
    }

    @Override // K1.k
    public final long a() {
            r2 = this;
            long r0 = r2.f9859a
            return r0
    }

    @Override // K1.k
    public final V0.AbstractC2555v d() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof K1.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.c r6 = (K1.c) r6
            long r3 = r5.f9859a
            long r5 = r6.f9859a
            boolean r5 = V0.C2558y.c(r3, r5)
            if (r5 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // K1.k
    public final float getAlpha() {
            r2 = this;
            long r0 = r2.f9859a
            float r2 = V0.C2558y.d(r0)
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f9859a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorStyle(value="
            r0.<init>(r1)
            long r1 = r3.f9859a
            java.lang.String r3 = V0.C2558y.i(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
