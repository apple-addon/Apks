package p032Ba;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p559b1.C9743d;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0337w implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9743d f1184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f1185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f1186c;

    public C0337w(C9743d c9743d, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0) {
        this.f1184a = c9743d;
        this.f1185b = interfaceC21222a;
        this.f1186c = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C c0280c = C0280C.f970a;
            C25519E1 c25519e1 = C5068n.f17224c;
            float f10 = ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36389u;
            C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
            C0322j0 c0322j0 = C0322j0.f1125a;
            c0280c.m529c(C0322j0.m544d(C5589f1.m8203n(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36388t), (C0326l0) this.f1186c.getValue()), c5559t0, this.f1184a, this.f1185b, interfaceC25604n2, 24576);
        }
        return Unit.f64582a;
    }
}
