package p426uj;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.n0;
import Fj.f;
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
import p042bi.p;
import p087dj.b;
import p151gj.j;
import p232kj.d;
import p308oi.a;
import p503yi.AbstractC6937j;
import p503yi.E;
import p503yi.H;
import p503yi.h0;
import p503yi.p0;
import p523zi.i;
import wj.k;
import wj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f77037b;

    public /* synthetic */ b0(Object obj, int i10) {
        this.f77036a = i10;
        this.f77037b = obj;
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
    @Override // p308oi.a
    public final Object invoke() {
        GenericDeclaration genericDeclarationX;
        i<Constructor<?>> iVarW;
        InterfaceC1088v interfaceC1088v;
        InterfaceC1078k interfaceC1078kD;
        Member memberA;
        f.a aVar;
        Object next;
        List<n0> list;
        Iterator<T> it;
        Object obj = this.f77037b;
        switch (this.f77036a) {
            case 0:
                return l.c(k.CANNOT_COMPUTE_ERASED_BOUND, ((c0) obj).toString());
            default:
                b bVar = p503yi.n0.f85771a;
                H h3 = (H) obj;
                AbstractC6937j abstractC6937jC = p503yi.n0.c(h3.r());
                boolean z10 = abstractC6937jC instanceof AbstractC6937j.e;
                E e10 = h3.f85656g;
                if (z10) {
                    InterfaceC1088v interfaceC1088vR = h3.r();
                    InterfaceC1078k interfaceC1078kD2 = interfaceC1088vR.d();
                    kotlin.jvm.internal.l.f(interfaceC1078kD2, "getContainingDeclaration(...)");
                    if (j.d(interfaceC1078kD2) && (interfaceC1088vR instanceof InterfaceC1077j) && ((InterfaceC1077j) interfaceC1088vR).a0()) {
                        throw new h0(h3.r().d() + " cannot have default arguments");
                    }
                    InterfaceC1088v interfaceC1088vR2 = h3.r();
                    List<n0> listG = interfaceC1088vR2.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    List<n0> list2 = listG;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        interfaceC1078kD = interfaceC1088vR2.d();
                        kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                        if (j.f(interfaceC1078kD)) {
                            memberA = h3.n().a();
                            kotlin.jvm.internal.l.d(memberA);
                            if (Modifier.isStatic(memberA.getModifiers())) {
                                aVar = new f.a(d.l(interfaceC1088vR2));
                                while (true) {
                                    if (aVar.hasNext()) {
                                        next = aVar.next();
                                        List<n0> listG2 = ((InterfaceC1069b) next).g();
                                        kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
                                        list = listG2;
                                        if (list instanceof Collection) {
                                        }
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                continue;
                                            } else if (((n0) it.next()).z0()) {
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                if (next instanceof InterfaceC1088v) {
                                    interfaceC1088v = (InterfaceC1088v) next;
                                } else {
                                    interfaceC1088v = null;
                                }
                            } else {
                                interfaceC1088v = null;
                            }
                        } else {
                            interfaceC1088v = null;
                        }
                    } else {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                interfaceC1078kD = interfaceC1088vR2.d();
                                kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                                if (j.f(interfaceC1078kD)) {
                                    memberA = h3.n().a();
                                    kotlin.jvm.internal.l.d(memberA);
                                    if (Modifier.isStatic(memberA.getModifiers())) {
                                        aVar = new f.a(d.l(interfaceC1088vR2));
                                        while (true) {
                                            if (aVar.hasNext()) {
                                                next = aVar.next();
                                                List<n0> listG3 = ((InterfaceC1069b) next).g();
                                                kotlin.jvm.internal.l.f(listG3, "getValueParameters(...)");
                                                list = listG3;
                                                if ((list instanceof Collection) || !list.isEmpty()) {
                                                    it = list.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            continue;
                                                        } else if (((n0) it.next()).z0()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        if (next instanceof InterfaceC1088v) {
                                            interfaceC1088v = (InterfaceC1088v) next;
                                        }
                                    }
                                }
                            } else if (((n0) it2.next()).z0()) {
                            }
                            interfaceC1088v = null;
                        }
                    }
                    if (interfaceC1088v != null) {
                        cj.d.b bVar2 = ((AbstractC6937j.e) p503yi.n0.c(interfaceC1088v)).f85747a;
                        genericDeclarationX = e10.k(bVar2.f37351a, bVar2.f37352b, true);
                    } else {
                        cj.d.b bVar3 = ((AbstractC6937j.e) abstractC6937jC).f85747a;
                        String str = bVar3.f37351a;
                        Member memberA2 = h3.n().a();
                        kotlin.jvm.internal.l.d(memberA2);
                        genericDeclarationX = e10.k(str, bVar3.f37352b, !Modifier.isStatic(memberA2.getModifiers()));
                    }
                } else if (abstractC6937jC instanceof AbstractC6937j.d) {
                    if (h3.t()) {
                        Class<?> clsG = e10.g();
                        List<p445vi.k> parameters = h3.getParameters();
                        ArrayList arrayList = new ArrayList(p.A(parameters, 10));
                        Iterator<T> it3 = parameters.iterator();
                        while (it3.hasNext()) {
                            String name = ((p445vi.k) it3.next()).getName();
                            kotlin.jvm.internal.l.d(name);
                            arrayList.add(name);
                        }
                        return new p523zi.a(clsG, arrayList, p523zi.a.EnumC0925a.CALL_BY_NAME, zi.a.b.KOTLIN);
                    }
                    String desc = ((AbstractC6937j.d) abstractC6937jC).f85745a.f37352b;
                    e10.getClass();
                    kotlin.jvm.internal.l.g(desc, "desc");
                    Class<?> clsG2 = e10.g();
                    ArrayList arrayList2 = new ArrayList();
                    E.j(arrayList2, e10.v(desc, false).f85650a, true);
                    Unit unit = Unit.f62964a;
                    genericDeclarationX = E.x(clsG2, arrayList2);
                } else {
                    if (abstractC6937jC instanceof AbstractC6937j.a) {
                        Class<?> clsG3 = e10.g();
                        List<Method> list3 = ((AbstractC6937j.a) abstractC6937jC).f85742a;
                        List<Method> list4 = list3;
                        ArrayList arrayList3 = new ArrayList(p.A(list4, 10));
                        Iterator<T> it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((Method) it4.next()).getName());
                        }
                        return new p523zi.a(clsG3, arrayList3, p523zi.a.EnumC0925a.CALL_BY_NAME, zi.a.b.JAVA, list3);
                    }
                    genericDeclarationX = null;
                }
                if (genericDeclarationX instanceof Constructor) {
                    iVarW = h3.v((Constructor) genericDeclarationX, h3.r(), true);
                } else if (!(genericDeclarationX instanceof Method)) {
                    iVarW = null;
                } else if (h3.r().getAnnotations().x(p0.f85781a) != null) {
                    InterfaceC1078k interfaceC1078kD3 = h3.r().d();
                    kotlin.jvm.internal.l.e(interfaceC1078kD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (((InterfaceC1072e) interfaceC1078kD3).Z()) {
                        iVarW = h3.w((Method) genericDeclarationX, h3.n().c());
                    } else {
                        Method method = (Method) genericDeclarationX;
                        iVarW = h3.u() ? new i.g.b(method) : new i.g.f(method);
                    }
                } else {
                    iVarW = h3.w((Method) genericDeclarationX, h3.n().c());
                }
                if (iVarW != null) {
                    return Fd.d.d(h3.r(), iVarW, true);
                }
                return null;
        }
    }
}
