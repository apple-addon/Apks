package Qi;

import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.g0;
import Ei.r;
import Hi.C1216o;
import Hi.e0;
import Ni.B;
import Ni.s;
import Ni.x;
import Ri.C2042v;
import Ri.L;
import Ui.q;
import Ui.v;
import Ui.w;
import Wi.y;
import com.apple.android.music.library3.X0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.p;
import p426uj.AbstractC6333z;
import p426uj.l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15871a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f15872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15873c;

    public b(i iVar, Fi.g gVar) {
        this.f15872b = iVar;
        this.f15873c = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Ri.L, Ri.v] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [Pi.b] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Hi.D, Hi.o, Pi.b] */
    /* JADX WARN: Type inference failed for: r8v20, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p308oi.a
    public final Object invoke() {
        int i10;
        boolean z10;
        Fi.g.a.C0051a c0051a;
        ?? r10;
        String str;
        ?? arrayList;
        ?? r22;
        q qVar;
        Pair pair;
        switch (this.f15871a) {
            case 0:
                i iVar = this.f15872b;
                l.g(iVar, "<this>");
                Fi.g additionalAnnotations = (Fi.g) this.f15873c;
                l.g(additionalAnnotations, "additionalAnnotations");
                return iVar.f15907a.f15889q.b((x) iVar.f15909c.getValue(), additionalAnnotations);
            default:
                ?? r11 = (C2042v) this.f15873c;
                Collection<Ui.k> collectionF = r11.f18434o.f();
                ArrayList arrayList2 = new ArrayList(collectionF.size());
                Iterator<Ui.k> it = collectionF.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    boolean z11 = false;
                    i iVar2 = r11.f18337b;
                    InterfaceC1072e interfaceC1072e = r11.f18433n;
                    if (!zHasNext) {
                        Ui.g gVar = r11.f18434o;
                        boolean zL = gVar.l();
                        Fi.g.a.C0051a c0051a2 = Fi.g.a.f4448a;
                        String str2 = "PROTECTED_AND_PACKAGE";
                        int i11 = 6;
                        i iVar3 = this.f15872b;
                        if (zL) {
                            Pi.b bVarA1 = Pi.b.a1(interfaceC1072e, c0051a2, true, iVar2.f15907a.f15883j.a(gVar));
                            ArrayList<v> arrayListH = gVar.h();
                            ArrayList arrayList3 = new ArrayList(arrayListH.size());
                            Si.a aVarH = X0.h(l0.COMMON, false, null, 6);
                            ArrayList arrayList4 = arrayList3;
                            int i12 = 0;
                            for (v vVar : arrayListH) {
                                AbstractC6333z abstractC6333zD = iVar2.f15910d.d(vVar.getType(), aVarH);
                                c cVar = iVar2.f15907a;
                                p087dj.f name = vVar.getName();
                                Ji.k.a aVarA = cVar.f15883j.a(vVar);
                                ArrayList arrayList5 = arrayList4;
                                Fi.g.a.C0051a c0051a3 = c0051a2;
                                Si.a aVar = aVarH;
                                Pi.b bVar = bVarA1;
                                arrayList5.add(new e0(bVar, null, i12, c0051a3, name, abstractC6333zD, false, false, false, null, aVarA));
                                i12++;
                                z11 = false;
                                i11 = 6;
                                bVarA1 = bVar;
                                arrayList4 = arrayList5;
                                c0051a2 = c0051a3;
                                aVarH = aVar;
                            }
                            c0051a = c0051a2;
                            boolean z12 = z11;
                            ArrayList arrayList6 = arrayList4;
                            z10 = true;
                            C1216o c1216o = bVarA1;
                            i10 = i11;
                            c1216o.U0(z12);
                            r PROTECTED_AND_PACKAGE = interfaceC1072e.getVisibility();
                            l.f(PROTECTED_AND_PACKAGE, "getVisibility(...)");
                            if (PROTECTED_AND_PACKAGE.equals(s.f13534b)) {
                                PROTECTED_AND_PACKAGE = s.f13535c;
                                l.f(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                            }
                            c1216o.Y0(arrayList6, PROTECTED_AND_PACKAGE);
                            c1216o.T0(false);
                            c1216o.V0(interfaceC1072e.m());
                            String strA = y.a(c1216o, 2);
                            if (arrayList2.isEmpty()) {
                                arrayList2.add(c1216o);
                                iVar3.f15907a.f15880g.getClass();
                            } else {
                                Iterator it2 = arrayList2.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        arrayList2.add(c1216o);
                                        iVar3.f15907a.f15880g.getClass();
                                    }
                                } while (!l.c(y.a((InterfaceC1071d) it2.next(), 2), strA));
                            }
                        } else {
                            i10 = 6;
                            z10 = true;
                            c0051a = c0051a2;
                        }
                        iVar3.f15907a.f15895x.g(interfaceC1072e, arrayList2, iVar3);
                        c cVar2 = iVar3.f15907a;
                        boolean zIsEmpty = arrayList2.isEmpty();
                        List listU = arrayList2;
                        if (zIsEmpty) {
                            boolean zJ = gVar.j();
                            gVar.D();
                            if (zJ) {
                                Pi.b bVarA2 = Pi.b.a1(interfaceC1072e, c0051a, z10, iVar2.f15907a.f15883j.a(gVar));
                                if (zJ) {
                                    Collection<q> collectionV = gVar.v();
                                    arrayList = new ArrayList(collectionV.size());
                                    Si.a aVarH2 = X0.h(l0.COMMON, z10, null, i10);
                                    ArrayList arrayList7 = new ArrayList();
                                    ArrayList arrayList8 = new ArrayList();
                                    for (Object obj : collectionV) {
                                        if (l.c(((q) obj).getName(), B.f13454b)) {
                                            arrayList7.add(obj);
                                        } else {
                                            arrayList8.add(obj);
                                        }
                                    }
                                    Pair pair2 = new Pair(arrayList7, arrayList8);
                                    List list = (List) pair2.component1();
                                    List<q> list2 = (List) pair2.component2();
                                    list.size();
                                    q qVar2 = (q) p042bi.v.d0(list);
                                    Si.d dVar = iVar2.f15910d;
                                    if (qVar2 != null) {
                                        w wVarY = qVar2.y();
                                        if (wVarY instanceof Ui.f) {
                                            Ui.f fVar = (Ui.f) wVarY;
                                            pair = new Pair(dVar.c(fVar, aVarH2, true), dVar.d(fVar.u(), aVarH2));
                                        } else {
                                            pair = new Pair(dVar.d(wVarY, aVarH2), null);
                                        }
                                        qVar = qVar2;
                                        Pi.b bVar2 = bVarA2;
                                        str = "getVisibility(...)";
                                        r11.v(arrayList, bVar2, 0, qVar, (AbstractC6333z) pair.component1(), (AbstractC6333z) pair.component2());
                                        r10 = bVar2;
                                    } else {
                                        list2 = list2;
                                        str = "getVisibility(...)";
                                        qVar = qVar2;
                                        r10 = bVarA2;
                                    }
                                    int i13 = qVar != null ? 1 : 0;
                                    int i14 = 0;
                                    for (q qVar3 : list2) {
                                        r11.v(arrayList, r10, i14 + i13, qVar3, dVar.d(qVar3.y(), aVarH2), null);
                                        i14++;
                                    }
                                } else {
                                    r10 = bVarA2;
                                    str2 = "PROTECTED_AND_PACKAGE";
                                    str = "getVisibility(...)";
                                    arrayList = Collections.EMPTY_LIST;
                                }
                                r10.U0(false);
                                r visibility = interfaceC1072e.getVisibility();
                                l.f(visibility, str);
                                if (visibility.equals(s.f13534b)) {
                                    visibility = s.f13535c;
                                    l.f(visibility, str2);
                                }
                                r10.Y0(arrayList, visibility);
                                r10.T0(true);
                                r10.V0(interfaceC1072e.m());
                                iVar2.f15907a.f15880g.getClass();
                                r22 = r10;
                            } else {
                                r22 = 0;
                            }
                            listU = o.u(r22);
                        }
                        return p042bi.v.M0(cVar2.f15890r.c(iVar3, listU));
                    }
                    Ui.k next = it.next();
                    f fVarI = D1.v.i(iVar2, next);
                    c cVar3 = iVar2.f15907a;
                    Pi.b bVarA3 = Pi.b.a1(interfaceC1072e, fVarI, false, cVar3.f15883j.a(next));
                    i iVar4 = new i(cVar3, new j(iVar2, bVarA3, next, interfaceC1072e.n().size()), iVar2.f15909c);
                    L.b bVarU = L.u(iVar4, bVarA3, next.g());
                    List<g0> listN = interfaceC1072e.n();
                    l.f(listN, "getDeclaredTypeParameters(...)");
                    List<g0> list3 = listN;
                    ArrayList typeParameters = next.getTypeParameters();
                    ArrayList arrayList9 = new ArrayList(p.A(typeParameters, 10));
                    Iterator it3 = typeParameters.iterator();
                    while (it3.hasNext()) {
                        g0 g0VarA = iVar4.f15908b.a((Ui.x) it3.next());
                        l.d(g0VarA);
                        arrayList9.add(g0VarA);
                    }
                    bVarA3.Z0(bVarU.f18351a, Ni.L.a(next.getVisibility()), p042bi.v.u0(arrayList9, list3));
                    bVarA3.T0(false);
                    bVarA3.U0(bVarU.f18352b);
                    bVarA3.V0(interfaceC1072e.m());
                    iVar4.f15907a.f15880g.getClass();
                    arrayList2.add(bVarA3);
                }
                break;
        }
    }

    public b(i iVar, C2042v c2042v) {
        this.f15873c = c2042v;
        this.f15872b = iVar;
    }
}
