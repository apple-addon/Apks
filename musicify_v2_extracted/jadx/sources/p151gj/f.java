package p151gj;

import Ei.A;
import Ei.I;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.b0;
import Ei.g0;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p042bi.v;
import p308oi.p;
import vj.e;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f58873a = new f();

    public static b0 c(InterfaceC1068a interfaceC1068a) {
        while (interfaceC1068a instanceof InterfaceC1069b) {
            InterfaceC1069b interfaceC1069b = (InterfaceC1069b) interfaceC1068a;
            if (interfaceC1069b.getKind() != InterfaceC1069b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends InterfaceC1069b> collectionK = interfaceC1069b.k();
            l.f(collectionK, "getOverriddenDescriptors(...)");
            interfaceC1068a = (InterfaceC1069b) v.A0(collectionK);
            if (interfaceC1068a == null) {
                return null;
            }
        }
        return interfaceC1068a.h();
    }

    public final boolean a(InterfaceC1078k interfaceC1078k, InterfaceC1078k interfaceC1078k2, boolean z10) {
        if ((interfaceC1078k instanceof InterfaceC1072e) && (interfaceC1078k2 instanceof InterfaceC1072e)) {
            return l.c(((InterfaceC1072e) interfaceC1078k).i(), ((InterfaceC1072e) interfaceC1078k2).i());
        }
        if ((interfaceC1078k instanceof g0) && (interfaceC1078k2 instanceof g0)) {
            return b((g0) interfaceC1078k, (g0) interfaceC1078k2, z10, d.f58869a);
        }
        if (!(interfaceC1078k instanceof InterfaceC1068a) || !(interfaceC1078k2 instanceof InterfaceC1068a)) {
            return ((interfaceC1078k instanceof I) && (interfaceC1078k2 instanceof I)) ? l.c(((I) interfaceC1078k).c(), ((I) interfaceC1078k2).c()) : l.c(interfaceC1078k, interfaceC1078k2);
        }
        InterfaceC1068a a10 = (InterfaceC1068a) interfaceC1078k;
        InterfaceC1068a b10 = (InterfaceC1068a) interfaceC1078k2;
        g.a kotlinTypeRefiner = g.a.f77905a;
        l.g(a10, "a");
        l.g(b10, "b");
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!a10.equals(b10)) {
            if (l.c(a10.getName(), b10.getName()) && ((!(a10 instanceof A) || !(b10 instanceof A) || ((A) a10).h0() == ((A) b10).h0()) && ((!l.c(a10.d(), b10.d()) || (z10 && l.c(c(a10), c(b10)))) && !h.o(a10) && !h.o(b10)))) {
                InterfaceC1078k interfaceC1078kD = a10.d();
                InterfaceC1078k interfaceC1078kD2 = b10.d();
                if (((interfaceC1078kD instanceof InterfaceC1069b) || (interfaceC1078kD2 instanceof InterfaceC1069b)) ? false : a(interfaceC1078kD, interfaceC1078kD2, z10)) {
                    l lVar = new l(new e(a10, b10, z10), kotlinTypeRefiner, e.a.f77904b);
                    l.c.a aVarB = lVar.m(a10, b10, null, true).b();
                    l.c.a aVar = l.c.a.OVERRIDABLE;
                    if (aVarB != aVar || lVar.m(b10, a10, null, true).b() != aVar) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean b(g0 a10, g0 b10, boolean z10, p<? super InterfaceC1078k, ? super InterfaceC1078k, Boolean> pVar) {
        l.g(a10, "a");
        l.g(b10, "b");
        if (a10.equals(b10)) {
            return true;
        }
        if (l.c(a10.d(), b10.d())) {
            return false;
        }
        InterfaceC1078k interfaceC1078kD = a10.d();
        InterfaceC1078k interfaceC1078kD2 = b10.d();
        return (((interfaceC1078kD instanceof InterfaceC1069b) || (interfaceC1078kD2 instanceof InterfaceC1069b)) ? pVar.invoke(interfaceC1078kD, interfaceC1078kD2).booleanValue() : a(interfaceC1078kD, interfaceC1078kD2, z10)) && a10.getIndex() == b10.getIndex();
    }
}
