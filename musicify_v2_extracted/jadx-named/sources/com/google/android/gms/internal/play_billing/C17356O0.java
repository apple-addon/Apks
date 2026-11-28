package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import p363R6.C5033b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17356O0 {
    /* JADX INFO: renamed from: a */
    public static int m21871a(byte[] bArr, int i10, C17352N0 c17352n0) throws C17305B1 {
        int iM21877g = m21877g(bArr, i10, c17352n0);
        int i11 = c17352n0.f55425a;
        if (i11 < 0) {
            throw new C17305B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iM21877g) {
            throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            c17352n0.f55427c = AbstractC17379U0.f55484b;
            return iM21877g;
        }
        c17352n0.f55427c = AbstractC17379U0.m21933u(bArr, iM21877g, i11);
        return iM21877g + i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m21872b(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    /* JADX INFO: renamed from: c */
    public static int m21873c(InterfaceC17376T1 interfaceC17376T1, int i10, byte[] bArr, int i11, int i12, InterfaceC17502u1 interfaceC17502u1, C17352N0 c17352n0) throws IOException {
        AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1.mo21902d();
        InterfaceC17376T1 interfaceC17376T2 = interfaceC17376T1;
        byte[] bArr2 = bArr;
        int i13 = i12;
        C17352N0 c17352n1 = c17352n0;
        int iM21882l = m21882l(abstractC17479p1Mo21902d, interfaceC17376T2, bArr2, i11, i13, c17352n1);
        interfaceC17376T2.mo21899a(abstractC17479p1Mo21902d);
        c17352n1.f55427c = abstractC17479p1Mo21902d;
        interfaceC17502u1.add(abstractC17479p1Mo21902d);
        while (iM21882l < i13) {
            C17352N0 c17352n2 = c17352n1;
            int i14 = i13;
            int iM21877g = m21877g(bArr2, iM21882l, c17352n2);
            if (i10 != c17352n2.f55425a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC17376T1 interfaceC17376T3 = interfaceC17376T2;
            AbstractC17479p1 abstractC17479p1Mo21902d2 = interfaceC17376T3.mo21902d();
            iM21882l = m21882l(abstractC17479p1Mo21902d2, interfaceC17376T3, bArr3, iM21877g, i14, c17352n2);
            interfaceC17376T2 = interfaceC17376T3;
            bArr2 = bArr3;
            i13 = i14;
            c17352n1 = c17352n2;
            interfaceC17376T2.mo21899a(abstractC17479p1Mo21902d2);
            c17352n1.f55427c = abstractC17479p1Mo21902d2;
            interfaceC17502u1.add(abstractC17479p1Mo21902d2);
        }
        return iM21882l;
    }

    /* JADX INFO: renamed from: d */
    public static int m21874d(byte[] bArr, int i10, InterfaceC17502u1 interfaceC17502u1, C17352N0 c17352n0) throws IOException {
        C17484q1 c17484q1 = (C17484q1) interfaceC17502u1;
        int iM21877g = m21877g(bArr, i10, c17352n0);
        int i11 = c17352n0.f55425a;
        if (i11 < 0) {
            throw new C17305B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iM21877g) {
            throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = i11 + iM21877g;
        while (iM21877g < i12) {
            iM21877g = m21877g(bArr, iM21877g, c17352n0);
            c17484q1.m22141f(c17352n0.f55425a);
        }
        if (iM21877g == i12) {
            return iM21877g;
        }
        throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[PHI: r5
      0x00a3: PHI (r5v6 byte) = (r5v5 byte), (r5v9 byte) binds: [B:45:0x009e, B:47:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00bb A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static int m21875e(byte[] bArr, int i10, C17352N0 c17352n0) throws C17305B1 {
        int iM21877g = m21877g(bArr, i10, c17352n0);
        int i11 = c17352n0.f55425a;
        if (i11 < 0) {
            throw new C17305B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            c17352n0.f55427c = "";
            return iM21877g;
        }
        int i12 = C17475o2.f55599a;
        int length = bArr.length;
        if ((((length - iM21877g) - i11) | iM21877g | i11) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM21877g), Integer.valueOf(i11)));
        }
        int i13 = iM21877g + i11;
        char[] cArr = new char[i11];
        int i14 = 0;
        while (iM21877g < i13) {
            byte b10 = bArr[iM21877g];
            if (b10 < 0) {
                break;
            }
            iM21877g++;
            cArr[i14] = (char) b10;
            i14++;
        }
        while (iM21877g < i13) {
            int i15 = iM21877g + 1;
            byte b11 = bArr[iM21877g];
            if (b11 >= 0) {
                cArr[i14] = (char) b11;
                i14++;
                iM21877g = i15;
                while (iM21877g < i13) {
                    byte b12 = bArr[iM21877g];
                    if (b12 < 0) {
                        break;
                    }
                    iM21877g++;
                    cArr[i14] = (char) b12;
                    i14++;
                }
            } else {
                if (b11 >= -32) {
                    if (b11 >= -16) {
                        if (i15 >= i13 - 2) {
                            throw new C17305B1("Protocol message had invalid UTF-8.");
                        }
                        byte b13 = bArr[i15];
                        int i16 = iM21877g + 3;
                        byte b14 = bArr[iM21877g + 2];
                        iM21877g += 4;
                        byte b15 = bArr[i16];
                        if (!C5033b.m7338n(b13)) {
                            if ((((b13 + 112) + (b11 << 28)) >> 30) == 0 && !C5033b.m7338n(b14) && !C5033b.m7338n(b15)) {
                                int i17 = ((b13 & 63) << 12) | ((b11 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                                cArr[i14] = (char) ((i17 >>> 10) + 55232);
                                cArr[i14 + 1] = (char) ((i17 & 1023) + 56320);
                                i14 += 2;
                            }
                        }
                        throw new C17305B1("Protocol message had invalid UTF-8.");
                    }
                    if (i15 >= i13 - 1) {
                        throw new C17305B1("Protocol message had invalid UTF-8.");
                    }
                    int i18 = i14 + 1;
                    int i19 = iM21877g + 2;
                    byte b16 = bArr[i15];
                    iM21877g += 3;
                    byte b17 = bArr[i19];
                    if (!C5033b.m7338n(b16)) {
                        if (b11 != -32) {
                            if (b11 != -19) {
                                if (!C5033b.m7338n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!C5033b.m7338n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            }
                        } else if (b16 >= -96) {
                            b11 = -32;
                            if (b11 != -19) {
                                if (!C5033b.m7338n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!C5033b.m7338n(b17)) {
                                    cArr[i14] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i14 = i18;
                                }
                            }
                        }
                    }
                    throw new C17305B1("Protocol message had invalid UTF-8.");
                }
                if (i15 >= i13) {
                    throw new C17305B1("Protocol message had invalid UTF-8.");
                }
                int i20 = i14 + 1;
                iM21877g += 2;
                byte b18 = bArr[i15];
                if (b11 < -62 || C5033b.m7338n(b18)) {
                    throw new C17305B1("Protocol message had invalid UTF-8.");
                }
                cArr[i14] = (char) ((b18 & 63) | ((b11 & 31) << 6));
                i14 = i20;
            }
        }
        c17352n0.f55427c = new String(cArr, 0, i14);
        return i13;
    }

    /* JADX INFO: renamed from: f */
    public static int m21876f(int i10, byte[] bArr, int i11, int i12, C17430f2 c17430f2, C17352N0 c17352n0) throws C17305B1 {
        if ((i10 >>> 3) == 0) {
            throw new C17305B1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM21880j = m21880j(bArr, i11, c17352n0);
            c17430f2.m22053c(i10, Long.valueOf(c17352n0.f55426b));
            return iM21880j;
        }
        if (i13 == 1) {
            c17430f2.m22053c(i10, Long.valueOf(m21884n(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM21877g = m21877g(bArr, i11, c17352n0);
            int i14 = c17352n0.f55425a;
            if (i14 < 0) {
                throw new C17305B1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iM21877g) {
                throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c17430f2.m22053c(i10, AbstractC17379U0.f55484b);
            } else {
                c17430f2.m22053c(i10, AbstractC17379U0.m21933u(bArr, iM21877g, i14));
            }
            return iM21877g + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C17305B1("Protocol message contained an invalid tag (zero).");
            }
            c17430f2.m22053c(i10, Integer.valueOf(m21872b(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C17430f2 c17430f2M22051b = C17430f2.m22051b();
        int i16 = c17352n0.f55429e + 1;
        c17352n0.f55429e = i16;
        m21885o(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iM21877g2 = m21877g(bArr, i11, c17352n0);
            int i18 = c17352n0.f55425a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iM21877g2;
                break;
            }
            i11 = m21876f(i18, bArr, iM21877g2, i12, c17430f2M22051b, c17352n0);
            i17 = i18;
        }
        c17352n0.f55429e--;
        if (i11 > i12 || i17 != i15) {
            throw new C17305B1("Failed to parse the message.");
        }
        c17430f2.m22053c(i10, c17430f2M22051b);
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m21877g(byte[] bArr, int i10, C17352N0 c17352n0) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m21878h(b10, bArr, i11, c17352n0);
        }
        c17352n0.f55425a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m21878h(int i10, byte[] bArr, int i11, C17352N0 c17352n0) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            c17352n0.f55425a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c17352n0.f55425a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c17352n0.f55425a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c17352n0.f55425a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c17352n0.f55425a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m21879i(int i10, byte[] bArr, int i11, int i12, InterfaceC17502u1 interfaceC17502u1, C17352N0 c17352n0) {
        C17484q1 c17484q1 = (C17484q1) interfaceC17502u1;
        int iM21877g = m21877g(bArr, i11, c17352n0);
        c17484q1.m22141f(c17352n0.f55425a);
        while (iM21877g < i12) {
            int iM21877g2 = m21877g(bArr, iM21877g, c17352n0);
            if (i10 != c17352n0.f55425a) {
                break;
            }
            iM21877g = m21877g(bArr, iM21877g2, c17352n0);
            c17484q1.m22141f(c17352n0.f55425a);
        }
        return iM21877g;
    }

    /* JADX INFO: renamed from: j */
    public static int m21880j(byte[] bArr, int i10, C17352N0 c17352n0) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c17352n0.f55426b = j10;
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
        c17352n0.f55426b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: k */
    public static int m21881k(Object obj, InterfaceC17376T1 interfaceC17376T1, byte[] bArr, int i10, int i11, int i12, C17352N0 c17352n0) throws IOException {
        int i13 = c17352n0.f55429e + 1;
        c17352n0.f55429e = i13;
        m21885o(i13);
        int iM21917u = ((C17357O1) interfaceC17376T1).m21917u(obj, bArr, i10, i11, i12, c17352n0);
        c17352n0.f55429e--;
        c17352n0.f55427c = obj;
        return iM21917u;
    }

    /* JADX INFO: renamed from: l */
    public static int m21882l(Object obj, InterfaceC17376T1 interfaceC17376T1, byte[] bArr, int i10, int i11, C17352N0 c17352n0) throws IOException {
        int iM21878h = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM21878h = m21878h(i12, bArr, iM21878h, c17352n0);
            i12 = c17352n0.f55425a;
        }
        int i13 = iM21878h;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c17352n0.f55429e + 1;
        c17352n0.f55429e = i14;
        m21885o(i14);
        int i15 = i13 + i12;
        interfaceC17376T1.mo21907i(obj, bArr, i13, i15, c17352n0);
        c17352n0.f55429e--;
        c17352n0.f55427c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: m */
    public static int m21883m(int i10, byte[] bArr, int i11, int i12, C17352N0 c17352n0) throws C17305B1 {
        if ((i10 >>> 3) == 0) {
            throw new C17305B1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m21880j(bArr, i11, c17352n0);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m21877g(bArr, i11, c17352n0) + c17352n0.f55425a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C17305B1("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = c17352n0.f55429e + 1;
        c17352n0.f55429e = i15;
        m21885o(i15);
        int i16 = 0;
        while (i11 < i12) {
            i11 = m21877g(bArr, i11, c17352n0);
            i16 = c17352n0.f55425a;
            if (i16 == i14) {
                break;
            }
            i11 = m21883m(i16, bArr, i11, i12, c17352n0);
        }
        c17352n0.f55429e--;
        if (i11 > i12 || i16 != i14) {
            throw new C17305B1("Failed to parse the message.");
        }
        return i11;
    }

    /* JADX INFO: renamed from: n */
    public static long m21884n(int i10, byte[] bArr) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: o */
    public static void m21885o(int i10) throws C17305B1 {
        if (i10 >= 100) {
            throw new C17305B1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
