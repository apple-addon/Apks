package p961xk;

import java.io.EOFException;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p939wk.C24729D;
import p939wk.C24742f;
import p939wk.C24760x;

/* JADX INFO: renamed from: xk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25207a {

    /* JADX INFO: renamed from: a */
    public static final byte[] f86001a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        f86001a = bytes;
    }

    /* JADX INFO: renamed from: a */
    public static final String m31312a(C24742f c24742f, long j10) throws EOFException {
        C19981l.m26525g(c24742f, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c24742f.m30797i(j11) == 13) {
                String strM30811x = c24742f.m30811x(j11, C1711b.f5563b);
                c24742f.m30783C(2L);
                return strM30811x;
            }
        }
        String strM30811x2 = c24742f.m30811x(j10, C1711b.f5563b);
        c24742f.m30783C(1L);
        return strM30811x2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[LOOP:0: B:8:0x0021->B:48:0x00ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final int m31313b(C24742f c24742f, C24760x options, boolean z10) {
        int i10;
        byte[] bArr;
        int i11;
        int i12;
        C24729D c24729d;
        byte[] bArr2;
        int i13;
        C19981l.m26525g(c24742f, "<this>");
        C19981l.m26525g(options, "options");
        C24729D c24729d2 = c24742f.f84258a;
        if (c24729d2 == null) {
            return z10 ? -2 : -1;
        }
        int i14 = c24729d2.f84225b;
        int i15 = c24729d2.f84226c;
        byte[] bArr3 = c24729d2.f84224a;
        C24729D c24729d3 = c24729d2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int[] iArr = options.f84297b;
            int i19 = iArr[i17];
            int i20 = i17 + 2;
            int i21 = iArr[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (c24729d3 == null) {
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
                            c24729d3 = c24729d3.f84229f;
                            C19981l.m26522d(c24729d3);
                            i12 = c24729d3.f84225b;
                            i11 = c24729d3.f84226c;
                            bArr = c24729d3.f84224a;
                            if (c24729d3 == c24729d2) {
                                c24729d3 = null;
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
                        C19981l.m26522d(c24729d3);
                        C24729D c24729d4 = c24729d3.f84229f;
                        C19981l.m26522d(c24729d4);
                        i13 = c24729d4.f84225b;
                        int i28 = c24729d4.f84226c;
                        bArr2 = c24729d4.f84224a;
                        if (c24729d4 != c24729d2) {
                            c24729d = c24729d4;
                            i15 = i28;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            i15 = i28;
                            c24729d = null;
                        }
                    } else {
                        c24729d = c24729d3;
                        bArr2 = bArr3;
                        i13 = i26;
                    }
                    if (z11) {
                        i10 = iArr[i27];
                        int i29 = i13;
                        i11 = i15;
                        i12 = i29;
                        byte[] bArr5 = bArr2;
                        c24729d3 = c24729d;
                        bArr = bArr5;
                        break;
                    }
                    i14 = i13;
                    bArr3 = bArr2;
                    c24729d3 = c24729d;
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
