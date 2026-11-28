package V0;

/* JADX INFO: renamed from: V0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2554u extends V0.b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23302d;

    public C2554u(float r1, float r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f23300b = r1
            r0.f23301c = r2
            r0.f23302d = r3
            return
    }

    @Override // V0.b0
    public final android.graphics.RenderEffect a() {
            r4 = this;
            float r0 = r4.f23300b
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            float r3 = r4.f23301c
            if (r2 != 0) goto L12
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L12
            android.graphics.RenderEffect r4 = J3.C1357p0.a()
            return r4
        L12:
            int r4 = r4.f23302d
            android.graphics.Shader$TileMode r4 = V0.C2550p.a(r4)
            android.graphics.RenderEffect r4 = J3.C1359q0.a(r0, r3, r4)
            return r4
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L20
        L3:
            boolean r0 = r3 instanceof V0.C2554u
            if (r0 != 0) goto L8
            goto L22
        L8:
            V0.u r3 = (V0.C2554u) r3
            float r0 = r3.f23300b
            float r1 = r2.f23300b
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L22
            float r0 = r2.f23301c
            float r1 = r3.f23301c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L22
            int r2 = r2.f23302d
            int r3 = r3.f23302d
            if (r2 != r3) goto L22
        L20:
            r2 = 1
            return r2
        L22:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f23300b
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f23301c
            int r0 = F9.g.b(r2, r0, r1)
            int r3 = r3.f23302d
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlurEffect(renderEffect=null, radiusX="
            r0.<init>(r1)
            float r1 = r2.f23300b
            r0.append(r1)
            java.lang.String r1 = ", radiusY="
            r0.append(r1)
            float r1 = r2.f23301c
            r0.append(r1)
            java.lang.String r1 = ", edgeTreatment="
            r0.append(r1)
            int r2 = r2.f23302d
            java.lang.String r2 = V0.k0.a(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
