package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends V0.C2559z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23295c;

    public r(long r4, int r6) {
            r3 = this;
            android.graphics.BlendModeColorFilter r0 = new android.graphics.BlendModeColorFilter
            int r1 = F3.m.L(r4)
            android.graphics.BlendMode r2 = V0.C2535a.a(r6)
            r0.<init>(r1, r2)
            r3.<init>(r0)
            r3.f23294b = r4
            r3.f23295c = r6
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof V0.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            V0.r r8 = (V0.r) r8
            long r3 = r8.f23294b
            long r5 = r7.f23294b
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r8 = r8.f23295c
            int r7 = r7.f23295c
            if (r7 != r8) goto L1e
            return r0
        L1e:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f23294b
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            int r2 = r2.f23295c
            int r2 = java.lang.Integer.hashCode(r2)
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlendModeColorFilter(color="
            r0.<init>(r1)
            long r1 = r4.f23294b
            java.lang.String r3 = ", blendMode="
            G4.C1135c.f(r1, r3, r0)
            int r4 = r4.f23295c
            java.lang.String r4 = V0.C2551q.b(r4)
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
