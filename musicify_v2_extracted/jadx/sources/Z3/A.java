package Z3;

import C3.C0994l;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f27942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f27950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f27951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f27952k;
    public final float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f27953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f27954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D3.g.k f27955o;

    public A(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f10, int i20, String str, D3.g.k kVar) {
        this.f27942a = list;
        this.f27943b = i10;
        this.f27944c = i11;
        this.f27945d = i12;
        this.f27946e = i13;
        this.f27947f = i14;
        this.f27948g = i15;
        this.f27949h = i16;
        this.f27950i = i17;
        this.f27951j = i18;
        this.f27952k = i19;
        this.l = f10;
        this.f27953m = i20;
        this.f27954n = str;
        this.f27955o = kVar;
    }

    public static A a(C3.K k10, boolean z10, D3.g.k kVar) throws p509z3.B {
        boolean z11;
        D3.g.C0026g c0026gH;
        int i10 = 4;
        try {
            if (z10) {
                k10.O(4);
            } else {
                k10.O(21);
            }
            int iA = k10.A() & 3;
            int iA2 = k10.A();
            int i11 = k10.f1639b;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                z11 = true;
                if (i13 >= iA2) {
                    break;
                }
                k10.O(1);
                int iH = k10.H();
                for (int i15 = 0; i15 < iH; i15++) {
                    int iH2 = k10.H();
                    i14 += iH2 + 4;
                    k10.O(iH2);
                }
                i13++;
            }
            k10.N(i11);
            byte[] bArr = new byte[i14];
            D3.g.k kVar2 = kVar;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            float f10 = 1.0f;
            String strA = null;
            int i26 = 0;
            int i27 = 0;
            while (i26 < iA2) {
                int iA3 = k10.A() & 63;
                int iH3 = k10.H();
                int i28 = i12;
                D3.g.k kVarJ = kVar2;
                while (i28 < iH3) {
                    boolean z12 = z11;
                    int iH4 = k10.H();
                    int i29 = iA;
                    System.arraycopy(D3.g.f2557a, i12, bArr, i27, i10);
                    int i30 = i27 + 4;
                    System.arraycopy(k10.f1638a, k10.f1639b, bArr, i30, iH4);
                    if (iA3 == 32 && i28 == 0) {
                        kVarJ = D3.g.j(bArr, i30, i30 + iH4);
                    } else {
                        if (iA3 == 33 && i28 == 0) {
                            D3.g.h hVarI = D3.g.i(bArr, i30, i30 + iH4, kVarJ);
                            i16 = hVarI.f2582a + 1;
                            i17 = hVarI.f2588g;
                            int i31 = hVarI.f2589h;
                            i19 = hVarI.f2584c + 8;
                            i20 = hVarI.f2585d + 8;
                            int i32 = hVarI.f2592k;
                            i18 = i31;
                            int i33 = hVarI.l;
                            int i34 = hVarI.f2593m;
                            float f11 = hVarI.f2590i;
                            int i35 = hVarI.f2591j;
                            D3.g.c cVar = hVarI.f2583b;
                            if (cVar != null) {
                                strA = C0994l.a(cVar.f2566a, cVar.f2567b, cVar.f2568c, cVar.f2569d, cVar.f2570e, cVar.f2571f);
                            }
                            i25 = i35;
                            f10 = f11;
                            i23 = i34;
                            i22 = i33;
                            i21 = i32;
                        } else if (iA3 == 39 && i28 == 0 && (c0026gH = D3.g.h(bArr, i30, i30 + iH4)) != null && kVarJ != null) {
                            i12 = 0;
                            i24 = c0026gH.f2581a == kVarJ.f2599a.get(0).f2562b ? 4 : 5;
                        }
                        i12 = 0;
                    }
                    i27 = i30 + iH4;
                    k10.O(iH4);
                    i28++;
                    z11 = z12;
                    iA = i29;
                    i10 = 4;
                }
                i26++;
                kVar2 = kVarJ;
                i10 = 4;
            }
            return new A(i14 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iA + 1, i16, i17, i18, i19, i20, i21, i22, i23, i24, f10, i25, strA, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw p509z3.B.a(e10, "Error parsing".concat(z10 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
