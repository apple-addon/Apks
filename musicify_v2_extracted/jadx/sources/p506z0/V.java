package p506z0;

import java.util.Arrays;
import p108ei.e;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f85954a = new S();

    public static final void a(Object obj, Object obj2, l lVar, InterfaceC6988n interfaceC6988n) {
        boolean zO = interfaceC6988n.O(obj) | interfaceC6988n.O(obj2);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new P(lVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void b(Object obj, String str, Object obj2, l lVar, InterfaceC6988n interfaceC6988n) {
        boolean zO = interfaceC6988n.O(obj) | interfaceC6988n.O(str) | interfaceC6988n.O(obj2);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new P(lVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void c(Object obj, l lVar, InterfaceC6988n interfaceC6988n) {
        boolean zO = interfaceC6988n.O(obj);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new P(lVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void d(Object[] objArr, l lVar, InterfaceC6988n interfaceC6988n) {
        boolean zO = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zO |= interfaceC6988n.O(obj);
        }
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            interfaceC6988n.t(new P(lVar));
        }
    }

    public static final void e(Object obj, Object obj2, Object obj3, p pVar, InterfaceC6988n interfaceC6988n) {
        e eVarP = interfaceC6988n.p();
        boolean zO = interfaceC6988n.O(obj) | interfaceC6988n.O(obj2) | interfaceC6988n.O(obj3);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new C6975h0(eVarP, pVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void f(Object obj, Object obj2, p pVar, InterfaceC6988n interfaceC6988n) {
        e eVarP = interfaceC6988n.p();
        boolean zO = interfaceC6988n.O(obj) | interfaceC6988n.O(obj2);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new C6975h0(eVarP, pVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void g(Object obj, p pVar, InterfaceC6988n interfaceC6988n) {
        e eVarP = interfaceC6988n.p();
        boolean zO = interfaceC6988n.O(obj);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new C6975h0(eVarP, pVar);
            interfaceC6988n.t(objA);
        }
    }

    public static final void h(Object[] objArr, p pVar, InterfaceC6988n interfaceC6988n) {
        e eVarP = interfaceC6988n.p();
        boolean zO = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zO |= interfaceC6988n.O(obj);
        }
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            interfaceC6988n.t(new C6975h0(eVarP, pVar));
        }
    }
}
