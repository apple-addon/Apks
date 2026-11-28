package Ri;

import Ei.g0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C5258b;
import p426uj.AbstractC6333z;
import p503yi.AbstractC6943p;
import p503yi.e0;

/* JADX INFO: renamed from: Ri.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2033l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18401b;

    public /* synthetic */ C2033l(Object obj, int i10) {
        this.f18400a = i10;
        this.f18401b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() throws IllegalAccessException {
        Object obj = this.f18401b;
        switch (this.f18400a) {
            case 0:
                C2035n c2035n = (C2035n) obj;
                ArrayList<Ui.x> typeParameters = c2035n.f18415h.getTypeParameters();
                ArrayList arrayList = new ArrayList(p042bi.p.A(typeParameters, 10));
                for (Ui.x xVar : typeParameters) {
                    g0 g0VarA = c2035n.f18417k.f15908b.a(xVar);
                    if (g0VarA == null) {
                        throw new AssertionError("Parameter " + xVar + " surely belongs to class " + c2035n.f18415h + ", so it must be resolved");
                    }
                    arrayList.add(g0VarA);
                }
                return arrayList;
            case 1:
                p130fj.q qVar = (p130fj.q) obj;
                qVar.getClass();
                p130fj.w wVar = qVar.f58197d;
                wVar.getClass();
                p130fj.w wVar2 = new p130fj.w();
                C5258b c5258bS = D1.c.s(p130fj.w.class.getDeclaredFields());
                while (c5258bS.hasNext()) {
                    Field field = (Field) c5258bS.next();
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj2 = field.get(wVar);
                        p368ri.a aVar = obj2 instanceof p368ri.a ? (p368ri.a) obj2 : null;
                        if (aVar != null) {
                            String name = field.getName();
                            kotlin.jvm.internal.l.f(name, "getName(...)");
                            Gj.w.E(name, "is", false);
                            p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(p130fj.w.class);
                            String name2 = field.getName();
                            StringBuilder sb2 = new StringBuilder("get");
                            String name3 = field.getName();
                            kotlin.jvm.internal.l.f(name3, "getName(...)");
                            if (name3.length() > 0) {
                                char upperCase = Character.toUpperCase(name3.charAt(0));
                                String strSubstring = name3.substring(1);
                                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                                name3 = upperCase + strSubstring;
                            }
                            sb2.append(name3);
                            new kotlin.jvm.internal.x(dVarB, name2, sb2.toString());
                            field.set(wVar2, new p130fj.v(aVar.f75148a, wVar2));
                        }
                    }
                }
                int i10 = p130fj.q.f58196f;
                wVar2.l(p042bi.L.u(wVar2.h(), p042bi.o.t(Bi.s.a.f1537p, Bi.s.a.f1538q)));
                Unit unit = Unit.f62964a;
                wVar2.f58231a = true;
                return new p130fj.q(wVar2);
            case 2:
                p388sj.q qVar2 = (p388sj.q) obj;
                Set<p087dj.f> setN = qVar2.n();
                if (setN == null) {
                    return null;
                }
                return p042bi.L.u(p042bi.L.u(qVar2.m(), qVar2.f75757c.e()), setN);
            default:
                AbstractC6943p abstractC6943p = (AbstractC6943p) obj;
                AbstractC6333z returnType = abstractC6943p.r().getReturnType();
                kotlin.jvm.internal.l.d(returnType);
                return new e0(returnType, new Bi.q(abstractC6943p, 3));
        }
    }
}
