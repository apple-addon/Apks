package p980yi;

import ai.C8537n;
import bi.C10077p;
import dj.C18163b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p1001zi.AbstractC25940i;
import p1001zi.C25932a;
import p1001zi.C25943l;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p122Fd.C1417d;
import p583cj.AbstractC10370d;
import p659gj.C18791j;
import p803oi.InterfaceC21222a;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: yi.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25439G implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25440H f87555a;

    public C25439G(C25440H c25440h) {
        this.f87555a = c25440h;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object objM31576m;
        AbstractC25940i<Constructor<?>> abstractC25940iM31591w;
        AbstractC25940i<Constructor<?>> bVar;
        C18163b c18163b = C25485n0.f87674a;
        C25440H c25440h = this.f87555a;
        AbstractC25476j abstractC25476jM31618c = C25485n0.m31618c(c25440h.mo31588r());
        boolean z10 = abstractC25476jM31618c instanceof AbstractC25476j.d;
        AbstractC25437E abstractC25437E = c25440h.f87557g;
        if (z10) {
            if (c25440h.m31621t()) {
                Class<?> clsMo26511g = abstractC25437E.mo26511g();
                List<InterfaceC23822k> parameters = c25440h.getParameters();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((InterfaceC23822k) it.next()).getName();
                    C19981l.m26522d(name);
                    arrayList.add(name);
                }
                return new C25932a(clsMo26511g, arrayList, C25932a.a.POSITIONAL_CALL, C25932a.b.KOTLIN);
            }
            String desc = ((AbstractC25476j.d) abstractC25476jM31618c).f87648a.f37935b;
            abstractC25437E.getClass();
            C19981l.m26525g(desc, "desc");
            objM31576m = AbstractC25437E.m31573x(abstractC25437E.mo26511g(), abstractC25437E.m31583v(desc, false).f87551a);
        } else if (abstractC25476jM31618c instanceof AbstractC25476j.e) {
            InterfaceC1168v interfaceC1168vMo31588r = c25440h.mo31588r();
            InterfaceC1150k interfaceC1150kMo1223d = interfaceC1168vMo31588r.mo1223d();
            C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
            if (C18791j.m24948d(interfaceC1150kMo1223d) && (interfaceC1168vMo31588r instanceof InterfaceC1148j) && ((InterfaceC1148j) interfaceC1168vMo31588r).mo1877a0()) {
                InterfaceC1168v interfaceC1168vMo31588r2 = c25440h.mo31588r();
                String str = ((AbstractC25476j.e) abstractC25476jM31618c).f87650a.f37935b;
                List<InterfaceC1157n0> listMo1855g = c25440h.mo31588r().mo1855g();
                C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                return new C25943l.b(interfaceC1168vMo31588r2, abstractC25437E, str, listMo1855g);
            }
            AbstractC10370d.b bVar2 = ((AbstractC25476j.e) abstractC25476jM31618c).f87650a;
            objM31576m = abstractC25437E.m31576m(bVar2.f37934a, bVar2.f37935b);
        } else if (abstractC25476jM31618c instanceof AbstractC25476j.c) {
            objM31576m = ((AbstractC25476j.c) abstractC25476jM31618c).f87647a;
            C19981l.m26523e(objM31576m, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC25476jM31618c instanceof AbstractC25476j.b)) {
                if (!(abstractC25476jM31618c instanceof AbstractC25476j.a)) {
                    throw new C8537n();
                }
                Class<?> clsMo26511g2 = abstractC25437E.mo26511g();
                List<Method> list = ((AbstractC25476j.a) abstractC25476jM31618c).f87645a;
                List<Method> list2 = list;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new C25932a(clsMo26511g2, arrayList2, C25932a.a.POSITIONAL_CALL, C25932a.b.JAVA, list);
            }
            objM31576m = ((AbstractC25476j.b) abstractC25476jM31618c).f87646a;
            C19981l.m26523e(objM31576m, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objM31576m instanceof Constructor) {
            abstractC25940iM31591w = c25440h.m31590v((Constructor) objM31576m, c25440h.mo31588r(), false);
        } else {
            if (!(objM31576m instanceof Method)) {
                throw new C25473h0("Could not compute caller for function: " + c25440h.mo31588r() + " (member = " + objM31576m + ')');
            }
            Method method = (Method) objM31576m;
            if (Modifier.isStatic(method.getModifiers())) {
                if (c25440h.mo31588r().getAnnotations().mo2479x(C25489p0.f87684a) != null) {
                    bVar = c25440h.mo31589u() ? new AbstractC25940i.g.b(method) : new AbstractC25940i.g.f(method);
                } else {
                    abstractC25940iM31591w = c25440h.m31591w(method, false);
                }
            } else if (c25440h.mo31589u()) {
                bVar = new AbstractC25940i.g.a(method, C1417d.m2438c(c25440h.f87559j, c25440h.mo31588r()));
            } else {
                bVar = new AbstractC25940i.g.e(method);
            }
            abstractC25940iM31591w = bVar;
        }
        return C1417d.m2439d(c25440h.mo31588r(), abstractC25940iM31591w, false);
    }
}
