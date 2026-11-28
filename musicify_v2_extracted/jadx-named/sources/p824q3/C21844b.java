package p824q3;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import java.util.Arrays;
import p048C4.C0558f;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4899x0;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.C25639y1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: q3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21844b {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC25623t0 m28508a(InterfaceC4864g interfaceC4864g, Object obj, AbstractC9187u abstractC9187u, AbstractC9187u.b bVar, InterfaceC25604n interfaceC25604n, int i10) {
        Object obj2 = C18311f.f58862a;
        Object[] objArr = {interfaceC4864g, abstractC9187u, bVar, obj2};
        boolean zMo31797C = ((((i10 & 7168) ^ 3072) > 2048 && interfaceC25604n.mo31815e(bVar.ordinal())) || (i10 & 3072) == 2048) | interfaceC25604n.mo31797C(abstractC9187u) | interfaceC25604n.mo31797C(obj2) | interfaceC25604n.mo31797C(interfaceC4864g);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj3 = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj3) {
            objMo31795A = new C21843a(abstractC9187u, bVar, interfaceC4864g, null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj3) {
            objMo31795A2 = C0558f.m1093h(obj);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(interfaceC21237p);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj3) {
            objMo31795A3 = new C25639y1(interfaceC21237p, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        C25555V.m31755h(objArrCopyOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC25623t0 m28509b(InterfaceC4864g interfaceC4864g, Object obj, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n.mo31835y(C21845c.f71070a);
        return m28508a(interfaceC4864g, obj, interfaceC9131C.getLifecycle(), AbstractC9187u.b.STARTED, interfaceC25604n, i10 & 112);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC25623t0 m28510c(InterfaceC4899x0 interfaceC4899x0, InterfaceC25604n interfaceC25604n) {
        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n.mo31835y(C21845c.f71070a);
        return m28508a(interfaceC4899x0, interfaceC4899x0.getValue(), interfaceC9131C.getLifecycle(), AbstractC9187u.b.STARTED, interfaceC25604n, 0);
    }
}
