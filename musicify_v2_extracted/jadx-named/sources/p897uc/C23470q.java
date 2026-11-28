package p897uc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p480X2.C7593D;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7603f;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.InterfaceC18666z;
import p743l3.C20124e;
import p759m3.InterfaceC20569a;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23470q implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f78421a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f78422b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20569a f78423c;

    public C23470q(int i10, String str, InterfaceC20569a interfaceC20569a) {
        this.f78421a = i10;
        this.f78422b = str;
        this.f78423c = interfaceC20569a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        C7598a c7598a = new C7598a(this.f78421a);
        InterfaceC7616s interfaceC7616sM24775h = C18637B.m24775h(InterfaceC7616s.a.f25880a);
        InterfaceC20569a interfaceC20569a = this.f78423c;
        C7603f c7603f = new C7603f(new C7595F(interfaceC20569a));
        String str = this.f78422b;
        C7593D.m10093a(c7598a, str, interfaceC7616sM24775h, 0, c7603f, interfaceC25604n2, 32768, 8);
        C20124e.m26664a(str, null, C21182c.m27876a(C21182c.f69037e, interfaceC20569a, interfaceC25604n2, 4), 1, interfaceC25604n2, 3072, 2);
        return Unit.f64582a;
    }
}
