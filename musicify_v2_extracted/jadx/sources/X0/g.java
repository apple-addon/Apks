package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {
    static /* synthetic */ void e(g gVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        gVar.a(f10, f11);
    }

    void a(float f10, float f11);

    void b(float f10, float f11, long j10);

    long c();

    void d(long j10, float f10);

    default long t() {
        float f10 = 2;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (c() >> 32)) / f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (c() & 4294967295L)) / f10)) & 4294967295L);
    }
}
