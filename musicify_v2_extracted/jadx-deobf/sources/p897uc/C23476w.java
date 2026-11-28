package p897uc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18650j;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23476w implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f78447a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7900e f78448b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78449c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f78450d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f78451e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f78452f;

    public C23476w(boolean z10, C7900e c7900e, String str, float f10, String str2, String str3) {
        this.f78447a = z10;
        this.f78448b = c7900e;
        this.f78449c = str;
        this.f78450d = f10;
        this.f78451e = str2;
        this.f78452f = str3;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C18650j.m24782a(Column.mo24783a(C18637B.m24768a(aVar)), 1, 0, C1853i.m3073c(-924930117, true, new C23475v(this.f78450d, this.f78449c, this.f78451e, this.f78452f), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        C23450G.m29730b(this.f78447a, null, this.f78448b, interfaceC25604n2, 0);
        C18639D.m24776a(C18637B.m24771d(aVar, 4), interfaceC25604n2, 0);
        return Unit.f64582a;
    }
}
