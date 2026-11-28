package p817pc;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.InterfaceC18666z;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21588T implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Object> f70120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70121b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f70122c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70123d;

    public C21588T(List list, int i10, C1852h c1852h, float f10) {
        this.f70120a = list;
        this.f70121b = i10;
        this.f70122c = c1852h;
        this.f70123d = f10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        interfaceC25604n2.mo31810P(2014529372);
        List<Object> list = this.f70120a;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.f70122c.invoke(it.next(), interfaceC25604n2, 0);
        }
        interfaceC25604n2.mo31804J();
        int size = this.f70121b - list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C18639D.m24776a(C18637B.m24773f(InterfaceC7616s.a.f25880a, this.f70123d), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
