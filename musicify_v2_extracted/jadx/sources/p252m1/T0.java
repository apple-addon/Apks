package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 extends F0 {
    @Override // p252m1.F0
    public final float a(float f10, A a10, A a11) {
        return Float.intBitsToFloat((int) (a11.q(a10, (((long) Float.floatToRawIntBits(((int) (a10.a() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)) >> 32));
    }
}
