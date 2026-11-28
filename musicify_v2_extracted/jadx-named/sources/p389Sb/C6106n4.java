package p389Sb;

import p118F9.C1361g;

/* JADX INFO: renamed from: Sb.n4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6106n4 {

    /* JADX INFO: renamed from: a */
    public final float f20598a;

    /* JADX INFO: renamed from: b */
    public final float f20599b;

    /* JADX INFO: renamed from: c */
    public final float f20600c;

    /* JADX INFO: renamed from: d */
    public final float f20601d;

    public C6106n4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6106n4)) {
            return false;
        }
        C6106n4 c6106n4 = (C6106n4) obj;
        return Float.compare(this.f20598a, c6106n4.f20598a) == 0 && Float.compare(this.f20599b, c6106n4.f20599b) == 0 && Float.compare(this.f20600c, c6106n4.f20600c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20600c) + C1361g.m2290b(this.f20599b, Float.hashCode(this.f20598a) * 31, 31);
    }

    public final String toString() {
        return "SwipeToRevealConfig(angleThresholdDegrees=" + this.f20598a + ", positionalThresholdRatio=" + this.f20599b + ", velocityThresholdMultiplier=" + this.f20600c + ")";
    }

    public C6106n4(int i10) {
        this.f20598a = 30.0f;
        this.f20599b = 0.5f;
        this.f20600c = 1.0f;
        this.f20601d = (float) Math.toRadians(30.0f);
    }
}
