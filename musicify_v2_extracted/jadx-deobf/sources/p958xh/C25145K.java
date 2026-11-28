package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25145K extends AbstractC19983n implements InterfaceC21233l<C4298l, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25151Q<Object> f85808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Integer, InterfaceC25158Y<Object>> f85809b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25145K(C25151Q<Object> c25151q, InterfaceC21233l<? super Integer, ? extends InterfaceC25158Y<Object>> interfaceC21233l) {
        super(1);
        this.f85808a = c25151q;
        this.f85809b = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C4298l c4298l) {
        int i10 = (int) (c4298l.f14589a & 4294967295L);
        C25151Q<Object> c25151q = this.f85808a;
        c25151q.f85830f.mo31949f(i10);
        InterfaceC25158Y<Object> interfaceC25158YInvoke = this.f85809b.invoke(Integer.valueOf(i10));
        C25175o<Object> c25175o = c25151q.f85825a;
        c25175o.m31306j(interfaceC25158YInvoke, c25175o.f85931h.getValue());
        return Unit.f64582a;
    }
}
