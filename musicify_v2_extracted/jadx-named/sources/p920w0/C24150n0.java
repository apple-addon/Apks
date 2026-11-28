package p920w0;

import ai.C8531h;
import bi.C10076o;
import bi.C10086y;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p295O1.C4288b;
import p337Q1.C4719a;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w0.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24150n0 implements InterfaceC20508a0 {
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int size = list.size();
        int iMo27068v = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iMo27068v += list.get(i11).mo27068v(i10);
        }
        return iMo27068v;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        InterfaceC20506Z interfaceC20506Z;
        InterfaceC20506Z interfaceC20506Z2;
        List<? extends InterfaceC20506Z> list2 = list;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                interfaceC20506Z = null;
                break;
            }
            interfaceC20506Z = list.get(i10);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z), "leadingIcon")) {
                break;
            }
            i10++;
        }
        InterfaceC20506Z interfaceC20506Z3 = interfaceC20506Z;
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z3 != null ? interfaceC20506Z3.mo27057z(C4287a.m6446a(j10, 0, 0, 0, 0, 10)) : null;
        int i11 = abstractC20556y0Mo27057z != null ? abstractC20556y0Mo27057z.f66670a : 0;
        final int i12 = abstractC20556y0Mo27057z != null ? abstractC20556y0Mo27057z.f66671b : 0;
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                interfaceC20506Z2 = null;
                break;
            }
            interfaceC20506Z2 = list.get(i13);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z2), "trailingIcon")) {
                break;
            }
            i13++;
        }
        InterfaceC20506Z interfaceC20506Z4 = interfaceC20506Z2;
        final AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z4 != null ? interfaceC20506Z4.mo27057z(C4287a.m6446a(j10, 0, 0, 0, 0, 10)) : null;
        int i14 = abstractC20556y0Mo27057z2 != null ? abstractC20556y0Mo27057z2.f66670a : 0;
        final int i15 = abstractC20556y0Mo27057z2 != null ? abstractC20556y0Mo27057z2.f66671b : 0;
        int size3 = list2.size();
        int i16 = 0;
        while (i16 < size3) {
            InterfaceC20506Z interfaceC20506Z5 = list.get(i16);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z5), Constants.ScionAnalytics.PARAM_LABEL)) {
                final AbstractC20556y0 abstractC20556y0Mo27057z3 = interfaceC20506Z5.mo27057z(C4288b.m6468j(-(i11 + i14), 0, j10, 2));
                int i17 = abstractC20556y0Mo27057z3.f66670a + i11 + i14;
                final int iMax = Math.max(i12, Math.max(abstractC20556y0Mo27057z3.f66671b, i15));
                final int i18 = i11;
                return interfaceC20514d0.mo9770G0(i17, iMax, C10086y.f36820a, new InterfaceC21233l() { // from class: w0.m0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                        AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                        int i19 = iMax;
                        if (abstractC20556y0 != null) {
                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, 0, Math.round((1 + 0.0f) * ((i19 - i12) / 2.0f)));
                        }
                        AbstractC20556y0 abstractC20556y1 = abstractC20556y0Mo27057z3;
                        int i20 = i18;
                        AbstractC20556y0.a.m27088k(aVar, abstractC20556y1, i20, 0);
                        AbstractC20556y0 abstractC20556y2 = abstractC20556y0Mo27057z2;
                        if (abstractC20556y2 != null) {
                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y2, i20 + abstractC20556y1.f66670a, Math.round((1 + 0.0f) * ((i19 - i15) / 2.0f)));
                        }
                        return Unit.f64582a;
                    }
                });
            }
            i16++;
            i11 = i11;
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27067o(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27067o(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27066f(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27066f(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int size = list.size();
        int iMo27069x = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iMo27069x += list.get(i11).mo27069x(i10);
        }
        return iMo27069x;
    }
}
