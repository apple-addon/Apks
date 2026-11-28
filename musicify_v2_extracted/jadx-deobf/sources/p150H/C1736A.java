package p150H;

import bi.C10076o;
import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4298l;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1736A implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final C1777V f5622a;

    /* JADX INFO: renamed from: b */
    public boolean f5623b;

    /* JADX INFO: renamed from: H.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f5624a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList) {
            super(1);
            this.f5624a = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a aVar2 = aVar;
            ArrayList arrayList = this.f5624a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                aVar2.m27094h((AbstractC20556y0) arrayList.get(i10), 0, 0, 0.0f);
            }
            return Unit.f64582a;
        }
    }

    public C1736A(C1777V c1777v) {
        this.f5622a = c1777v;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo27068v = list.get(0).mo27068v(i10);
        int iM14389s = C10076o.m14389s(list);
        int i11 = 1;
        if (1 <= iM14389s) {
            while (true) {
                int iMo27068v2 = list.get(i11).mo27068v(i10);
                if (iMo27068v2 > iMo27068v) {
                    iMo27068v = iMo27068v2;
                }
                if (i11 == iM14389s) {
                    break;
                }
                i11++;
            }
        }
        return iMo27068v;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(i10).mo27057z(j10);
            iMax = Math.max(iMax, abstractC20556y0Mo27057z.f66670a);
            iMax2 = Math.max(iMax2, abstractC20556y0Mo27057z.f66671b);
            arrayList.add(abstractC20556y0Mo27057z);
        }
        boolean zMo9773k0 = interfaceC20514d0.mo9773k0();
        C1777V c1777v = this.f5622a;
        if (zMo9773k0) {
            this.f5623b = true;
            c1777v.f5748b.setValue(new C4298l((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.f5623b) {
            c1777v.f5748b.setValue(new C4298l((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return interfaceC20514d0.mo9770G0(iMax, iMax2, C10086y.f36820a, new a(arrayList));
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo27067o = list.get(0).mo27067o(i10);
        int iM14389s = C10076o.m14389s(list);
        int i11 = 1;
        if (1 <= iM14389s) {
            while (true) {
                int iMo27067o2 = list.get(i11).mo27067o(i10);
                if (iMo27067o2 > iMo27067o) {
                    iMo27067o = iMo27067o2;
                }
                if (i11 == iM14389s) {
                    break;
                }
                i11++;
            }
        }
        return iMo27067o;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo27066f = list.get(0).mo27066f(i10);
        int iM14389s = C10076o.m14389s(list);
        int i11 = 1;
        if (1 <= iM14389s) {
            while (true) {
                int iMo27066f2 = list.get(i11).mo27066f(i10);
                if (iMo27066f2 > iMo27066f) {
                    iMo27066f = iMo27066f2;
                }
                if (i11 == iM14389s) {
                    break;
                }
                i11++;
            }
        }
        return iMo27066f;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMo27069x = list.get(0).mo27069x(i10);
        int iM14389s = C10076o.m14389s(list);
        int i11 = 1;
        if (1 <= iM14389s) {
            while (true) {
                int iMo27069x2 = list.get(i11).mo27069x(i10);
                if (iMo27069x2 > iMo27069x) {
                    iMo27069x = iMo27069x2;
                }
                if (i11 == iM14389s) {
                    break;
                }
                i11++;
            }
        }
        return iMo27069x;
    }
}
