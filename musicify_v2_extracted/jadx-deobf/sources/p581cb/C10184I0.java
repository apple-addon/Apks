package p581cb;

import kotlin.Unit;
import p032Ba.C0280C;
import p550ab.C8469c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10184I0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8469c f37295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C8469c, Unit> f37296b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f37297c;

    /* JADX WARN: Multi-variable type inference failed */
    public C10184I0(C8469c c8469c, InterfaceC21233l<? super C8469c, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f37295a = c8469c;
        this.f37296b = interfaceC21233l;
        this.f37297c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C c0280c = C0280C.f970a;
            interfaceC25604n2.mo31810P(-211065049);
            C8469c c8469c = this.f37295a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c8469c);
            InterfaceC21233l<C8469c, Unit> interfaceC21233l = this.f37296b;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10182H0(c8469c, 0, interfaceC21233l);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            c0280c.m527a(null, (InterfaceC21222a) objMo31795A, null, this.f37297c, interfaceC25604n2, 24576, 5);
        }
        return Unit.f64582a;
    }
}
