package U3;

import C3.C1005x;
import C3.d0;
import I3.C1290k;
import I3.w0;
import J3.C1334e;
import R3.InterfaceC1871v;
import R3.T;
import Uf.AbstractC2484j;
import Uf.E;
import Uf.L;
import Uf.a0;
import Uf.b0;
import Uf.h0;
import Uf.l0;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeMap;
import p509z3.M;
import p509z3.N;
import p509z3.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends v {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T[] f22045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f22046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[][][] f22047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final T f22048f;

        public a(int[] iArr, T[] tArr, int[] iArr2, int[][][] iArr3, T t9) {
            this.f22044b = iArr;
            this.f22045c = tArr;
            this.f22047e = iArr3;
            this.f22046d = iArr2;
            this.f22048f = t9;
            this.f22043a = iArr.length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02e5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // U3.v
    public final w e(androidx.media3.exoplayer.k[] kVarArr, T t9, InterfaceC1871v.b bVar, M m10) throws C1290k {
        final n.d dVar;
        final String str;
        T[] tArr;
        int[][][] iArr;
        int i10;
        int i11;
        long j10;
        l0 l0VarE;
        int i12;
        q aVar;
        V3.d dVar2;
        int[] iArr2;
        int i13;
        final String languageTag;
        Pair pairS;
        CaptioningManager captioningManager;
        Locale locale;
        int i14;
        Pair pairS2;
        final boolean z10;
        Context context;
        int[] iArr3;
        T t10 = t9;
        int i15 = 5;
        int i16 = 1;
        int[] iArr4 = new int[kVarArr.length + 1];
        int length = kVarArr.length + 1;
        N[][] nArr = new N[length][];
        int[][][] iArr5 = new int[kVarArr.length + 1][][];
        int iMax = 0;
        int iE = androidx.media3.exoplayer.k.e(0, 0, 0, 0);
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = t10.f16696a;
            nArr[i17] = new N[i18];
            iArr5[i17] = new int[i18][];
        }
        int length2 = kVarArr.length;
        final int[] iArr6 = new int[length2];
        for (int i19 = 0; i19 < length2; i19++) {
            iArr6[i19] = kVarArr[i19].supportsMixedMimeTypeAdaptation();
        }
        int i20 = 0;
        while (i20 < t10.f16696a) {
            N nA = t10.a(i20);
            int i21 = nA.f86552c == i15 ? i16 : iMax;
            int length3 = kVarArr.length;
            int i22 = i16;
            int i23 = iMax;
            int i24 = i23;
            while (i23 < kVarArr.length) {
                androidx.media3.exoplayer.k kVar = kVarArr[i23];
                int i25 = i16;
                for (int i26 = iMax; i26 < nA.f86550a; i26++) {
                    iMax = Math.max(iMax, kVar.a(nA.f86553d[i26]) & 7);
                }
                int i27 = iArr4[i23] == 0 ? i25 : 0;
                if (iMax > i24 || (iMax == i24 && i21 != 0 && i22 == 0 && i27 != 0)) {
                    i22 = i27;
                    length3 = i23;
                    i24 = iMax;
                }
                i23++;
                i16 = i25;
                iMax = 0;
            }
            int i28 = i16;
            if (length3 == kVarArr.length) {
                iArr3 = new int[nA.f86550a];
            } else {
                androidx.media3.exoplayer.k kVar2 = kVarArr[length3];
                int[] iArr7 = new int[nA.f86550a];
                for (int i29 = 0; i29 < nA.f86550a; i29++) {
                    iArr7[i29] = kVar2.a(nA.f86553d[i29]);
                }
                iArr3 = iArr7;
            }
            int i30 = iArr4[length3];
            nArr[length3][i30] = nA;
            iArr5[length3][i30] = iArr3;
            iArr4[length3] = i30 + 1;
            i20++;
            t10 = t9;
            i16 = i28;
            i15 = 5;
            iMax = 0;
        }
        int i31 = i16;
        T[] tArr2 = new T[kVarArr.length];
        String[] strArr = new String[kVarArr.length];
        int[] iArr8 = new int[kVarArr.length];
        for (int i32 = 0; i32 < kVarArr.length; i32++) {
            int i33 = iArr4[i32];
            tArr2[i32] = new T((N[]) d0.P(nArr[i32], i33));
            iArr5[i32] = (int[][]) d0.P(iArr5[i32], i33);
            strArr[i32] = kVarArr[i32].getName();
            iArr8[i32] = ((androidx.media3.exoplayer.a) kVarArr[i32]).f31649b;
        }
        a aVar2 = new a(iArr8, tArr2, iArr6, iArr5, new T((N[]) d0.P(nArr[kVarArr.length], iArr4[kVarArr.length])));
        final n nVar = (n) this;
        synchronized (nVar.f21932c) {
            nVar.f21936g = Thread.currentThread();
            dVar = nVar.f21935f;
        }
        if (nVar.f21939j == null && (context = nVar.f21933d) != null) {
            nVar.f21939j = Boolean.valueOf(d0.L(context));
        }
        if (dVar.f21984A0 && Build.VERSION.SDK_INT >= 32 && nVar.f21937h == null) {
            nVar.f21937h = new W3.j(nVar.f21933d, new f(nVar, 0), nVar.f21939j);
        }
        int i34 = aVar2.f22043a;
        q.a[] aVarArr = new q.a[i34];
        n.k(aVar2, dVar, aVarArr);
        n.i(aVar2, dVar, aVarArr);
        n.j(aVar2, dVar, aVarArr);
        int i35 = aVar2.f22043a;
        Pair<q.a, Integer> pairM = n.m(aVarArr, i31);
        int i36 = aVar2.f22043a;
        if (pairM == null) {
            int i37 = 0;
            while (true) {
                if (i37 >= i36) {
                    z10 = false;
                    break;
                }
                if (2 == iArr8[i37] && tArr2[i37].f16696a > 0) {
                    z10 = true;
                    break;
                }
                i37++;
            }
            pairM = n.s(1, aVar2, iArr5, new n.g.a() { // from class: U3.j
                @Override // U3.n.g.a
                public final l0 a(int i38, N n10, int[] iArr9) {
                    n nVar2 = nVar;
                    n.d dVar3 = dVar;
                    e eVar = new e(nVar2, dVar3);
                    int i39 = iArr6[i38];
                    E.b bVar2 = E.f22670b;
                    E.a aVar3 = new E.a();
                    int i40 = 0;
                    while (i40 < n10.f86550a) {
                        int i41 = i38;
                        N n11 = n10;
                        aVar3.c(new n.a(i41, n11, i40, dVar3, iArr9[i40], z10, eVar, i39));
                        i40++;
                        i38 = i41;
                        n10 = n11;
                    }
                    return aVar3.g();
                }
            }, new k());
            if (pairM != null) {
                aVarArr[((Integer) pairM.second).intValue()] = (q.a) pairM.first;
            }
        }
        if (pairM == null) {
            str = null;
        } else {
            q.a aVar3 = (q.a) pairM.first;
            str = aVar3.f22040a.f86553d[aVar3.f22041b[0]].f86905d;
        }
        Pair<q.a, Integer> pairM2 = n.m(aVarArr, 2);
        Pair<q.a, Integer> pairM3 = n.m(aVarArr, 4);
        Context context2 = nVar.f21933d;
        if (pairM2 == null && pairM3 == null) {
            if (dVar.w.f86635a == 2) {
                i14 = 2;
                pairS2 = null;
            } else {
                final Point pointV = (!dVar.f86617k || context2 == null) ? null : d0.v(context2);
                i14 = 2;
                pairS2 = n.s(2, aVar2, iArr5, new n.g.a() { // from class: U3.h
                    /* JADX WARN: Code duplicated, block: B:29:0x0048  */
                    @Override // U3.n.g.a
                    public final l0 a(int i38, N n10, int[] iArr9) {
                        int i39;
                        int i40;
                        int i41;
                        int i42;
                        int i43;
                        N n11 = n10;
                        int i44 = iArr6[i38];
                        n.d dVar3 = dVar;
                        Point point = pointV;
                        int i45 = point != null ? point.x : dVar3.f86615i;
                        int i46 = point != null ? point.y : dVar3.f86616j;
                        boolean z11 = dVar3.l;
                        if (i45 == Integer.MAX_VALUE || i46 == Integer.MAX_VALUE) {
                            i39 = Log.LOG_LEVEL_OFF;
                        } else {
                            int i47 = Integer.MAX_VALUE;
                            for (int i48 = 0; i48 < n11.f86550a; i48++) {
                                p509z3.r rVar = n11.f86553d[i48];
                                int i49 = rVar.f86922v;
                                if (i49 > 0 && (i41 = rVar.w) > 0) {
                                    if (!z11) {
                                        i42 = i46;
                                        i43 = i45;
                                    } else if ((i49 > i41) != (i45 > i46)) {
                                        i43 = i46;
                                        i42 = i45;
                                    } else {
                                        i42 = i46;
                                        i43 = i45;
                                    }
                                    int i50 = i49 * i42;
                                    int i51 = i41 * i43;
                                    Point point2 = i50 >= i51 ? new Point(i43, d0.g(i51, i49)) : new Point(d0.g(i50, i41), i42);
                                    int i52 = rVar.f86922v;
                                    int i53 = i52 * i41;
                                    if (i52 >= ((int) (point2.x * 0.98f)) && i41 >= ((int) (point2.y * 0.98f)) && i53 < i47) {
                                        i47 = i53;
                                    }
                                }
                            }
                            i39 = i47;
                        }
                        E.a aVar4 = new E.a();
                        C1005x.b("VideoTrackInfo createForTrackGroup() trackGroup.length: " + n11.f86550a);
                        int i54 = 0;
                        while (i54 < n11.f86550a) {
                            p509z3.r rVar2 = n11.f86553d[i54];
                            int i55 = rVar2.f86922v;
                            int i56 = (i55 == -1 || (i40 = rVar2.w) == -1) ? -1 : i55 * i40;
                            aVar4.c(new n.h(i38, n11, i54, dVar3, iArr9[i54], str, i44, i39 == Integer.MAX_VALUE || (i56 != -1 && i56 <= i39)));
                            i54++;
                            n11 = n10;
                        }
                        return aVar4.g();
                    }
                }, new i());
            }
            Pair pairS3 = ((dVar.f86602E || pairS2 == null) && dVar.w.f86635a != i14) ? n.s(4, aVar2, iArr5, new Fd.b(dVar, 5), new g()) : null;
            if (pairS3 != null) {
                aVarArr[((Integer) pairS3.second).intValue()] = (q.a) pairS3.first;
            } else if (pairS2 != null) {
                aVarArr[((Integer) pairS2.second).intValue()] = (q.a) pairS2.first;
            }
        } else {
            iArr8 = iArr8;
        }
        if (n.m(aVarArr, 3) == null) {
            if (dVar.w.f86635a == 2) {
                pairS = null;
            } else {
                if (!dVar.f86599B || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    languageTag = null;
                } else {
                    int i38 = d0.f1720a;
                    languageTag = locale.toLanguageTag();
                }
                pairS = n.s(3, aVar2, iArr5, new n.g.a() { // from class: U3.l
                    @Override // U3.n.g.a
                    public final l0 a(int i39, N n10, int[] iArr9) {
                        E.b bVar2 = E.f22670b;
                        E.a aVar4 = new E.a();
                        int i40 = 0;
                        while (i40 < n10.f86550a) {
                            int i41 = i39;
                            N n11 = n10;
                            aVar4.c(new n.f(i41, n11, i40, dVar, iArr9[i40], str, languageTag));
                            i40++;
                            i39 = i41;
                            n10 = n11;
                        }
                        return aVar4.g();
                    }
                }, new m(0));
            }
            if (pairS != null) {
                aVarArr[((Integer) pairS.second).intValue()] = (q.a) pairS.first;
            }
        }
        if (dVar.w.f86635a == 2) {
            tArr = tArr2;
            iArr = iArr5;
        } else {
            int i39 = L.f22705c;
            L.a aVar4 = new L.a(4);
            int i40 = 0;
            while (i40 < i34) {
                q.a aVar5 = aVarArr[i40];
                if (aVar5 == null || dVar.f21988E0.get(i40)) {
                    i11 = i40;
                } else {
                    N n10 = aVar5.f22040a;
                    if (!dVar.f86606I.contains(Integer.valueOf(n10.f86552c))) {
                        aVar4.g(n10.f86551b);
                        int i41 = 0;
                        while (true) {
                            int[] iArr9 = aVar5.f22041b;
                            i11 = i40;
                            if (i41 >= iArr9.length) {
                                break;
                            }
                            String str2 = n10.f86553d[iArr9[i41]].f86913m;
                            if (str2 != null) {
                                aVar4.c(str2);
                            }
                            i41++;
                            i40 = i11;
                        }
                    } else {
                        i11 = i40;
                    }
                }
                i40 = i11 + 1;
            }
            L lH = aVar4.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i42 = 0;
            while (i42 < i36) {
                if (iArr8[i42] != 5) {
                    i10 = i42;
                } else {
                    T t11 = tArr2[i42];
                    i10 = i42;
                    int i43 = 0;
                    while (i43 < t11.f16696a) {
                        N nA2 = t11.a(i43);
                        arrayList.add(nA2);
                        T[] tArr3 = tArr2;
                        int[] iArr10 = (int[]) iArr5[i10][i43].clone();
                        T t12 = t11;
                        int[][][] iArr11 = iArr5;
                        for (int i44 = 0; i44 < iArr10.length; i44++) {
                            String str3 = nA2.f86553d[i44].f86913m;
                            if (str3 != null && !lH.contains(str3)) {
                                iArr10[i44] = iE;
                            }
                        }
                        arrayList2.add(iArr10);
                        i43++;
                        t11 = t12;
                        tArr2 = tArr3;
                        iArr5 = iArr11;
                    }
                }
                i42 = i10 + 1;
                tArr2 = tArr2;
                iArr5 = iArr5;
            }
            tArr = tArr2;
            iArr = iArr5;
            int size = arrayList.size();
            N[] nArr2 = new N[size];
            F3.m.y(arrayList.size() == size);
            arrayList.toArray(nArr2);
            T t13 = new T(nArr2);
            int size2 = arrayList2.size();
            int[][] iArr12 = new int[size2][];
            F3.m.y(arrayList2.size() == size2);
            arrayList2.toArray(iArr12);
            for (int i45 = 0; i45 < i36; i45++) {
                if (iArr8[i45] == 5) {
                    q.a aVarR = n.r(t13, iArr12, dVar);
                    aVarArr[i45] = aVarR;
                    if (aVarR == null) {
                        break;
                    }
                    Arrays.fill(iArr12[t13.b(aVarR.f22040a)], iE);
                }
            }
        }
        int i46 = 1;
        int i47 = 0;
        while (i47 < i35) {
            int i48 = iArr8[i47];
            if (i48 != 2 && i48 != i46) {
                if (i48 != 3 && i48 != 4) {
                    if (i48 != 5 && aVarArr[i47] == null) {
                        aVarArr[i47] = n.r(tArr[i47], iArr[i47], dVar);
                    }
                }
            }
            i47++;
            i46 = 1;
        }
        n.k(aVar2, dVar, aVarArr);
        n.i(aVar2, dVar, aVarArr);
        n.j(aVar2, dVar, aVarArr);
        U3.a.b bVar2 = nVar.f21934e;
        V3.d dVar3 = nVar.f22050b;
        dVar3.getClass();
        bVar2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (q.a aVar6 : aVarArr) {
            if (aVar6 == null || aVar6.f22041b.length <= 1) {
                arrayList3.add(null);
            } else {
                E.b bVar3 = E.f22670b;
                E.a aVar7 = new E.a();
                aVar7.c(new U3.a.C0230a(0L, 0L));
                arrayList3.add(aVar7);
            }
        }
        int length4 = aVarArr.length;
        long[][] jArr = new long[length4][];
        int i49 = 0;
        while (true) {
            j10 = -1;
            if (i49 >= aVarArr.length) {
                break;
            }
            q.a aVar8 = aVarArr[i49];
            if (aVar8 == null) {
                jArr[i49] = new long[0];
            } else {
                int[] iArr13 = aVar8.f22041b;
                jArr[i49] = new long[iArr13.length];
                for (int i50 = 0; i50 < iArr13.length; i50++) {
                    long j11 = aVar8.f22040a.f86553d[iArr13[i50]].f86911j;
                    long[] jArr2 = jArr[i49];
                    if (j11 == -1) {
                        j11 = 0;
                    }
                    jArr2[i50] = j11;
                }
                Arrays.sort(jArr[i49]);
            }
            i49++;
        }
        int[] iArr14 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i51 = 0; i51 < length4; i51++) {
            long[] jArr4 = jArr[i51];
            jArr3[i51] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        U3.a.g(arrayList3, jArr3);
        h0 h0Var = h0.f22792a;
        h0Var.getClass();
        Fi.i.d(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(h0Var);
        a0 a0Var = new a0();
        b0 b0Var = new b0(treeMap);
        b0Var.f22741g = a0Var;
        int i52 = 0;
        while (i52 < length4) {
            long[] jArr5 = jArr[i52];
            long j12 = j10;
            if (jArr5.length <= 1) {
                dVar2 = dVar3;
                i13 = length4;
                iArr2 = iArr14;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i53 = 0;
                while (true) {
                    long[] jArr6 = jArr[i52];
                    dVar2 = dVar3;
                    double dLog = 0.0d;
                    if (i53 >= jArr6.length) {
                        break;
                    }
                    int i54 = length4;
                    int[] iArr15 = iArr14;
                    long j13 = jArr6[i53];
                    if (j13 != j12) {
                        dLog = Math.log(j13);
                    }
                    dArr[i53] = dLog;
                    i53++;
                    length4 = i54;
                    iArr14 = iArr15;
                    dVar3 = dVar2;
                }
                int i55 = length4;
                iArr2 = iArr14;
                int i56 = length5 - 1;
                double d10 = dArr[i56] - dArr[0];
                int i57 = 0;
                while (i57 < i56) {
                    double d11 = dArr[i57];
                    i57++;
                    b0Var.j(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i57]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i52));
                    i55 = i55;
                }
                i13 = i55;
            }
            i52++;
            j10 = j12;
            length4 = i13;
            iArr14 = iArr2;
            dVar3 = dVar2;
        }
        V3.d dVar4 = dVar3;
        int[] iArr16 = iArr14;
        Collection cVar = b0Var.f22806c;
        if (cVar == null) {
            cVar = new AbstractC2484j.c(b0Var);
            b0Var.f22806c = cVar;
        }
        E eY = E.y(cVar);
        for (int i58 = 0; i58 < eY.size(); i58++) {
            int iIntValue = ((Integer) eY.get(i58)).intValue();
            int i59 = iArr16[iIntValue] + 1;
            iArr16[iIntValue] = i59;
            jArr3[iIntValue] = jArr[iIntValue][i59];
            U3.a.g(arrayList3, jArr3);
        }
        for (int i60 = 0; i60 < aVarArr.length; i60++) {
            if (arrayList3.get(i60) != null) {
                jArr3[i60] = jArr3[i60] * 2;
            }
        }
        U3.a.g(arrayList3, jArr3);
        E.a aVar9 = new E.a();
        for (int i61 = 0; i61 < arrayList3.size(); i61++) {
            E.a aVar10 = (E.a) arrayList3.get(i61);
            aVar9.c(aVar10 == null ? l0.f22820e : aVar10.g());
        }
        l0 l0VarG = aVar9.g();
        q[] qVarArr = new q[aVarArr.length];
        for (int i62 = 0; i62 < aVarArr.length; i62++) {
            q.a aVar11 = aVarArr[i62];
            if (aVar11 != null) {
                int[] iArr17 = aVar11.f22041b;
                if (iArr17.length != 0) {
                    if (iArr17.length == 1) {
                        aVar = new r(aVar11.f22040a, new int[]{iArr17[0]});
                    } else {
                        long j14 = 25000;
                        aVar = new U3.a(aVar11.f22040a, iArr17, dVar4, 10000, j14, j14, (E) l0VarG.get(i62));
                    }
                    qVarArr[i62] = aVar;
                }
            }
        }
        w0[] w0VarArr = new w0[i34];
        for (int i63 = 0; i63 < i34; i63++) {
            w0VarArr[i63] = (dVar.f21988E0.get(i63) || dVar.f86606I.contains(Integer.valueOf(aVar2.f22044b[i63])) || (aVar2.f22044b[i63] != -2 && qVarArr[i63] == null)) ? null : w0.f7176c;
        }
        if (dVar.w.f86635a != 0) {
            int i64 = 0;
            int i65 = 0;
            int i66 = -1;
            while (true) {
                if (i65 >= aVar2.f22043a) {
                    if (i64 != 1) {
                        break;
                    }
                    int i67 = dVar.w.f86636b ? 1 : 2;
                    w0 w0Var = w0VarArr[i66];
                    w0VarArr[i66] = new w0(i67, w0Var != null && w0Var.f7178b);
                    break;
                }
                int i68 = aVar2.f22044b[i65];
                q qVar = qVarArr[i65];
                if (i68 != 1 && qVar != null) {
                    break;
                }
                if (i68 == 1 && qVar != null && qVar.length() == 1) {
                    boolean zQ = n.q(dVar, iArr[i65][aVar2.f22045c[i65].b(qVar.getTrackGroup())][qVar.getIndexInTrackGroup(0)], qVar.getSelectedFormat());
                    i12 = 1;
                    if (zQ) {
                        i64++;
                        i66 = i65;
                    }
                } else {
                    i12 = 1;
                }
                i65 += i12;
            }
        }
        StringBuilder sbC = C1334e.c(i34, "selectTracks() numOfRendererConfig: ", " numOfRendererTrackSelections: ");
        sbC.append(qVarArr.length);
        C1005x.b(sbC.toString());
        for (q qVar2 : qVarArr) {
            if (qVar2 != null) {
                C1005x.b("selectTracks() selectionReason: " + qVar2.getSelectionReason() + " selectedFormat: " + qVar2.getSelectedFormat());
            }
        }
        Pair pairCreate = Pair.create(w0VarArr, qVarArr);
        u[] uVarArr = (u[]) pairCreate.second;
        int length6 = uVarArr.length;
        List[] listArr = new List[length6];
        for (int i69 = 0; i69 < uVarArr.length; i69++) {
            u uVar = uVarArr[i69];
            if (uVar != null) {
                l0VarE = E.E(uVar);
            } else {
                E.b bVar4 = E.f22670b;
                l0VarE = l0.f22820e;
            }
            listArr[i69] = l0VarE;
        }
        E.a aVar12 = new E.a();
        for (int i70 = 0; i70 < aVar2.f22043a; i70++) {
            T[] tArr4 = aVar2.f22045c;
            T t14 = tArr4[i70];
            int i71 = 0;
            while (i71 < t14.f16696a) {
                N nA3 = t14.a(i71);
                int i72 = tArr4[i70].a(i71).f86550a;
                int[] iArr18 = new int[i72];
                int i73 = 0;
                for (int i74 = 0; i74 < i72; i74++) {
                    if ((aVar2.f22047e[i70][i71][i74] & 7) == 4) {
                        iArr18[i73] = i74;
                        i73++;
                    }
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr18, i73);
                List[] listArr2 = listArr;
                int iMin = 16;
                String str4 = null;
                int i75 = 0;
                boolean z11 = false;
                int i76 = 0;
                while (i75 < iArrCopyOf.length) {
                    String str5 = tArr4[i70].a(i71).f86553d[iArrCopyOf[i75]].f86915o;
                    int i77 = i76 + 1;
                    if (i76 == 0) {
                        str4 = str5;
                    } else {
                        z11 = (!Objects.equals(str4, str5)) | z11;
                    }
                    iMin = Math.min(iMin, aVar2.f22047e[i70][i71][i75] & 24);
                    i75++;
                    i76 = i77;
                }
                if (z11) {
                    iMin = Math.min(iMin, aVar2.f22046d[i70]);
                }
                boolean z12 = iMin != 0;
                int i78 = nA3.f86550a;
                int[] iArr19 = new int[i78];
                boolean[] zArr = new boolean[i78];
                int i79 = 0;
                while (i79 < nA3.f86550a) {
                    iArr19[i79] = aVar2.f22047e[i70][i71][i79] & 7;
                    int i80 = 0;
                    boolean z13 = false;
                    while (i80 < length6) {
                        List list = listArr2[i80];
                        int i81 = length6;
                        T[] tArr5 = tArr4;
                        int i82 = 0;
                        while (i82 < list.size()) {
                            u uVar2 = (u) list.get(i82);
                            int i83 = i82;
                            if (uVar2.getTrackGroup().equals(nA3) && uVar2.indexOf(i79) != -1) {
                                z13 = true;
                                break;
                            }
                            i82 = i83 + 1;
                        }
                        i80++;
                        length6 = i81;
                        tArr4 = tArr5;
                    }
                    zArr[i79] = z13;
                    i79++;
                    tArr4 = tArr4;
                }
                aVar12.c(new Q.a(nA3, z12, iArr19, zArr));
                i71++;
                listArr = listArr2;
                length6 = length6;
                tArr4 = tArr4;
            }
        }
        int i84 = 0;
        while (true) {
            T t15 = aVar2.f22048f;
            if (i84 >= t15.f16696a) {
                return new w((w0[]) pairCreate.first, (q[]) pairCreate.second, new Q(aVar12.g()), aVar2);
            }
            N nA4 = t15.a(i84);
            int[] iArr20 = new int[nA4.f86550a];
            Arrays.fill(iArr20, 0);
            aVar12.c(new Q.a(nA4, false, iArr20, new boolean[nA4.f86550a]));
            i84++;
        }
    }

    @Override // U3.v
    public final void c(a aVar) {
    }
}
