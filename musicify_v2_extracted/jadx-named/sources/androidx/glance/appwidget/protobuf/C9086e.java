package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9086e {

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f31732a;

        /* JADX INFO: renamed from: b */
        public long f31733b;

        /* JADX INFO: renamed from: c */
        public Object f31734c;

        /* JADX INFO: renamed from: d */
        public final C9108p f31735d;

        /* JADX INFO: renamed from: e */
        public int f31736e;

        public a(C9108p c9108p) {
            c9108p.getClass();
            this.f31735d = c9108p;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m12477a(byte[] bArr, int i10, a aVar) throws C9053A {
        int iM12483g = m12483g(bArr, i10, aVar);
        int i11 = aVar.f31732a;
        if (i11 < 0) {
            throw C9053A.m12379e();
        }
        if (i11 > bArr.length - iM12483g) {
            throw C9053A.m12381g();
        }
        if (i11 == 0) {
            aVar.f31734c = AbstractC9094i.f31752b;
            return iM12483g;
        }
        aVar.f31734c = AbstractC9094i.m12525f(bArr, iM12483g, i11);
        return iM12483g + i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m12478b(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: c */
    public static long m12479c(int i10, byte[] bArr) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: d */
    public static int m12480d(InterfaceC9091g0<?> interfaceC9091g0, int i10, byte[] bArr, int i11, int i12, C9123z.e<?> eVar, a aVar) throws IOException {
        Object objMo12445d = interfaceC9091g0.mo12445d();
        InterfaceC9091g0<?> interfaceC9091g1 = interfaceC9091g0;
        byte[] bArr2 = bArr;
        int i13 = i12;
        a aVar2 = aVar;
        int iM12487k = m12487k(objMo12445d, interfaceC9091g1, bArr2, i11, i13, aVar2);
        interfaceC9091g1.mo12443b(objMo12445d);
        aVar2.f31734c = objMo12445d;
        eVar.add(objMo12445d);
        while (iM12487k < i13) {
            a aVar3 = aVar2;
            int i14 = i13;
            int iM12483g = m12483g(bArr2, iM12487k, aVar3);
            if (i10 != aVar3.f31732a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC9091g0<?> interfaceC9091g2 = interfaceC9091g1;
            Object objMo12445d2 = interfaceC9091g2.mo12445d();
            iM12487k = m12487k(objMo12445d2, interfaceC9091g2, bArr3, iM12483g, i14, aVar3);
            interfaceC9091g1 = interfaceC9091g2;
            bArr2 = bArr3;
            i13 = i14;
            aVar2 = aVar3;
            interfaceC9091g1.mo12443b(objMo12445d2);
            aVar2.f31734c = objMo12445d2;
            eVar.add(objMo12445d2);
        }
        return iM12487k;
    }

    /* JADX INFO: renamed from: e */
    public static int m12481e(int i10, byte[] bArr, int i11, int i12, C9105n0 c9105n0, a aVar) throws C9053A {
        if ((i10 >>> 3) == 0) {
            throw C9053A.m12375a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM12485i = m12485i(bArr, i11, aVar);
            c9105n0.m12677c(i10, Long.valueOf(aVar.f31733b));
            return iM12485i;
        }
        if (i13 == 1) {
            c9105n0.m12677c(i10, Long.valueOf(m12479c(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM12483g = m12483g(bArr, i11, aVar);
            int i14 = aVar.f31732a;
            if (i14 < 0) {
                throw C9053A.m12379e();
            }
            if (i14 > bArr.length - iM12483g) {
                throw C9053A.m12381g();
            }
            if (i14 == 0) {
                c9105n0.m12677c(i10, AbstractC9094i.f31752b);
            } else {
                c9105n0.m12677c(i10, AbstractC9094i.m12525f(bArr, iM12483g, i14));
            }
            return iM12483g + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw C9053A.m12375a();
            }
            c9105n0.m12677c(i10, Integer.valueOf(m12478b(i11, bArr)));
            return i11 + 4;
        }
        C9105n0 c9105n1 = new C9105n0();
        int i15 = (i10 & (-8)) | 4;
        int i16 = aVar.f31736e + 1;
        aVar.f31736e = i16;
        if (i16 >= 100) {
            throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i11 < i12) {
            int iM12483g2 = m12483g(bArr, i11, aVar);
            i17 = aVar.f31732a;
            if (i17 == i15) {
                i11 = iM12483g2;
                break;
            }
            i11 = m12481e(i17, bArr, iM12483g2, i12, c9105n1, aVar);
        }
        aVar.f31736e--;
        if (i11 > i12 || i17 != i15) {
            throw C9053A.m12380f();
        }
        c9105n0.m12677c(i10, c9105n1);
        return i11;
    }

    /* JADX INFO: renamed from: f */
    public static int m12482f(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            aVar.f31732a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            aVar.f31732a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            aVar.f31732a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            aVar.f31732a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                aVar.f31732a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m12483g(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m12482f(b10, bArr, i11, aVar);
        }
        aVar.f31732a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m12484h(int i10, byte[] bArr, int i11, int i12, C9123z.e<?> eVar, a aVar) {
        C9122y c9122y = (C9122y) eVar;
        int iM12483g = m12483g(bArr, i11, aVar);
        c9122y.m12761e(aVar.f31732a);
        while (iM12483g < i12) {
            int iM12483g2 = m12483g(bArr, iM12483g, aVar);
            if (i10 != aVar.f31732a) {
                break;
            }
            iM12483g = m12483g(bArr, iM12483g2, aVar);
            c9122y.m12761e(aVar.f31732a);
        }
        return iM12483g;
    }

    /* JADX INFO: renamed from: i */
    public static int m12485i(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            aVar.f31733b = j10;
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
        aVar.f31733b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: j */
    public static int m12486j(Object obj, InterfaceC9091g0 interfaceC9091g0, byte[] bArr, int i10, int i11, int i12, a aVar) throws IOException {
        C9073V c9073v = (C9073V) interfaceC9091g0;
        int i13 = aVar.f31736e + 1;
        aVar.f31736e = i13;
        if (i13 >= 100) {
            throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM12427G = c9073v.m12427G(obj, bArr, i10, i11, i12, aVar);
        aVar.f31736e--;
        aVar.f31734c = obj;
        return iM12427G;
    }

    /* JADX INFO: renamed from: k */
    public static int m12487k(Object obj, InterfaceC9091g0 interfaceC9091g0, byte[] bArr, int i10, int i11, a aVar) throws IOException {
        int iM12482f = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM12482f = m12482f(i12, bArr, iM12482f, aVar);
            i12 = aVar.f31732a;
        }
        int i13 = iM12482f;
        if (i12 < 0 || i12 > i11 - i13) {
            throw C9053A.m12381g();
        }
        int i14 = aVar.f31736e + 1;
        aVar.f31736e = i14;
        if (i14 >= 100) {
            throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i13 + i12;
        interfaceC9091g0.mo12449h(obj, bArr, i13, i15, aVar);
        aVar.f31736e--;
        aVar.f31734c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: l */
    public static int m12488l(int i10, byte[] bArr, int i11, int i12, a aVar) throws C9053A {
        if ((i10 >>> 3) == 0) {
            throw C9053A.m12375a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m12485i(bArr, i11, aVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m12483g(bArr, i11, aVar) + aVar.f31732a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw C9053A.m12375a();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = m12483g(bArr, i11, aVar);
            i15 = aVar.f31732a;
            if (i15 == i14) {
                break;
            }
            i11 = m12488l(i15, bArr, i11, i12, aVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw C9053A.m12380f();
        }
        return i11;
    }
}
