package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T2 {
    public static int a(int i10, byte[] bArr, int i11, int i12, W2 w10) throws B3 {
        if ((i10 >>> 3) == 0) {
            throw new B3("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return k(bArr, i11, w10);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return j(bArr, i11, w10) + w10.f53630a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new B3("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = j(bArr, i11, w10);
            i15 = w10.f53630a;
            if (i15 == i14) {
                break;
            }
            i11 = a(i15, bArr, i11, i12, w10);
        }
        if (i11 > i12 || i15 != i14) {
            throw B3.c();
        }
        return i11;
    }

    public static int b(int i10, byte[] bArr, int i11, int i12, C3<?> c10, W2 w10) {
        C4716w3 c4716w3 = (C4716w3) c10;
        int iJ = j(bArr, i11, w10);
        c4716w3.f(w10.f53630a);
        while (iJ < i12) {
            int iJ2 = j(bArr, iJ, w10);
            if (i10 != w10.f53630a) {
                break;
            }
            iJ = j(bArr, iJ2, w10);
            c4716w3.f(w10.f53630a);
        }
        return iJ;
    }

    public static int c(int i10, byte[] bArr, int i11, int i12, C4662o4 c4662o4, W2 w10) throws B3 {
        if ((i10 >>> 3) == 0) {
            throw new B3("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iK = k(bArr, i11, w10);
            c4662o4.c(i10, Long.valueOf(w10.f53631b));
            return iK;
        }
        if (i13 == 1) {
            c4662o4.c(i10, Long.valueOf(l(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJ = j(bArr, i11, w10);
            int i14 = w10.f53630a;
            if (i14 < 0) {
                throw B3.b();
            }
            if (i14 > bArr.length - iJ) {
                throw B3.d();
            }
            if (i14 == 0) {
                c4662o4.c(i10, X2.f53652b);
            } else {
                c4662o4.c(i10, X2.g(bArr, iJ, i14));
            }
            return iJ + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new B3("Protocol message contained an invalid tag (zero).");
            }
            c4662o4.c(i10, Integer.valueOf(i(i11, bArr)));
            return i11 + 4;
        }
        C4662o4 c4662o5 = new C4662o4();
        int i15 = (i10 & (-8)) | 4;
        int i16 = w10.f53634e + 1;
        w10.f53634e = i16;
        if (i16 >= 100) {
            throw new B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i11 < i12) {
            int iJ2 = j(bArr, i11, w10);
            int i18 = w10.f53630a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iJ2;
                break;
            }
            i11 = c(i18, bArr, iJ2, i12, c4662o5, w10);
            i17 = i18;
        }
        w10.f53634e--;
        if (i11 > i12 || i17 != i15) {
            throw B3.c();
        }
        c4662o4.c(i10, c4662o5);
        return i11;
    }

    public static int d(int i10, byte[] bArr, int i11, W2 w10) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            w10.f53630a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            w10.f53630a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            w10.f53630a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            w10.f53630a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                w10.f53630a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static <T> int e(Object obj, InterfaceC4599f4<T> interfaceC4599f4, byte[] bArr, int i10, int i11, int i12, W2 w10) throws IOException {
        W3 w11 = (W3) interfaceC4599f4;
        int i13 = w10.f53634e + 1;
        w10.f53634e = i13;
        if (i13 >= 100) {
            throw new B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iK = w11.k(obj, bArr, i10, i11, i12, w10);
        w10.f53634e--;
        w10.f53632c = obj;
        return iK;
    }

    public static <T> int f(Object obj, InterfaceC4599f4<T> interfaceC4599f4, byte[] bArr, int i10, int i11, W2 w10) throws IOException {
        int iD = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iD = d(i12, bArr, iD, w10);
            i12 = w10.f53630a;
        }
        int i13 = iD;
        if (i12 < 0 || i12 > i11 - i13) {
            throw B3.d();
        }
        int i14 = w10.f53634e + 1;
        w10.f53634e = i14;
        if (i14 >= 100) {
            throw new B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i13 + i12;
        interfaceC4599f4.g(obj, bArr, i13, i15, w10);
        w10.f53634e--;
        w10.f53632c = obj;
        return i15;
    }

    public static int g(byte[] bArr, int i10, W2 w10) throws B3 {
        int iJ = j(bArr, i10, w10);
        int i11 = w10.f53630a;
        if (i11 < 0) {
            throw B3.b();
        }
        if (i11 > bArr.length - iJ) {
            throw B3.d();
        }
        if (i11 == 0) {
            w10.f53632c = X2.f53652b;
            return iJ;
        }
        w10.f53632c = X2.g(bArr, iJ, i11);
        return iJ + i11;
    }

    public static int h(InterfaceC4599f4<?> interfaceC4599f4, int i10, byte[] bArr, int i11, int i12, C3<?> c10, W2 w10) throws IOException {
        AbstractC4695t3 abstractC4695t3A = interfaceC4599f4.a();
        InterfaceC4599f4<?> interfaceC4599f5 = interfaceC4599f4;
        byte[] bArr2 = bArr;
        int i13 = i12;
        W2 w11 = w10;
        int iF = f(abstractC4695t3A, interfaceC4599f5, bArr2, i11, i13, w11);
        interfaceC4599f5.c(abstractC4695t3A);
        w11.f53632c = abstractC4695t3A;
        c10.add(abstractC4695t3A);
        while (iF < i13) {
            W2 w12 = w11;
            int i14 = i13;
            int iJ = j(bArr2, iF, w12);
            if (i10 != w12.f53630a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC4599f4<?> interfaceC4599f6 = interfaceC4599f5;
            AbstractC4695t3 abstractC4695t3A2 = interfaceC4599f6.a();
            iF = f(abstractC4695t3A2, interfaceC4599f6, bArr3, iJ, i14, w12);
            interfaceC4599f5 = interfaceC4599f6;
            bArr2 = bArr3;
            i13 = i14;
            w11 = w12;
            interfaceC4599f5.c(abstractC4695t3A2);
            w11.f53632c = abstractC4695t3A2;
            c10.add(abstractC4695t3A2);
        }
        return iF;
    }

    public static int i(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int j(byte[] bArr, int i10, W2 w10) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return d(b10, bArr, i11, w10);
        }
        w10.f53630a = b10;
        return i11;
    }

    public static int k(byte[] bArr, int i10, W2 w10) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            w10.f53631b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        w10.f53631b = j11;
        return i12;
    }

    public static long l(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }
}
