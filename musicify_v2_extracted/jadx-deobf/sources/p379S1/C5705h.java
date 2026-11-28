package p379S1;

import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5705h implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public static final C5705h f19294a = new C5705h();

    /* JADX INFO: renamed from: S1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f19295a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList) {
            super(1);
            this.f19295a = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a aVar2 = aVar;
            ArrayList arrayList = this.f19295a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC20556y0.a.m27088k(aVar2, (AbstractC20556y0) arrayList.get(i10), 0, 0);
            }
            return Unit.f64582a;
        }
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iM6455j = 0;
        int iM6454i = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(i10).mo27057z(j10);
            iM6455j = Math.max(iM6455j, abstractC20556y0Mo27057z.f66670a);
            iM6454i = Math.max(iM6454i, abstractC20556y0Mo27057z.f66671b);
            arrayList.add(abstractC20556y0Mo27057z);
        }
        if (list.isEmpty()) {
            iM6455j = C4287a.m6455j(j10);
            iM6454i = C4287a.m6454i(j10);
        }
        return interfaceC20514d0.mo9770G0(iM6455j, iM6454i, C10086y.f36820a, new a(arrayList));
    }
}
