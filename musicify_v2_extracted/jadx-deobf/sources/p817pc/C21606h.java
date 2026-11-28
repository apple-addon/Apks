package p817pc;

import kotlin.Unit;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18660t;
import p743l3.C20124e;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21606h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70182a;

    public C21606h(String str) {
        this.f70182a = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C20124e.m26664a(this.f70182a, C18660t.m24787b(InterfaceC7616s.a.f25880a, C4292f.m6471a(C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(C7607j.f25861a)).f14582a), C21181b.f68984E) < 0 ? C21181b.f69016j : C21181b.f68985F), C21182c.m27876a(C21182c.f69035c, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e, interfaceC25604n2, 0), 2, interfaceC25604n2, 3072, 0);
        }
        return Unit.f64582a;
    }
}
