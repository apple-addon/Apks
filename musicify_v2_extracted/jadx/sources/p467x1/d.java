package p467x1;

import B0.c;
import F.B;
import F.H;
import Gf.o;
import O1.j;
import O1.l;
import U0.b;
import android.os.Handler;
import com.apple.android.music.library3.librarypin.p;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.E;
import p291o1.I;
import p291o1.T;
import p291o1.p0;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f82751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H<a<Unit>> f82752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f82756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f82757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f82758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f82759j;

    public d() {
        a aVar = new a();
        aVar.f82743a = new long[192];
        aVar.f82744b = new long[192];
        this.f82750a = aVar;
        this.f82751b = new f();
        this.f82752c = new H<>((Object) null);
        this.f82757h = -1L;
        this.f82758i = new c(this);
        this.f82759j = new b();
    }

    public static long f(E e10) {
        C5554b0 c5554b0 = e10.f66494i0;
        AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
        long jD = 0;
        for (AbstractC5558d0 abstractC5558d1 = c5554b0.f66677c; abstractC5558d1 != null && abstractC5558d1 != abstractC5558d0; abstractC5558d1 = abstractC5558d1.f66712V) {
            p0 p0Var = abstractC5558d1.f66733q0;
            if (p0Var != null && !p.k(p0Var.mo570getUnderlyingMatrixsQKQjiQ())) {
                return 9223372034707292159L;
            }
            jD = j.d(jD, abstractC5558d1.f66721e0);
        }
        return jD;
    }

    public static void h(E e10) {
        if (e10.f66482c) {
            p0 p0Var = e10.f66494i0.f66678d.f66733q0;
            if (p0Var == null || p.k(p0Var.mo570getUnderlyingMatrixsQKQjiQ())) {
                e10.f66482c = false;
                if (e10.f66490g) {
                    e10.f66488f = f(e10);
                    e10.f66490g = false;
                }
                if (j.b(e10.f66488f, 9223372034707292159L)) {
                    return;
                }
                c<E> cVarK = e10.K();
                E[] eArr = cVarK.f755a;
                int i10 = cVarK.f757c;
                for (int i11 = 0; i11 < i10; i11++) {
                    h(eArr[i11]);
                }
            }
        }
    }

    public final void a() {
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
        o oVar = this.f82756g;
        if (oVar != null) {
            O0.b.f14338a.removeCallbacks(oVar);
            this.f82756g = null;
        }
        Handler handler = O0.b.f14338a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = this.f82753d;
        boolean z13 = z12 || this.f82754e;
        a aVar = this.f82750a;
        long j15 = 0;
        f fVar = this.f82751b;
        if (z12) {
            this.f82753d = false;
            H<a<Unit>> h3 = this.f82752c;
            Object[] objArr2 = h3.f3526a;
            int i11 = h3.f3527b;
            for (int i12 = 0; i12 < i11; i12++) {
                ((a) objArr2[i12]).invoke();
            }
            long[] jArr2 = aVar.f82743a;
            int i13 = aVar.f82745c;
            int i14 = 0;
            while (i14 < jArr2.length - 2 && i14 < i13) {
                long j16 = jArr2[i14 + 2];
                boolean z14 = z11;
                long[] jArr3 = jArr2;
                if ((((int) (j16 >> 60)) & 1) != 0) {
                    long j17 = jArr3[i14];
                    long j18 = jArr3[i14 + 1];
                    f.a aVarB = fVar.f82767a.b(((int) j16) & 33554431);
                    while (aVarB != null) {
                        f.a aVar2 = aVarB.f82777d;
                        boolean z15 = z13;
                        long j19 = aVarB.f82780g;
                        boolean z16 = (jCurrentTimeMillis - j19 >= j15 || j19 == Long.MIN_VALUE) ? z14 : false;
                        aVarB.f82778e = j17;
                        aVarB.f82779f = j18;
                        if (z16) {
                            aVarB.f82780g = jCurrentTimeMillis;
                            j13 = j17;
                            j14 = j18;
                            aVarB.a(j13, j14, fVar.f82770d, fVar.f82771e, fVar.f82773g);
                        } else {
                            j13 = j17;
                            j14 = j18;
                        }
                        aVarB = aVar2;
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
            long[] jArr4 = aVar.f82743a;
            int i15 = aVar.f82745c;
            for (int i16 = 0; i16 < jArr4.length - 2 && i16 < i15; i16 += 3) {
                int i17 = i16 + 2;
                jArr4[i17] = jArr4[i17] & (-1152921504606846977L);
            }
        } else {
            z10 = z13;
            j10 = 0;
        }
        long j20 = 255;
        if (this.f82754e) {
            this.f82754e = false;
            long j21 = fVar.f82770d;
            long j22 = fVar.f82771e;
            float[] fArr = fVar.f82773g;
            B<f.a> b10 = fVar.f82767a;
            Object[] objArr3 = b10.f3641c;
            long[] jArr5 = b10.f3639a;
            j12 = 128;
            int length = jArr5.length - 2;
            if (length >= 0) {
                int i18 = 0;
                f fVar2 = fVar;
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
                                f.a aVar3 = (f.a) objArr4[(i18 << 3) + i21];
                                while (aVar3 != null) {
                                    int i22 = i20;
                                    f.a aVar4 = aVar3;
                                    f fVar3 = fVar2;
                                    long j26 = j24;
                                    fVar3.a(aVar4, j26, j22, fArr, jCurrentTimeMillis);
                                    fVar2 = fVar3;
                                    aVar3 = aVar4.f82777d;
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
                            fVar2 = fVar2;
                        }
                        jArr = jArr5;
                        fVar = fVar2;
                        objArr = objArr4;
                        j21 = j24;
                        j11 = j20;
                        if (i20 != i19) {
                            break;
                        }
                    } else {
                        jArr = jArr5;
                        fVar = fVar2;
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
                    fVar2 = fVar;
                }
            } else {
                j11 = 255;
            }
        } else {
            j11 = 255;
            j12 = 128;
        }
        if (z10) {
            long j27 = fVar.f82770d;
            long j28 = fVar.f82771e;
            float[] fArr2 = fVar.f82773g;
            f.a aVar5 = fVar.f82768b;
            if (aVar5 != null) {
                while (aVar5 != null) {
                    E eG = C5571k.g(aVar5.f82775b);
                    long jB = I.a(eG).getRectManager().b(eG);
                    long j29 = eG.f66486e;
                    aVar5.f82778e = jB;
                    aVar5.f82779f = (((long) (((int) (jB & 4294967295L)) + ((int) (j29 & 4294967295L)))) & 4294967295L) | (((long) (((int) (jB >> 32)) + ((int) (j29 >> 32)))) << 32);
                    fVar = fVar;
                    fVar.a(aVar5, j27, j28, fArr2, jCurrentTimeMillis);
                    aVar5 = aVar5.f82777d;
                }
            }
        }
        if (this.f82755f) {
            i10 = 0;
            this.f82755f = false;
            long[] jArr6 = aVar.f82743a;
            int i23 = aVar.f82745c;
            long[] jArr7 = aVar.f82744b;
            int i24 = 0;
            for (int i25 = 0; i25 < jArr6.length - 2 && i24 < jArr7.length - 2 && i25 < i23; i25 += 3) {
                int i26 = i25 + 2;
                if (jArr6[i26] != b.f82748c) {
                    jArr7[i24] = jArr6[i25];
                    jArr7[i24 + 1] = jArr6[i25 + 1];
                    jArr7[i24 + 2] = jArr6[i26];
                    i24 += 3;
                }
            }
            aVar.f82745c = i24;
            aVar.f82743a = jArr7;
            aVar.f82744b = jArr6;
        } else {
            i10 = 0;
        }
        if (fVar.f82769c <= jCurrentTimeMillis) {
            B<f.a> b11 = fVar.f82767a;
            Object[] objArr5 = b11.f3641c;
            long[] jArr8 = b11.f3639a;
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
                                for (f.a aVar6 = (f.a) objArr5[(i27 << 3) + i29]; aVar6 != null; aVar6 = aVar6.f82777d) {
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
            f.a aVar7 = fVar.f82768b;
            if (aVar7 != null) {
                while (aVar7 != null) {
                    aVar7 = aVar7.f82777d;
                }
            }
            fVar.f82769c = -1L;
        }
        if (fVar.f82769c > j10) {
            i();
        }
    }

    public final long b(E e10) {
        long j10;
        int i10 = e10.f66480b & 33554431;
        a aVar = this.f82750a;
        long[] jArr = aVar.f82743a;
        int i11 = aVar.f82745c;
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
    public final void c(E e10) {
        boolean z10;
        E eH;
        int i10;
        boolean z11 = true;
        e10.f66482c = true;
        long j10 = 9223372034707292159L;
        e10.f66484d = 9223372034707292159L;
        C5554b0 c5554b0 = e10.f66494i0;
        AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
        T t9 = e10.f66496j0.f66543p;
        int iT = t9.T();
        float fQ = t9.Q();
        b bVar = this.f82759j;
        bVar.f21739a = 0.0f;
        bVar.f21740b = 0.0f;
        bVar.f21741c = iT;
        bVar.f21742d = fQ;
        while (abstractC5558d0 != null) {
            E e11 = abstractC5558d0.f66708M;
            if (abstractC5558d0 == e11.f66494i0.f66678d && !e11.f66482c) {
                long jB = b(e11);
                if (!j.b(jB, j10)) {
                    bVar.c((((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jB >> 32)) << 32));
                    break;
                }
            }
            p0 p0Var = abstractC5558d0.f66733q0;
            if (p0Var != null) {
                float[] fArrMo570getUnderlyingMatrixsQKQjiQ = p0Var.mo570getUnderlyingMatrixsQKQjiQ();
                if (!p.k(fArrMo570getUnderlyingMatrixsQKQjiQ)) {
                    V0.T.c(fArrMo570getUnderlyingMatrixsQKQjiQ, bVar);
                }
            }
            long j11 = abstractC5558d0.f66721e0;
            bVar.c((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32));
            abstractC5558d0 = abstractC5558d0.f66712V;
            j10 = 9223372034707292159L;
        }
        int i11 = (int) bVar.f21739a;
        int i12 = (int) bVar.f21740b;
        int i13 = (int) bVar.f21741c;
        int i14 = (int) bVar.f21742d;
        int i15 = e10.f66480b;
        boolean z12 = e10.f66492h;
        e10.f66492h = true;
        a aVar = this.f82750a;
        if (z12) {
            int i16 = i15 & 33554431;
            long[] jArr = aVar.f82743a;
            int i17 = aVar.f82745c;
            int i18 = 0;
            while (true) {
                if (i18 >= jArr.length - 2 || i18 >= i17) {
                    z10 = z11;
                    int i19 = i13;
                    eH = e10.H();
                    if (eH != null) {
                        i10 = eH.f66480b;
                    } else {
                        i10 = -1;
                    }
                    aVar.a(i15, i11, i12, i19, i14, (512 & 32) != 0 ? -1 : i10, c5554b0.d(1024), c5554b0.d(16), this.f82751b.f82767a.a(i15), -1);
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
            eH = e10.H();
            if (eH != null) {
                i10 = eH.f66480b;
            } else {
                i10 = -1;
            }
            aVar.a(i15, i11, i12, i110, i14, (512 & 32) != 0 ? -1 : i10, c5554b0.d(1024), c5554b0.d(16), this.f82751b.f82767a.a(i15), -1);
        }
        this.f82753d = z10;
        c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i22 = cVarK.f757c;
        for (int i23 = 0; i23 < i22; i23++) {
            E e12 = eArr[i23];
            if (e12.h()) {
                c(e12);
            }
        }
    }

    public final void d(E e10) {
        if (e10.f66492h) {
            this.f82753d = true;
            int i10 = e10.f66480b & 33554431;
            a aVar = this.f82750a;
            long[] jArr = aVar.f82743a;
            int i11 = aVar.f82745c;
            for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
                int i13 = i12 + 2;
                long j10 = jArr[i13];
                if ((((int) j10) & 33554431) == i10) {
                    jArr[i13] = (((j10 >> 63) & 1) << 60) | j10;
                    break;
                }
            }
        }
        i();
    }

    public final void e(E e10, boolean z10) {
        long j10;
        p0 p0Var;
        long j11;
        long j12;
        int i10;
        int i11;
        if (e10.h()) {
            E eH = e10.H();
            if (eH == null || eH.f66482c) {
                j10 = eH == null ? 0L : 9223372034707292159L;
            } else {
                if (eH.f66490g) {
                    eH.f66490g = false;
                    eH.f66488f = f(eH);
                }
                j10 = eH.f66488f;
            }
            C5554b0 c5554b0 = e10.f66494i0;
            AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
            if (j.b(j10, 9223372034707292159L) || !((p0Var = abstractC5558d0.f66733q0) == null || p.k(p0Var.mo570getUnderlyingMatrixsQKQjiQ()))) {
                c(e10);
                return;
            }
            if (e10.f66482c) {
                c(e10);
                h(e10);
                return;
            }
            long jD = j.d(j10, abstractC5558d0.f66721e0);
            T t9 = e10.f66496j0.f66543p;
            int iT = t9.T();
            int iQ = t9.Q();
            long j13 = (((long) iT) << 32) | (((long) iQ) & 4294967295L);
            int i12 = e10.f66480b;
            boolean z11 = e10.f66492h;
            a aVar = this.f82750a;
            if (!z11) {
                j11 = jD;
                int i13 = iQ;
                e10.f66492h = true;
                boolean zD = c5554b0.d(1024);
                boolean zD2 = c5554b0.d(16);
                boolean zA = this.f82751b.f82767a.a(i12);
                if (eH != null) {
                    int i14 = eH.f66480b;
                    int i15 = (int) (j11 >> 32);
                    int i16 = (int) (j11 & 4294967295L);
                    int i17 = i12 & 33554431;
                    long[] jArr = aVar.f82743a;
                    int i18 = aVar.f82745c;
                    int i19 = 0;
                    while (i19 < jArr.length - 2 && i19 < i18) {
                        if ((((int) jArr[i19 + 2]) & 33554431) == i14) {
                            long j14 = jArr[i19];
                            int i20 = ((int) (j14 >> 32)) + i15;
                            int i21 = ((int) j14) + i16;
                            aVar.a(i17, i20, i21, i20 + iT, i21 + i13, i14, zD, zD2, zA, i19);
                            break;
                        }
                        i19 += 3;
                        zA = zA;
                        i13 = i13;
                        i14 = i14;
                    }
                } else {
                    int i22 = (int) (j11 >> 32);
                    int i23 = (int) (j11 & 4294967295L);
                    aVar.a(i12, i22, i23, i22 + iT, i23 + i13, (512 & 32) != 0 ? -1 : 0, zD, zD2, zA, -1);
                }
                this.f82753d = true;
            } else if (!z10 && j.b(jD, e10.f66484d) && l.b(j13, e10.f66486e)) {
                j11 = jD;
            } else {
                if (eH != null) {
                    int i24 = eH.f66480b;
                    int i25 = (int) (jD >> 32);
                    int i26 = (int) (jD & 4294967295L);
                    int i27 = i12 & 33554431;
                    long[] jArr2 = aVar.f82743a;
                    int i28 = aVar.f82745c;
                    int i29 = 0;
                    loop0: while (true) {
                        if (i29 >= jArr2.length - 2 || i29 >= i28) {
                            j11 = jD;
                            break;
                        }
                        int i30 = iT;
                        if ((((int) jArr2[i29 + 2]) & 33554431) == i24) {
                            long j15 = jArr2[i29];
                            i10 = i25;
                            i11 = i26;
                            int i31 = ((int) (j15 >> 32)) + i10;
                            int i32 = ((int) j15) + i11;
                            int i33 = i31 + i30;
                            int i34 = i32 + iQ;
                            int i35 = i29 + 3;
                            while (i35 < jArr2.length - 2 && i35 < i28) {
                                int i36 = i35 + 2;
                                j11 = jD;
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
                                        aVar.d(i38, i39, (j16 & b.f82747b) | (((long) ((i37 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i35 += 3;
                                jD = j11;
                            }
                            j12 = jD;
                            i29 = i35;
                        } else {
                            j12 = jD;
                            i10 = i25;
                            i11 = i26;
                        }
                        i29 += 3;
                        iT = i30;
                        i25 = i10;
                        i26 = i11;
                        i24 = i24;
                        jD = j12;
                    }
                } else {
                    j11 = jD;
                    int i40 = (int) (j11 >> 32);
                    int i41 = (int) (j11 & 4294967295L);
                    int i42 = i40 + iT;
                    int i43 = i41 + iQ;
                    int i44 = i12 & 33554431;
                    long[] jArr3 = aVar.f82743a;
                    int i45 = aVar.f82745c;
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
                            aVar.d(i49, i50, (j18 & b.f82747b) | (((long) ((i48 + 3) & 33554431)) << 25));
                            break;
                        }
                        i46 += 3;
                        jArr3 = jArr4;
                    }
                }
                this.f82753d = true;
            }
            e10.f66486e = j13;
            e10.f66484d = j11;
        }
    }

    public final void g(E e10) {
        if (e10.f66492h) {
            int i10 = e10.f66480b & 33554431;
            a aVar = this.f82750a;
            long[] jArr = aVar.f82743a;
            int i11 = aVar.f82745c;
            for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
                int i13 = i12 + 2;
                if ((((int) jArr[i13]) & 33554431) == i10) {
                    jArr[i12] = -1;
                    jArr[i12 + 1] = -1;
                    jArr[i13] = b.f82748c;
                    break;
                }
            }
            e10.f66492h = false;
            this.f82753d = true;
            this.f82755f = true;
        }
    }

    public final void i() {
        int i10 = 1;
        o oVar = this.f82756g;
        boolean z10 = oVar != null;
        long j10 = this.f82751b.f82769c;
        if (j10 >= 0 || !z10) {
            if (this.f82757h == j10 && z10) {
                return;
            }
            if (oVar != null) {
                Handler handler = O0.b.f14338a;
                O0.b.f14338a.removeCallbacks(oVar);
            }
            Handler handler2 = O0.b.f14338a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j10, ((long) 16) + jCurrentTimeMillis);
            this.f82757h = jMax;
            long j11 = jMax - jCurrentTimeMillis;
            o oVar2 = new o(this.f82758i, i10);
            O0.b.f14338a.postDelayed(oVar2, j11);
            this.f82756g = oVar2;
        }
    }
}
