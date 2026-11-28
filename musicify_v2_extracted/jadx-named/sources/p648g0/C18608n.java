package p648g0;

import android.content.Context;
import kotlin.Unit;
import p048C4.C0558f;
import p089E1.InterfaceC0942B;
import p151H0.C1852h;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p558b0.C9684h0;
import p591d0.C18029a;
import p610e0.C18218c;
import p610e0.InterfaceC18222g;
import p682i0.InterfaceC19036h;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p807p0.C21372z;
import p822q0.C21838y0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: g0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18608n implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f59979b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f59980c;

    public /* synthetic */ C18608n(Object obj, int i10, Object obj2) {
        this.f59978a = i10;
        this.f59979b = obj;
        this.f59980c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        C25664W c25664w;
        switch (this.f59978a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC19036h interfaceC19036h = (InterfaceC19036h) this.f59979b;
                    boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC19036h);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = C0558f.m1091f(new C18609o.b(0, interfaceC19036h, InterfaceC19036h.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0));
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    C18609o.m24736a((InterfaceC18222g) this.f59980c, (C18218c) ((InterfaceC25516D1) objMo31795A).getValue(), interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            case 1:
                C18029a c18029a = (C18029a) obj;
                Context context = (Context) obj2;
                C21353p0 c21353p0 = (C21353p0) this.f59979b;
                boolean zM28117j = c21353p0.m28117j();
                C25672c c25672cM28120m = c21353p0.m28120m();
                String str = c25672cM28120m != null ? c25672cM28120m.f88265b : null;
                C25664W c25664w2 = c21353p0.f69362x;
                if (c25664w2 != null) {
                    InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
                    long j10 = c25664w2.f88247a;
                    c25664w = new C25664W(C4130u0.m6260d(interfaceC0942B.mo1645b((int) (j10 >> 32)), interfaceC0942B.mo1645b((int) (j10 & 4294967295L))));
                } else {
                    c25664w = null;
                }
                C21372z.m28137a(c18029a, context, zM28117j, str, c25664w, c21353p0.f69348j, new C9684h0(c21353p0, (InterfaceC4052G) this.f59980c, context, 1));
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ((C1852h) this.f59979b).invoke((C21838y0) this.f59980c, interfaceC25604n2, 6);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
