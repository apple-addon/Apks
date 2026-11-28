package p659gj;

import bi.C10083v;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1105A;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p803oi.InterfaceC21237p;
import p918vj.AbstractC23841e;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: gj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18787f {

    /* JADX INFO: renamed from: a */
    public static final C18787f f60433a = new C18787f();

    /* JADX INFO: renamed from: c */
    public static InterfaceC1133b0 m24911c(InterfaceC1130a interfaceC1130a) {
        while (interfaceC1130a instanceof InterfaceC1132b) {
            InterfaceC1132b interfaceC1132b = (InterfaceC1132b) interfaceC1130a;
            if (interfaceC1132b.getKind() != InterfaceC1132b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1132b.mo1857k();
            C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
            interfaceC1130a = (InterfaceC1132b) C10083v.m14414A0(collectionMo1857k);
            if (interfaceC1130a == null) {
                return null;
            }
        }
        return interfaceC1130a.mo1225h();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24912a(InterfaceC1150k interfaceC1150k, InterfaceC1150k interfaceC1150k2, boolean z10) {
        if ((interfaceC1150k instanceof InterfaceC1138e) && (interfaceC1150k2 instanceof InterfaceC1138e)) {
            return C19981l.m26521c(((InterfaceC1138e) interfaceC1150k).mo1227i(), ((InterfaceC1138e) interfaceC1150k2).mo1227i());
        }
        if ((interfaceC1150k instanceof InterfaceC1143g0) && (interfaceC1150k2 instanceof InterfaceC1143g0)) {
            return m24913b((InterfaceC1143g0) interfaceC1150k, (InterfaceC1143g0) interfaceC1150k2, z10, C18785d.f60429a);
        }
        if (!(interfaceC1150k instanceof InterfaceC1130a) || !(interfaceC1150k2 instanceof InterfaceC1130a)) {
            return ((interfaceC1150k instanceof InterfaceC1113I) && (interfaceC1150k2 instanceof InterfaceC1113I)) ? C19981l.m26521c(((InterfaceC1113I) interfaceC1150k).mo1823c(), ((InterfaceC1113I) interfaceC1150k2).mo1823c()) : C19981l.m26521c(interfaceC1150k, interfaceC1150k2);
        }
        InterfaceC1130a a10 = (InterfaceC1130a) interfaceC1150k;
        InterfaceC1130a b10 = (InterfaceC1130a) interfaceC1150k2;
        AbstractC23843g.a kotlinTypeRefiner = AbstractC23843g.a.f79670a;
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!a10.equals(b10)) {
            if (C19981l.m26521c(a10.getName(), b10.getName()) && ((!(a10 instanceof InterfaceC1105A) || !(b10 instanceof InterfaceC1105A) || ((InterfaceC1105A) a10).mo1226h0() == ((InterfaceC1105A) b10).mo1226h0()) && ((!C19981l.m26521c(a10.mo1223d(), b10.mo1223d()) || (z10 && C19981l.m26521c(m24911c(a10), m24911c(b10)))) && !C18789h.m24939o(a10) && !C18789h.m24939o(b10)))) {
                InterfaceC1150k interfaceC1150kMo1223d = a10.mo1223d();
                InterfaceC1150k interfaceC1150kMo1223d2 = b10.mo1223d();
                if (((interfaceC1150kMo1223d instanceof InterfaceC1132b) || (interfaceC1150kMo1223d2 instanceof InterfaceC1132b)) ? false : m24912a(interfaceC1150kMo1223d, interfaceC1150kMo1223d2, z10)) {
                    C18793l c18793l = new C18793l(new C18786e(a10, b10, z10), kotlinTypeRefiner, AbstractC23841e.a.f79669b);
                    C18793l.c.a aVarM24977b = c18793l.m24972m(a10, b10, null, true).m24977b();
                    C18793l.c.a aVar = C18793l.c.a.OVERRIDABLE;
                    if (aVarM24977b != aVar || c18793l.m24972m(b10, a10, null, true).m24977b() != aVar) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24913b(InterfaceC1143g0 a10, InterfaceC1143g0 b10, boolean z10, InterfaceC21237p<? super InterfaceC1150k, ? super InterfaceC1150k, Boolean> interfaceC21237p) {
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        if (a10.equals(b10)) {
            return true;
        }
        if (C19981l.m26521c(a10.mo1223d(), b10.mo1223d())) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1223d = a10.mo1223d();
        InterfaceC1150k interfaceC1150kMo1223d2 = b10.mo1223d();
        return (((interfaceC1150kMo1223d instanceof InterfaceC1132b) || (interfaceC1150kMo1223d2 instanceof InterfaceC1132b)) ? interfaceC21237p.invoke(interfaceC1150kMo1223d, interfaceC1150kMo1223d2).booleanValue() : m24912a(interfaceC1150kMo1223d, interfaceC1150kMo1223d2, z10)) && a10.getIndex() == b10.getIndex();
    }
}
