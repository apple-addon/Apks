package Sb;

/* JADX INFO: renamed from: Sb.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2248n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f20337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20340d;

    public C2248n4() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C2248n4(int r3) {
            r2 = this;
            r2.<init>()
            r3 = 1106247680(0x41f00000, float:30.0)
            r2.f20337a = r3
            r0 = 1056964608(0x3f000000, float:0.5)
            r2.f20338b = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f20339c = r0
            double r0 = (double) r3
            double r0 = java.lang.Math.toRadians(r0)
            float r3 = (float) r0
            r2.f20340d = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sb.C2248n4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.n4 r5 = (Sb.C2248n4) r5
            float r1 = r5.f20337a
            float r3 = r4.f20337a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f20338b
            float r3 = r5.f20338b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r4 = r4.f20339c
            float r5 = r5.f20339c
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f20337a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f20338b
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f20339c
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SwipeToRevealConfig(angleThresholdDegrees="
            r0.<init>(r1)
            float r1 = r2.f20337a
            r0.append(r1)
            java.lang.String r1 = ", positionalThresholdRatio="
            r0.append(r1)
            float r1 = r2.f20338b
            r0.append(r1)
            java.lang.String r1 = ", velocityThresholdMultiplier="
            r0.append(r1)
            float r2 = r2.f20339c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
