package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2882e {

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f31269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f31270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C2893p f31271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31272e;

        public a(C2893p c2893p) {
            c2893p.getClass();
            this.f31271d = c2893p;
        }
    }

    public static int a(byte[] bArr, int i10, a aVar) throws A {
        int iG = g(bArr, i10, aVar);
        int i11 = aVar.f31268a;
        if (i11 < 0) {
            throw A.e();
        }
        if (i11 > bArr.length - iG) {
            throw A.g();
        }
        if (i11 == 0) {
            aVar.f31270c = AbstractC2886i.f31288b;
            return iG;
        }
        aVar.f31270c = AbstractC2886i.f(bArr, iG, i11);
        return iG + i11;
    }

    public static int b(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static long c(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int d(g0<?> g0Var, int i10, byte[] bArr, int i11, int i12, C2902z.e<?> eVar, a aVar) throws IOException {
        Object objD = g0Var.d();
        g0<?> g0Var2 = g0Var;
        byte[] bArr2 = bArr;
        int i13 = i12;
        a aVar2 = aVar;
        int iK = k(objD, g0Var2, bArr2, i11, i13, aVar2);
        g0Var2.b(objD);
        aVar2.f31270c = objD;
        eVar.add(objD);
        while (iK < i13) {
            a aVar3 = aVar2;
            int i14 = i13;
            int iG = g(bArr2, iK, aVar3);
            if (i10 != aVar3.f31268a) {
                break;
            }
            byte[] bArr3 = bArr2;
            g0<?> g0Var3 = g0Var2;
            Object objD2 = g0Var3.d();
            iK = k(objD2, g0Var3, bArr3, iG, i14, aVar3);
            g0Var2 = g0Var3;
            bArr2 = bArr3;
            i13 = i14;
            aVar2 = aVar3;
            g0Var2.b(objD2);
            aVar2.f31270c = objD2;
            eVar.add(objD2);
        }
        return iK;
    }

    public static int e(int i10, byte[] bArr, int i11, int i12, n0 n0Var, a aVar) throws A {
        if ((i10 >>> 3) == 0) {
            throw A.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int i14 = i(bArr, i11, aVar);
            n0Var.c(i10, Long.valueOf(aVar.f31269b));
            return i14;
        }
        if (i13 == 1) {
            n0Var.c(i10, Long.valueOf(c(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iG = g(bArr, i11, aVar);
            int i15 = aVar.f31268a;
            if (i15 < 0) {
                throw A.e();
            }
            if (i15 > bArr.length - iG) {
                throw A.g();
            }
            if (i15 == 0) {
                n0Var.c(i10, AbstractC2886i.f31288b);
            } else {
                n0Var.c(i10, AbstractC2886i.f(bArr, iG, i15));
            }
            return iG + i15;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw A.a();
            }
            n0Var.c(i10, Integer.valueOf(b(i11, bArr)));
            return i11 + 4;
        }
        n0 n0Var2 = new n0();
        int i16 = (i10 & (-8)) | 4;
        int i17 = aVar.f31272e + 1;
        aVar.f31272e = i17;
        if (i17 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i18 = 0;
        while (i11 < i12) {
            int iG2 = g(bArr, i11, aVar);
            i18 = aVar.f31268a;
            if (i18 == i16) {
                i11 = iG2;
                break;
            }
            i11 = e(i18, bArr, iG2, i12, n0Var2, aVar);
        }
        aVar.f31272e--;
        if (i11 > i12 || i18 != i16) {
            throw A.f();
        }
        n0Var.c(i10, n0Var2);
        return i11;
    }

    public static int f(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f31268a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f31268a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f31268a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f31268a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f31268a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int g(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return f(b10, bArr, i11, aVar);
        }
        aVar.f31268a = b10;
        return i11;
    }

    public static int h(int i10, byte[] bArr, int i11, int i12, C2902z.e<?> eVar, a aVar) {
        C2901y c2901y = (C2901y) eVar;
        int iG = g(bArr, i11, aVar);
        c2901y.e(aVar.f31268a);
        while (iG < i12) {
            int iG2 = g(bArr, iG, aVar);
            if (i10 != aVar.f31268a) {
                break;
            }
            iG = g(bArr, iG2, aVar);
            c2901y.e(aVar.f31268a);
        }
        return iG;
    }

    public static int i(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            aVar.f31269b = j10;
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
        aVar.f31269b = j11;
        return i12;
    }

    public static int j(Object obj, g0 g0Var, byte[] bArr, int i10, int i11, int i12, a aVar) throws IOException {
        V v9 = (V) g0Var;
        int i13 = aVar.f31272e + 1;
        aVar.f31272e = i13;
        if (i13 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iG = v9.G(obj, bArr, i10, i11, i12, aVar);
        aVar.f31272e--;
        aVar.f31270c = obj;
        return iG;
    }

    public static int k(Object obj, g0 g0Var, byte[] bArr, int i10, int i11, a aVar) throws IOException {
        int iF = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iF = f(i12, bArr, iF, aVar);
            i12 = aVar.f31268a;
        }
        int i13 = iF;
        if (i12 < 0 || i12 > i11 - i13) {
            throw A.g();
        }
        int i14 = aVar.f31272e + 1;
        aVar.f31272e = i14;
        if (i14 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i13 + i12;
        g0Var.h(obj, bArr, i13, i15, aVar);
        aVar.f31272e--;
        aVar.f31270c = obj;
        return i15;
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, a aVar) throws A {
        if ((i10 >>> 3) == 0) {
            throw A.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return i(bArr, i11, aVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return g(bArr, i11, aVar) + aVar.f31268a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw A.a();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = g(bArr, i11, aVar);
            i15 = aVar.f31268a;
            if (i15 == i14) {
                break;
            }
            i11 = l(i15, bArr, i11, i12, aVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw A.f();
        }
        return i11;
    }
}
