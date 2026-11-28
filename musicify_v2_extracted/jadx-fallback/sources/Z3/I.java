package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Z3.F {
    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r4) {
            r3 = this;
            Z3.F$a r3 = new Z3.F$a
            Z3.G r0 = new Z3.G
            r1 = 0
            r0.<init>(r4, r1)
            r3.<init>(r0, r0)
            return r3
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
