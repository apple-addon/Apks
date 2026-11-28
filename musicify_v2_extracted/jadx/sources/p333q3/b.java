package p333q3;

import Qj.InterfaceC1832g;
import Qj.x0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.util.Arrays;
import p108ei.f;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;
import p506z0.y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final InterfaceC7000t0 a(InterfaceC1832g interfaceC1832g, Object obj, AbstractC2922u abstractC2922u, AbstractC2922u.b bVar, InterfaceC6988n interfaceC6988n, int i10) {
        Object obj2 = f.f57341a;
        Object[] objArr = {interfaceC1832g, abstractC2922u, bVar, obj2};
        boolean zC = ((((i10 & 7168) ^ 3072) > 2048 && interfaceC6988n.e(bVar.ordinal())) || (i10 & 3072) == 2048) | interfaceC6988n.C(abstractC2922u) | interfaceC6988n.C(obj2) | interfaceC6988n.C(interfaceC1832g);
        Object objA = interfaceC6988n.A();
        Object obj3 = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj3) {
            objA = new a(abstractC2922u, bVar, interfaceC1832g, null);
            interfaceC6988n.t(objA);
        }
        p pVar = (p) objA;
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj3) {
            objA2 = C4.f.h(obj);
            interfaceC6988n.t(objA2);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zC2 = interfaceC6988n.C(pVar);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj3) {
            objA3 = new y1(pVar, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        V.h(objArrCopyOf, (p) objA3, interfaceC6988n);
        return interfaceC7000t0;
    }

    public static final InterfaceC7000t0 b(InterfaceC1832g interfaceC1832g, Object obj, InterfaceC6988n interfaceC6988n, int i10) {
        C c10 = (C) interfaceC6988n.y(c.f69365a);
        return a(interfaceC1832g, obj, c10.getLifecycle(), AbstractC2922u.b.STARTED, interfaceC6988n, i10 & 112);
    }

    public static final InterfaceC7000t0 c(x0 x0Var, InterfaceC6988n interfaceC6988n) {
        C c10 = (C) interfaceC6988n.y(c.f69365a);
        return a(x0Var, x0Var.getValue(), c10.getLifecycle(), AbstractC2922u.b.STARTED, interfaceC6988n, 0);
    }
}
