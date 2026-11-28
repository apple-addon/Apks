package p032Ba;

import bi.C10076o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.InterfaceC5577b1;
import p568bc.C9927l;
import p757m1.C20534n0;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0339y implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0280C.d> f1192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f1193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f1194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC20458A f1195d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f1196e;

    public C0339y(List list, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC20458A interfaceC20458A, InterfaceC25623t0 interfaceC25623t1) {
        this.f1192a = list;
        this.f1193b = interfaceC21222a;
        this.f1194c = interfaceC25623t0;
        this.f1195d = interfaceC20458A;
        this.f1196e = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2;
        InterfaceC5577b1 remember = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(remember, "$this$remember");
        if ((iIntValue & 17) == 16 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            interfaceC25604n3.mo31810P(329039594);
            InterfaceC25623t0 interfaceC25623t0 = this.f1194c;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            List<C0280C.d> list = this.f1192a;
            if (list == null) {
                interfaceC25604n2 = interfaceC25604n3;
            } else {
                int i10 = 0;
                for (Object obj : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    C0280C.d dVar = (C0280C.d) obj;
                    int i12 = i10;
                    C0280C c0280c = C0280C.f970a;
                    C25519E1 c25519e1 = C5068n.f17224c;
                    float f10 = ((C9927l) interfaceC25604n3.mo31835y(c25519e1)).f36389u;
                    C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
                    interfaceC25604n3.mo31810P(329052720);
                    C0322j0 c0322j0 = C0322j0.f1125a;
                    InterfaceC4280i interfaceC4280iM544d = C0322j0.m544d(C5589f1.m8203n(aVar, ((C9927l) interfaceC25604n3.mo31835y(c25519e1)).f36388t), (C0326l0) interfaceC25623t0.getValue());
                    interfaceC25604n3.mo31810P(329054325);
                    if (dVar.f987d != null || i12 == 0) {
                        interfaceC25604n3.mo31810P(621020578);
                        boolean zMo31809O = interfaceC25604n3.mo31809O(dVar) | interfaceC25604n3.mo31815e(i12);
                        InterfaceC20458A interfaceC20458A = this.f1195d;
                        boolean zMo31797C = zMo31809O | interfaceC25604n3.mo31797C(interfaceC20458A);
                        Object objMo31795A = interfaceC25604n3.mo31795A();
                        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C0338x(dVar, i12, interfaceC20458A, this.f1196e);
                            interfaceC25604n3.mo31830t(objMo31795A);
                        }
                        interfaceC25604n3.mo31804J();
                        interfaceC4280iM544d = C20534n0.m27074a(interfaceC4280iM544d, (InterfaceC21233l) objMo31795A);
                    }
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31804J();
                    InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                    c0280c.m532f(interfaceC4280iM544d, c5559t0, dVar.f984a, C23401f.m29694b(dVar.f985b, interfaceC25604n3, 6), dVar.f986c, dVar.f988e, interfaceC25604n4, 1572864, 0);
                    interfaceC25604n3 = interfaceC25604n4;
                    i10 = i11;
                }
                interfaceC25604n2 = interfaceC25604n3;
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            if (this.f1193b != null) {
                C0280C c0280c2 = C0280C.f970a;
                C25519E1 c25519e2 = C5068n.f17224c;
                float f11 = ((C9927l) interfaceC25604n2.mo31835y(c25519e2)).f36389u;
                C5559T0 c5559t1 = new C5559T0(f11, f11, f11, f11);
                C0322j0 c0322j1 = C0322j0.f1125a;
                c0280c2.m533g(C0322j0.m544d(C5589f1.m8203n(aVar, ((C9927l) interfaceC25604n2.mo31835y(c25519e2)).f36388t), (C0326l0) interfaceC25623t0.getValue()), c5559t1, this.f1193b, interfaceC25604n2, 3072);
            }
        }
        return Unit.f64582a;
    }
}
