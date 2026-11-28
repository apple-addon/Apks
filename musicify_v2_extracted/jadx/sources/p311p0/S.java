package p311p0;

import p447w1.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f67554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f67555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K<Q> f67556c = new K<>("SelectionHandleInfo");

    static {
        float f10 = 25;
        f67554a = f10;
        f67555b = f10;
    }

    public static final long a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}
