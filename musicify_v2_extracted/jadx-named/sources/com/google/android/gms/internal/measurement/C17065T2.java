package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17065T2 {
    /* JADX INFO: renamed from: a */
    public static int m21313a(int i10, byte[] bArr, int i11, int i12, C17086W2 c17086w2) throws C16941B3 {
        if ((i10 >>> 3) == 0) {
            throw new C16941B3("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m21323k(bArr, i11, c17086w2);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m21322j(bArr, i11, c17086w2) + c17086w2.f55073a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C16941B3("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = m21322j(bArr, i11, c17086w2);
            i15 = c17086w2.f55073a;
            if (i15 == i14) {
                break;
            }
            i11 = m21313a(i15, bArr, i11, i12, c17086w2);
        }
        if (i11 > i12 || i15 != i14) {
            throw C16941B3.m20741c();
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m21314b(int i10, byte[] bArr, int i11, int i12, InterfaceC16948C3<?> interfaceC16948C3, C17086W2 c17086w2) {
        C17275w3 c17275w3 = (C17275w3) interfaceC16948C3;
        int iM21322j = m21322j(bArr, i11, c17086w2);
        c17275w3.m21745f(c17086w2.f55073a);
        while (iM21322j < i12) {
            int iM21322j2 = m21322j(bArr, iM21322j, c17086w2);
            if (i10 != c17086w2.f55073a) {
                break;
            }
            iM21322j = m21322j(bArr, iM21322j2, c17086w2);
            c17275w3.m21745f(c17086w2.f55073a);
        }
        return iM21322j;
    }

    /* JADX INFO: renamed from: c */
    public static int m21315c(int i10, byte[] bArr, int i11, int i12, C17220o4 c17220o4, C17086W2 c17086w2) throws C16941B3 {
        if ((i10 >>> 3) == 0) {
            throw new C16941B3("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM21323k = m21323k(bArr, i11, c17086w2);
            c17220o4.m21627c(i10, Long.valueOf(c17086w2.f55074b));
            return iM21323k;
        }
        if (i13 == 1) {
            c17220o4.m21627c(i10, Long.valueOf(m21324l(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM21322j = m21322j(bArr, i11, c17086w2);
            int i14 = c17086w2.f55073a;
            if (i14 < 0) {
                throw C16941B3.m20740b();
            }
            if (i14 > bArr.length - iM21322j) {
                throw C16941B3.m20742d();
            }
            if (i14 == 0) {
                c17220o4.m21627c(i10, AbstractC17093X2.f55096b);
            } else {
                c17220o4.m21627c(i10, AbstractC17093X2.m21378g(bArr, iM21322j, i14));
            }
            return iM21322j + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C16941B3("Protocol message contained an invalid tag (zero).");
            }
            c17220o4.m21627c(i10, Integer.valueOf(m21321i(i11, bArr)));
            return i11 + 4;
        }
        C17220o4 c17220o5 = new C17220o4();
        int i15 = (i10 & (-8)) | 4;
        int i16 = c17086w2.f55077e + 1;
        c17086w2.f55077e = i16;
        if (i16 >= 100) {
            throw new C16941B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i11 < i12) {
            int iM21322j2 = m21322j(bArr, i11, c17086w2);
            int i18 = c17086w2.f55073a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iM21322j2;
                break;
            }
            i11 = m21315c(i18, bArr, iM21322j2, i12, c17220o5, c17086w2);
            i17 = i18;
        }
        c17086w2.f55077e--;
        if (i11 > i12 || i17 != i15) {
            throw C16941B3.m20741c();
        }
        c17220o4.m21627c(i10, c17220o5);
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public static int m21316d(int i10, byte[] bArr, int i11, C17086W2 c17086w2) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            c17086w2.f55073a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            c17086w2.f55073a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c17086w2.f55073a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c17086w2.f55073a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c17086w2.f55073a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: e */
    public static <T> int m21317e(Object obj, InterfaceC17156f4<T> interfaceC17156f4, byte[] bArr, int i10, int i11, int i12, C17086W2 c17086w2) throws IOException {
        C17087W3 c17087w3 = (C17087W3) interfaceC17156f4;
        int i13 = c17086w2.f55077e + 1;
        c17086w2.f55077e = i13;
        if (i13 >= 100) {
            throw new C16941B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM21361k = c17087w3.m21361k(obj, bArr, i10, i11, i12, c17086w2);
        c17086w2.f55077e--;
        c17086w2.f55075c = obj;
        return iM21361k;
    }

    /* JADX INFO: renamed from: f */
    public static <T> int m21318f(Object obj, InterfaceC17156f4<T> interfaceC17156f4, byte[] bArr, int i10, int i11, C17086W2 c17086w2) throws IOException {
        int iM21316d = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM21316d = m21316d(i12, bArr, iM21316d, c17086w2);
            i12 = c17086w2.f55073a;
        }
        int i13 = iM21316d;
        if (i12 < 0 || i12 > i11 - i13) {
            throw C16941B3.m20742d();
        }
        int i14 = c17086w2.f55077e + 1;
        c17086w2.f55077e = i14;
        if (i14 >= 100) {
            throw new C16941B3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i13 + i12;
        interfaceC17156f4.mo21357g(obj, bArr, i13, i15, c17086w2);
        c17086w2.f55077e--;
        c17086w2.f55075c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: g */
    public static int m21319g(byte[] bArr, int i10, C17086W2 c17086w2) throws C16941B3 {
        int iM21322j = m21322j(bArr, i10, c17086w2);
        int i11 = c17086w2.f55073a;
        if (i11 < 0) {
            throw C16941B3.m20740b();
        }
        if (i11 > bArr.length - iM21322j) {
            throw C16941B3.m20742d();
        }
        if (i11 == 0) {
            c17086w2.f55075c = AbstractC17093X2.f55096b;
            return iM21322j;
        }
        c17086w2.f55075c = AbstractC17093X2.m21378g(bArr, iM21322j, i11);
        return iM21322j + i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m21320h(InterfaceC17156f4<?> interfaceC17156f4, int i10, byte[] bArr, int i11, int i12, InterfaceC16948C3<?> interfaceC16948C3, C17086W2 c17086w2) throws IOException {
        AbstractC17254t3 abstractC17254t3Mo21351a = interfaceC17156f4.mo21351a();
        InterfaceC17156f4<?> interfaceC17156f5 = interfaceC17156f4;
        byte[] bArr2 = bArr;
        int i13 = i12;
        C17086W2 c17086w3 = c17086w2;
        int iM21318f = m21318f(abstractC17254t3Mo21351a, interfaceC17156f5, bArr2, i11, i13, c17086w3);
        interfaceC17156f5.mo21353c(abstractC17254t3Mo21351a);
        c17086w3.f55075c = abstractC17254t3Mo21351a;
        interfaceC16948C3.add(abstractC17254t3Mo21351a);
        while (iM21318f < i13) {
            C17086W2 c17086w4 = c17086w3;
            int i14 = i13;
            int iM21322j = m21322j(bArr2, iM21318f, c17086w4);
            if (i10 != c17086w4.f55073a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC17156f4<?> interfaceC17156f6 = interfaceC17156f5;
            AbstractC17254t3 abstractC17254t3Mo21351a2 = interfaceC17156f6.mo21351a();
            iM21318f = m21318f(abstractC17254t3Mo21351a2, interfaceC17156f6, bArr3, iM21322j, i14, c17086w4);
            interfaceC17156f5 = interfaceC17156f6;
            bArr2 = bArr3;
            i13 = i14;
            c17086w3 = c17086w4;
            interfaceC17156f5.mo21353c(abstractC17254t3Mo21351a2);
            c17086w3.f55075c = abstractC17254t3Mo21351a2;
            interfaceC16948C3.add(abstractC17254t3Mo21351a2);
        }
        return iM21318f;
    }

    /* JADX INFO: renamed from: i */
    public static int m21321i(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: j */
    public static int m21322j(byte[] bArr, int i10, C17086W2 c17086w2) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m21316d(b10, bArr, i11, c17086w2);
        }
        c17086w2.f55073a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: k */
    public static int m21323k(byte[] bArr, int i10, C17086W2 c17086w2) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            c17086w2.f55074b = j10;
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
        c17086w2.f55074b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: l */
    public static long m21324l(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }
}
