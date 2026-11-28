package p807p0;

import p921w1.C24252K;

/* JADX INFO: renamed from: p0.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21314S {

    /* JADX INFO: renamed from: a */
    public static final float f69234a;

    /* JADX INFO: renamed from: b */
    public static final float f69235b;

    /* JADX INFO: renamed from: c */
    public static final C24252K<C21313Q> f69236c = new C24252K<>("SelectionHandleInfo");

    static {
        float f10 = 25;
        f69234a = f10;
        f69235b = f10;
    }

    /* JADX INFO: renamed from: a */
    public static final long m28069a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}
