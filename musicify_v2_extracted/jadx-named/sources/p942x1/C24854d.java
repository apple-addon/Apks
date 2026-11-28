package p942x1;

import android.os.Handler;
import com.apple.android.music.library3.librarypin.C13018p;
import kotlin.Unit;
import p022B0.C0212c;
import p108F.C1175B;
import p108F.C1181H;
import p145Gf.RunnableC1687o;
import p294O0.C4273b;
import p295O1.C4296j;
import p295O1.C4298l;
import p419U0.C6542b;
import p438V0.C6973T;
import p786o1.AbstractC20995d0;
import p786o1.C20956E;
import p786o1.C20964I;
import p786o1.C20981T;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.InterfaceC21019p0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: x1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24854d {

    /* JADX INFO: renamed from: a */
    public final C24851a f84598a;

    /* JADX INFO: renamed from: b */
    public final C24856f f84599b;

    /* JADX INFO: renamed from: c */
    public final C1181H<InterfaceC21222a<Unit>> f84600c;

    /* JADX INFO: renamed from: d */
    public boolean f84601d;

    /* JADX INFO: renamed from: e */
    public boolean f84602e;

    /* JADX INFO: renamed from: f */
    public boolean f84603f;

    /* JADX INFO: renamed from: g */
    public RunnableC1687o f84604g;

    /* JADX INFO: renamed from: h */
    public long f84605h;

    /* JADX INFO: renamed from: i */
    public final C24853c f84606i;

    /* JADX INFO: renamed from: j */
    public final C6542b f84607j;

    public C24854d() {
        C24851a c24851a = new C24851a();
        c24851a.f84591a = new long[192];
        c24851a.f84592b = new long[192];
        this.f84598a = c24851a;
        this.f84599b = new C24856f();
        this.f84600c = new C1181H<>((Object) null);
        this.f84605h = -1L;
        this.f84606i = new C24853c(this);
        this.f84607j = new C6542b();
    }

    /* JADX INFO: renamed from: f */
    public static long m30901f(C20956E c20956e) {
        C20991b0 c20991b0 = c20956e.f68163i0;
        AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
        long jM6484d = 0;
        for (AbstractC20995d0 abstractC20995d1 = c20991b0.f68351c; abstractC20995d1 != null && abstractC20995d1 != abstractC20995d0; abstractC20995d1 = abstractC20995d1.f68386V) {
            InterfaceC21019p0 interfaceC21019p0 = abstractC20995d1.f68407q0;
            if (interfaceC21019p0 != null && !C13018p.m16748k(interfaceC21019p0.mo32872getUnderlyingMatrixsQKQjiQ())) {
                return 9223372034707292159L;
            }
            jM6484d = C4296j.m6484d(jM6484d, abstractC20995d1.f68395e0);
        }
        return jM6484d;
    }

    /* JADX INFO: renamed from: h */
    public static void m30902h(C20956E c20956e) {
        if (c20956e.f68151c) {
            InterfaceC21019p0 interfaceC21019p0 = c20956e.f68163i0.f68352d.f68407q0;
            if (interfaceC21019p0 == null || C13018p.m16748k(interfaceC21019p0.mo32872getUnderlyingMatrixsQKQjiQ())) {
                c20956e.f68151c = false;
                if (c20956e.f68159g) {
                    c20956e.f68157f = m30901f(c20956e);
                    c20956e.f68159g = false;
                }
                if (C4296j.m6482b(c20956e.f68157f, 9223372034707292159L)) {
                    return;
                }
                C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
                C20956E[] c20956eArr = c0212cM27566K.f732a;
                int i10 = c0212cM27566K.f734c;
                for (int i11 = 0; i11 < i10; i11++) {
                    m30902h(c20956eArr[i11]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30903a() {
        boolean z10;
        long j10;
        long j11;
        long j12;
        int i10;
        long[] jArr;
        Object[] objArr;
        long j13;
        long j14;
        boolean z11 = true;
        RunnableC1687o runnableC1687o = this.f84604g;
        if (runnableC1687o != null) {
            C4273b.f14519a.removeCallbacks(runnableC1687o);
            this.f84604g = null;
        }
        Handler handler = C4273b.f14519a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = this.f84601d;
        boolean z13 = z12 || this.f84602e;
        C24851a c24851a = this.f84598a;
        long j15 = 0;
        C24856f c24856f = this.f84599b;
        if (z12) {
            this.f84601d = false;
            C1181H<InterfaceC21222a<Unit>> c1181h = this.f84600c;
            Object[] objArr2 = c1181h.f3536a;
            int i11 = c1181h.f3537b;
            for (int i12 = 0; i12 < i11; i12++) {
                ((InterfaceC21222a) objArr2[i12]).invoke();
            }
            long[] jArr2 = c24851a.f84591a;
            int i13 = c24851a.f84593c;
            int i14 = 0;
            while (i14 < jArr2.length - 2 && i14 < i13) {
                long j16 = jArr2[i14 + 2];
                boolean z14 = z11;
                long[] jArr3 = jArr2;
                if ((((int) (j16 >> 60)) & 1) != 0) {
                    long j17 = jArr3[i14];
                    long j18 = jArr3[i14 + 1];
                    C24856f.a aVarM2118b = c24856f.f84615a.m2118b(((int) j16) & 33554431);
                    while (aVarM2118b != null) {
                        C24856f.a aVar = aVarM2118b.f84625d;
                        boolean z15 = z13;
                        long j19 = aVarM2118b.f84628g;
                        boolean z16 = (jCurrentTimeMillis - j19 >= j15 || j19 == Long.MIN_VALUE) ? z14 : false;
                        aVarM2118b.f84626e = j17;
                        aVarM2118b.f84627f = j18;
                        if (z16) {
                            aVarM2118b.f84628g = jCurrentTimeMillis;
                            j13 = j17;
                            j14 = j18;
                            aVarM2118b.m30911a(j13, j14, c24856f.f84618d, c24856f.f84619e, c24856f.f84621g);
                        } else {
                            j13 = j17;
                            j14 = j18;
                        }
                        aVarM2118b = aVar;
                        j17 = j13;
                        j18 = j14;
                        z13 = z15;
                        j15 = j15;
                    }
                }
                i14 += 3;
                z11 = z14;
                jArr2 = jArr3;
                z13 = z13;
                j15 = j15;
            }
            z10 = z13;
            j10 = j15;
            long[] jArr4 = c24851a.f84591a;
            int i15 = c24851a.f84593c;
            for (int i16 = 0; i16 < jArr4.length - 2 && i16 < i15; i16 += 3) {
                int i17 = i16 + 2;
                jArr4[i17] = jArr4[i17] & (-1152921504606846977L);
            }
        } else {
            z10 = z13;
            j10 = 0;
        }
        long j20 = 255;
        if (this.f84602e) {
            this.f84602e = false;
            long j21 = c24856f.f84618d;
            long j22 = c24856f.f84619e;
            float[] fArr = c24856f.f84621g;
            C1175B<C24856f.a> c1175b = c24856f.f84615a;
            Object[] objArr3 = c1175b.f3651c;
            long[] jArr5 = c1175b.f3649a;
            j12 = 128;
            int length = jArr5.length - 2;
            if (length >= 0) {
                int i18 = 0;
                C24856f c24856f2 = c24856f;
                int i19 = 8;
                while (true) {
                    long j23 = jArr5[i18];
                    long j24 = j21;
                    Object[] objArr4 = objArr3;
                    if ((((~j23) << 7) & j23 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i18 - length)) >>> 31);
                        long j25 = j23;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j25 & j20) < 128) {
                                C24856f.a aVar2 = (C24856f.a) objArr4[(i18 << 3) + i21];
                                while (aVar2 != null) {
                                    int i22 = i20;
                                    C24856f.a aVar3 = aVar2;
                                    C24856f c24856f3 = c24856f2;
                                    long j26 = j24;
                                    c24856f3.m30910a(aVar3, j26, j22, fArr, jCurrentTimeMillis);
                                    c24856f2 = c24856f3;
                                    aVar2 = aVar3.f84625d;
                                    i20 = i22;
                                    j20 = j20;
                                    j24 = j26;
                                    objArr4 = objArr4;
                                    jArr5 = jArr5;
                                    i21 = i21;
                                }
                            }
                            j25 >>= i19;
                            i21++;
                            i20 = i20;
                            j20 = j20;
                            jArr5 = jArr5;
                            j24 = j24;
                            objArr4 = objArr4;
                            c24856f2 = c24856f2;
                        }
                        jArr = jArr5;
                        c24856f = c24856f2;
                        objArr = objArr4;
                        j21 = j24;
                        j11 = j20;
                        if (i20 != i19) {
                            break;
                        }
                    } else {
                        jArr = jArr5;
                        c24856f = c24856f2;
                        objArr = objArr4;
                        j21 = j24;
                        j11 = j20;
                    }
                    if (i18 == length) {
                        break;
                    }
                    i18++;
                    objArr3 = objArr;
                    j20 = j11;
                    jArr5 = jArr;
                    i19 = 8;
                    c24856f2 = c24856f;
                }
            } else {
                j11 = 255;
            }
        } else {
            j11 = 255;
            j12 = 128;
        }
        if (z10) {
            long j27 = c24856f.f84618d;
            long j28 = c24856f.f84619e;
            float[] fArr2 = c24856f.f84621g;
            C24856f.a aVar4 = c24856f.f84616b;
            if (aVar4 != null) {
                while (aVar4 != null) {
                    C20956E c20956eM27770g = C21008k.m27770g(aVar4.f84623b);
                    long jM30904b = C20964I.m27619a(c20956eM27770g).getRectManager().m30904b(c20956eM27770g);
                    long j29 = c20956eM27770g.f68155e;
                    aVar4.f84626e = jM30904b;
                    aVar4.f84627f = (((long) (((int) (jM30904b & 4294967295L)) + ((int) (j29 & 4294967295L)))) & 4294967295L) | (((long) (((int) (jM30904b >> 32)) + ((int) (j29 >> 32)))) << 32);
                    c24856f = c24856f;
                    c24856f.m30910a(aVar4, j27, j28, fArr2, jCurrentTimeMillis);
                    aVar4 = aVar4.f84625d;
                }
            }
        }
        if (this.f84603f) {
            i10 = 0;
            this.f84603f = false;
            long[] jArr6 = c24851a.f84591a;
            int i23 = c24851a.f84593c;
            long[] jArr7 = c24851a.f84592b;
            int i24 = 0;
            for (int i25 = 0; i25 < jArr6.length - 2 && i24 < jArr7.length - 2 && i25 < i23; i25 += 3) {
                int i26 = i25 + 2;
                if (jArr6[i26] != C24852b.f84596c) {
                    jArr7[i24] = jArr6[i25];
                    jArr7[i24 + 1] = jArr6[i25 + 1];
                    jArr7[i24 + 2] = jArr6[i26];
                    i24 += 3;
                }
            }
            c24851a.f84593c = i24;
            c24851a.f84591a = jArr7;
            c24851a.f84592b = jArr6;
        } else {
            i10 = 0;
        }
        if (c24856f.f84617c <= jCurrentTimeMillis) {
            C1175B<C24856f.a> c1175b2 = c24856f.f84615a;
            Object[] objArr5 = c1175b2.f3651c;
            long[] jArr8 = c1175b2.f3649a;
            int length2 = jArr8.length - 2;
            if (length2 >= 0) {
                int i27 = i10;
                while (true) {
                    long j30 = jArr8[i27];
                    if ((((~j30) << 7) & j30 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i28 = 8 - ((~(i27 - length2)) >>> 31);
                        long j31 = j30;
                        for (int i29 = i10; i29 < i28; i29++) {
                            if ((j31 & j11) < j12) {
                                for (C24856f.a aVar5 = (C24856f.a) objArr5[(i27 << 3) + i29]; aVar5 != null; aVar5 = aVar5.f84625d) {
                                }
                            }
                            j31 >>= 8;
                        }
                        if (i28 != 8) {
                            break;
                        }
                    }
                    if (i27 == length2) {
                        break;
                    } else {
                        i27++;
                    }
                }
            }
            C24856f.a aVar6 = c24856f.f84616b;
            if (aVar6 != null) {
                while (aVar6 != null) {
                    aVar6 = aVar6.f84625d;
                }
            }
            c24856f.f84617c = -1L;
        }
        if (c24856f.f84617c > j10) {
            m30909i();
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m30904b(C20956E c20956e) {
        long j10;
        int i10 = c20956e.f68149b & 33554431;
        C24851a c24851a = this.f84598a;
        long[] jArr = c24851a.f84591a;
        int i11 = c24851a.f84593c;
        int i12 = 0;
        while (true) {
            if (i12 >= jArr.length - 2 || i12 >= i11) {
                j10 = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i12 + 2]) & 33554431) == i10) {
                j10 = jArr[i12];
                break;
            }
            i12 += 3;
        }
        if (j10 == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j10)) & 4294967295L) | (((long) ((int) (j10 >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0107  */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    /* JADX INFO: renamed from: c */
    public final void m30905c(C20956E c20956e) {
        boolean z10;
        C20956E c20956eM27563H;
        int i10;
        boolean z11 = true;
        c20956e.f68151c = true;
        long j10 = 9223372034707292159L;
        c20956e.f68153d = 9223372034707292159L;
        C20991b0 c20991b0 = c20956e.f68163i0;
        AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
        C20981T c20981t = c20956e.f68165j0.f68214p;
        int iMo27080T = c20981t.mo27080T();
        float fMo27079Q = c20981t.mo27079Q();
        C6542b c6542b = this.f84607j;
        c6542b.f22015a = 0.0f;
        c6542b.f22016b = 0.0f;
        c6542b.f22017c = iMo27080T;
        c6542b.f22018d = fMo27079Q;
        while (abstractC20995d0 != null) {
            C20956E c20956e2 = abstractC20995d0.f68382M;
            if (abstractC20995d0 == c20956e2.f68163i0.f68352d && !c20956e2.f68151c) {
                long jM30904b = m30904b(c20956e2);
                if (!C4296j.m6482b(jM30904b, j10)) {
                    c6542b.m8810c((((long) Float.floatToRawIntBits((int) (jM30904b & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jM30904b >> 32)) << 32));
                    break;
                }
            }
            InterfaceC21019p0 interfaceC21019p0 = abstractC20995d0.f68407q0;
            if (interfaceC21019p0 != null) {
                float[] fArrMo32872getUnderlyingMatrixsQKQjiQ = interfaceC21019p0.mo32872getUnderlyingMatrixsQKQjiQ();
                if (!C13018p.m16748k(fArrMo32872getUnderlyingMatrixsQKQjiQ)) {
                    C6973T.m9365c(fArrMo32872getUnderlyingMatrixsQKQjiQ, c6542b);
                }
            }
            long j11 = abstractC20995d0.f68395e0;
            c6542b.m8810c((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32));
            abstractC20995d0 = abstractC20995d0.f68386V;
            j10 = 9223372034707292159L;
        }
        int i11 = (int) c6542b.f22015a;
        int i12 = (int) c6542b.f22016b;
        int i13 = (int) c6542b.f22017c;
        int i14 = (int) c6542b.f22018d;
        int i15 = c20956e.f68149b;
        boolean z12 = c20956e.f68161h;
        c20956e.f68161h = true;
        C24851a c24851a = this.f84598a;
        if (z12) {
            int i16 = i15 & 33554431;
            long[] jArr = c24851a.f84591a;
            int i17 = c24851a.f84593c;
            int i18 = 0;
            while (true) {
                if (i18 >= jArr.length - 2 || i18 >= i17) {
                    z10 = z11;
                    int i19 = i13;
                    c20956eM27563H = c20956e.m27563H();
                    if (c20956eM27563H != null) {
                        i10 = c20956eM27563H.f68149b;
                    } else {
                        i10 = -1;
                    }
                    c24851a.m30897a(i15, i11, i12, i19, i14, (512 & 32) != 0 ? -1 : i10, c20991b0.m27708d(1024), c20991b0.m27708d(16), this.f84599b.f84615a.m2117a(i15), -1);
                } else {
                    int i20 = i18 + 2;
                    boolean z13 = z11;
                    int i21 = i13;
                    long j12 = jArr[i20];
                    z10 = z13;
                    if ((((int) j12) & 33554431) == i16) {
                        jArr[i18] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
                        jArr[i18 + 1] = (((long) i14) & 4294967295L) | (((long) i21) << 32);
                        jArr[i20] = j12 | (((j12 >> 63) & 1) << 60);
                    } else {
                        i18 += 3;
                        i13 = i21;
                        z11 = z10;
                    }
                }
            }
        } else {
            z10 = z11;
            int i110 = i13;
            c20956eM27563H = c20956e.m27563H();
            if (c20956eM27563H != null) {
                i10 = c20956eM27563H.f68149b;
            } else {
                i10 = -1;
            }
            c24851a.m30897a(i15, i11, i12, i110, i14, (512 & 32) != 0 ? -1 : i10, c20991b0.m27708d(1024), c20991b0.m27708d(16), this.f84599b.f84615a.m2117a(i15), -1);
        }
        this.f84601d = z10;
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i22 = c0212cM27566K.f734c;
        for (int i23 = 0; i23 < i22; i23++) {
            C20956E c20956e3 = c20956eArr[i23];
            if (c20956e3.mo27015h()) {
                m30905c(c20956e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30906d(C20956E c20956e) {
        if (c20956e.f68161h) {
            this.f84601d = true;
            int i10 = c20956e.f68149b & 33554431;
            C24851a c24851a = this.f84598a;
            long[] jArr = c24851a.f84591a;
            int i11 = c24851a.f84593c;
            for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
                int i13 = i12 + 2;
                long j10 = jArr[i13];
                if ((((int) j10) & 33554431) == i10) {
                    jArr[i13] = (((j10 >> 63) & 1) << 60) | j10;
                    break;
                }
            }
        }
        m30909i();
    }

    /* JADX INFO: renamed from: e */
    public final void m30907e(C20956E c20956e, boolean z10) {
        long j10;
        InterfaceC21019p0 interfaceC21019p0;
        long j11;
        long j12;
        int i10;
        int i11;
        if (c20956e.mo27015h()) {
            C20956E c20956eM27563H = c20956e.m27563H();
            if (c20956eM27563H == null || c20956eM27563H.f68151c) {
                j10 = c20956eM27563H == null ? 0L : 9223372034707292159L;
            } else {
                if (c20956eM27563H.f68159g) {
                    c20956eM27563H.f68159g = false;
                    c20956eM27563H.f68157f = m30901f(c20956eM27563H);
                }
                j10 = c20956eM27563H.f68157f;
            }
            C20991b0 c20991b0 = c20956e.f68163i0;
            AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
            if (C4296j.m6482b(j10, 9223372034707292159L) || !((interfaceC21019p0 = abstractC20995d0.f68407q0) == null || C13018p.m16748k(interfaceC21019p0.mo32872getUnderlyingMatrixsQKQjiQ()))) {
                m30905c(c20956e);
                return;
            }
            if (c20956e.f68151c) {
                m30905c(c20956e);
                m30902h(c20956e);
                return;
            }
            long jM6484d = C4296j.m6484d(j10, abstractC20995d0.f68395e0);
            C20981T c20981t = c20956e.f68165j0.f68214p;
            int iMo27080T = c20981t.mo27080T();
            int iMo27079Q = c20981t.mo27079Q();
            long j13 = (((long) iMo27080T) << 32) | (((long) iMo27079Q) & 4294967295L);
            int i12 = c20956e.f68149b;
            boolean z11 = c20956e.f68161h;
            C24851a c24851a = this.f84598a;
            if (!z11) {
                j11 = jM6484d;
                int i13 = iMo27079Q;
                c20956e.f68161h = true;
                boolean zM27708d = c20991b0.m27708d(1024);
                boolean zM27708d2 = c20991b0.m27708d(16);
                boolean zM2117a = this.f84599b.f84615a.m2117a(i12);
                if (c20956eM27563H != null) {
                    int i14 = c20956eM27563H.f68149b;
                    int i15 = (int) (j11 >> 32);
                    int i16 = (int) (j11 & 4294967295L);
                    int i17 = i12 & 33554431;
                    long[] jArr = c24851a.f84591a;
                    int i18 = c24851a.f84593c;
                    int i19 = 0;
                    while (i19 < jArr.length - 2 && i19 < i18) {
                        if ((((int) jArr[i19 + 2]) & 33554431) == i14) {
                            long j14 = jArr[i19];
                            int i20 = ((int) (j14 >> 32)) + i15;
                            int i21 = ((int) j14) + i16;
                            c24851a.m30897a(i17, i20, i21, i20 + iMo27080T, i21 + i13, i14, zM27708d, zM27708d2, zM2117a, i19);
                            break;
                        }
                        i19 += 3;
                        zM2117a = zM2117a;
                        i13 = i13;
                        i14 = i14;
                    }
                } else {
                    int i22 = (int) (j11 >> 32);
                    int i23 = (int) (j11 & 4294967295L);
                    c24851a.m30897a(i12, i22, i23, i22 + iMo27080T, i23 + i13, (512 & 32) != 0 ? -1 : 0, zM27708d, zM27708d2, zM2117a, -1);
                }
                this.f84601d = true;
            } else if (!z10 && C4296j.m6482b(jM6484d, c20956e.f68153d) && C4298l.m6491b(j13, c20956e.f68155e)) {
                j11 = jM6484d;
            } else {
                if (c20956eM27563H != null) {
                    int i24 = c20956eM27563H.f68149b;
                    int i25 = (int) (jM6484d >> 32);
                    int i26 = (int) (jM6484d & 4294967295L);
                    int i27 = i12 & 33554431;
                    long[] jArr2 = c24851a.f84591a;
                    int i28 = c24851a.f84593c;
                    int i29 = 0;
                    loop0: while (true) {
                        if (i29 >= jArr2.length - 2 || i29 >= i28) {
                            j11 = jM6484d;
                            break;
                        }
                        int i30 = iMo27080T;
                        if ((((int) jArr2[i29 + 2]) & 33554431) == i24) {
                            long j15 = jArr2[i29];
                            i10 = i25;
                            i11 = i26;
                            int i31 = ((int) (j15 >> 32)) + i10;
                            int i32 = ((int) j15) + i11;
                            int i33 = i31 + i30;
                            int i34 = i32 + iMo27079Q;
                            int i35 = i29 + 3;
                            while (i35 < jArr2.length - 2 && i35 < i28) {
                                int i36 = i35 + 2;
                                j11 = jM6484d;
                                long j16 = jArr2[i36];
                                if ((((int) j16) & 33554431) == i27) {
                                    long j17 = jArr2[i35];
                                    int i37 = i35;
                                    int i38 = i31 - ((int) (j17 >> 32));
                                    int i39 = i32 - ((int) j17);
                                    jArr2[i37] = (((long) i31) << 32) | (((long) i32) & 4294967295L);
                                    jArr2[i37 + 1] = (((long) i33) << 32) | (((long) i34) & 4294967295L);
                                    jArr2[i36] = j16 | (((j16 >> 63) & 1) << 60);
                                    if (i38 != 0 || i39 != 0) {
                                        c24851a.m30899d(i38, i39, (j16 & C24852b.f84595b) | (((long) ((i37 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i35 += 3;
                                jM6484d = j11;
                            }
                            j12 = jM6484d;
                            i29 = i35;
                        } else {
                            j12 = jM6484d;
                            i10 = i25;
                            i11 = i26;
                        }
                        i29 += 3;
                        iMo27080T = i30;
                        i25 = i10;
                        i26 = i11;
                        i24 = i24;
                        jM6484d = j12;
                    }
                } else {
                    j11 = jM6484d;
                    int i40 = (int) (j11 >> 32);
                    int i41 = (int) (j11 & 4294967295L);
                    int i42 = i40 + iMo27080T;
                    int i43 = i41 + iMo27079Q;
                    int i44 = i12 & 33554431;
                    long[] jArr3 = c24851a.f84591a;
                    int i45 = c24851a.f84593c;
                    int i46 = 0;
                    while (i46 < jArr3.length - 2 && i46 < i45) {
                        int i47 = i46 + 2;
                        long j18 = jArr3[i47];
                        long[] jArr4 = jArr3;
                        if ((((int) j18) & 33554431) == i44) {
                            int i48 = i46;
                            long j19 = jArr4[i48];
                            jArr4[i48] = (((long) i40) << 32) | (((long) i41) & 4294967295L);
                            jArr4[i48 + 1] = (((long) i43) & 4294967295L) | (((long) i42) << 32);
                            jArr4[i47] = j18 | (((j18 >> 63) & 1) << 60);
                            int i49 = i40 - ((int) (j19 >> 32));
                            int i50 = i41 - ((int) j19);
                            if (!(i49 != 0) && !(i50 != 0)) {
                                break;
                            }
                            c24851a.m30899d(i49, i50, (j18 & C24852b.f84595b) | (((long) ((i48 + 3) & 33554431)) << 25));
                            break;
                        }
                        i46 += 3;
                        jArr3 = jArr4;
                    }
                }
                this.f84601d = true;
            }
            c20956e.f68155e = j13;
            c20956e.f68153d = j11;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m30908g(C20956E c20956e) {
        if (c20956e.f68161h) {
            int i10 = c20956e.f68149b & 33554431;
            C24851a c24851a = this.f84598a;
            long[] jArr = c24851a.f84591a;
            int i11 = c24851a.f84593c;
            for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
                int i13 = i12 + 2;
                if ((((int) jArr[i13]) & 33554431) == i10) {
                    jArr[i12] = -1;
                    jArr[i12 + 1] = -1;
                    jArr[i13] = C24852b.f84596c;
                    break;
                }
            }
            c20956e.f68161h = false;
            this.f84601d = true;
            this.f84603f = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m30909i() {
        int i10 = 1;
        RunnableC1687o runnableC1687o = this.f84604g;
        boolean z10 = runnableC1687o != null;
        long j10 = this.f84599b.f84617c;
        if (j10 >= 0 || !z10) {
            if (this.f84605h == j10 && z10) {
                return;
            }
            if (runnableC1687o != null) {
                Handler handler = C4273b.f14519a;
                C4273b.f14519a.removeCallbacks(runnableC1687o);
            }
            Handler handler2 = C4273b.f14519a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j10, ((long) 16) + jCurrentTimeMillis);
            this.f84605h = jMax;
            long j11 = jMax - jCurrentTimeMillis;
            RunnableC1687o runnableC1687o2 = new RunnableC1687o(this.f84606i, i10);
            C4273b.f14519a.postDelayed(runnableC1687o2, j11);
            this.f84604g = runnableC1687o2;
        }
    }
}
