package p150H;

import p118F9.C1361g;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: H.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1770R0 {

    /* JADX INFO: renamed from: a */
    public final float f5737a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4289c f5738b;

    /* JADX INFO: renamed from: c */
    public final float f5739c;

    /* JADX INFO: renamed from: H.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f5740a;

        /* JADX INFO: renamed from: b */
        public final float f5741b;

        /* JADX INFO: renamed from: c */
        public final long f5742c;

        public a(float f10, float f11, long j10) {
            this.f5740a = f10;
            this.f5741b = f11;
            this.f5742c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f5740a, aVar.f5740a) == 0 && Float.compare(this.f5741b, aVar.f5741b) == 0 && this.f5742c == aVar.f5742c;
        }

        public final int hashCode() {
            return Long.hashCode(this.f5742c) + C1361g.m2290b(this.f5741b, Float.hashCode(this.f5740a) * 31, 31);
        }

        public final String toString() {
            return "FlingInfo(initialVelocity=" + this.f5740a + ", distance=" + this.f5741b + ", duration=" + this.f5742c + ')';
        }
    }

    public C1770R0(float f10, InterfaceC4289c interfaceC4289c) {
        this.f5737a = f10;
        this.f5738b = interfaceC4289c;
        float density = interfaceC4289c.getDensity();
        float f11 = C1772S0.f5743a;
        this.f5739c = density * 386.0878f * 160.0f * 0.84f;
    }

    /* JADX INFO: renamed from: a */
    public final a m2994a(float f10) {
        double dM2995b = m2995b(f10);
        double d10 = C1772S0.f5743a;
        double d11 = d10 - 1.0d;
        return new a(f10, (float) (Math.exp((d10 / d11) * dM2995b) * ((double) (this.f5737a * this.f5739c))), (long) (Math.exp(dM2995b / d11) * 1000.0d));
    }

    /* JADX INFO: renamed from: b */
    public final double m2995b(float f10) {
        float[] fArr = C1790b.f5781a;
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (this.f5737a * this.f5739c)));
    }
}
