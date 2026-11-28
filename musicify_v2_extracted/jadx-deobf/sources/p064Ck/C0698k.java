package p064Ck;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p683i1.C19050L;
import p683i1.C19051M;
import p683i1.C19072o;
import p683i1.C19081x;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0698k implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, InterfaceC4280i> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f2364b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f2365c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f2366d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC0682c f2367e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f2368f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21237p<C19081x, C6543c, Unit> f2369g;

    /* JADX WARN: Multi-variable type inference failed */
    public C0698k(Object obj, InterfaceC4709k interfaceC4709k, InterfaceC21222a<Unit> interfaceC21222a, boolean z10, InterfaceC0682c interfaceC0682c, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, InterfaceC21237p<? super C19081x, ? super C6543c, Unit> interfaceC21237p) {
        this.f2363a = obj;
        this.f2364b = interfaceC4709k;
        this.f2365c = interfaceC21222a;
        this.f2366d = z10;
        this.f2367e = interfaceC0682c;
        this.f2368f = interfaceC21233l;
        this.f2369g = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21238q
    public final InterfaceC4280i invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i composed = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(composed, "$this$composed");
        interfaceC25604n2.mo31810P(1321786060);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            C25549S c25549s = C25555V.f87862a;
            C25579e1 c25579e1 = new C25579e1(interfaceC25604n2.mo31826p());
            interfaceC25604n2.mo31830t(c25579e1);
            objMo31795A = c25579e1;
        }
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
        interfaceC25604n2.mo31810P(-98757340);
        Object objMo31795A2 = interfaceC25604n2.mo31795A();
        if (objMo31795A2 == c26305a) {
            objMo31795A2 = C0558f.m1093h(null);
            interfaceC25604n2.mo31830t(objMo31795A2);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        Object objM3c = C0001b.m3c(interfaceC25604n2, -98754771);
        if (objM3c == c26305a) {
            objM3c = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n2.mo31830t(objM3c);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3c;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-98752375);
        boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC4052G);
        InterfaceC4709k interfaceC4709k = this.f2364b;
        boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC4709k);
        InterfaceC21222a<Unit> interfaceC21222a = this.f2365c;
        boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21222a);
        Object objMo31795A3 = interfaceC25604n2.mo31795A();
        if (zMo31809O2 || objMo31795A3 == c26305a) {
            objMo31795A3 = new C0684d(interfaceC4052G, this.f2364b, interfaceC21222a, interfaceC25623t1, interfaceC25623t0);
            interfaceC25604n2.mo31830t(objMo31795A3);
        }
        interfaceC25604n2.mo31804J();
        Object obj = this.f2363a;
        C25555V.m31750c(obj, (InterfaceC21233l) objMo31795A3, interfaceC25604n2);
        boolean z10 = this.f2366d;
        Boolean boolValueOf = Boolean.valueOf(z10);
        interfaceC25604n2.mo31810P(-98737076);
        boolean zMo31813c = interfaceC25604n2.mo31813c(z10);
        InterfaceC0682c interfaceC0682c = this.f2367e;
        boolean zMo31797C2 = zMo31813c | interfaceC25604n2.mo31797C(interfaceC0682c) | interfaceC25604n2.mo31797C(interfaceC4052G) | interfaceC25604n2.mo31809O(interfaceC4709k);
        InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f2368f;
        boolean zMo31809O3 = zMo31797C2 | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(interfaceC21222a);
        InterfaceC21237p<C19081x, C6543c, Unit> interfaceC21237p = this.f2369g;
        boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(interfaceC21237p);
        Object objMo31795A4 = interfaceC25604n2.mo31795A();
        if (zMo31809O4 || objMo31795A4 == c26305a) {
            C0694i c0694i = new C0694i(this.f2366d, interfaceC0682c, interfaceC21237p, interfaceC21233l, interfaceC25623t1, interfaceC4052G, this.f2364b, interfaceC25623t0, interfaceC21222a);
            interfaceC25604n2.mo31830t(c0694i);
            objMo31795A4 = c0694i;
        }
        interfaceC25604n2.mo31804J();
        C19072o c19072o = C19051M.f61006a;
        InterfaceC4280i interfaceC4280iMo6436d1 = composed.mo6436d1(new C19050L(obj, boolValueOf, null, (PointerInputEventHandler) objMo31795A4, 4));
        interfaceC25604n2.mo31804J();
        return interfaceC4280iMo6436d1;
    }
}
