package p831qc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p651g3.C18650j;
import p651g3.InterfaceC18666z;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22785i implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f75905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f75906b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f75907c;

    public C22785i(String str, String str2, boolean z10) {
        this.f75905a = z10;
        this.f75906b = str;
        this.f75907c = str2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        C18650j.m24782a(Row.mo24767a(InterfaceC7616s.a.f25880a), 1, 0, C1853i.m3073c(-1008678482, true, new C22784h(this.f75906b, this.f75907c, this.f75905a), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        return Unit.f64582a;
    }
}
