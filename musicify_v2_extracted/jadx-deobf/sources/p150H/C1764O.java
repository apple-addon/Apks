package p150H;

import bi.C10086y;
import kotlin.jvm.internal.AbstractC19983n;
import p170I.C2046C0;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: H.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1764O extends AbstractC19983n implements InterfaceC21238q<InterfaceC20514d0, InterfaceC20506Z, C4287a, InterfaceC20510b0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Object, Boolean> f5723a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2046C0<Object> f5724b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1764O(InterfaceC21233l<Object, Boolean> interfaceC21233l, C2046C0<Object> c2046c0) {
        super(3);
        this.f5723a = interfaceC21233l;
        this.f5724b = c2046c0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // p803oi.InterfaceC21238q
    public final InterfaceC20510b0 invoke(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, C4287a c4287a) {
        long j10;
        InterfaceC20514d0 interfaceC20514d1 = interfaceC20514d0;
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(c4287a.f14574a);
        if (interfaceC20514d1.mo9773k0()) {
            if (this.f5723a.invoke(this.f5724b.f6625d.getValue()).booleanValue()) {
                j10 = (((long) abstractC20556y0Mo27057z.f66670a) << 32) | (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L);
            } else {
                j10 = 0;
            }
        } else {
            j10 = (((long) abstractC20556y0Mo27057z.f66670a) << 32) | (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L);
        }
        return interfaceC20514d1.mo9770G0((int) (j10 >> 32), (int) (4294967295L & j10), C10086y.f36820a, new C1762N(abstractC20556y0Mo27057z));
    }
}
