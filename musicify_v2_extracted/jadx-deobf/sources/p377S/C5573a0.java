package p377S;

import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p108F.C1213h;
import p118F9.C1361g;
import p170I.C2084W;
import p195J3.C2519q;
import p295O1.C4288b;
import p295O1.C4292f;
import p757m1.InterfaceC20547u;

/* JADX INFO: renamed from: S.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5573a0 implements InterfaceC5568Y {

    /* JADX INFO: renamed from: a */
    public final C5584e.e f18953a;

    /* JADX INFO: renamed from: b */
    public final C5584e.m f18954b;

    /* JADX INFO: renamed from: c */
    public final float f18955c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5527F.c f18956d;

    /* JADX INFO: renamed from: e */
    public final float f18957e;

    /* JADX INFO: renamed from: f */
    public final int f18958f;

    /* JADX INFO: renamed from: g */
    public final C5564W f18959g;

    public C5573a0(C5584e.e eVar, C5584e.m mVar, float f10, AbstractC5527F.c cVar, float f11, int i10, C5564W c5564w) {
        this.f18953a = eVar;
        this.f18954b = mVar;
        this.f18955c = f10;
        this.f18956d = cVar;
        this.f18957e = f11;
        this.f18958f = i10;
        this.f18959g = c5564w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5573a0)) {
            return false;
        }
        C5573a0 c5573a0 = (C5573a0) obj;
        c5573a0.getClass();
        return this.f18953a.equals(c5573a0.f18953a) && this.f18954b.equals(c5573a0.f18954b) && C4292f.m6472e(this.f18955c, c5573a0.f18955c) && this.f18956d.equals(c5573a0.f18956d) && C4292f.m6472e(this.f18957e, c5573a0.f18957e) && this.f18958f == c5573a0.f18958f && C19981l.m26521c(this.f18959g, c5573a0.f18959g);
    }

    @Override // p377S.InterfaceC5568Y
    /* JADX INFO: renamed from: f */
    public final AbstractC5527F mo8168f() {
        return this.f18956d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0, types: [S.M] */
    /* JADX INFO: renamed from: g */
    public final int m8173g(List list, int i10, int i11, int i12, int i13, C5564W c5564w) {
        long jM2113a;
        int i14 = 0;
        if (list.isEmpty()) {
            jM2113a = C1213h.m2113a(0, 0);
        } else {
            int i15 = Log.LOG_LEVEL_OFF;
            ?? c5545m = new C5545M(c5564w, C4288b.m6459a(0, i10, 0, Log.LOG_LEVEL_OFF), i13, i11, i12);
            InterfaceC20547u interfaceC20547u = (InterfaceC20547u) C10083v.m14449e0(0, list);
            int iMo27067o = interfaceC20547u != null ? interfaceC20547u.mo27067o(i10) : 0;
            int iMo27068v = interfaceC20547u != null ? interfaceC20547u.mo27068v(iMo27067o) : 0;
            boolean z10 = true;
            if (list.size() <= 1) {
                z10 = false;
            }
            int i16 = 0;
            if (c5545m.m8142b(z10, 0, C1213h.m2113a(i10, Log.LOG_LEVEL_OFF), interfaceC20547u == null ? null : new C1213h(C1213h.m2113a(iMo27068v, iMo27067o)), 0, 0, 0, false, false).f18866b) {
                C1213h c1213hM8161a = c5564w.m8161a(0, 0, interfaceC20547u != null);
                jM2113a = C1213h.m2113a(c1213hM8161a != null ? (int) (c1213hM8161a.f3645a & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i17 = i10;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (i18 < size) {
                    int i23 = i17 - iMo27068v;
                    int i24 = i18 + 1;
                    int iMax = Math.max(i22, iMo27067o);
                    InterfaceC20547u interfaceC20547u2 = (InterfaceC20547u) C10083v.m14449e0(i24, list);
                    int iMo27067o2 = interfaceC20547u2 != null ? interfaceC20547u2.mo27067o(i10) : i14;
                    int iMo27068v2 = interfaceC20547u2 != null ? interfaceC20547u2.mo27068v(iMo27067o2) + i11 : i14;
                    int i25 = i24 - i20;
                    ?? r18 = i18 + 2 < list.size() ? z10 : i14;
                    int i26 = i21;
                    int i27 = iMo27067o2;
                    int i28 = iMo27068v2;
                    C5545M.b bVarM8142b = c5545m.m8142b(r18, i25, C1213h.m2113a(i23, i15), interfaceC20547u2 == null ? null : new C1213h(C1213h.m2113a(iMo27068v2, iMo27067o2)), i26, i16, iMax, false, false);
                    if (bVarM8142b.f18865a) {
                        int i29 = iMax + i12 + i16;
                        C5545M.a aVarM8141a = c5545m.m8141a(bVarM8142b, interfaceC20547u2 != null, i26, i29, i23, i25);
                        int i30 = i28 - i11;
                        i21 = i26 + 1;
                        if (bVarM8142b.f18866b) {
                            if (aVarM8141a != null && !aVarM8141a.f18864d) {
                                i29 += ((int) (aVarM8141a.f18863c & 4294967295L)) + i12;
                            }
                            i16 = i29;
                            i19 = i24;
                            break;
                        }
                        i20 = i24;
                        i16 = i29;
                        iMo27068v = i30;
                        i22 = 0;
                        i17 = i10;
                    } else {
                        iMo27068v = i28;
                        i17 = i23;
                        i21 = i26;
                        i22 = iMax;
                    }
                    i18 = i24;
                    i19 = i18;
                    iMo27067o = i27;
                    i15 = Log.LOG_LEVEL_OFF;
                    i14 = 0;
                    z10 = true;
                }
                jM2113a = C1213h.m2113a(i16 - i12, i19);
            }
        }
        return (int) (jM2113a >> 32);
    }

    public final int hashCode() {
        return this.f18959g.hashCode() + C2084W.m3470a(this.f18958f, C2084W.m3470a(Log.LOG_LEVEL_OFF, C1361g.m2290b(this.f18957e, (this.f18956d.f18811a.hashCode() + C1361g.m2290b(this.f18955c, (this.f18954b.hashCode() + ((this.f18953a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // p377S.InterfaceC5568Y
    /* JADX INFO: renamed from: i */
    public final boolean mo8169i() {
        return true;
    }

    @Override // p377S.InterfaceC5568Y
    /* JADX INFO: renamed from: m */
    public final C5584e.e mo8170m() {
        return this.f18953a;
    }

    @Override // p377S.InterfaceC5568Y
    /* JADX INFO: renamed from: n */
    public final C5584e.m mo8171n() {
        return this.f18954b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=");
        sb2.append(this.f18953a);
        sb2.append(", verticalArrangement=");
        sb2.append(this.f18954b);
        sb2.append(", mainAxisSpacing=");
        C2519q.m4022e(this.f18955c, ", crossAxisAlignment=", sb2);
        sb2.append(this.f18956d);
        sb2.append(", crossAxisArrangementSpacing=");
        C2519q.m4022e(this.f18957e, ", maxItemsInMainAxis=2147483647, maxLines=", sb2);
        sb2.append(this.f18958f);
        sb2.append(", overflow=");
        sb2.append(this.f18959g);
        sb2.append(')');
        return sb2.toString();
    }
}
