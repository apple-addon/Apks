package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p195J3.C2497f;
import p294O0.InterfaceC4280i;
import p315P0.C4556b;
import p315P0.C4558d;
import p741l1.C20115a;

/* JADX INFO: renamed from: o1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21008k {
    /* JADX INFO: renamed from: a */
    public static final void m27764a(C0212c c0212c, InterfaceC4280i.c cVar) {
        C0212c<C20956E> c0212cM27566K = m27770g(cVar).m27566K();
        int i10 = c0212cM27566K.f734c - 1;
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        if (i10 < c20956eArr.length) {
            while (i10 >= 0) {
                c0212c.m403e(c20956eArr[i10].f68163i0.f68354f);
                i10--;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4280i.c m27765b(C0212c c0212c) {
        int i10;
        if (c0212c == null || (i10 = c0212c.f734c) == 0) {
            return null;
        }
        return (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC20950B m27766c(InterfaceC4280i.c cVar) {
        if ((cVar.f14551c & 2) != 0) {
            if (cVar instanceof InterfaceC20950B) {
                return (InterfaceC20950B) cVar;
            }
            if (cVar instanceof AbstractC21012m) {
                InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVar).f68456M;
                while (cVar2 != 0) {
                    if (cVar2 instanceof InterfaceC20950B) {
                        return (InterfaceC20950B) cVar2;
                    }
                    cVar2 = (!(cVar2 instanceof AbstractC21012m) || (cVar2.f14551c & 2) == 0) ? cVar2.f14554f : ((AbstractC21012m) cVar2).f68456M;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final void m27767d(InterfaceC21006j interfaceC21006j) {
        C4556b c4556b;
        C20956E c20956eM27770g = m27770g(interfaceC21006j);
        if (c20956eM27770g.f68143W || (c4556b = ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C20964I.m27619a(c20956eM27770g)).f30511q0) == null) {
            return;
        }
        c4556b.f15441d.f84598a.m30900e(c20956eM27770g.f68149b, new C4558d(c4556b, c20956eM27770g));
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC20995d0 m27768e(InterfaceC21006j interfaceC21006j, int i10) {
        AbstractC20995d0 abstractC20995d0 = interfaceC21006j.mo6438g().f14556h;
        C19981l.m26522d(abstractC20995d0);
        if (abstractC20995d0.mo27548n1() != interfaceC21006j || !C21003h0.m27762g(i10)) {
            return abstractC20995d0;
        }
        AbstractC20995d0 abstractC20995d1 = abstractC20995d0.f68385U;
        C19981l.m26522d(abstractC20995d1);
        return abstractC20995d1;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC20995d0 m27769f(InterfaceC21006j interfaceC21006j) {
        if (!interfaceC21006j.mo6438g().f14548H) {
            C20115a.m26657b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        AbstractC20995d0 abstractC20995d0M27768e = m27768e(interfaceC21006j, 2);
        if (!abstractC20995d0M27768e.mo27548n1().f14548H) {
            C20115a.m26657b("LayoutCoordinates is not attached.");
        }
        return abstractC20995d0M27768e;
    }

    /* JADX INFO: renamed from: g */
    public static final C20956E m27770g(InterfaceC21006j interfaceC21006j) {
        AbstractC20995d0 abstractC20995d0 = interfaceC21006j.mo6438g().f14556h;
        if (abstractC20995d0 != null) {
            return abstractC20995d0.f68382M;
        }
        throw C2497f.m3983a("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC21021q0 m27771h(InterfaceC21006j interfaceC21006j) {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = m27770g(interfaceC21006j).f68137L;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
            return viewTreeObserverOnGlobalLayoutListenerC8824a;
        }
        throw C2497f.m3983a("This node does not have an owner.");
    }
}
