package p422U3;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeMap;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p122Fd.C1415b;
import p127Fi.C1443i;
import p174I3.C2226k;
import p174I3.C2251w0;
import p195J3.C2495e;
import p360R3.C4975T;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6804j;
import p434Uf.C6787a0;
import p434Uf.C6789b0;
import p434Uf.C6801h0;
import p434Uf.C6809l0;
import p441V3.InterfaceC7030d;
import p461W3.C7407j;
import p987z3.AbstractC25712M;
import p987z3.C25713N;
import p987z3.C25716Q;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6603t extends AbstractC6605v {

    /* JADX INFO: renamed from: U3.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f22326a;

        /* JADX INFO: renamed from: b */
        public final int[] f22327b;

        /* JADX INFO: renamed from: c */
        public final C4975T[] f22328c;

        /* JADX INFO: renamed from: d */
        public final int[] f22329d;

        /* JADX INFO: renamed from: e */
        public final int[][][] f22330e;

        /* JADX INFO: renamed from: f */
        public final C4975T f22331f;

        public a(int[] iArr, C4975T[] c4975tArr, int[] iArr2, int[][][] iArr3, C4975T c4975t) {
            this.f22327b = iArr;
            this.f22328c = c4975tArr;
            this.f22330e = iArr3;
            this.f22329d = iArr2;
            this.f22331f = c4975t;
            this.f22326a = iArr.length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02e5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: e */
    public final C6606w mo8957e(InterfaceC9235k[] interfaceC9235kArr, C4975T c4975t, InterfaceC4999v.b bVar, AbstractC25712M abstractC25712M) throws C2226k {
        final C6597n.d dVar;
        final String str;
        C4975T[] c4975tArr;
        int[][][] iArr;
        int i10;
        int i11;
        long j10;
        C6809l0 c6809l0M9119E;
        int i12;
        InterfaceC6600q c6584a;
        InterfaceC7030d interfaceC7030d;
        int[] iArr2;
        int i13;
        final String languageTag;
        Pair pairM8933s;
        CaptioningManager captioningManager;
        Locale locale;
        int i14;
        Pair pairM8933s2;
        final boolean z10;
        Context context;
        int[] iArr3;
        C4975T c4975t2 = c4975t;
        int i15 = 5;
        int i16 = 1;
        int[] iArr4 = new int[interfaceC9235kArr.length + 1];
        int length = interfaceC9235kArr.length + 1;
        C25713N[][] c25713nArr = new C25713N[length][];
        int[][][] iArr5 = new int[interfaceC9235kArr.length + 1][][];
        int iMax = 0;
        int iM13040e = InterfaceC9235k.m13040e(0, 0, 0, 0);
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = c4975t2.f16906a;
            c25713nArr[i17] = new C25713N[i18];
            iArr5[i17] = new int[i18][];
        }
        int length2 = interfaceC9235kArr.length;
        final int[] iArr6 = new int[length2];
        for (int i19 = 0; i19 < length2; i19++) {
            iArr6[i19] = interfaceC9235kArr[i19].supportsMixedMimeTypeAdaptation();
        }
        int i20 = 0;
        while (i20 < c4975t2.f16906a) {
            C25713N c25713nM7255a = c4975t2.m7255a(i20);
            int i21 = c25713nM7255a.f88474c == i15 ? i16 : iMax;
            int length3 = interfaceC9235kArr.length;
            int i22 = i16;
            int i23 = iMax;
            int i24 = i23;
            while (i23 < interfaceC9235kArr.length) {
                InterfaceC9235k interfaceC9235k = interfaceC9235kArr[i23];
                int i25 = i16;
                for (int i26 = iMax; i26 < c25713nM7255a.f88472a; i26++) {
                    iMax = Math.max(iMax, interfaceC9235k.mo5814a(c25713nM7255a.f88475d[i26]) & 7);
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
            if (length3 == interfaceC9235kArr.length) {
                iArr3 = new int[c25713nM7255a.f88472a];
            } else {
                InterfaceC9235k interfaceC9235k2 = interfaceC9235kArr[length3];
                int[] iArr7 = new int[c25713nM7255a.f88472a];
                for (int i29 = 0; i29 < c25713nM7255a.f88472a; i29++) {
                    iArr7[i29] = interfaceC9235k2.mo5814a(c25713nM7255a.f88475d[i29]);
                }
                iArr3 = iArr7;
            }
            int i30 = iArr4[length3];
            c25713nArr[length3][i30] = c25713nM7255a;
            iArr5[length3][i30] = iArr3;
            iArr4[length3] = i30 + 1;
            i20++;
            c4975t2 = c4975t;
            i16 = i28;
            i15 = 5;
            iMax = 0;
        }
        int i31 = i16;
        C4975T[] c4975tArr2 = new C4975T[interfaceC9235kArr.length];
        String[] strArr = new String[interfaceC9235kArr.length];
        int[] iArr8 = new int[interfaceC9235kArr.length];
        for (int i32 = 0; i32 < interfaceC9235kArr.length; i32++) {
            int i33 = iArr4[i32];
            c4975tArr2[i32] = new C4975T((C25713N[]) C0519d0.m971P(c25713nArr[i32], i33));
            iArr5[i32] = (int[][]) C0519d0.m971P(iArr5[i32], i33);
            strArr[i32] = interfaceC9235kArr[i32].getName();
            iArr8[i32] = ((AbstractC9198a) interfaceC9235kArr[i32]).f32116b;
        }
        a aVar = new a(iArr8, c4975tArr2, iArr6, iArr5, new C4975T((C25713N[]) C0519d0.m971P(c25713nArr[interfaceC9235kArr.length], iArr4[interfaceC9235kArr.length])));
        final C6597n c6597n = (C6597n) this;
        synchronized (c6597n.f22212c) {
            c6597n.f22216g = Thread.currentThread();
            dVar = c6597n.f22215f;
        }
        if (c6597n.f22219j == null && (context = c6597n.f22213d) != null) {
            c6597n.f22219j = Boolean.valueOf(C0519d0.m967L(context));
        }
        if (dVar.f22265A0 && Build.VERSION.SDK_INT >= 32 && c6597n.f22217h == null) {
            c6597n.f22217h = new C7407j(c6597n.f22213d, new RunnableC6589f(c6597n, 0), c6597n.f22219j);
        }
        int i34 = aVar.f22326a;
        InterfaceC6600q.a[] aVarArr = new InterfaceC6600q.a[i34];
        C6597n.m8926k(aVar, dVar, aVarArr);
        C6597n.m8924i(aVar, dVar, aVarArr);
        C6597n.m8925j(aVar, dVar, aVarArr);
        int i35 = aVar.f22326a;
        Pair<InterfaceC6600q.a, Integer> pairM8928m = C6597n.m8928m(aVarArr, i31);
        int i36 = aVar.f22326a;
        if (pairM8928m == null) {
            int i37 = 0;
            while (true) {
                if (i37 >= i36) {
                    z10 = false;
                    break;
                }
                if (2 == iArr8[i37] && c4975tArr2[i37].f16906a > 0) {
                    z10 = true;
                    break;
                }
                i37++;
            }
            pairM8928m = C6597n.m8933s(1, aVar, iArr5, new C6597n.g.a() { // from class: U3.j
                @Override // p422U3.C6597n.g.a
                /* JADX INFO: renamed from: a */
                public final C6809l0 mo2431a(int i38, C25713N c25713n, int[] iArr9) {
                    C6597n c6597n2 = c6597n;
                    C6597n.d dVar2 = dVar;
                    C6588e c6588e = new C6588e(c6597n2, dVar2);
                    int i39 = iArr6[i38];
                    AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                    AbstractC6765E.a aVar2 = new AbstractC6765E.a();
                    int i40 = 0;
                    while (i40 < c25713n.f88472a) {
                        int i41 = i38;
                        C25713N c25713n2 = c25713n;
                        aVar2.m9111c(new C6597n.a(i41, c25713n2, i40, dVar2, iArr9[i40], z10, c6588e, i39));
                        i40++;
                        i38 = i41;
                        c25713n = c25713n2;
                    }
                    return aVar2.m9128g();
                }
            }, new C6594k());
            if (pairM8928m != null) {
                aVarArr[((Integer) pairM8928m.second).intValue()] = (InterfaceC6600q.a) pairM8928m.first;
            }
        }
        if (pairM8928m == null) {
            str = null;
        } else {
            InterfaceC6600q.a aVar2 = (InterfaceC6600q.a) pairM8928m.first;
            str = aVar2.f22323a.f88475d[aVar2.f22324b[0]].f88836d;
        }
        Pair<InterfaceC6600q.a, Integer> pairM8928m2 = C6597n.m8928m(aVarArr, 2);
        Pair<InterfaceC6600q.a, Integer> pairM8928m3 = C6597n.m8928m(aVarArr, 4);
        Context context2 = c6597n.f22213d;
        if (pairM8928m2 == null && pairM8928m3 == null) {
            if (dVar.f88551w.f88559a == 2) {
                i14 = 2;
                pairM8933s2 = null;
            } else {
                final Point pointM1008v = (!dVar.f88539k || context2 == null) ? null : C0519d0.m1008v(context2);
                i14 = 2;
                pairM8933s2 = C6597n.m8933s(2, aVar, iArr5, new C6597n.g.a() { // from class: U3.h
                    /* JADX WARN: Code duplicated, block: B:29:0x0048  */
                    @Override // p422U3.C6597n.g.a
                    /* JADX INFO: renamed from: a */
                    public final C6809l0 mo2431a(int i38, C25713N c25713n, int[] iArr9) {
                        int i39;
                        int i40;
                        int i41;
                        int i42;
                        int i43;
                        C25713N c25713n2 = c25713n;
                        int i44 = iArr6[i38];
                        C6597n.d dVar2 = dVar;
                        Point point = pointM1008v;
                        int i45 = point != null ? point.x : dVar2.f88537i;
                        int i46 = point != null ? point.y : dVar2.f88538j;
                        boolean z11 = dVar2.f88540l;
                        if (i45 == Integer.MAX_VALUE || i46 == Integer.MAX_VALUE) {
                            i39 = Log.LOG_LEVEL_OFF;
                        } else {
                            int i47 = Integer.MAX_VALUE;
                            for (int i48 = 0; i48 < c25713n2.f88472a; i48++) {
                                C25739r c25739r = c25713n2.f88475d[i48];
                                int i49 = c25739r.f88854v;
                                if (i49 > 0 && (i41 = c25739r.f88855w) > 0) {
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
                                    Point point2 = i50 >= i51 ? new Point(i43, C0519d0.m993g(i51, i49)) : new Point(C0519d0.m993g(i50, i41), i42);
                                    int i52 = c25739r.f88854v;
                                    int i53 = i52 * i41;
                                    if (i52 >= ((int) (point2.x * 0.98f)) && i41 >= ((int) (point2.y * 0.98f)) && i53 < i47) {
                                        i47 = i53;
                                    }
                                }
                            }
                            i39 = i47;
                        }
                        AbstractC6765E.a aVar3 = new AbstractC6765E.a();
                        C0550x.m1057b("VideoTrackInfo createForTrackGroup() trackGroup.length: " + c25713n2.f88472a);
                        int i54 = 0;
                        while (i54 < c25713n2.f88472a) {
                            C25739r c25739r2 = c25713n2.f88475d[i54];
                            int i55 = c25739r2.f88854v;
                            int i56 = (i55 == -1 || (i40 = c25739r2.f88855w) == -1) ? -1 : i55 * i40;
                            aVar3.m9111c(new C6597n.h(i38, c25713n2, i54, dVar2, iArr9[i54], str, i44, i39 == Integer.MAX_VALUE || (i56 != -1 && i56 <= i39)));
                            i54++;
                            c25713n2 = c25713n;
                        }
                        return aVar3.m9128g();
                    }
                }, new C6592i());
            }
            Pair pairM8933s3 = ((dVar.f88524E || pairM8933s2 == null) && dVar.f88551w.f88559a != i14) ? C6597n.m8933s(4, aVar, iArr5, new C1415b(dVar, 5), new C6590g()) : null;
            if (pairM8933s3 != null) {
                aVarArr[((Integer) pairM8933s3.second).intValue()] = (InterfaceC6600q.a) pairM8933s3.first;
            } else if (pairM8933s2 != null) {
                aVarArr[((Integer) pairM8933s2.second).intValue()] = (InterfaceC6600q.a) pairM8933s2.first;
            }
        } else {
            iArr8 = iArr8;
        }
        if (C6597n.m8928m(aVarArr, 3) == null) {
            if (dVar.f88551w.f88559a == 2) {
                pairM8933s = null;
            } else {
                if (!dVar.f88521B || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    languageTag = null;
                } else {
                    int i38 = C0519d0.f1713a;
                    languageTag = locale.toLanguageTag();
                }
                pairM8933s = C6597n.m8933s(3, aVar, iArr5, new C6597n.g.a() { // from class: U3.l
                    @Override // p422U3.C6597n.g.a
                    /* JADX INFO: renamed from: a */
                    public final C6809l0 mo2431a(int i39, C25713N c25713n, int[] iArr9) {
                        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                        AbstractC6765E.a aVar3 = new AbstractC6765E.a();
                        int i40 = 0;
                        while (i40 < c25713n.f88472a) {
                            int i41 = i39;
                            C25713N c25713n2 = c25713n;
                            aVar3.m9111c(new C6597n.f(i41, c25713n2, i40, dVar, iArr9[i40], str, languageTag));
                            i40++;
                            i39 = i41;
                            c25713n = c25713n2;
                        }
                        return aVar3.m9128g();
                    }
                }, new C6596m(0));
            }
            if (pairM8933s != null) {
                aVarArr[((Integer) pairM8933s.second).intValue()] = (InterfaceC6600q.a) pairM8933s.first;
            }
        }
        if (dVar.f88551w.f88559a == 2) {
            c4975tArr = c4975tArr2;
            iArr = iArr5;
        } else {
            int i39 = AbstractC6772L.f22997c;
            AbstractC6772L.a aVar3 = new AbstractC6772L.a(4);
            int i40 = 0;
            while (i40 < i34) {
                InterfaceC6600q.a aVar4 = aVarArr[i40];
                if (aVar4 == null || dVar.f22269E0.get(i40)) {
                    i11 = i40;
                } else {
                    C25713N c25713n = aVar4.f22323a;
                    if (!dVar.f88528I.contains(Integer.valueOf(c25713n.f88474c))) {
                        aVar3.m9155g(c25713n.f88473b);
                        int i41 = 0;
                        while (true) {
                            int[] iArr9 = aVar4.f22324b;
                            i11 = i40;
                            if (i41 >= iArr9.length) {
                                break;
                            }
                            String str2 = c25713n.f88475d[iArr9[i41]].f88845m;
                            if (str2 != null) {
                                aVar3.m9111c(str2);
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
            AbstractC6772L abstractC6772LM9156h = aVar3.m9156h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i42 = 0;
            while (i42 < i36) {
                if (iArr8[i42] != 5) {
                    i10 = i42;
                } else {
                    C4975T c4975t3 = c4975tArr2[i42];
                    i10 = i42;
                    int i43 = 0;
                    while (i43 < c4975t3.f16906a) {
                        C25713N c25713nM7255a2 = c4975t3.m7255a(i43);
                        arrayList.add(c25713nM7255a2);
                        C4975T[] c4975tArr3 = c4975tArr2;
                        int[] iArr10 = (int[]) iArr5[i10][i43].clone();
                        C4975T c4975t4 = c4975t3;
                        int[][][] iArr11 = iArr5;
                        for (int i44 = 0; i44 < iArr10.length; i44++) {
                            String str3 = c25713nM7255a2.f88475d[i44].f88845m;
                            if (str3 != null && !abstractC6772LM9156h.contains(str3)) {
                                iArr10[i44] = iM13040e;
                            }
                        }
                        arrayList2.add(iArr10);
                        i43++;
                        c4975t3 = c4975t4;
                        c4975tArr2 = c4975tArr3;
                        iArr5 = iArr11;
                    }
                }
                i42 = i10 + 1;
                c4975tArr2 = c4975tArr2;
                iArr5 = iArr5;
            }
            c4975tArr = c4975tArr2;
            iArr = iArr5;
            int size = arrayList.size();
            C25713N[] c25713nArr2 = new C25713N[size];
            C1255m.m2211y(arrayList.size() == size);
            arrayList.toArray(c25713nArr2);
            C4975T c4975t5 = new C4975T(c25713nArr2);
            int size2 = arrayList2.size();
            int[][] iArr12 = new int[size2][];
            C1255m.m2211y(arrayList2.size() == size2);
            arrayList2.toArray(iArr12);
            for (int i45 = 0; i45 < i36; i45++) {
                if (iArr8[i45] == 5) {
                    InterfaceC6600q.a aVarM8932r = C6597n.m8932r(c4975t5, iArr12, dVar);
                    aVarArr[i45] = aVarM8932r;
                    if (aVarM8932r == null) {
                        break;
                    }
                    Arrays.fill(iArr12[c4975t5.m7256b(aVarM8932r.f22323a)], iM13040e);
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
                        aVarArr[i47] = C6597n.m8932r(c4975tArr[i47], iArr[i47], dVar);
                    }
                }
            }
            i47++;
            i46 = 1;
        }
        C6597n.m8926k(aVar, dVar, aVarArr);
        C6597n.m8924i(aVar, dVar, aVarArr);
        C6597n.m8925j(aVar, dVar, aVarArr);
        C6584a.b bVar2 = c6597n.f22214e;
        InterfaceC7030d interfaceC7030d2 = c6597n.f22333b;
        interfaceC7030d2.getClass();
        bVar2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC6600q.a aVar5 : aVarArr) {
            if (aVar5 == null || aVar5.f22324b.length <= 1) {
                arrayList3.add(null);
            } else {
                AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
                AbstractC6765E.a aVar6 = new AbstractC6765E.a();
                aVar6.m9111c(new C6584a.a(0L, 0L));
                arrayList3.add(aVar6);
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
            InterfaceC6600q.a aVar7 = aVarArr[i49];
            if (aVar7 == null) {
                jArr[i49] = new long[0];
            } else {
                int[] iArr13 = aVar7.f22324b;
                jArr[i49] = new long[iArr13.length];
                for (int i50 = 0; i50 < iArr13.length; i50++) {
                    long j11 = aVar7.f22323a.f88475d[iArr13[i50]].f88842j;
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
        C6584a.m8917g(arrayList3, jArr3);
        C6801h0 c6801h0 = C6801h0.f23084a;
        c6801h0.getClass();
        C1443i.m2484d(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(c6801h0);
        C6787a0 c6787a0 = new C6787a0();
        C6789b0 c6789b0 = new C6789b0(treeMap);
        c6789b0.f23033g = c6787a0;
        int i52 = 0;
        while (i52 < length4) {
            long[] jArr5 = jArr[i52];
            long j12 = j10;
            if (jArr5.length <= 1) {
                interfaceC7030d = interfaceC7030d2;
                i13 = length4;
                iArr2 = iArr14;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i53 = 0;
                while (true) {
                    long[] jArr6 = jArr[i52];
                    interfaceC7030d = interfaceC7030d2;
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
                    interfaceC7030d2 = interfaceC7030d;
                }
                int i55 = length4;
                iArr2 = iArr14;
                int i56 = length5 - 1;
                double d10 = dArr[i56] - dArr[0];
                int i57 = 0;
                while (i57 < i56) {
                    double d11 = dArr[i57];
                    i57++;
                    c6789b0.m9166j(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i57]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i52));
                    i55 = i55;
                }
                i13 = i55;
            }
            i52++;
            j10 = j12;
            length4 = i13;
            iArr14 = iArr2;
            interfaceC7030d2 = interfaceC7030d;
        }
        InterfaceC7030d interfaceC7030d3 = interfaceC7030d2;
        int[] iArr16 = iArr14;
        Collection cVar = c6789b0.f23098c;
        if (cVar == null) {
            cVar = new AbstractC6804j.c(c6789b0);
            c6789b0.f23098c = cVar;
        }
        AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(cVar);
        for (int i58 = 0; i58 < abstractC6765EM9125y.size(); i58++) {
            int iIntValue = ((Integer) abstractC6765EM9125y.get(i58)).intValue();
            int i59 = iArr16[iIntValue] + 1;
            iArr16[iIntValue] = i59;
            jArr3[iIntValue] = jArr[iIntValue][i59];
            C6584a.m8917g(arrayList3, jArr3);
        }
        for (int i60 = 0; i60 < aVarArr.length; i60++) {
            if (arrayList3.get(i60) != null) {
                jArr3[i60] = jArr3[i60] * 2;
            }
        }
        C6584a.m8917g(arrayList3, jArr3);
        AbstractC6765E.a aVar8 = new AbstractC6765E.a();
        for (int i61 = 0; i61 < arrayList3.size(); i61++) {
            AbstractC6765E.a aVar9 = (AbstractC6765E.a) arrayList3.get(i61);
            aVar8.m9111c(aVar9 == null ? C6809l0.f23112e : aVar9.m9128g());
        }
        C6809l0 c6809l0M9128g = aVar8.m9128g();
        InterfaceC6600q[] interfaceC6600qArr = new InterfaceC6600q[aVarArr.length];
        for (int i62 = 0; i62 < aVarArr.length; i62++) {
            InterfaceC6600q.a aVar10 = aVarArr[i62];
            if (aVar10 != null) {
                int[] iArr17 = aVar10.f22324b;
                if (iArr17.length != 0) {
                    if (iArr17.length == 1) {
                        c6584a = new C6601r(aVar10.f22323a, new int[]{iArr17[0]});
                    } else {
                        long j14 = 25000;
                        c6584a = new C6584a(aVar10.f22323a, iArr17, interfaceC7030d3, 10000, j14, j14, (AbstractC6765E) c6809l0M9128g.get(i62));
                    }
                    interfaceC6600qArr[i62] = c6584a;
                }
            }
        }
        C2251w0[] c2251w0Arr = new C2251w0[i34];
        for (int i63 = 0; i63 < i34; i63++) {
            c2251w0Arr[i63] = (dVar.f22269E0.get(i63) || dVar.f88528I.contains(Integer.valueOf(aVar.f22327b[i63])) || (aVar.f22327b[i63] != -2 && interfaceC6600qArr[i63] == null)) ? null : C2251w0.f7250c;
        }
        if (dVar.f88551w.f88559a != 0) {
            int i64 = 0;
            int i65 = 0;
            int i66 = -1;
            while (true) {
                if (i65 >= aVar.f22326a) {
                    if (i64 != 1) {
                        break;
                    }
                    int i67 = dVar.f88551w.f88560b ? 1 : 2;
                    C2251w0 c2251w0 = c2251w0Arr[i66];
                    c2251w0Arr[i66] = new C2251w0(i67, c2251w0 != null && c2251w0.f7252b);
                    break;
                }
                int i68 = aVar.f22327b[i65];
                InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i65];
                if (i68 != 1 && interfaceC6600q != null) {
                    break;
                }
                if (i68 == 1 && interfaceC6600q != null && interfaceC6600q.length() == 1) {
                    boolean zM8931q = C6597n.m8931q(dVar, iArr[i65][aVar.f22328c[i65].m7256b(interfaceC6600q.getTrackGroup())][interfaceC6600q.getIndexInTrackGroup(0)], interfaceC6600q.getSelectedFormat());
                    i12 = 1;
                    if (zM8931q) {
                        i64++;
                        i66 = i65;
                    }
                } else {
                    i12 = 1;
                }
                i65 += i12;
            }
        }
        StringBuilder sbM3981c = C2495e.m3981c(i34, "selectTracks() numOfRendererConfig: ", " numOfRendererTrackSelections: ");
        sbM3981c.append(interfaceC6600qArr.length);
        C0550x.m1057b(sbM3981c.toString());
        for (InterfaceC6600q interfaceC6600q2 : interfaceC6600qArr) {
            if (interfaceC6600q2 != null) {
                C0550x.m1057b("selectTracks() selectionReason: " + interfaceC6600q2.getSelectionReason() + " selectedFormat: " + interfaceC6600q2.getSelectedFormat());
            }
        }
        Pair pairCreate = Pair.create(c2251w0Arr, interfaceC6600qArr);
        InterfaceC6604u[] interfaceC6604uArr = (InterfaceC6604u[]) pairCreate.second;
        int length6 = interfaceC6604uArr.length;
        List[] listArr = new List[length6];
        for (int i69 = 0; i69 < interfaceC6604uArr.length; i69++) {
            InterfaceC6604u interfaceC6604u = interfaceC6604uArr[i69];
            if (interfaceC6604u != null) {
                c6809l0M9119E = AbstractC6765E.m9119E(interfaceC6604u);
            } else {
                AbstractC6765E.b bVar4 = AbstractC6765E.f22962b;
                c6809l0M9119E = C6809l0.f23112e;
            }
            listArr[i69] = c6809l0M9119E;
        }
        AbstractC6765E.a aVar11 = new AbstractC6765E.a();
        for (int i70 = 0; i70 < aVar.f22326a; i70++) {
            C4975T[] c4975tArr4 = aVar.f22328c;
            C4975T c4975t6 = c4975tArr4[i70];
            int i71 = 0;
            while (i71 < c4975t6.f16906a) {
                C25713N c25713nM7255a3 = c4975t6.m7255a(i71);
                int i72 = c4975tArr4[i70].m7255a(i71).f88472a;
                int[] iArr18 = new int[i72];
                int i73 = 0;
                for (int i74 = 0; i74 < i72; i74++) {
                    if ((aVar.f22330e[i70][i71][i74] & 7) == 4) {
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
                    String str5 = c4975tArr4[i70].m7255a(i71).f88475d[iArrCopyOf[i75]].f88847o;
                    int i77 = i76 + 1;
                    if (i76 == 0) {
                        str4 = str5;
                    } else {
                        z11 = (!Objects.equals(str4, str5)) | z11;
                    }
                    iMin = Math.min(iMin, aVar.f22330e[i70][i71][i75] & 24);
                    i75++;
                    i76 = i77;
                }
                if (z11) {
                    iMin = Math.min(iMin, aVar.f22329d[i70]);
                }
                boolean z12 = iMin != 0;
                int i78 = c25713nM7255a3.f88472a;
                int[] iArr19 = new int[i78];
                boolean[] zArr = new boolean[i78];
                int i79 = 0;
                while (i79 < c25713nM7255a3.f88472a) {
                    iArr19[i79] = aVar.f22330e[i70][i71][i79] & 7;
                    int i80 = 0;
                    boolean z13 = false;
                    while (i80 < length6) {
                        List list = listArr2[i80];
                        int i81 = length6;
                        C4975T[] c4975tArr5 = c4975tArr4;
                        int i82 = 0;
                        while (i82 < list.size()) {
                            InterfaceC6604u interfaceC6604u2 = (InterfaceC6604u) list.get(i82);
                            int i83 = i82;
                            if (interfaceC6604u2.getTrackGroup().equals(c25713nM7255a3) && interfaceC6604u2.indexOf(i79) != -1) {
                                z13 = true;
                                break;
                            }
                            i82 = i83 + 1;
                        }
                        i80++;
                        length6 = i81;
                        c4975tArr4 = c4975tArr5;
                    }
                    zArr[i79] = z13;
                    i79++;
                    c4975tArr4 = c4975tArr4;
                }
                aVar11.m9111c(new C25716Q.a(c25713nM7255a3, z12, iArr19, zArr));
                i71++;
                listArr = listArr2;
                length6 = length6;
                c4975tArr4 = c4975tArr4;
            }
        }
        int i84 = 0;
        while (true) {
            C4975T c4975t7 = aVar.f22331f;
            if (i84 >= c4975t7.f16906a) {
                return new C6606w((C2251w0[]) pairCreate.first, (InterfaceC6600q[]) pairCreate.second, new C25716Q(aVar11.m9128g()), aVar);
            }
            C25713N c25713nM7255a4 = c4975t7.m7255a(i84);
            int[] iArr20 = new int[c25713nM7255a4.f88472a];
            Arrays.fill(iArr20, 0);
            aVar11.m9111c(new C25716Q.a(c25713nM7255a4, false, iArr20, new boolean[c25713nM7255a4.f88472a]));
            i84++;
        }
    }

    @Override // p422U3.AbstractC6605v
    /* JADX INFO: renamed from: c */
    public final void mo8956c(a aVar) {
    }
}
