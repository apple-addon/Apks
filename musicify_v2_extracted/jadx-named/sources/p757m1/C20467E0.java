package p757m1;

import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4287a;
import p295O1.C4288b;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20467E0 extends C20956E.e {

    /* JADX INFO: renamed from: b */
    public static final C20467E0 f66477b = new C20467E0("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: m1.E0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f66478a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20556y0.a aVar) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: m1.E0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f66479a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f66479a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27089l(aVar, this.f66479a, 0, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: m1.E0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f66480a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList arrayList) {
            super(1);
            this.f66480a = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a aVar2 = aVar;
            ArrayList arrayList = this.f66480a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC20556y0.a.m27089l(aVar2, (AbstractC20556y0) arrayList.get(i10), 0, 0);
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
            return interfaceC20514d0.mo9770G0(C4287a.m6455j(j10), C4287a.m6454i(j10), c10086y, a.f66478a);
        }
        if (size == 1) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(0).mo27057z(j10);
            return interfaceC20514d0.mo9770G0(C4288b.m6465g(abstractC20556y0Mo27057z.f66670a, j10), C4288b.m6464f(abstractC20556y0Mo27057z.f66671b, j10), c10086y, new b(abstractC20556y0Mo27057z));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z2 = list.get(i10).mo27057z(j10);
            iMax = Math.max(abstractC20556y0Mo27057z2.f66670a, iMax);
            iMax2 = Math.max(abstractC20556y0Mo27057z2.f66671b, iMax2);
            arrayList.add(abstractC20556y0Mo27057z2);
        }
        return interfaceC20514d0.mo9770G0(C4288b.m6465g(iMax, j10), C4288b.m6464f(iMax2, j10), c10086y, new c(arrayList));
    }
}
