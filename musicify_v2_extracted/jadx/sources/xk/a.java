package xk;

import Gj.C1150b;
import java.io.EOFException;
import wk.C6716f;
import wk.D;
import wk.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f84139a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        f84139a = bytes;
    }

    public static final String a(C6716f c6716f, long j10) throws EOFException {
        kotlin.jvm.internal.l.g(c6716f, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c6716f.i(j11) == 13) {
                String strX = c6716f.x(j11, C1150b.f5517b);
                c6716f.C(2L);
                return strX;
            }
        }
        String strX2 = c6716f.x(j10, C1150b.f5517b);
        c6716f.C(1L);
        return strX2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[LOOP:0: B:8:0x0021->B:48:0x00ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa A[SYNTHETIC] */
    public static final int b(C6716f c6716f, x options, boolean z10) {
        int i10;
        byte[] bArr;
        int i11;
        int i12;
        D d10;
        byte[] bArr2;
        int i13;
        kotlin.jvm.internal.l.g(c6716f, "<this>");
        kotlin.jvm.internal.l.g(options, "options");
        D d11 = c6716f.f82413a;
        if (d11 == null) {
            return z10 ? -2 : -1;
        }
        int i14 = d11.f82381b;
        int i15 = d11.f82382c;
        byte[] bArr3 = d11.f82380a;
        D d12 = d11;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int[] iArr = options.f82452b;
            int i19 = iArr[i17];
            int i20 = i17 + 2;
            int i21 = iArr[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (d12 == null) {
                break;
            }
            if (i19 >= 0) {
                int i22 = i14 + 1;
                int i23 = bArr3[i14] & 255;
                int i24 = i20 + i19;
                while (i20 != i24) {
                    if (i23 == iArr[i20]) {
                        i10 = iArr[i20 + i19];
                        if (i22 == i15) {
                            d12 = d12.f82385f;
                            kotlin.jvm.internal.l.d(d12);
                            i12 = d12.f82381b;
                            i11 = d12.f82382c;
                            bArr = d12.f82380a;
                            if (d12 == d11) {
                                d12 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i11 = i15;
                            i12 = i22;
                        }
                        if (i10 >= 0) {
                            return i10;
                        }
                        byte[] bArr4 = bArr;
                        i17 = -i10;
                        i14 = i12;
                        i15 = i11;
                        bArr3 = bArr4;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i25 = (i19 * (-1)) + i20;
            while (true) {
                int i26 = i14 + 1;
                int i27 = i20 + 1;
                if ((bArr3[i14] & 255) == iArr[i20]) {
                    boolean z11 = i27 == i25;
                    if (i26 == i15) {
                        kotlin.jvm.internal.l.d(d12);
                        D d13 = d12.f82385f;
                        kotlin.jvm.internal.l.d(d13);
                        i13 = d13.f82381b;
                        int i28 = d13.f82382c;
                        bArr2 = d13.f82380a;
                        if (d13 != d11) {
                            d10 = d13;
                            i15 = i28;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            i15 = i28;
                            d10 = null;
                        }
                    } else {
                        d10 = d12;
                        bArr2 = bArr3;
                        i13 = i26;
                    }
                    if (z11) {
                        i10 = iArr[i27];
                        int i29 = i13;
                        i11 = i15;
                        i12 = i29;
                        byte[] bArr5 = bArr2;
                        d12 = d10;
                        bArr = bArr5;
                        break;
                    }
                    i14 = i13;
                    bArr3 = bArr2;
                    d12 = d10;
                    i20 = i27;
                }
                return i16;
            }
            if (i10 >= 0) {
                return i10;
            }
            byte[] bArr6 = bArr;
            i17 = -i10;
            i14 = i12;
            i15 = i11;
            bArr3 = bArr6;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }
}
