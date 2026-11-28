package p521Z3;

import java.util.Collections;
import java.util.List;
import p047C3.C0497K;
import p047C3.C0534l;
import p069D3.C0779g;
import p987z3.C25701B;

/* JADX INFO: renamed from: Z3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8171A {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f28337a;

    /* JADX INFO: renamed from: b */
    public final int f28338b;

    /* JADX INFO: renamed from: c */
    public final int f28339c;

    /* JADX INFO: renamed from: d */
    public final int f28340d;

    /* JADX INFO: renamed from: e */
    public final int f28341e;

    /* JADX INFO: renamed from: f */
    public final int f28342f;

    /* JADX INFO: renamed from: g */
    public final int f28343g;

    /* JADX INFO: renamed from: h */
    public final int f28344h;

    /* JADX INFO: renamed from: i */
    public final int f28345i;

    /* JADX INFO: renamed from: j */
    public final int f28346j;

    /* JADX INFO: renamed from: k */
    public final int f28347k;

    /* JADX INFO: renamed from: l */
    public final float f28348l;

    /* JADX INFO: renamed from: m */
    public final int f28349m;

    /* JADX INFO: renamed from: n */
    public final String f28350n;

    /* JADX INFO: renamed from: o */
    public final C0779g.k f28351o;

    public C8171A(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f10, int i20, String str, C0779g.k kVar) {
        this.f28337a = list;
        this.f28338b = i10;
        this.f28339c = i11;
        this.f28340d = i12;
        this.f28341e = i13;
        this.f28342f = i14;
        this.f28343g = i15;
        this.f28344h = i16;
        this.f28345i = i17;
        this.f28346j = i18;
        this.f28347k = i19;
        this.f28348l = f10;
        this.f28349m = i20;
        this.f28350n = str;
        this.f28351o = kVar;
    }

    /* JADX INFO: renamed from: a */
    public static C8171A m10692a(C0497K c0497k, boolean z10, C0779g.k kVar) throws C25701B {
        boolean z11;
        C0779g.g gVarM1417h;
        int i10 = 4;
        try {
            if (z10) {
                c0497k.m884O(4);
            } else {
                c0497k.m884O(21);
            }
            int iM870A = c0497k.m870A() & 3;
            int iM870A2 = c0497k.m870A();
            int i11 = c0497k.f1632b;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                z11 = true;
                if (i13 >= iM870A2) {
                    break;
                }
                c0497k.m884O(1);
                int iM877H = c0497k.m877H();
                for (int i15 = 0; i15 < iM877H; i15++) {
                    int iM877H2 = c0497k.m877H();
                    i14 += iM877H2 + 4;
                    c0497k.m884O(iM877H2);
                }
                i13++;
            }
            c0497k.m883N(i11);
            byte[] bArr = new byte[i14];
            C0779g.k kVar2 = kVar;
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
            String strM1031a = null;
            int i26 = 0;
            int i27 = 0;
            while (i26 < iM870A2) {
                int iM870A3 = c0497k.m870A() & 63;
                int iM877H3 = c0497k.m877H();
                int i28 = i12;
                C0779g.k kVarM1419j = kVar2;
                while (i28 < iM877H3) {
                    boolean z12 = z11;
                    int iM877H4 = c0497k.m877H();
                    int i29 = iM870A;
                    System.arraycopy(C0779g.f2556a, i12, bArr, i27, i10);
                    int i30 = i27 + 4;
                    System.arraycopy(c0497k.f1631a, c0497k.f1632b, bArr, i30, iM877H4);
                    if (iM870A3 == 32 && i28 == 0) {
                        kVarM1419j = C0779g.m1419j(bArr, i30, i30 + iM877H4);
                    } else {
                        if (iM870A3 == 33 && i28 == 0) {
                            C0779g.h hVarM1418i = C0779g.m1418i(bArr, i30, i30 + iM877H4, kVarM1419j);
                            i16 = hVarM1418i.f2581a + 1;
                            i17 = hVarM1418i.f2587g;
                            int i31 = hVarM1418i.f2588h;
                            i19 = hVarM1418i.f2583c + 8;
                            i20 = hVarM1418i.f2584d + 8;
                            int i32 = hVarM1418i.f2591k;
                            i18 = i31;
                            int i33 = hVarM1418i.f2592l;
                            int i34 = hVarM1418i.f2593m;
                            float f11 = hVarM1418i.f2589i;
                            int i35 = hVarM1418i.f2590j;
                            C0779g.c cVar = hVarM1418i.f2582b;
                            if (cVar != null) {
                                strM1031a = C0534l.m1031a(cVar.f2565a, cVar.f2566b, cVar.f2567c, cVar.f2568d, cVar.f2569e, cVar.f2570f);
                            }
                            i25 = i35;
                            f10 = f11;
                            i23 = i34;
                            i22 = i33;
                            i21 = i32;
                        } else if (iM870A3 == 39 && i28 == 0 && (gVarM1417h = C0779g.m1417h(bArr, i30, i30 + iM877H4)) != null && kVarM1419j != null) {
                            i12 = 0;
                            i24 = gVarM1417h.f2580a == kVarM1419j.f2599a.get(0).f2561b ? 4 : 5;
                        }
                        i12 = 0;
                    }
                    i27 = i30 + iM877H4;
                    c0497k.m884O(iM877H4);
                    i28++;
                    z11 = z12;
                    iM870A = i29;
                    i10 = 4;
                }
                i26++;
                kVar2 = kVarM1419j;
                i10 = 4;
            }
            return new C8171A(i14 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM870A + 1, i16, i17, i18, i19, i20, i21, i22, i23, i24, f10, i25, strM1031a, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C25701B.m32071a(e10, "Error parsing".concat(z10 ? "L-HEVC config" : "HEVC config"));
        }
    }
}
