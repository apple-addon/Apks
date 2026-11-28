package p212K;

import p294O0.InterfaceC4280i;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;

/* JADX INFO: renamed from: K.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2949E {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m4782a(float f10, long j10, InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0) {
        return interfaceC4280i.mo6436d1(new C2963L(f10, new C6997i0(j10), interfaceC6991f0));
    }

    /* JADX INFO: renamed from: b */
    public static final long m4783b(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}
