package p817pc;

import com.apple.android.music.utils.C15517Q0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p295O1.C4292f;
import p480X2.InterfaceC7616s;
import p561b3.C9777t;
import p561b3.InterfaceC9778u;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21598b0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Object> f70159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21238q<Object, InterfaceC25604n, Integer, Unit> f70160b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4292f f70161c;

    public C21598b0(List list, InterfaceC21238q interfaceC21238q, C4292f c4292f) {
        this.f70159a = list;
        this.f70160b = interfaceC21238q;
        this.f70161c = c4292f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            interfaceC25604n2.mo31810P(-1935982165);
            final List<Object> list = this.f70159a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(list);
            final InterfaceC21238q<Object, InterfaceC25604n, Integer, Unit> interfaceC21238q = this.f70160b;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC21238q);
            final C4292f c4292f = this.f70161c;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(c4292f);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: pc.Y
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC9778u LazyColumn = (InterfaceC9778u) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        List list2 = list;
                        LazyColumn.mo14080a(list2.size(), new C15517Q0(list2, 1), new C1852h(-1708107944, new C21596a0(list2, interfaceC21238q, c4292f, list2), true));
                        LazyColumn.mo14081b(Long.MIN_VALUE, C21599c.f70162a);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C9777t.m14082a(aVar, 0, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 6);
        }
        return Unit.f64582a;
    }
}
