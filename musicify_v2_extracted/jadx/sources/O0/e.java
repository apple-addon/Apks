package O0;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14356b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14357a;

        public a(float f10) {
            this.f14357a = f10;
        }

        @Override // O0.c.b
        public final int a(int i10, int i11, O1.n nVar) {
            float f10 = (i11 - i10) / 2.0f;
            O1.n nVar2 = O1.n.Ltr;
            float f11 = this.f14357a;
            if (nVar != nVar2) {
                f11 *= -1;
            }
            return Math.round((1 + f11) * f10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f14357a, ((a) obj).f14357a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14357a);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("Horizontal(bias="), this.f14357a, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements c.InterfaceC0144c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14358a;

        public b(float f10) {
            this.f14358a = f10;
        }

        @Override // O0.c.InterfaceC0144c
        public final int a(int i10, int i11) {
            return Math.round((1 + this.f14358a) * ((i11 - i10) / 2.0f));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f14358a, ((b) obj).f14358a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14358a);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("Vertical(bias="), this.f14358a, ')');
        }
    }

    public e(float f10, float f11) {
        this.f14355a = f10;
        this.f14356b = f11;
    }

    @Override // O0.c
    public final long a(long j10, long j11, O1.n nVar) {
        float f10 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f11 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        O1.n nVar2 = O1.n.Ltr;
        float f12 = this.f14355a;
        if (nVar != nVar2) {
            f12 *= -1;
        }
        float f13 = 1;
        float f14 = (f12 + f13) * f10;
        float f15 = (f13 + this.f14356b) * f11;
        int iRound = Math.round(f14);
        return (((long) Math.round(f15)) & 4294967295L) | (((long) iRound) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f14355a, eVar.f14355a) == 0 && Float.compare(this.f14356b, eVar.f14356b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14356b) + (Float.hashCode(this.f14355a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f14355a);
        sb2.append(", verticalBias=");
        return C1151a.e(sb2, this.f14356b, ')');
    }
}
