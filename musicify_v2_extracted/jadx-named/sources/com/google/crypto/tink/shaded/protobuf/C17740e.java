package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17740e {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f56903a;

        /* JADX INFO: renamed from: b */
        public long f56904b;

        /* JADX INFO: renamed from: c */
        public Object f56905c;

        /* JADX INFO: renamed from: d */
        public final C17760o f56906d;

        public a(C17760o c17760o) {
            c17760o.getClass();
            this.f56906d = c17760o;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m22693a(byte[] bArr, int i10, a aVar) throws C17777z {
        int iM22703k = m22703k(bArr, i10, aVar);
        int i11 = aVar.f56903a;
        if (i11 < 0) {
            throw C17777z.m23019d();
        }
        if (i11 > bArr.length - iM22703k) {
            throw C17777z.m23021f();
        }
        if (i11 == 0) {
            aVar.f56905c = AbstractC17746h.f56916b;
            return iM22703k;
        }
        aVar.f56905c = AbstractC17746h.m22794f(bArr, iM22703k, i11);
        return iM22703k + i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m22694b(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: c */
    public static long m22695c(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: d */
    public static int m22696d(InterfaceC17743f0 interfaceC17743f0, byte[] bArr, int i10, int i11, int i12, a aVar) throws IOException {
        C17725T c17725t = (C17725T) interfaceC17743f0;
        Object objMo22662d = c17725t.mo22662d();
        int iM22646G = c17725t.m22646G(objMo22662d, bArr, i10, i11, i12, aVar);
        c17725t.mo22660b(objMo22662d);
        aVar.f56905c = objMo22662d;
        return iM22646G;
    }

    /* JADX INFO: renamed from: e */
    public static int m22697e(InterfaceC17743f0 interfaceC17743f0, byte[] bArr, int i10, int i11, a aVar) throws IOException {
        int iM22702j = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM22702j = m22702j(i12, bArr, iM22702j, aVar);
            i12 = aVar.f56903a;
        }
        int i13 = iM22702j;
        if (i12 < 0 || i12 > i11 - i13) {
            throw C17777z.m23021f();
        }
        Object objMo22662d = interfaceC17743f0.mo22662d();
        int i14 = i13 + i12;
        interfaceC17743f0.mo22659a(objMo22662d, bArr, i13, i14, aVar);
        interfaceC17743f0.mo22660b(objMo22662d);
        aVar.f56905c = objMo22662d;
        return i14;
    }

    /* JADX INFO: renamed from: f */
    public static int m22698f(InterfaceC17743f0<?> interfaceC17743f0, int i10, byte[] bArr, int i11, int i12, C17776y.d<?> dVar, a aVar) throws IOException {
        int iM22697e = m22697e(interfaceC17743f0, bArr, i11, i12, aVar);
        dVar.add(aVar.f56905c);
        while (iM22697e < i12) {
            int iM22703k = m22703k(bArr, iM22697e, aVar);
            if (i10 != aVar.f56903a) {
                break;
            }
            iM22697e = m22697e(interfaceC17743f0, bArr, iM22703k, i12, aVar);
            dVar.add(aVar.f56905c);
        }
        return iM22697e;
    }

    /* JADX INFO: renamed from: g */
    public static int m22699g(byte[] bArr, int i10, a aVar) throws C17777z {
        int iM22703k = m22703k(bArr, i10, aVar);
        int i11 = aVar.f56903a;
        if (i11 < 0) {
            throw C17777z.m23019d();
        }
        if (i11 == 0) {
            aVar.f56905c = "";
            return iM22703k;
        }
        aVar.f56905c = new String(bArr, iM22703k, i11, C17776y.f57012a);
        return iM22703k + i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m22700h(byte[] bArr, int i10, a aVar) throws C17777z {
        int iM22703k = m22703k(bArr, i10, aVar);
        int i11 = aVar.f56903a;
        if (i11 < 0) {
            throw C17777z.m23019d();
        }
        if (i11 == 0) {
            aVar.f56905c = "";
            return iM22703k;
        }
        aVar.f56905c = C17765q0.f56992a.mo22979a(bArr, iM22703k, i11);
        return iM22703k + i11;
    }

    /* JADX INFO: renamed from: i */
    public static int m22701i(int i10, byte[] bArr, int i11, int i12, C17757m0 c17757m0, a aVar) throws C17777z {
        if ((i10 >>> 3) == 0) {
            throw new C17777z("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM22705m = m22705m(bArr, i11, aVar);
            c17757m0.m22925b(i10, Long.valueOf(aVar.f56904b));
            return iM22705m;
        }
        if (i13 == 1) {
            c17757m0.m22925b(i10, Long.valueOf(m22695c(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM22703k = m22703k(bArr, i11, aVar);
            int i14 = aVar.f56903a;
            if (i14 < 0) {
                throw C17777z.m23019d();
            }
            if (i14 > bArr.length - iM22703k) {
                throw C17777z.m23021f();
            }
            if (i14 == 0) {
                c17757m0.m22925b(i10, AbstractC17746h.f56916b);
            } else {
                c17757m0.m22925b(i10, AbstractC17746h.m22794f(bArr, iM22703k, i14));
            }
            return iM22703k + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C17777z("Protocol message contained an invalid tag (zero).");
            }
            c17757m0.m22925b(i10, Integer.valueOf(m22694b(i11, bArr)));
            return i11 + 4;
        }
        C17757m0 c17757m1 = new C17757m0();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (i11 < i12) {
            int iM22703k2 = m22703k(bArr, i11, aVar);
            int i17 = aVar.f56903a;
            if (i17 == i15) {
                i16 = i17;
                i11 = iM22703k2;
                break;
            }
            i11 = m22701i(i17, bArr, iM22703k2, i12, c17757m1, aVar);
            i16 = i17;
        }
        if (i11 > i12 || i16 != i15) {
            throw C17777z.m23020e();
        }
        c17757m0.m22925b(i10, c17757m1);
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public static int m22702j(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f56903a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f56903a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f56903a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f56903a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f56903a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m22703k(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m22702j(b10, bArr, i11, aVar);
        }
        aVar.f56903a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: l */
    public static int m22704l(int i10, byte[] bArr, int i11, int i12, C17776y.d<?> dVar, a aVar) {
        C17775x c17775x = (C17775x) dVar;
        int iM22703k = m22703k(bArr, i11, aVar);
        c17775x.m23010e(aVar.f56903a);
        while (iM22703k < i12) {
            int iM22703k2 = m22703k(bArr, iM22703k, aVar);
            if (i10 != aVar.f56903a) {
                break;
            }
            iM22703k = m22703k(bArr, iM22703k2, aVar);
            c17775x.m23010e(aVar.f56903a);
        }
        return iM22703k;
    }

    /* JADX INFO: renamed from: m */
    public static int m22705m(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            aVar.f56904b = j10;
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
        aVar.f56904b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: n */
    public static int m22706n(int i10, byte[] bArr, int i11, int i12, a aVar) throws C17777z {
        if ((i10 >>> 3) == 0) {
            throw new C17777z("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m22705m(bArr, i11, aVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m22703k(bArr, i11, aVar) + aVar.f56903a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C17777z("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = m22703k(bArr, i11, aVar);
            i15 = aVar.f56903a;
            if (i15 == i14) {
                break;
            }
            i11 = m22706n(i15, bArr, i11, i12, aVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw C17777z.m23020e();
        }
        return i11;
    }
}
