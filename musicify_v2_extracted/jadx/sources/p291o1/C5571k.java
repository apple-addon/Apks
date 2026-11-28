package p291o1;

import B0.c;
import J3.C1336f;
import O0.i;
import P0.b;
import P0.d;
import androidx.compose.ui.platform.a;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: o1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5571k {
    public static final void a(c cVar, i.c cVar2) {
        c<E> cVarK = g(cVar2).K();
        int i10 = cVarK.f757c - 1;
        E[] eArr = cVarK.f755a;
        if (i10 < eArr.length) {
            while (i10 >= 0) {
                cVar.e(eArr[i10].f66494i0.f66680f);
                i10--;
            }
        }
    }

    public static final i.c b(c cVar) {
        int i10;
        if (cVar == null || (i10 = cVar.f757c) == 0) {
            return null;
        }
        return (i.c) cVar.t(i10 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final B c(i.c cVar) {
        if ((cVar.f14369c & 2) != 0) {
            if (cVar instanceof B) {
                return (B) cVar;
            }
            if (cVar instanceof AbstractC5575m) {
                i.c cVar2 = ((AbstractC5575m) cVar).f66782M;
                while (cVar2 != 0) {
                    if (cVar2 instanceof B) {
                        return (B) cVar2;
                    }
                    cVar2 = (!(cVar2 instanceof AbstractC5575m) || (cVar2.f14369c & 2) == 0) ? cVar2.f14372f : ((AbstractC5575m) cVar2).f66782M;
                }
            }
        }
        return null;
    }

    public static final void d(InterfaceC5569j interfaceC5569j) {
        b bVar;
        E eG = g(interfaceC5569j);
        if (eG.f66474W || (bVar = ((a) I.a(eG)).f30072q0) == null) {
            return;
        }
        bVar.f15252d.f82750a.e(eG.f66480b, new d(bVar, eG));
    }

    public static final AbstractC5558d0 e(InterfaceC5569j interfaceC5569j, int i10) {
        AbstractC5558d0 abstractC5558d0 = interfaceC5569j.g().f14374h;
        l.d(abstractC5558d0);
        if (abstractC5558d0.n1() != interfaceC5569j || !C5566h0.g(i10)) {
            return abstractC5558d0;
        }
        AbstractC5558d0 abstractC5558d1 = abstractC5558d0.f66711U;
        l.d(abstractC5558d1);
        return abstractC5558d1;
    }

    public static final AbstractC5558d0 f(InterfaceC5569j interfaceC5569j) {
        if (!interfaceC5569j.g().f14366H) {
            p234l1.a.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        AbstractC5558d0 abstractC5558d0E = e(interfaceC5569j, 2);
        if (!abstractC5558d0E.n1().f14366H) {
            p234l1.a.b("LayoutCoordinates is not attached.");
        }
        return abstractC5558d0E;
    }

    public static final E g(InterfaceC5569j interfaceC5569j) {
        AbstractC5558d0 abstractC5558d0 = interfaceC5569j.g().f14374h;
        if (abstractC5558d0 != null) {
            return abstractC5558d0.f66708M;
        }
        throw C1336f.a("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final q0 h(InterfaceC5569j interfaceC5569j) {
        a aVar = g(interfaceC5569j).f66468L;
        if (aVar != null) {
            return aVar;
        }
        throw C1336f.a("This node does not have an owner.");
    }
}
