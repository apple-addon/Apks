package S;

import F.C1100h;
import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p252m1.InterfaceC5472u;

/* JADX INFO: renamed from: S.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2046a0 implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2057e.InterfaceC0196e f18712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2057e.m f18713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.c f18715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final W f18718g;

    public C2046a0(C2057e.InterfaceC0196e interfaceC0196e, C2057e.m mVar, float f10, F.c cVar, float f11, int i10, W w) {
        this.f18712a = interfaceC0196e;
        this.f18713b = mVar;
        this.f18714c = f10;
        this.f18715d = cVar;
        this.f18716e = f11;
        this.f18717f = i10;
        this.f18718g = w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2046a0)) {
            return false;
        }
        C2046a0 c2046a0 = (C2046a0) obj;
        c2046a0.getClass();
        return this.f18712a.equals(c2046a0.f18712a) && this.f18713b.equals(c2046a0.f18713b) && O1.f.e(this.f18714c, c2046a0.f18714c) && this.f18715d.equals(c2046a0.f18715d) && O1.f.e(this.f18716e, c2046a0.f18716e) && this.f18717f == c2046a0.f18717f && kotlin.jvm.internal.l.c(this.f18718g, c2046a0.f18718g);
    }

    @Override // S.Y
    public final F f() {
        return this.f18715d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0, types: [S.M] */
    public final int g(List list, int i10, int i11, int i12, int i13, W w) {
        long jA;
        int i14 = 0;
        if (list.isEmpty()) {
            jA = C1100h.a(0, 0);
        } else {
            int i15 = Log.LOG_LEVEL_OFF;
            ?? m10 = new M(w, O1.b.a(0, i10, 0, Log.LOG_LEVEL_OFF), i13, i11, i12);
            InterfaceC5472u interfaceC5472u = (InterfaceC5472u) p042bi.v.e0(0, list);
            int iO = interfaceC5472u != null ? interfaceC5472u.o(i10) : 0;
            int iV = interfaceC5472u != null ? interfaceC5472u.v(iO) : 0;
            boolean z10 = true;
            if (list.size() <= 1) {
                z10 = false;
            }
            int i16 = 0;
            if (m10.b(z10, 0, C1100h.a(i10, Log.LOG_LEVEL_OFF), interfaceC5472u == null ? null : new C1100h(C1100h.a(iV, iO)), 0, 0, 0, false, false).f18625b) {
                C1100h c1100hA = w.a(0, 0, interfaceC5472u != null);
                jA = C1100h.a(c1100hA != null ? (int) (c1100hA.f3635a & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i17 = i10;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (i18 < size) {
                    int i23 = i17 - iV;
                    int i24 = i18 + 1;
                    int iMax = Math.max(i22, iO);
                    InterfaceC5472u interfaceC5472u2 = (InterfaceC5472u) p042bi.v.e0(i24, list);
                    int iO2 = interfaceC5472u2 != null ? interfaceC5472u2.o(i10) : i14;
                    int iV2 = interfaceC5472u2 != null ? interfaceC5472u2.v(iO2) + i11 : i14;
                    int i25 = i24 - i20;
                    ?? r18 = i18 + 2 < list.size() ? z10 : i14;
                    int i26 = i21;
                    int i27 = iO2;
                    int i28 = iV2;
                    M.b bVarB = m10.b(r18, i25, C1100h.a(i23, i15), interfaceC5472u2 == null ? null : new C1100h(C1100h.a(iV2, iO2)), i26, i16, iMax, false, false);
                    if (bVarB.f18624a) {
                        int i29 = iMax + i12 + i16;
                        M.a aVarA = m10.a(bVarB, interfaceC5472u2 != null, i26, i29, i23, i25);
                        int i30 = i28 - i11;
                        i21 = i26 + 1;
                        if (bVarB.f18625b) {
                            if (aVarA != null && !aVarA.f18623d) {
                                i29 += ((int) (aVarA.f18622c & 4294967295L)) + i12;
                            }
                            i16 = i29;
                            i19 = i24;
                            break;
                        }
                        i20 = i24;
                        i16 = i29;
                        iV = i30;
                        i22 = 0;
                        i17 = i10;
                    } else {
                        iV = i28;
                        i17 = i23;
                        i21 = i26;
                        i22 = iMax;
                    }
                    i18 = i24;
                    i19 = i18;
                    iO = i27;
                    i15 = Log.LOG_LEVEL_OFF;
                    i14 = 0;
                    z10 = true;
                }
                jA = C1100h.a(i16 - i12, i19);
            }
        }
        return (int) (jA >> 32);
    }

    public final int hashCode() {
        return this.f18718g.hashCode() + I.W.a(this.f18717f, I.W.a(Log.LOG_LEVEL_OFF, F9.g.b(this.f18716e, (this.f18715d.f18570a.hashCode() + F9.g.b(this.f18714c, (this.f18713b.hashCode() + ((this.f18712a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // S.Y
    public final boolean i() {
        return true;
    }

    @Override // S.Y
    public final C2057e.InterfaceC0196e m() {
        return this.f18712a;
    }

    @Override // S.Y
    public final C2057e.m n() {
        return this.f18713b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=");
        sb2.append(this.f18712a);
        sb2.append(", verticalArrangement=");
        sb2.append(this.f18713b);
        sb2.append(", mainAxisSpacing=");
        C1358q.e(this.f18714c, ", crossAxisAlignment=", sb2);
        sb2.append(this.f18715d);
        sb2.append(", crossAxisArrangementSpacing=");
        C1358q.e(this.f18716e, ", maxItemsInMainAxis=2147483647, maxLines=", sb2);
        sb2.append(this.f18717f);
        sb2.append(", overflow=");
        sb2.append(this.f18718g);
        sb2.append(')');
        return sb2.toString();
    }
}
