package p817pc;

import bi.C10076o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p295O1.C4292f;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18665y;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21589U implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70125b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f70126c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<Object> f70127d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f70128e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f70129f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f70130g;

    public C21589U(float f10, int i10, ArrayList arrayList, List list, int i11, C1852h c1852h, float f11) {
        this.f70124a = f10;
        this.f70125b = i10;
        this.f70126c = arrayList;
        this.f70127d = list;
        this.f70128e = i11;
        this.f70129f = c1852h;
        this.f70130g = f11;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C18665y.m24791a(C18637B.m24775h(aVar), 1, 0, C1853i.m3073c(-909248948, true, new C21588T(this.f70127d, this.f70128e, this.f70129f, this.f70130g), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        float f10 = this.f70124a;
        if (C4292f.m6471a(f10, 0) > 0) {
            if (this.f70125b < C10076o.m14389s(this.f70126c)) {
                C18639D.m24776a(C18637B.m24771d(aVar, f10), interfaceC25604n2, 0);
            }
        }
        return Unit.f64582a;
    }
}
