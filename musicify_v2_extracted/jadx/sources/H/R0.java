package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f5692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5693c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f5695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5696c;

        public a(float f10, float f11, long j10) {
            this.f5694a = f10;
            this.f5695b = f11;
            this.f5696c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f5694a, aVar.f5694a) == 0 && Float.compare(this.f5695b, aVar.f5695b) == 0 && this.f5696c == aVar.f5696c;
        }

        public final int hashCode() {
            return Long.hashCode(this.f5696c) + F9.g.b(this.f5695b, Float.hashCode(this.f5694a) * 31, 31);
        }

        public final String toString() {
            return "FlingInfo(initialVelocity=" + this.f5694a + ", distance=" + this.f5695b + ", duration=" + this.f5696c + ')';
        }
    }

    public R0(float f10, O1.c cVar) {
        this.f5691a = f10;
        this.f5692b = cVar;
        float density = cVar.getDensity();
        float f11 = S0.f5697a;
        this.f5693c = density * 386.0878f * 160.0f * 0.84f;
    }

    public final a a(float f10) {
        double dB = b(f10);
        double d10 = S0.f5697a;
        double d11 = d10 - 1.0d;
        return new a(f10, (float) (Math.exp((d10 / d11) * dB) * ((double) (this.f5691a * this.f5693c))), (long) (Math.exp(dB / d11) * 1000.0d));
    }

    public final double b(float f10) {
        float[] fArr = C1153b.f5735a;
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) (this.f5691a * this.f5693c)));
    }
}
