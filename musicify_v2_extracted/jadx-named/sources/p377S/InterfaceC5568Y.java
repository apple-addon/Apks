package p377S;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5568Y extends InterfaceC5565W0 {
    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: a */
    default int mo8163a(AbstractC20556y0 abstractC20556y0) {
        return mo8169i() ? abstractC20556y0.mo27079Q() : abstractC20556y0.mo27080T();
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: b */
    default void mo8164b(int i10, int[] iArr, int[] iArr2, InterfaceC20514d0 interfaceC20514d0) {
        if (mo8169i()) {
            mo8170m().mo8187c(interfaceC20514d0, i10, iArr, interfaceC20514d0.getLayoutDirection(), iArr2);
        } else {
            mo8171n().mo8188b(interfaceC20514d0, i10, iArr, iArr2);
        }
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: c */
    default long mo8165c(int i10, int i11, int i12, boolean z10) {
        if (mo8169i()) {
            C5574a1 c5574a1 = C5569Y0.f18945a;
            return !z10 ? C4288b.m6459a(i10, i11, 0, i12) : C4287a.a.m6458b(i10, i11, 0, i12);
        }
        C5647z c5647z = C5641x.f19131a;
        return !z10 ? C4288b.m6459a(0, i12, i10, i11) : C4287a.a.m6457a(0, i12, i10, i11);
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: d */
    default int mo8166d(AbstractC20556y0 abstractC20556y0) {
        return mo8169i() ? abstractC20556y0.mo27080T() : abstractC20556y0.mo27079Q();
    }

    @Override // p377S.InterfaceC5565W0
    /* JADX INFO: renamed from: e */
    default InterfaceC20510b0 mo8167e(final AbstractC20556y0[] abstractC20556y0Arr, InterfaceC20514d0 interfaceC20514d0, final int i10, final int[] iArr, int i11, final int i12, final int[] iArr2, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        if (mo8169i()) {
            i17 = i11;
            i16 = i12;
        } else {
            i16 = i11;
            i17 = i12;
        }
        final EnumC4300n layoutDirection = mo8169i() ? EnumC4300n.Ltr : interfaceC20514d0.getLayoutDirection();
        return interfaceC20514d0.mo9770G0(i17, i16, C10086y.f36820a, new InterfaceC21233l() { // from class: S.X
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC5527F abstractC5527FMo8168f;
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                int[] iArr3 = iArr2;
                int i18 = iArr3 != null ? iArr3[i13] : 0;
                int i19 = i14;
                for (int i20 = i19; i20 < i15; i20++) {
                    AbstractC20556y0 abstractC20556y0 = abstractC20556y0Arr[i20];
                    C19981l.m26522d(abstractC20556y0);
                    EnumC4300n enumC4300n = layoutDirection;
                    int i21 = i10;
                    InterfaceC5568Y interfaceC5568Y = this;
                    int i22 = i12;
                    interfaceC5568Y.getClass();
                    Object objMo27064d = abstractC20556y0.mo27064d();
                    C5567X0 c5567x0 = objMo27064d instanceof C5567X0 ? (C5567X0) objMo27064d : null;
                    if (c5567x0 == null || (abstractC5527FMo8168f = c5567x0.f18944c) == null) {
                        abstractC5527FMo8168f = interfaceC5568Y.mo8168f();
                    }
                    int iMo8130a = abstractC5527FMo8168f.mo8130a(i22, enumC4300n, abstractC20556y0, i21) + i18;
                    boolean zMo8169i = interfaceC5568Y.mo8169i();
                    int[] iArr4 = iArr;
                    if (zMo8169i) {
                        aVar.m27094h(abstractC20556y0, iArr4[i20 - i19], iMo8130a, 0.0f);
                    } else {
                        aVar.m27094h(abstractC20556y0, iMo8130a, iArr4[i20 - i19], 0.0f);
                    }
                }
                return Unit.f64582a;
            }
        });
    }

    /* JADX INFO: renamed from: f */
    AbstractC5527F mo8168f();

    /* JADX INFO: renamed from: i */
    boolean mo8169i();

    /* JADX INFO: renamed from: m */
    C5584e.e mo8170m();

    /* JADX INFO: renamed from: n */
    C5584e.m mo8171n();
}
