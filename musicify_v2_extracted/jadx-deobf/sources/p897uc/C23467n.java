package p897uc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p743l3.C20125f;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23467n implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78399a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f78400b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78401c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f78402d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7900e f78403e;

    public C23467n(String str, String str2, String str3, boolean z10, C7900e c7900e) {
        this.f78399a = str;
        this.f78400b = str2;
        this.f78401c = str3;
        this.f78402d = z10;
        this.f78403e = c7900e;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        interfaceC25604n2.mo31810P(-680862786);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        String str = this.f78399a;
        if (str != null) {
            C20124e.m26664a(str, aVar, C21182c.m27876a(C21182c.f69040h, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e, interfaceC25604n2, 0), 1, interfaceC25604n2, 3120, 0);
        }
        interfaceC25604n2.mo31804J();
        C20125f c20125f = C21182c.f69034b;
        C25519E1 c25519e1 = C7607j.f25865e;
        C20125f c20125fM27876a = C21182c.m27876a(c20125f, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59404t, interfaceC25604n2, 0);
        String str2 = this.f78401c;
        C20124e.m26664a(this.f78400b, aVar, c20125fM27876a, (str2 == null || C1708A.m2860Q(str2)) ? 2 : 1, interfaceC25604n2, 48, 0);
        interfaceC25604n2.mo31810P(-680838207);
        if (str2 != null && !C1708A.m2860Q(str2)) {
            C20124e.m26664a(this.f78401c, aVar, C21182c.m27876a(C21182c.f69033a, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59389e, interfaceC25604n2, 0), 1, interfaceC25604n2, 3120, 0);
        }
        interfaceC25604n2.mo31804J();
        C18639D.m24776a(C18637B.m24771d(aVar, C21181b.f69003X), interfaceC25604n2, 0);
        C23450G.m29730b(this.f78402d, null, this.f78403e, interfaceC25604n2, 0);
        return Unit.f64582a;
    }
}
