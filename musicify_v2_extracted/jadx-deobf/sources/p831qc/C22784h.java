package p831qc;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p295O1.C4292f;
import p295O1.C4294h;
import p295O1.C4302p;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18660t;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p743l3.C20125f;
import p759m3.InterfaceC20569a;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22784h implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f75902a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f75903b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f75904c;

    public C22784h(String str, String str2, boolean z10) {
        this.f75902a = z10;
        this.f75903b = str;
        this.f75904c = str2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        C25519E1 c25519e1 = C7607j.f25865e;
        InterfaceC20569a interfaceC20569a = ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59404t;
        boolean z10 = this.f75902a;
        C20125f c20125f = new C20125f(interfaceC20569a, new C4302p(z10 ? C22795s.f75971f : C22795s.f75970e), null, null, 124);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C20124e.m26664a(this.f75903b, C18637B.m24770c(aVar), c20125f, 1, interfaceC25604n2, 3072, 0);
        String str = this.f75904c;
        if (str != null && !C1708A.m2860Q(str)) {
            float f10 = ((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale;
            C25519E1 c25519e2 = C7607j.f25861a;
            float fM6476b = C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e2)).f14582a);
            boolean z11 = C4292f.m6471a(C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(c25519e2)).f14582a), C21181b.f69015i) < 0;
            boolean z12 = C4292f.m6471a(fM6476b, C22795s.f75977l * f10) >= 0;
            boolean z13 = C4292f.m6471a(fM6476b, C22795s.f75978m) < 0 && ((double) f10) > 1.0d;
            boolean z14 = z11 && ((double) f10) > 1.0d;
            if (!z10 ? !(!z12 || z14) : !z13) {
                C20124e.m26664a(this.f75904c, C18660t.m24789d(aVar, 0.0f, C22795s.f75972g, 0.0f, 0.0f, 13), new C20125f(((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59389e, new C4302p(z10 ? C22795s.f75971f : C22795s.f75970e), null, null, 124), 1, interfaceC25604n2, 3072, 0);
            }
        }
        return Unit.f64582a;
    }
}
