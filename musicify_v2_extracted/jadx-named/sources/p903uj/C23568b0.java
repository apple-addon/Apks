package p903uj;

import bi.C10077p;
import dj.C18163b;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p1001zi.AbstractC25940i;
import p1001zi.C25932a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p122Fd.C1417d;
import p128Fj.C1457f;
import p583cj.AbstractC10370d;
import p659gj.C18791j;
import p738kj.C19955d;
import p803oi.InterfaceC21222a;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import p980yi.AbstractC25437E;
import p980yi.AbstractC25476j;
import p980yi.C25440H;
import p980yi.C25473h0;
import p980yi.C25485n0;
import p980yi.C25489p0;
import vi.InterfaceC23822k;

/* JADX INFO: renamed from: uj.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23568b0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f78792a;

    /* JADX INFO: renamed from: b */
    public final Object f78793b;

    public /* synthetic */ C23568b0(Object obj, int i10) {
        this.f78792a = i10;
        this.f78793b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:1: B:39:0x00e2->B:98:?, LOOP_END, SYNTHETIC] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        GenericDeclaration genericDeclarationM31573x;
        AbstractC25940i<Constructor<?>> abstractC25940iM31591w;
        InterfaceC1168v interfaceC1168v;
        InterfaceC1150k interfaceC1150kMo1223d;
        Member memberMo32297a;
        C1457f.a aVar;
        Object next;
        List<InterfaceC1157n0> list;
        Iterator<T> it;
        Object obj = this.f78793b;
        switch (this.f78792a) {
            case 0:
                return C24724l.m30716c(EnumC24723k.CANNOT_COMPUTE_ERASED_BOUND, ((C23570c0) obj).toString());
            default:
                C18163b c18163b = C25485n0.f87674a;
                C25440H c25440h = (C25440H) obj;
                AbstractC25476j abstractC25476jM31618c = C25485n0.m31618c(c25440h.mo31588r());
                boolean z10 = abstractC25476jM31618c instanceof AbstractC25476j.e;
                AbstractC25437E abstractC25437E = c25440h.f87557g;
                if (z10) {
                    InterfaceC1168v interfaceC1168vMo31588r = c25440h.mo31588r();
                    InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1168vMo31588r.mo1223d();
                    C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
                    if (C18791j.m24948d(interfaceC1150kMo1223d2) && (interfaceC1168vMo31588r instanceof InterfaceC1148j) && ((InterfaceC1148j) interfaceC1168vMo31588r).mo1877a0()) {
                        throw new C25473h0(c25440h.mo31588r().mo1223d() + " cannot have default arguments");
                    }
                    InterfaceC1168v interfaceC1168vMo31588r2 = c25440h.mo31588r();
                    List<InterfaceC1157n0> listMo1855g = interfaceC1168vMo31588r2.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    List<InterfaceC1157n0> list2 = listMo1855g;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        interfaceC1150kMo1223d = interfaceC1168vMo31588r2.mo1223d();
                        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                        if (C18791j.m24950f(interfaceC1150kMo1223d)) {
                            memberMo32297a = c25440h.mo31585n().mo32297a();
                            C19981l.m26522d(memberMo32297a);
                            if (Modifier.isStatic(memberMo32297a.getModifiers())) {
                                aVar = new C1457f.a(C19955d.m26458l(interfaceC1168vMo31588r2));
                                while (true) {
                                    if (aVar.hasNext()) {
                                        next = aVar.next();
                                        List<InterfaceC1157n0> listMo1855g2 = ((InterfaceC1132b) next).mo1855g();
                                        C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
                                        list = listMo1855g2;
                                        if (list instanceof Collection) {
                                        }
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                continue;
                                            } else if (((InterfaceC1157n0) it.next()).mo1908z0()) {
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                if (next instanceof InterfaceC1168v) {
                                    interfaceC1168v = (InterfaceC1168v) next;
                                } else {
                                    interfaceC1168v = null;
                                }
                            } else {
                                interfaceC1168v = null;
                            }
                        } else {
                            interfaceC1168v = null;
                        }
                    } else {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                interfaceC1150kMo1223d = interfaceC1168vMo31588r2.mo1223d();
                                C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                                if (C18791j.m24950f(interfaceC1150kMo1223d)) {
                                    memberMo32297a = c25440h.mo31585n().mo32297a();
                                    C19981l.m26522d(memberMo32297a);
                                    if (Modifier.isStatic(memberMo32297a.getModifiers())) {
                                        aVar = new C1457f.a(C19955d.m26458l(interfaceC1168vMo31588r2));
                                        while (true) {
                                            if (aVar.hasNext()) {
                                                next = aVar.next();
                                                List<InterfaceC1157n0> listMo1855g3 = ((InterfaceC1132b) next).mo1855g();
                                                C19981l.m26524f(listMo1855g3, "getValueParameters(...)");
                                                list = listMo1855g3;
                                                if ((list instanceof Collection) || !list.isEmpty()) {
                                                    it = list.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            continue;
                                                        } else if (((InterfaceC1157n0) it.next()).mo1908z0()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        if (next instanceof InterfaceC1168v) {
                                            interfaceC1168v = (InterfaceC1168v) next;
                                        }
                                    }
                                }
                            } else if (((InterfaceC1157n0) it2.next()).mo1908z0()) {
                            }
                            interfaceC1168v = null;
                        }
                    }
                    if (interfaceC1168v != null) {
                        AbstractC10370d.b bVar = ((AbstractC25476j.e) C25485n0.m31618c(interfaceC1168v)).f87650a;
                        genericDeclarationM31573x = abstractC25437E.m31575k(bVar.f37934a, bVar.f37935b, true);
                    } else {
                        AbstractC10370d.b bVar2 = ((AbstractC25476j.e) abstractC25476jM31618c).f87650a;
                        String str = bVar2.f37934a;
                        Member memberMo32297a2 = c25440h.mo31585n().mo32297a();
                        C19981l.m26522d(memberMo32297a2);
                        genericDeclarationM31573x = abstractC25437E.m31575k(str, bVar2.f37935b, !Modifier.isStatic(memberMo32297a2.getModifiers()));
                    }
                } else if (abstractC25476jM31618c instanceof AbstractC25476j.d) {
                    if (c25440h.m31621t()) {
                        Class<?> clsMo26511g = abstractC25437E.mo26511g();
                        List<InterfaceC23822k> parameters = c25440h.getParameters();
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(parameters, 10));
                        Iterator<T> it3 = parameters.iterator();
                        while (it3.hasNext()) {
                            String name = ((InterfaceC23822k) it3.next()).getName();
                            C19981l.m26522d(name);
                            arrayList.add(name);
                        }
                        return new C25932a(clsMo26511g, arrayList, C25932a.a.CALL_BY_NAME, C25932a.b.KOTLIN);
                    }
                    String desc = ((AbstractC25476j.d) abstractC25476jM31618c).f87648a.f37935b;
                    abstractC25437E.getClass();
                    C19981l.m26525g(desc, "desc");
                    Class<?> clsMo26511g2 = abstractC25437E.mo26511g();
                    ArrayList arrayList2 = new ArrayList();
                    AbstractC25437E.m31571j(arrayList2, abstractC25437E.m31583v(desc, false).f87551a, true);
                    Unit unit = Unit.f64582a;
                    genericDeclarationM31573x = AbstractC25437E.m31573x(clsMo26511g2, arrayList2);
                } else {
                    if (abstractC25476jM31618c instanceof AbstractC25476j.a) {
                        Class<?> clsMo26511g3 = abstractC25437E.mo26511g();
                        List<Method> list3 = ((AbstractC25476j.a) abstractC25476jM31618c).f87645a;
                        List<Method> list4 = list3;
                        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list4, 10));
                        Iterator<T> it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((Method) it4.next()).getName());
                        }
                        return new C25932a(clsMo26511g3, arrayList3, C25932a.a.CALL_BY_NAME, C25932a.b.JAVA, list3);
                    }
                    genericDeclarationM31573x = null;
                }
                if (genericDeclarationM31573x instanceof Constructor) {
                    abstractC25940iM31591w = c25440h.m31590v((Constructor) genericDeclarationM31573x, c25440h.mo31588r(), true);
                } else if (!(genericDeclarationM31573x instanceof Method)) {
                    abstractC25940iM31591w = null;
                } else if (c25440h.mo31588r().getAnnotations().mo2479x(C25489p0.f87684a) != null) {
                    InterfaceC1150k interfaceC1150kMo1223d3 = c25440h.mo31588r().mo1223d();
                    C19981l.m26523e(interfaceC1150kMo1223d3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (((InterfaceC1138e) interfaceC1150kMo1223d3).mo1221Z()) {
                        abstractC25940iM31591w = c25440h.m31591w((Method) genericDeclarationM31573x, c25440h.mo31585n().mo32299c());
                    } else {
                        Method method = (Method) genericDeclarationM31573x;
                        abstractC25940iM31591w = c25440h.mo31589u() ? new AbstractC25940i.g.b(method) : new AbstractC25940i.g.f(method);
                    }
                } else {
                    abstractC25940iM31591w = c25440h.m31591w((Method) genericDeclarationM31573x, c25440h.mo31585n().mo32299c());
                }
                if (abstractC25940iM31591w != null) {
                    return C1417d.m2439d(c25440h.mo31588r(), abstractC25940iM31591w, true);
                }
                return null;
        }
    }
}
