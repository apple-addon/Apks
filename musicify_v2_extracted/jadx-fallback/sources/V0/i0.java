package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends V0.AbstractC2555v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23277a;

    public i0(long r1) {
            r0 = this;
            r0.<init>()
            r0.f23277a = r1
            return
    }

    @Override // V0.AbstractC2555v
    public final void a(float r3, long r4, V0.W r6) {
            r2 = this;
            r4 = 1065353216(0x3f800000, float:1.0)
            r6.r(r4)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            long r0 = r2.f23277a
            if (r4 != 0) goto Lc
            goto L15
        Lc:
            float r2 = V0.C2558y.d(r0)
            float r2 = r2 * r3
            long r0 = V0.C2558y.b(r0, r2)
        L15:
            r6.c(r0)
            android.graphics.Shader r2 = r6.g()
            if (r2 == 0) goto L22
            r2 = 0
            r6.f(r2)
        L22:
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof V0.i0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            V0.i0 r6 = (V0.i0) r6
            long r3 = r6.f23277a
            long r5 = r5.f23277a
            boolean r5 = V0.C2558y.c(r5, r3)
            if (r5 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f23277a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SolidColor(value="
            r0.<init>(r1)
            long r1 = r3.f23277a
            java.lang.String r3 = V0.C2558y.i(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
