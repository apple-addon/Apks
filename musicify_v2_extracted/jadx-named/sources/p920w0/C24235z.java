package p920w0;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24235z implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f81835a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f81836b;

    public C24235z(float f10, float f11) {
        this.f81835a = f10;
        this.f81836b = f11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C5605l.m8222a(C5589f1.m8205p(InterfaceC4280i.a.f14547a, this.f81835a, this.f81836b), interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
