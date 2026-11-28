package p897uc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18660t;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p743l3.C20125f;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23475v implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f78444b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78445c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f78446d;

    public C23475v(float f10, String str, String str2, String str3) {
        this.f78443a = str;
        this.f78444b = f10;
        this.f78445c = str2;
        this.f78446d = str3;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        C25519E1 c25519e1 = C7607j.f25861a;
        float fM6476b = C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a);
        float f10 = C21181b.f69011e;
        int i11 = 1;
        boolean z10 = C4292f.m6471a(fM6476b, f10) < 0;
        interfaceC25604n2.mo31810P(766860198);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        String str = this.f78443a;
        if (str == null || this.f78444b >= 1.8d || z10) {
            i10 = 4;
        } else {
            i10 = 4;
            C20124e.m26664a(str, C18660t.m24789d(aVar, 0.0f, 0.0f, C21181b.f69024r, 0.0f, 11), C21182c.m27876a(C21182c.f69040h, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e, interfaceC25604n2, 4), 1, interfaceC25604n2, 3072, 0);
        }
        interfaceC25604n2.mo31804J();
        int iM6471a = C4292f.m6471a(C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a), f10);
        String str2 = this.f78445c;
        if (iM6471a >= 0 && (str2 == null || C1708A.m2860Q(str2))) {
            i11 = 2;
        }
        int i12 = i11;
        int i13 = i10;
        InterfaceC7616s interfaceC7616sM24789d = C18660t.m24789d(aVar, 0.0f, 0.0f, C21181b.f69024r, 0.0f, 11);
        C20125f c20125f = C21182c.f69034b;
        C25519E1 c25519e2 = C7607j.f25865e;
        C20124e.m26664a(this.f78446d, interfaceC7616sM24789d, C21182c.m27876a(c20125f, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e2)).f59404t, interfaceC25604n2, i13), i12, interfaceC25604n2, 0, 0);
        if (str2 != null && !C1708A.m2860Q(str2) && !z10) {
            C20124e.m26664a(this.f78445c, aVar, C21182c.m27876a(C21182c.f69033a, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e2)).f59389e, interfaceC25604n2, i13), 1, interfaceC25604n2, 3120, 0);
        }
        return Unit.f64582a;
    }
}
