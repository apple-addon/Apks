package p457W;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p108F.C1195W;
import p116F7.C1323f;
import p151H0.C1852h;
import p212K.C2996b0;
import p234L0.InterfaceC3413f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7290H {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3413f f24722a;

    /* JADX INFO: renamed from: b */
    public final C1323f f24723b;

    /* JADX INFO: renamed from: c */
    public final C1184K<Object, a> f24724c = C1195W.m2076b();

    /* JADX INFO: renamed from: W.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final Object f24725a;

        /* JADX INFO: renamed from: b */
        public final Object f24726b;

        /* JADX INFO: renamed from: c */
        public int f24727c;

        /* JADX INFO: renamed from: d */
        public C1852h f24728d;

        public a(int i10, Object obj, Object obj2) {
            this.f24725a = obj;
            this.f24726b = obj2;
            this.f24727c = i10;
        }
    }

    public C7290H(InterfaceC3413f interfaceC3413f, C1323f c1323f) {
        this.f24722a = interfaceC3413f;
        this.f24723b = c1323f;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC21237p m9755a(Object obj, int i10, Object obj2) {
        C1184K<Object, a> c1184k = this.f24724c;
        final a aVarM2072d = c1184k.m2072d(obj);
        if (aVarM2072d != null && aVarM2072d.f24727c == i10 && C19981l.m26521c(aVarM2072d.f24726b, obj2)) {
            C1852h c1852h = aVarM2072d.f24728d;
            if (c1852h != null) {
                return c1852h;
            }
            final C7290H c7290h = C7290H.this;
            C1852h c1852h2 = new C1852h(818252804, new InterfaceC21237p() { // from class: W.F
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C7290H c7290h2 = this.f24718a;
                        InterfaceC7298L interfaceC7298L = (InterfaceC7298L) c7290h2.f24723b.invoke();
                        C7290H.a aVar = aVarM2072d;
                        int iMo8788b = aVar.f24727c;
                        int itemCount = interfaceC7298L.getItemCount();
                        Object obj5 = aVar.f24725a;
                        if ((iMo8788b >= itemCount || !interfaceC7298L.mo8790f(iMo8788b).equals(obj5)) && (iMo8788b = interfaceC7298L.mo8788b(obj5)) != -1) {
                            aVar.f24727c = iMo8788b;
                        }
                        if (iMo8788b != -1) {
                            interfaceC25604n.mo31810P(-1664741271);
                            C7296K.m9759b(interfaceC7298L, c7290h2.f24722a, iMo8788b, aVar.f24725a, interfaceC25604n, 0);
                        } else {
                            interfaceC25604n.mo31810P(-1668376610);
                        }
                        interfaceC25604n.mo31804J();
                        boolean zMo31797C = interfaceC25604n.mo31797C(aVar);
                        Object objMo31795A = interfaceC25604n.mo31795A();
                        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C2996b0(aVar, 3);
                            interfaceC25604n.mo31830t(objMo31795A);
                        }
                        C25555V.m31750c(obj5, (InterfaceC21233l) objMo31795A, interfaceC25604n);
                    } else {
                        interfaceC25604n.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, true);
            aVarM2072d.f24728d = c1852h2;
            return c1852h2;
        }
        final a aVar = new a(i10, obj, obj2);
        c1184k.m2046m(obj, aVar);
        C1852h c1852h3 = aVar.f24728d;
        if (c1852h3 != null) {
            return c1852h3;
        }
        C1852h c1852h4 = new C1852h(818252804, new InterfaceC21237p() { // from class: W.F
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj3, Object obj4) {
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C7290H c7290h2 = this.f24718a;
                    InterfaceC7298L interfaceC7298L = (InterfaceC7298L) c7290h2.f24723b.invoke();
                    C7290H.a aVar2 = aVar;
                    int iMo8788b = aVar2.f24727c;
                    int itemCount = interfaceC7298L.getItemCount();
                    Object obj5 = aVar2.f24725a;
                    if ((iMo8788b >= itemCount || !interfaceC7298L.mo8790f(iMo8788b).equals(obj5)) && (iMo8788b = interfaceC7298L.mo8788b(obj5)) != -1) {
                        aVar2.f24727c = iMo8788b;
                    }
                    if (iMo8788b != -1) {
                        interfaceC25604n.mo31810P(-1664741271);
                        C7296K.m9759b(interfaceC7298L, c7290h2.f24722a, iMo8788b, aVar2.f24725a, interfaceC25604n, 0);
                    } else {
                        interfaceC25604n.mo31810P(-1668376610);
                    }
                    interfaceC25604n.mo31804J();
                    boolean zMo31797C = interfaceC25604n.mo31797C(aVar2);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C2996b0(aVar2, 3);
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    C25555V.m31750c(obj5, (InterfaceC21233l) objMo31795A, interfaceC25604n);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            }
        }, true);
        aVar.f24728d = c1852h4;
        return c1852h4;
    }

    /* JADX INFO: renamed from: b */
    public final Object m9756b(Object obj) {
        if (obj == null) {
            return null;
        }
        a aVarM2072d = this.f24724c.m2072d(obj);
        if (aVarM2072d != null) {
            return aVarM2072d.f24726b;
        }
        InterfaceC7298L interfaceC7298L = (InterfaceC7298L) this.f24723b.invoke();
        int iMo8788b = interfaceC7298L.mo8788b(obj);
        if (iMo8788b != -1) {
            return interfaceC7298L.mo8789d(iMo8788b);
        }
        return null;
    }
}
