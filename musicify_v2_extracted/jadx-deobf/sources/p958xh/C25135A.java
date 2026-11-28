package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p295O1.InterfaceC4289c;
import p377S.C5550O0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25135A extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f85766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4289c f85767b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f85768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25135A(C1852h c1852h, InterfaceC4289c interfaceC4289c, int i10) {
        super(2);
        this.f85766a = c1852h;
        this.f85767b = interfaceC4289c;
        this.f85768c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 11) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f85766a.invoke(C5550O0.m8144b(0.0f, this.f85767b.mo6322q1(this.f85768c), 0.0f, 0.0f, 13), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
