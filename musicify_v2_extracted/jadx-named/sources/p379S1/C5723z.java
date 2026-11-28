package p379S1;

import bi.C10076o;
import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S1.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5723z implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public static final C5723z f19339a = new C5723z();

    /* JADX INFO: renamed from: S1.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f19340a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20556y0.a aVar) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: S1.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f19341a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f19341a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27088k(aVar, this.f19341a, 0, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: S1.z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f19342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList arrayList) {
            super(1);
            this.f19342a = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a aVar2 = aVar;
            ArrayList arrayList = this.f19342a;
            int iM14389s = C10076o.m14389s(arrayList);
            if (iM14389s >= 0) {
                int i10 = 0;
                while (true) {
                    AbstractC20556y0.a.m27088k(aVar2, (AbstractC20556y0) arrayList.get(i10), 0, 0);
                    if (i10 == iM14389s) {
                        break;
                    }
                    i10++;
                }
            }
            return Unit.f64582a;
        }
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        int size = list.size();
        C10086y c10086y = C10086y.f36820a;
        if (size == 0) {
            return interfaceC20514d0.mo9770G0(0, 0, c10086y, a.f19340a);
        }
        if (size == 1) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(0).mo27057z(j10);
            return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, c10086y, new b(abstractC20556y0Mo27057z));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z2 = list.get(i10).mo27057z(j10);
            iMax = Math.max(iMax, abstractC20556y0Mo27057z2.f66670a);
            iMax2 = Math.max(iMax2, abstractC20556y0Mo27057z2.f66671b);
            arrayList.add(abstractC20556y0Mo27057z2);
        }
        return interfaceC20514d0.mo9770G0(iMax, iMax2, c10086y, new c(arrayList));
    }
}
