package p377S;

import bi.C10086y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p179I8.C2316a;
import p294O0.InterfaceC4274c;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p345Q9.C4767k;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5614o implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4274c f19067a;

    /* JADX INFO: renamed from: b */
    public final boolean f19068b;

    public C5614o(InterfaceC4274c interfaceC4274c, boolean z10) {
        this.f19067a = interfaceC4274c;
        this.f19068b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5614o)) {
            return false;
        }
        C5614o c5614o = (C5614o) obj;
        return C19981l.m26521c(this.f19067a, c5614o.f19067a) && this.f19068b == c5614o.f19068b;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(final InterfaceC20514d0 interfaceC20514d0, final List<? extends InterfaceC20506Z> list, long j10) {
        int iM6455j;
        int iM6454i;
        AbstractC20556y0 abstractC20556y0Mo27057z;
        int i10 = 1;
        boolean zIsEmpty = list.isEmpty();
        C10086y c10086y = C10086y.f36820a;
        if (zIsEmpty) {
            return interfaceC20514d0.mo9770G0(C4287a.m6455j(j10), C4287a.m6454i(j10), c10086y, new C4767k(i10));
        }
        long j11 = this.f19068b ? j10 : j10 & (-8589934589L);
        if (list.size() == 1) {
            final InterfaceC20506Z interfaceC20506Z = list.get(0);
            C1184K<InterfaceC4274c, InterfaceC20508a0> c1184k = C5605l.f19039a;
            Object objMo27064d = interfaceC20506Z.mo27064d();
            C5596i c5596i = objMo27064d instanceof C5596i ? (C5596i) objMo27064d : null;
            if (c5596i != null ? c5596i.f19022M : false) {
                iM6455j = C4287a.m6455j(j10);
                iM6454i = C4287a.m6454i(j10);
                int iM6455j2 = C4287a.m6455j(j10);
                int iM6454i2 = C4287a.m6454i(j10);
                if (((iM6454i2 < 0 ? 0 : 1) & (iM6455j2 >= 0 ? 1 : 0)) == 0) {
                    C4295i.m6479a("width and height must be >= 0");
                }
                abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6466h(iM6455j2, iM6455j2, iM6454i2, iM6454i2));
            } else {
                abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j11);
                iM6455j = Math.max(C4287a.m6455j(j10), abstractC20556y0Mo27057z.f66670a);
                iM6454i = Math.max(C4287a.m6454i(j10), abstractC20556y0Mo27057z.f66671b);
            }
            final int i11 = iM6454i;
            final int i12 = iM6455j;
            final AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
            return interfaceC20514d0.mo9770G0(i12, i11, c10086y, new InterfaceC21233l() { // from class: S.m
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    C5605l.m8223b((AbstractC20556y0.a) obj, abstractC20556y0, interfaceC20506Z, interfaceC20514d0.getLayoutDirection(), i12, i11, this.f19067a);
                    return Unit.f64582a;
                }
            });
        }
        final AbstractC20556y0[] abstractC20556y0Arr = new AbstractC20556y0[list.size()];
        final C19962D c19962d = new C19962D();
        c19962d.f64585a = C4287a.m6455j(j10);
        final C19962D c19962d2 = new C19962D();
        c19962d2.f64585a = C4287a.m6454i(j10);
        List<? extends InterfaceC20506Z> list2 = list;
        int size = list2.size();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            InterfaceC20506Z interfaceC20506Z2 = list.get(i13);
            C1184K<InterfaceC4274c, InterfaceC20508a0> c1184k2 = C5605l.f19039a;
            int i15 = i10;
            Object objMo27064d2 = interfaceC20506Z2.mo27064d();
            C5596i c5596i2 = objMo27064d2 instanceof C5596i ? (C5596i) objMo27064d2 : null;
            if (c5596i2 != null ? c5596i2.f19022M : false) {
                i14 = i15;
            } else {
                AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z2.mo27057z(j11);
                abstractC20556y0Arr[i13] = abstractC20556y0Mo27057z2;
                c19962d.f64585a = Math.max(c19962d.f64585a, abstractC20556y0Mo27057z2.f66670a);
                c19962d2.f64585a = Math.max(c19962d2.f64585a, abstractC20556y0Mo27057z2.f66671b);
            }
            i13++;
            i10 = i15;
        }
        if (i14 != 0) {
            int i16 = c19962d.f64585a;
            int i17 = i16 != Integer.MAX_VALUE ? i16 : 0;
            int i18 = c19962d2.f64585a;
            long jM6459a = C4288b.m6459a(i17, i16, i18 != Integer.MAX_VALUE ? i18 : 0, i18);
            int size2 = list2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                InterfaceC20506Z interfaceC20506Z3 = list.get(i19);
                C1184K<InterfaceC4274c, InterfaceC20508a0> c1184k3 = C5605l.f19039a;
                Object objMo27064d3 = interfaceC20506Z3.mo27064d();
                C5596i c5596i3 = objMo27064d3 instanceof C5596i ? (C5596i) objMo27064d3 : null;
                if (c5596i3 != null ? c5596i3.f19022M : false) {
                    abstractC20556y0Arr[i19] = interfaceC20506Z3.mo27057z(jM6459a);
                }
            }
        }
        return interfaceC20514d0.mo9770G0(c19962d.f64585a, c19962d2.f64585a, c10086y, new InterfaceC21233l() { // from class: S.n
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                AbstractC20556y0[] abstractC20556y0Arr2 = abstractC20556y0Arr;
                int length = abstractC20556y0Arr2.length;
                int i20 = 0;
                int i21 = 0;
                while (i21 < length) {
                    int i22 = i20;
                    AbstractC20556y0 abstractC20556y1 = abstractC20556y0Arr2[i21];
                    C19981l.m26523e(abstractC20556y1, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    C5605l.m8223b(aVar, abstractC20556y1, (InterfaceC20506Z) list.get(i22), interfaceC20514d0.getLayoutDirection(), c19962d.f64585a, c19962d2.f64585a, this.f19067a);
                    i21++;
                    i20 = i22 + 1;
                }
                return Unit.f64582a;
            }
        });
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19068b) + (this.f19067a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f19067a);
        sb2.append(", propagateMinConstraints=");
        return C2316a.m3648a(sb2, this.f19068b, ')');
    }
}
