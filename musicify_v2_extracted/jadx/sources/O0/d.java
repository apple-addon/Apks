package O0;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14353a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14354a;

        public a(float f10) {
            this.f14354a = f10;
        }

        @Override // O0.c.b
        public final int a(int i10, int i11, O1.n nVar) {
            return Math.round((1 + this.f14354a) * ((i11 - i10) / 2.0f));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f14354a, ((a) obj).f14354a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14354a);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("Horizontal(bias="), this.f14354a, ')');
        }
    }

    public d(float f10) {
        this.f14353a = f10;
    }

    @Override // O0.c
    public final long a(long j10, long j11, O1.n nVar) {
        long j12 = (((long) (((int) (j11 >> 32)) - ((int) (j10 >> 32)))) << 32) | (((long) (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L)))) & 4294967295L);
        float f10 = 1;
        int iRound = Math.round((this.f14353a + f10) * (((int) (j12 >> 32)) / 2.0f));
        return (((long) Math.round((f10 - 1.0f) * (((int) (j12 & 4294967295L)) / 2.0f))) & 4294967295L) | (((long) iRound) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Float.compare(this.f14353a, ((d) obj).f14353a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f14353a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f14353a + ", verticalBias=-1.0)";
    }
}
