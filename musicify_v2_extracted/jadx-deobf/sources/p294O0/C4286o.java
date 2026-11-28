package p294O0;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p150H.C1787a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: O0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4286o extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f14571L;

    /* JADX INFO: renamed from: O0.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f14572a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4286o f14573b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0, C4286o c4286o) {
            super(1);
            this.f14572a = abstractC20556y0;
            this.f14573b = c4286o;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            aVar.m27094h(this.f14572a, 0, 0, this.f14573b.f14571L);
            return Unit.f64582a;
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z, this));
    }

    public final String toString() {
        return C1787a.m3019e(new StringBuilder("ZIndexModifier(zIndex="), this.f14571L, ')');
    }
}
