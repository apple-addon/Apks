package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4854e {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f55430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f55431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C4864o f55432d;

        public a(C4864o c4864o) {
            c4864o.getClass();
            this.f55432d = c4864o;
        }
    }

    public static int a(byte[] bArr, int i10, a aVar) throws C4874z {
        int iK = k(bArr, i10, aVar);
        int i11 = aVar.f55429a;
        if (i11 < 0) {
            throw C4874z.d();
        }
        if (i11 > bArr.length - iK) {
            throw C4874z.f();
        }
        if (i11 == 0) {
            aVar.f55431c = AbstractC4857h.f55442b;
            return iK;
        }
        aVar.f55431c = AbstractC4857h.f(bArr, iK, i11);
        return iK + i11;
    }

    public static int b(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static long c(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int d(f0 f0Var, byte[] bArr, int i10, int i11, int i12, a aVar) throws IOException {
        T t9 = (T) f0Var;
        Object objD = t9.d();
        int iG = t9.G(objD, bArr, i10, i11, i12, aVar);
        t9.b(objD);
        aVar.f55431c = objD;
        return iG;
    }

    public static int e(f0 f0Var, byte[] bArr, int i10, int i11, a aVar) throws IOException {
        int iJ = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iJ = j(i12, bArr, iJ, aVar);
            i12 = aVar.f55429a;
        }
        int i13 = iJ;
        if (i12 < 0 || i12 > i11 - i13) {
            throw C4874z.f();
        }
        Object objD = f0Var.d();
        int i14 = i13 + i12;
        f0Var.a(objD, bArr, i13, i14, aVar);
        f0Var.b(objD);
        aVar.f55431c = objD;
        return i14;
    }

    public static int f(f0<?> f0Var, int i10, byte[] bArr, int i11, int i12, C4873y.d<?> dVar, a aVar) throws IOException {
        int iE = e(f0Var, bArr, i11, i12, aVar);
        dVar.add(aVar.f55431c);
        while (iE < i12) {
            int iK = k(bArr, iE, aVar);
            if (i10 != aVar.f55429a) {
                break;
            }
            iE = e(f0Var, bArr, iK, i12, aVar);
            dVar.add(aVar.f55431c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i10, a aVar) throws C4874z {
        int iK = k(bArr, i10, aVar);
        int i11 = aVar.f55429a;
        if (i11 < 0) {
            throw C4874z.d();
        }
        if (i11 == 0) {
            aVar.f55431c = "";
            return iK;
        }
        aVar.f55431c = new String(bArr, iK, i11, C4873y.f55538a);
        return iK + i11;
    }

    public static int h(byte[] bArr, int i10, a aVar) throws C4874z {
        int iK = k(bArr, i10, aVar);
        int i11 = aVar.f55429a;
        if (i11 < 0) {
            throw C4874z.d();
        }
        if (i11 == 0) {
            aVar.f55431c = "";
            return iK;
        }
        aVar.f55431c = q0.f55518a.a(bArr, iK, i11);
        return iK + i11;
    }

    public static int i(int i10, byte[] bArr, int i11, int i12, m0 m0Var, a aVar) throws C4874z {
        if ((i10 >>> 3) == 0) {
            throw new C4874z("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM = m(bArr, i11, aVar);
            m0Var.b(i10, Long.valueOf(aVar.f55430b));
            return iM;
        }
        if (i13 == 1) {
            m0Var.b(i10, Long.valueOf(c(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iK = k(bArr, i11, aVar);
            int i14 = aVar.f55429a;
            if (i14 < 0) {
                throw C4874z.d();
            }
            if (i14 > bArr.length - iK) {
                throw C4874z.f();
            }
            if (i14 == 0) {
                m0Var.b(i10, AbstractC4857h.f55442b);
            } else {
                m0Var.b(i10, AbstractC4857h.f(bArr, iK, i14));
            }
            return iK + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C4874z("Protocol message contained an invalid tag (zero).");
            }
            m0Var.b(i10, Integer.valueOf(b(i11, bArr)));
            return i11 + 4;
        }
        m0 m0Var2 = new m0();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (i11 < i12) {
            int iK2 = k(bArr, i11, aVar);
            int i17 = aVar.f55429a;
            if (i17 == i15) {
                i16 = i17;
                i11 = iK2;
                break;
            }
            i11 = i(i17, bArr, iK2, i12, m0Var2, aVar);
            i16 = i17;
        }
        if (i11 > i12 || i16 != i15) {
            throw C4874z.e();
        }
        m0Var.b(i10, m0Var2);
        return i11;
    }

    public static int j(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f55429a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f55429a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f55429a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f55429a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f55429a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int k(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return j(b10, bArr, i11, aVar);
        }
        aVar.f55429a = b10;
        return i11;
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, C4873y.d<?> dVar, a aVar) {
        C4872x c4872x = (C4872x) dVar;
        int iK = k(bArr, i11, aVar);
        c4872x.e(aVar.f55429a);
        while (iK < i12) {
            int iK2 = k(bArr, iK, aVar);
            if (i10 != aVar.f55429a) {
                break;
            }
            iK = k(bArr, iK2, aVar);
            c4872x.e(aVar.f55429a);
        }
        return iK;
    }

    public static int m(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            aVar.f55430b = j10;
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
        aVar.f55430b = j11;
        return i12;
    }

    public static int n(int i10, byte[] bArr, int i11, int i12, a aVar) throws C4874z {
        if ((i10 >>> 3) == 0) {
            throw new C4874z("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m(bArr, i11, aVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return k(bArr, i11, aVar) + aVar.f55429a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C4874z("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = k(bArr, i11, aVar);
            i15 = aVar.f55429a;
            if (i15 == i14) {
                break;
            }
            i11 = n(i15, bArr, i11, i12, aVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw C4874z.e();
        }
        return i11;
    }
}
