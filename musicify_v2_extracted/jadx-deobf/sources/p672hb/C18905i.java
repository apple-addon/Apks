package p672hb;

import java.util.ArrayList;
import kotlin.Unit;
import p693ib.InterfaceC19134b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: hb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18905i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f60712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> f60713b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> f60714c;

    public C18905i(ArrayList arrayList, InterfaceC21237p interfaceC21237p, InterfaceC21237p interfaceC21237p2) {
        this.f60712a = arrayList;
        this.f60713b = interfaceC21237p;
        this.f60714c = interfaceC21237p2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C18906j.m25128c(this.f60712a, this.f60713b, this.f60714c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
