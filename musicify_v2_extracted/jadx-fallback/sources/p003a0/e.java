package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p003a0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28634a;

    public e(float r1) {
            r0 = this;
            r0.<init>()
            r0.f28634a = r1
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L12
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11
            goto L12
        L11:
            return
        L12:
            java.lang.String r0 = "The percent should be in the range of [0, 100]"
            R.d.a(r0)
            return
    }

    @Override // p003a0.b
    public final float a(long r1, O1.c r3) {
            r0 = this;
            float r1 = U0.f.c(r1)
            float r0 = r0.f28634a
            r2 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 / r2
            float r0 = r0 * r1
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p003a0.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            a0.e r4 = (p003a0.e) r4
            float r3 = r3.f28634a
            float r4 = r4.f28634a
            int r3 = java.lang.Float.compare(r3, r4)
            if (r3 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f28634a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CornerSize(size = "
            r0.<init>(r1)
            float r2 = r2.f28634a
            r0.append(r2)
            java.lang.String r2 = "%)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
