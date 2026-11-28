package p520Z2;

import android.content.Context;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import la.C20143B1;
import la.C20176M1;
import mh.C20704w;
import p048C4.C0558f;
import p116F7.C1324g;
import p295O1.C4294h;
import p298O4.C4345B;
import p334Pj.EnumC4675a;
import p355Qj.C4858d;
import p355Qj.InterfaceC4864g;
import p625ei.C18311f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Z2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8130k implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28182b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28183c;

    public /* synthetic */ C8130k(int i10, int i11, Object obj, Object obj2) {
        this.f28181a = i11;
        this.f28182b = obj;
        this.f28183c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28181a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = C0558f.m1093h(new C4294h(0L));
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                    Boolean bool = Boolean.FALSE;
                    C8133l c8133l = (C8133l) this.f28182b;
                    boolean zMo31797C = interfaceC25604n.mo31797C(c8133l);
                    Context context = (Context) this.f28183c;
                    boolean zMo31797C2 = zMo31797C | interfaceC25604n.mo31797C(context);
                    Object objMo31795A2 = interfaceC25604n.mo31795A();
                    Unit unit = null;
                    if (zMo31797C2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C8142o(c8133l, context, interfaceC25623t0, null);
                        interfaceC25604n.mo31830t(objMo31795A2);
                    }
                    if (((Boolean) C0558f.m1094i(bool, (InterfaceC21237p) objMo31795A2, interfaceC25604n).getValue()).booleanValue()) {
                        interfaceC25604n.mo31810P(-1541018146);
                        Object objMo31795A3 = interfaceC25604n.mo31795A();
                        if (objMo31795A3 == c26305a) {
                            objMo31795A3 = new C4858d(new C8151r(c8133l.f28188e, context, c8133l.f28189f, null), C18311f.f58862a, -2, EnumC4675a.SUSPEND);
                            interfaceC25604n.mo31830t(objMo31795A3);
                        }
                        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) C0558f.m1088b((InterfaceC4864g) objMo31795A3, null, null, interfaceC25604n, 48, 2).getValue();
                        if (interfaceC21237p == null) {
                            interfaceC25604n.mo31810P(-1540889931);
                            interfaceC25604n.mo31804J();
                        } else {
                            interfaceC25604n.mo31810P(-1540889930);
                            C8129j1.m10655a(0, ((C4294h) interfaceC25623t0.getValue()).f14582a, c8133l.f28191h, interfaceC21237p, interfaceC25604n);
                            interfaceC25604n = interfaceC25604n;
                            interfaceC25604n.mo31804J();
                            unit = Unit.f64582a;
                        }
                        if (unit == null) {
                            interfaceC25604n.mo31810P(-1296630672);
                            C8164w0.m10683a(interfaceC25604n, 0);
                            interfaceC25604n.mo31804J();
                        } else {
                            interfaceC25604n.mo31810P(-1296636252);
                            interfaceC25604n.mo31804J();
                        }
                        interfaceC25604n.mo31804J();
                    } else {
                        interfaceC25604n.mo31810P(-1540810446);
                        C8164w0.m10683a(interfaceC25604n, 0);
                        interfaceC25604n.mo31804J();
                    }
                    boolean zMo31797C3 = interfaceC25604n.mo31797C(c8133l);
                    Object objMo31795A4 = interfaceC25604n.mo31795A();
                    if (zMo31797C3 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C4345B(c8133l, 4);
                        interfaceC25604n.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A4);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                AccountSettingsSubscriptionFragmentKt.m18988a((String) this.f28182b, (C1324g) this.f28183c, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C20704w c20704w = (C20704w) this.f28183c;
                C20143B1.m26669a((C20176M1) this.f28182b, c20704w, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C8130k(C8133l c8133l, Context context) {
        this.f28181a = 0;
        this.f28182b = c8133l;
        this.f28183c = context;
    }
}
