package p817pc;

import bi.C10076o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21594Z implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21238q<Object, InterfaceC25604n, Integer, Unit> f70144a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f70145b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4292f f70146c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f70147d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<Object> f70148e;

    /* JADX WARN: Multi-variable type inference failed */
    public C21594Z(InterfaceC21238q<Object, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21238q, Object obj, C4292f c4292f, int i10, List<Object> list) {
        this.f70144a = interfaceC21238q;
        this.f70145b = obj;
        this.f70146c = c4292f;
        this.f70147d = i10;
        this.f70148e = list;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        this.f70144a.invoke(this.f70145b, interfaceC25604n2, 0);
        C4292f c4292f = this.f70146c;
        if (c4292f != null) {
            float f10 = c4292f.f14580a;
            if (C4292f.m6471a(f10, 0) > 0) {
                if (this.f70147d < C10076o.m14389s(this.f70148e)) {
                    C18639D.m24776a(C18637B.m24771d(InterfaceC7616s.a.f25880a, f10), interfaceC25604n2, 0);
                }
            }
        }
        return Unit.f64582a;
    }
}
