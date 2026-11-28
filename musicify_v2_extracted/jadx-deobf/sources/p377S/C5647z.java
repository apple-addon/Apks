package p377S;

import bi.C10086y;
import com.apple.android.music.library3.C12960X0;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p294O0.C4276e;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5647z implements InterfaceC20508a0, InterfaceC5565W0 {

    /* JADX INFO: renamed from: a */
    public final C5584e.m f19143a;

    /* JADX INFO: renamed from: b */
    public final C4276e.a f19144b;

    public C5647z(C5584e.m mVar, C4276e.a aVar) {
        this.f19143a = mVar;
        this.f19144b = aVar;
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: a */
    public final int mo8163a(AbstractC20556y0 abstractC20556y0) {
        return abstractC20556y0.f66670a;
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: b */
    public final void mo8164b(int i10, int[] iArr, int[] iArr2, InterfaceC20514d0 interfaceC20514d0) {
        this.f19143a.mo8188b(interfaceC20514d0, i10, iArr, iArr2);
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: c */
    public final long mo8165c(int i10, int i11, int i12, boolean z10) {
        C5647z c5647z = C5641x.f19131a;
        return !z10 ? C4288b.m6459a(0, i12, i10, i11) : C4287a.a.m6457a(0, i12, i10, i11);
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: d */
    public final int mo8166d(AbstractC20556y0 abstractC20556y0) {
        return abstractC20556y0.f66671b;
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: e */
    public final InterfaceC20510b0 mo8167e(final AbstractC20556y0[] abstractC20556y0Arr, final InterfaceC20514d0 interfaceC20514d0, final int i10, final int[] iArr, int i11, final int i12, int[] iArr2, int i13, int i14, int i15) {
        return interfaceC20514d0.mo9770G0(i12, i11, C10086y.f36820a, new InterfaceC21233l() { // from class: S.y
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                AbstractC20556y0[] abstractC20556y0Arr2 = abstractC20556y0Arr;
                int length = abstractC20556y0Arr2.length;
                int i16 = 0;
                int i17 = 0;
                while (i16 < length) {
                    AbstractC20556y0 abstractC20556y0 = abstractC20556y0Arr2[i16];
                    int i18 = i17 + 1;
                    C19981l.m26522d(abstractC20556y0);
                    Object objMo27064d = abstractC20556y0.mo27064d();
                    C5567X0 c5567x0 = objMo27064d instanceof C5567X0 ? (C5567X0) objMo27064d : null;
                    EnumC4300n layoutDirection = interfaceC20514d0.getLayoutDirection();
                    C5647z c5647z = this;
                    c5647z.getClass();
                    AbstractC5527F abstractC5527F = c5567x0 != null ? c5567x0.f18944c : null;
                    int i19 = i12;
                    aVar.m27094h(abstractC20556y0, abstractC5527F != null ? abstractC5527F.mo8130a(i19, layoutDirection, abstractC20556y0, i10) : c5647z.f19144b.mo6429a(abstractC20556y0.f66670a, i19, layoutDirection), iArr[i17], 0.0f);
                    i16++;
                    i17 = i18;
                }
                return Unit.f64582a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5647z)) {
            return false;
        }
        C5647z c5647z = (C5647z) obj;
        return C19981l.m26521c(this.f19143a, c5647z.f19143a) && C19981l.m26521c(this.f19144b, c5647z.f19144b);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f19143a.mo8189a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo6324x0, i10);
        List<? extends InterfaceC20547u> list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20547u interfaceC20547u = list.get(i11);
            float fM16704e = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u));
            if (fM16704e == 0.0f) {
                int iMin2 = Math.min(interfaceC20547u.mo27066f(Log.LOG_LEVEL_OFF), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC20547u.mo27068v(iMin2));
            } else if (fM16704e > 0.0f) {
                f10 += fM16704e;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC20547u interfaceC20547u2 = list.get(i12);
            float fM16704e2 = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u2));
            if (fM16704e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC20547u2.mo27068v(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM16704e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        return C4130u0.m6270n(this, C4287a.m6454i(j10), C4287a.m6455j(j10), C4287a.m6452g(j10), C4287a.m6453h(j10), interfaceC20514d0.mo6324x0(this.f19143a.mo8189a()), interfaceC20514d0, list, new AbstractC20556y0[list.size()], 0, list.size(), null, 0);
    }

    public final int hashCode() {
        return Float.hashCode(this.f19144b.f14539a) + (this.f19143a.hashCode() * 31);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f19143a.mo8189a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i11 = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC20547u interfaceC20547u = list.get(i12);
            float fM16704e = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u));
            int iMo27067o = interfaceC20547u.mo27067o(i10);
            if (fM16704e == 0.0f) {
                i11 += iMo27067o;
            } else if (fM16704e > 0.0f) {
                f10 += fM16704e;
                iMax = Math.max(iMax, Math.round(iMo27067o / fM16704e));
            }
        }
        return ((list.size() - 1) * iMo6324x0) + Math.round(iMax * f10) + i11;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f19143a.mo8189a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i11 = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC20547u interfaceC20547u = list.get(i12);
            float fM16704e = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u));
            int iMo27066f = interfaceC20547u.mo27066f(i10);
            if (fM16704e == 0.0f) {
                i11 += iMo27066f;
            } else if (fM16704e > 0.0f) {
                f10 += fM16704e;
                iMax = Math.max(iMax, Math.round(iMo27066f / fM16704e));
            }
        }
        return ((list.size() - 1) * iMo6324x0) + Math.round(iMax * f10) + i11;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f19143a.mo8189a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo6324x0, i10);
        List<? extends InterfaceC20547u> list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20547u interfaceC20547u = list.get(i11);
            float fM16704e = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u));
            if (fM16704e == 0.0f) {
                int iMin2 = Math.min(interfaceC20547u.mo27066f(Log.LOG_LEVEL_OFF), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC20547u.mo27069x(iMin2));
            } else if (fM16704e > 0.0f) {
                f10 += fM16704e;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC20547u interfaceC20547u2 = list.get(i12);
            float fM16704e2 = C12960X0.m16704e(C12960X0.m16703d(interfaceC20547u2));
            if (fM16704e2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC20547u2.mo27069x(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM16704e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f19143a + ", horizontalAlignment=" + this.f19144b + ')';
    }
}
