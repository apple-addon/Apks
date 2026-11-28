package p294O0;

import p150H.C1787a;
import p295O1.EnumC4300n;

/* JADX INFO: renamed from: O0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4276e implements InterfaceC4274c {

    /* JADX INFO: renamed from: a */
    public final float f14537a;

    /* JADX INFO: renamed from: b */
    public final float f14538b;

    /* JADX INFO: renamed from: O0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4274c.b {

        /* JADX INFO: renamed from: a */
        public final float f14539a;

        public a(float f10) {
            this.f14539a = f10;
        }

        @Override // p294O0.InterfaceC4274c.b
        /* JADX INFO: renamed from: a */
        public final int mo6429a(int i10, int i11, EnumC4300n enumC4300n) {
            float f10 = (i11 - i10) / 2.0f;
            EnumC4300n enumC4300n2 = EnumC4300n.Ltr;
            float f11 = this.f14539a;
            if (enumC4300n != enumC4300n2) {
                f11 *= -1;
            }
            return Math.round((1 + f11) * f10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f14539a, ((a) obj).f14539a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14539a);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("Horizontal(bias="), this.f14539a, ')');
        }
    }

    /* JADX INFO: renamed from: O0.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4274c.c {

        /* JADX INFO: renamed from: a */
        public final float f14540a;

        public b(float f10) {
            this.f14540a = f10;
        }

        @Override // p294O0.InterfaceC4274c.c
        /* JADX INFO: renamed from: a */
        public final int mo6430a(int i10, int i11) {
            return Math.round((1 + this.f14540a) * ((i11 - i10) / 2.0f));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f14540a, ((b) obj).f14540a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14540a);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("Vertical(bias="), this.f14540a, ')');
        }
    }

    public C4276e(float f10, float f11) {
        this.f14537a = f10;
        this.f14538b = f11;
    }

    @Override // p294O0.InterfaceC4274c
    /* JADX INFO: renamed from: a */
    public final long mo6428a(long j10, long j11, EnumC4300n enumC4300n) {
        float f10 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f11 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        EnumC4300n enumC4300n2 = EnumC4300n.Ltr;
        float f12 = this.f14537a;
        if (enumC4300n != enumC4300n2) {
            f12 *= -1;
        }
        float f13 = 1;
        float f14 = (f12 + f13) * f10;
        float f15 = (f13 + this.f14538b) * f11;
        int iRound = Math.round(f14);
        return (((long) Math.round(f15)) & 4294967295L) | (((long) iRound) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4276e)) {
            return false;
        }
        C4276e c4276e = (C4276e) obj;
        return Float.compare(this.f14537a, c4276e.f14537a) == 0 && Float.compare(this.f14538b, c4276e.f14538b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14538b) + (Float.hashCode(this.f14537a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f14537a);
        sb2.append(", verticalBias=");
        return C1787a.m3019e(sb2, this.f14538b, ')');
    }
}
