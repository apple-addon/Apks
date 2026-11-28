package p478X0;

/* JADX INFO: renamed from: X0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7570g {
    /* JADX INFO: renamed from: e */
    static /* synthetic */ void m10053e(InterfaceC7570g interfaceC7570g, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        interfaceC7570g.mo10027a(f10, f11);
    }

    /* JADX INFO: renamed from: a */
    void mo10027a(float f10, float f11);

    /* JADX INFO: renamed from: b */
    void mo10028b(float f10, float f11, long j10);

    /* JADX INFO: renamed from: c */
    long mo10029c();

    /* JADX INFO: renamed from: d */
    void mo10030d(long j10, float f10);

    /* JADX INFO: renamed from: t */
    default long mo10034t() {
        float f10 = 2;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo10029c() >> 32)) / f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo10029c() & 4294967295L)) / f10)) & 4294967295L);
    }
}
