package p294O0;

import p150H.C1787a;
import p295O1.EnumC4300n;

/* JADX INFO: renamed from: O0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4275d implements InterfaceC4274c {

    /* JADX INFO: renamed from: a */
    public final float f14535a;

    /* JADX INFO: renamed from: O0.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4274c.b {

        /* JADX INFO: renamed from: a */
        public final float f14536a;

        public a(float f10) {
            this.f14536a = f10;
        }

        @Override // p294O0.InterfaceC4274c.b
        /* JADX INFO: renamed from: a */
        public final int mo6429a(int i10, int i11, EnumC4300n enumC4300n) {
            return Math.round((1 + this.f14536a) * ((i11 - i10) / 2.0f));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f14536a, ((a) obj).f14536a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f14536a);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("Horizontal(bias="), this.f14536a, ')');
        }
    }

    public C4275d(float f10) {
        this.f14535a = f10;
    }

    @Override // p294O0.InterfaceC4274c
    /* JADX INFO: renamed from: a */
    public final long mo6428a(long j10, long j11, EnumC4300n enumC4300n) {
        long j12 = (((long) (((int) (j11 >> 32)) - ((int) (j10 >> 32)))) << 32) | (((long) (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L)))) & 4294967295L);
        float f10 = 1;
        int iRound = Math.round((this.f14535a + f10) * (((int) (j12 >> 32)) / 2.0f));
        return (((long) Math.round((f10 - 1.0f) * (((int) (j12 & 4294967295L)) / 2.0f))) & 4294967295L) | (((long) iRound) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4275d) {
            return Float.compare(this.f14535a, ((C4275d) obj).f14535a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f14535a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f14535a + ", verticalBias=-1.0)";
    }
}
