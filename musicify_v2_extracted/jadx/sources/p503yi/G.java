package p503yi;

import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.n0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.p;
import p065cj.d;
import p087dj.b;
import p151gj.j;
import p308oi.a;
import p445vi.k;
import p523zi.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f85654a;

    public G(H h3) {
        this.f85654a = h3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object objM;
        i<Constructor<?>> iVarW;
        i<Constructor<?>> bVar;
        b bVar2 = n0.f85771a;
        H h3 = this.f85654a;
        AbstractC6937j abstractC6937jC = n0.c(h3.r());
        boolean z10 = abstractC6937jC instanceof AbstractC6937j.d;
        E e10 = h3.f85656g;
        if (z10) {
            if (h3.t()) {
                Class<?> clsG = e10.g();
                List<k> parameters = h3.getParameters();
                ArrayList arrayList = new ArrayList(p.A(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((k) it.next()).getName();
                    l.d(name);
                    arrayList.add(name);
                }
                return new p523zi.a(clsG, arrayList, p523zi.a.EnumC0925a.POSITIONAL_CALL, zi.a.b.KOTLIN);
            }
            String desc = ((AbstractC6937j.d) abstractC6937jC).f85745a.f37352b;
            e10.getClass();
            l.g(desc, "desc");
            objM = E.x(e10.g(), e10.v(desc, false).f85650a);
        } else if (abstractC6937jC instanceof AbstractC6937j.e) {
            InterfaceC1088v interfaceC1088vR = h3.r();
            InterfaceC1078k interfaceC1078kD = interfaceC1088vR.d();
            l.f(interfaceC1078kD, "getContainingDeclaration(...)");
            if (j.d(interfaceC1078kD) && (interfaceC1088vR instanceof InterfaceC1077j) && ((InterfaceC1077j) interfaceC1088vR).a0()) {
                InterfaceC1088v interfaceC1088vR2 = h3.r();
                String str = ((AbstractC6937j.e) abstractC6937jC).f85747a.f37352b;
                List<n0> listG = h3.r().g();
                l.f(listG, "getValueParameters(...)");
                return new zi.l.b(interfaceC1088vR2, e10, str, listG);
            }
            d.b bVar3 = ((AbstractC6937j.e) abstractC6937jC).f85747a;
            objM = e10.m(bVar3.f37351a, bVar3.f37352b);
        } else if (abstractC6937jC instanceof AbstractC6937j.c) {
            objM = ((AbstractC6937j.c) abstractC6937jC).f85744a;
            l.e(objM, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC6937jC instanceof AbstractC6937j.b)) {
                if (!(abstractC6937jC instanceof AbstractC6937j.a)) {
                    throw new n();
                }
                Class<?> clsG2 = e10.g();
                List<Method> list = ((AbstractC6937j.a) abstractC6937jC).f85742a;
                List<Method> list2 = list;
                ArrayList arrayList2 = new ArrayList(p.A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new p523zi.a(clsG2, arrayList2, p523zi.a.EnumC0925a.POSITIONAL_CALL, zi.a.b.JAVA, list);
            }
            objM = ((AbstractC6937j.b) abstractC6937jC).f85743a;
            l.e(objM, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objM instanceof Constructor) {
            iVarW = h3.v((Constructor) objM, h3.r(), false);
        } else {
            if (!(objM instanceof Method)) {
                throw new h0("Could not compute caller for function: " + h3.r() + " (member = " + objM + ')');
            }
            Method method = (Method) objM;
            if (Modifier.isStatic(method.getModifiers())) {
                if (h3.r().getAnnotations().x(p0.f85781a) != null) {
                    bVar = h3.u() ? new i.g.b(method) : new i.g.f(method);
                } else {
                    iVarW = h3.w(method, false);
                }
            } else if (h3.u()) {
                bVar = new i.g.a(method, Fd.d.c(h3.f85658j, h3.r()));
            } else {
                bVar = new i.g.e(method);
            }
            iVarW = bVar;
        }
        return Fd.d.d(h3.r(), iVarW, false);
    }
}
