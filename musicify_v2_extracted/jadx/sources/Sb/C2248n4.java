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
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2248n4)) {
            return false;
        }
        C2248n4 c2248n4 = (C2248n4) obj;
        return Float.compare(this.f20337a, c2248n4.f20337a) == 0 && Float.compare(this.f20338b, c2248n4.f20338b) == 0 && Float.compare(this.f20339c, c2248n4.f20339c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20339c) + F9.g.b(this.f20338b, Float.hashCode(this.f20337a) * 31, 31);
    }

    public final String toString() {
        return "SwipeToRevealConfig(angleThresholdDegrees=" + this.f20337a + ", positionalThresholdRatio=" + this.f20338b + ", velocityThresholdMultiplier=" + this.f20339c + ")";
    }

    public C2248n4(int i10) {
        this.f20337a = 30.0f;
        this.f20338b = 0.5f;
        this.f20339c = 1.0f;
        this.f20340d = (float) Math.toRadians(30.0f);
    }
}
