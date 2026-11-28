package p134G4;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p521Z3.C8196j;

/* JADX INFO: renamed from: G4.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1544z {

    /* JADX INFO: renamed from: c */
    public boolean f5048c;

    /* JADX INFO: renamed from: d */
    public boolean f5049d;

    /* JADX INFO: renamed from: e */
    public boolean f5050e;

    /* JADX INFO: renamed from: a */
    public final C0506U f5046a = new C0506U(0);

    /* JADX INFO: renamed from: f */
    public long f5051f = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    public long f5052g = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    public long f5053h = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    public final C0497K f5047b = new C0497K();

    /* JADX INFO: renamed from: b */
    public static int m2655b(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: c */
    public static long m2656c(C0497K c0497k) {
        int i10 = c0497k.f1632b;
        if (c0497k.m885a() < 9) {
            return C16311C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        c0497k.m892k(bArr, 0, 9);
        c0497k.m883N(i10);
        byte b10 = bArr[0];
        if ((b10 & 196) == 68) {
            byte b11 = bArr[2];
            if ((b11 & 4) == 4) {
                byte b12 = bArr[4];
                if ((b12 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j10 = b10;
                    long j11 = b11;
                    return ((j11 & 3) << 13) | ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j11 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b12) & 248) >> 3);
                }
            }
        }
        return C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public final void m2657a(C8196j c8196j) {
        byte[] bArr = C0519d0.f1718f;
        C0497K c0497k = this.f5047b;
        c0497k.getClass();
        c0497k.m881L(bArr, bArr.length);
        this.f5048c = true;
        c8196j.f28491f = 0;
    }
}
