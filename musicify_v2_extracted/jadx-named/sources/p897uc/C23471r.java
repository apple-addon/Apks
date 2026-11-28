package p897uc;

import kotlin.Unit;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18665y;
import p759m3.InterfaceC20569a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23471r implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f78424a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f78425b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20569a f78426c;

    public C23471r(int i10, String str, InterfaceC20569a interfaceC20569a) {
        this.f78424a = i10;
        this.f78425b = str;
        this.f78426c = interfaceC20569a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC7616s interfaceC7616sM24775h = C18637B.m24775h(InterfaceC7616s.a.f25880a);
            InterfaceC20569a interfaceC20569a = this.f78426c;
            C18665y.m24791a(interfaceC7616sM24775h, 0, 1, C1853i.m3073c(-232265883, true, new C23470q(this.f78424a, this.f78425b, interfaceC20569a), interfaceC25604n2), interfaceC25604n2, 3072, 2);
        }
        return Unit.f64582a;
    }
}
