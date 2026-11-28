package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 {
    public static int a(byte[] bArr, int i10, N0 n10) throws B1 {
        int iG = g(bArr, i10, n10);
        int i11 = n10.f53980a;
        if (i11 < 0) {
            throw new B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iG) {
            throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            n10.f53982c = U0.f54039b;
            return iG;
        }
        n10.f53982c = U0.u(bArr, iG, i11);
        return iG + i11;
    }

    public static int b(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int c(T1 t9, int i10, byte[] bArr, int i11, int i12, InterfaceC4821u1 interfaceC4821u1, N0 n10) throws IOException {
        AbstractC4802p1 abstractC4802p1D = t9.d();
        T1 t10 = t9;
        byte[] bArr2 = bArr;
        int i13 = i12;
        N0 n11 = n10;
        int iL = l(abstractC4802p1D, t10, bArr2, i11, i13, n11);
        t10.a(abstractC4802p1D);
        n11.f53982c = abstractC4802p1D;
        interfaceC4821u1.add(abstractC4802p1D);
        while (iL < i13) {
            N0 n12 = n11;
            int i14 = i13;
            int iG = g(bArr2, iL, n12);
            if (i10 != n12.f53980a) {
                break;
            }
            byte[] bArr3 = bArr2;
            T1 t11 = t10;
            AbstractC4802p1 abstractC4802p1D2 = t11.d();
            iL = l(abstractC4802p1D2, t11, bArr3, iG, i14, n12);
            t10 = t11;
            bArr2 = bArr3;
            i13 = i14;
            n11 = n12;
            t10.a(abstractC4802p1D2);
            n11.f53982c = abstractC4802p1D2;
            interfaceC4821u1.add(abstractC4802p1D2);
        }
        return iL;
    }

    public static int d(byte[] bArr, int i10, InterfaceC4821u1 interfaceC4821u1, N0 n10) throws IOException {
        C4806q1 c4806q1 = (C4806q1) interfaceC4821u1;
        int iG = g(bArr, i10, n10);
        int i11 = n10.f53980a;
        if (i11 < 0) {
            throw new B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iG) {
            throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = i11 + iG;
        while (iG < i12) {
            iG = g(bArr, iG, n10);
            c4806q1.f(n10.f53980a);
        }
        if (iG == i12) {
            return iG;
        }
        throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[PHI: r5
      0x00a3: PHI (r5v6 byte) = (r5v5 byte), (r5v9 byte) binds: [B:45:0x009e, B:47:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00bb A[SYNTHETIC] */
    public static int e(byte[] bArr, int i10, N0 n10) throws B1 {
        int iG = g(bArr, i10, n10);
        int i11 = n10.f53980a;
        if (i11 < 0) {
            throw new B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            n10.f53982c = "";
            return iG;
        }
        int i12 = C4799o2.f54154a;
        int length = bArr.length;
        if ((((length - iG) - i11) | iG | i11) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iG), Integer.valueOf(i11)));
        }
        int i13 = iG + i11;
        char[] cArr = new char[i11];
        int i14 = 0;
        while (iG < i13) {
            byte b10 = bArr[iG];
            if (b10 < 0) {
                break;
            }
            iG++;
            cArr[i14] = (char) b10;
            i14++;
        }
        while (iG < i13) {
            int i15 = iG + 1;
            byte b11 = bArr[iG];
            if (b11 >= 0) {
                cArr[i14] = (char) b11;
                i14++;
                iG = i15;
                while (iG < i13) {
                    byte b12 = bArr[iG];
                    if (b12 < 0) {
                        break;
                    }
                    iG++;
                    cArr[i14] = (char) b12;
                    i14++;
                }
            } else {
                if (b11 >= -32) {
                    if (b11 >= -16) {
                        if (i15 >= i13 - 2) {
                            throw new B1("Protocol message had invalid UTF-8.");
                        }
                        byte b13 = bArr[i15];
                        int i16 = iG + 3;
                        byte b14 = bArr[iG + 2];
                        iG += 4;
                        byte b15 = bArr[i16];
                        if (!R6.b.n(b13)) {
                            if ((((b13 + 112) + (b11 << 28)) >> 30) == 0 && !R6.b.n(b14) && !R6.b.n(b15)) {
                                int i17 = ((b13 & 63) << 12) | ((b11 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                                cArr[i14] = (char) ((i17 >>> 10) + 55232);
                                cArr[i14 + 1] = (char) ((i17 & 1023) + 56320);
                                i14 += 2;
                            }
                        }
                        throw new B1("Protocol message had invalid UTF-8.");
                    }
                    if (i15 >= i13 - 1) {
                        throw new B1("Protocol message had invalid UTF-8.");
                    }
                    int i18 = i14 + 1;
                    int i19 = iG + 2;
                    byte b16 = bArr[i15];
                    iG += 3;
                    byte b17 = bArr[i19];
                    if (!R6.b.n(b16)) {
                        if (b11 != -32) {
                            if (b11 != -19) {
                                if (!R6.b.n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!R6.b.n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            }
                        } else if (b16 >= -96) {
                            b11 = -32;
                            if (b11 != -19) {
                                if (!R6.b.n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!R6.b.n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            }
                        }
                    }
                    throw new B1("Protocol message had invalid UTF-8.");
                }
                if (i15 >= i13) {
                    throw new B1("Protocol message had invalid UTF-8.");
                }
                int i20 = i14 + 1;
                iG += 2;
                byte b18 = bArr[i15];
                if (b11 < -62 || R6.b.n(b18)) {
                    throw new B1("Protocol message had invalid UTF-8.");
                }
                cArr[i14] = (char) ((b18 & 63) | ((b11 & 31) << 6));
                i14 = i20;
            }
        }
        n10.f53982c = new String(cArr, 0, i14);
        return i13;
    }

    public static int f(int i10, byte[] bArr, int i11, int i12, C4763f2 c4763f2, N0 n10) throws B1 {
        if ((i10 >>> 3) == 0) {
            throw new B1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iJ = j(bArr, i11, n10);
            c4763f2.c(i10, Long.valueOf(n10.f53981b));
            return iJ;
        }
        if (i13 == 1) {
            c4763f2.c(i10, Long.valueOf(n(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iG = g(bArr, i11, n10);
            int i14 = n10.f53980a;
            if (i14 < 0) {
                throw new B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iG) {
                throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c4763f2.c(i10, U0.f54039b);
            } else {
                c4763f2.c(i10, U0.u(bArr, iG, i14));
            }
            return iG + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new B1("Protocol message contained an invalid tag (zero).");
            }
            c4763f2.c(i10, Integer.valueOf(b(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C4763f2 c4763f2B = C4763f2.b();
        int i16 = n10.f53984e + 1;
        n10.f53984e = i16;
        o(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iG2 = g(bArr, i11, n10);
            int i18 = n10.f53980a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iG2;
                break;
            }
            i11 = f(i18, bArr, iG2, i12, c4763f2B, n10);
            i17 = i18;
        }
        n10.f53984e--;
        if (i11 > i12 || i17 != i15) {
            throw new B1("Failed to parse the message.");
        }
        c4763f2.c(i10, c4763f2B);
        return i11;
    }

    public static int g(byte[] bArr, int i10, N0 n10) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return h(b10, bArr, i11, n10);
        }
        n10.f53980a = b10;
        return i11;
    }

    public static int h(int i10, byte[] bArr, int i11, N0 n10) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            n10.f53980a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            n10.f53980a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            n10.f53980a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            n10.f53980a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                n10.f53980a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int i(int i10, byte[] bArr, int i11, int i12, InterfaceC4821u1 interfaceC4821u1, N0 n10) {
        C4806q1 c4806q1 = (C4806q1) interfaceC4821u1;
        int iG = g(bArr, i11, n10);
        c4806q1.f(n10.f53980a);
        while (iG < i12) {
            int iG2 = g(bArr, iG, n10);
            if (i10 != n10.f53980a) {
                break;
            }
            iG = g(bArr, iG2, n10);
            c4806q1.f(n10.f53980a);
        }
        return iG;
    }

    public static int j(byte[] bArr, int i10, N0 n10) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            n10.f53981b = j10;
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
        n10.f53981b = j11;
        return i12;
    }

    public static int k(Object obj, T1 t9, byte[] bArr, int i10, int i11, int i12, N0 n10) throws IOException {
        int i13 = n10.f53984e + 1;
        n10.f53984e = i13;
        o(i13);
        int iU = ((O1) t9).u(obj, bArr, i10, i11, i12, n10);
        n10.f53984e--;
        n10.f53982c = obj;
        return iU;
    }

    public static int l(Object obj, T1 t9, byte[] bArr, int i10, int i11, N0 n10) throws IOException {
        int iH = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iH = h(i12, bArr, iH, n10);
            i12 = n10.f53980a;
        }
        int i13 = iH;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = n10.f53984e + 1;
        n10.f53984e = i14;
        o(i14);
        int i15 = i13 + i12;
        t9.i(obj, bArr, i13, i15, n10);
        n10.f53984e--;
        n10.f53982c = obj;
        return i15;
    }

    public static int m(int i10, byte[] bArr, int i11, int i12, N0 n10) throws B1 {
        if ((i10 >>> 3) == 0) {
            throw new B1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return j(bArr, i11, n10);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return g(bArr, i11, n10) + n10.f53980a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new B1("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = n10.f53984e + 1;
        n10.f53984e = i15;
        o(i15);
        int i16 = 0;
        while (i11 < i12) {
            i11 = g(bArr, i11, n10);
            i16 = n10.f53980a;
            if (i16 == i14) {
                break;
            }
            i11 = m(i16, bArr, i11, i12, n10);
        }
        n10.f53984e--;
        if (i11 > i12 || i16 != i14) {
            throw new B1("Failed to parse the message.");
        }
        return i11;
    }

    public static long n(int i10, byte[] bArr) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    public static void o(int i10) throws B1 {
        if (i10 >= 100) {
            throw new B1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
