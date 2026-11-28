package p942x1;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: x1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24851a {

    /* JADX INFO: renamed from: a */
    public long[] f84591a;

    /* JADX INFO: renamed from: b */
    public long[] f84592b;

    /* JADX INFO: renamed from: c */
    public int f84593c;

    /* JADX INFO: renamed from: a */
    public final void m30897a(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, boolean z12, int i16) {
        long[] jArr = this.f84591a;
        int i17 = this.f84593c;
        int i18 = i17 + 3;
        this.f84593c = i18;
        int length = jArr.length;
        if (length <= i18) {
            int iMax = Math.max(length * 2, i18);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f84591a = jArrCopyOf;
            long[] jArrCopyOf2 = Arrays.copyOf(this.f84592b, iMax);
            C19981l.m26524f(jArrCopyOf2, "copyOf(...)");
            this.f84592b = jArrCopyOf2;
        }
        long[] jArr2 = this.f84591a;
        jArr2[i17] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
        jArr2[i17 + 1] = (((long) i13) << 32) | (((long) i14) & 4294967295L);
        int i19 = i15 & 33554431;
        jArr2[i17 + 2] = ((z12 ? 1L : 0L) << 63) | ((z11 ? 1L : 0L) << 62) | ((z10 ? 1L : 0L) << 61) | (((long) 1) << 60) | (((long) Math.min(0, 1023)) << 50) | (((long) i19) << 25) | ((long) (i10 & 33554431));
        if (i15 < 0) {
            return;
        }
        for (int i20 = i16 != -1 ? i16 : i17 - 3; i20 >= 0; i20 -= 3) {
            int i21 = i20 + 2;
            long j10 = jArr2[i21];
            if ((((int) j10) & 33554431) == i19) {
                jArr2[i21] = (((long) Math.min((i17 - i20) / 3, 1023)) << 50) | (j10 & C24852b.f84594a);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30898c(int i10, boolean z10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f84591a;
        int i12 = this.f84593c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & 33554431) == i11) {
                long j11 = 8070450532247928831L & j10;
                long j12 = z10 ? 1L : 0L;
                jArr[i14] = j11 | (1152921504606846976L * j12) | (j12 * Long.MIN_VALUE);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30899d(int i10, int i11, long j10) {
        int i12;
        char c10;
        char c11;
        long[] jArr = this.f84591a;
        long[] jArr2 = this.f84592b;
        jArr2[0] = j10;
        int i13 = 1;
        while (i13 > 0) {
            i13--;
            long j11 = jArr2[i13];
            int i14 = 33554431;
            int i15 = ((int) j11) & 33554431;
            char c12 = 25;
            int i16 = ((int) (j11 >> 25)) & 33554431;
            char c13 = '2';
            int i17 = ((int) (j11 >> 50)) & 1023;
            int i18 = i17 == 1023 ? this.f84593c : (i17 * 3) + i16;
            if (i16 < 0) {
                return;
            }
            while (i16 < jArr.length - 2 && i16 < i18) {
                int i19 = i16 + 2;
                long j12 = jArr[i19];
                if ((((int) (j12 >> c12)) & i14) == i15) {
                    long j13 = jArr[i16];
                    int i20 = i16 + 1;
                    i12 = i14;
                    c10 = c12;
                    long j14 = jArr[i20];
                    c11 = c13;
                    jArr[i16] = (((long) (((int) j13) + i11)) & 4294967295L) | (((long) (((int) (j13 >> 32)) + i10)) << 32);
                    jArr[i20] = (((long) (((int) j14) + i11)) & 4294967295L) | (((long) (((int) (j14 >> 32)) + i10)) << 32);
                    jArr[i19] = (((j12 >> 63) & 1) << 60) | j12;
                    if ((((int) (j12 >> c11)) & 1023) > 0) {
                        jArr2[i13] = (C24852b.f84595b & j12) | (((long) ((i16 + 3) & i12)) << c10);
                        i13++;
                    }
                } else {
                    i12 = i14;
                    c10 = c12;
                    c11 = c13;
                }
                i16 += 3;
                i14 = i12;
                c12 = c10;
                c13 = c11;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30900e(int i10, InterfaceC21239r interfaceC21239r) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f84591a;
        int i12 = this.f84593c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                long j10 = jArr[i13];
                long j11 = jArr[i13 + 1];
                interfaceC21239r.invoke(Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                return;
            }
        }
    }
}
