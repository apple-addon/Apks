package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends F0 {
    @Override // p252m1.F0
    public final float a(float f10, A a10, A a11) {
        return Float.intBitsToFloat((int) (a11.q(a10, (((long) Float.floatToRawIntBits(((int) (a10.a() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)) & 4294967295L));
    }
}
