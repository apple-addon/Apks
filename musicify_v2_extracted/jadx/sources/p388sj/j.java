package p388sj;

import Di.o;
import E1.C1059s;
import Ei.AbstractC1083p;
import Ei.B;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.U;
import Ei.X;
import Ei.Z;
import Ei.a0;
import Ei.b0;
import Ei.e0;
import Ei.g0;
import Ei.l0;
import Fi.g;
import Hi.AbstractC1205d;
import Hi.W;
import Ni.y;
import Ri.C2025d;
import Ri.C2028g;
import Yi.h;
import Yi.q;
import Yi.w;
import com.apple.android.music.library3.C3677b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p087dj.f;
import p288nj.m;
import p348qj.C6249l;
import p348qj.C6251n;
import p348qj.F;
import p348qj.I;
import p348qj.J;
import p348qj.r;
import p408tj.i;
import p426uj.AbstractC6310b;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends AbstractC1205d implements InterfaceC1078k {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final b f75722H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Z<a> f75723L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final c f75724M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final InterfaceC1078k f75725Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p408tj.j<InterfaceC1071d> f75726T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final i<Collection<InterfaceC1071d>> f75727U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p408tj.j<InterfaceC1072e> f75728V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final i<Collection<InterfaceC1072e>> f75729W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p408tj.j<l0<H>> f75730X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final qj.H.a f75731Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final g f75732Z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Yi.b f75733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p021aj.a f75734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f75735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p087dj.b f75736h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final B f75737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC1083p f75738k;
    public final EnumC1073f l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C6251n f75739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final m f75740y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final vj.g f75741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final i<Collection<InterfaceC1078k>> f75742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final i<Collection<AbstractC6333z>> f75743i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ j f75744j;

        public a(j jVar, vj.g kotlinTypeRefiner) {
            l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f75744j = jVar;
            C6251n c6251n = jVar.f75739x;
            Yi.b bVar = jVar.f75733e;
            List<h> list = bVar.f27041Q;
            l.f(list, "getFunctionList(...)");
            List<Yi.m> list2 = bVar.f27042T;
            l.f(list2, "getPropertyList(...)");
            List<q> list3 = bVar.f27043U;
            l.f(list3, "getTypeAliasList(...)");
            List<Integer> list4 = bVar.l;
            l.f(list4, "getNestedClassNameList(...)");
            List<Integer> list5 = list4;
            p021aj.c cVar = jVar.f75739x.f74462b;
            ArrayList arrayList = new ArrayList(p.A(list5, 10));
            Iterator<T> it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(F.b(cVar, ((Number) it.next()).intValue()));
            }
            super(c6251n, list, list2, list3, new g(arrayList, 0));
            this.f75741g = kotlinTypeRefiner;
            p408tj.c cVar2 = this.f75756b.f74461a.f74441a;
            h hVar = new h(this);
            cVar2.getClass();
            this.f75742h = new tj.c.h(cVar2, hVar);
            p408tj.c cVar3 = this.f75756b.f74461a.f74441a;
            C3677b0 c3677b0 = new C3677b0(this, 1);
            cVar3.getClass();
            this.f75743i = new tj.c.h(cVar3, c3677b0);
        }

        @Override // p388sj.q, p288nj.m, p288nj.l
        public final Collection b(f name, Mi.c location) {
            l.g(name, "name");
            l.g(location, "location");
            s(name, location);
            return super.b(name, location);
        }

        @Override // p288nj.m, p288nj.o
        public final Collection<InterfaceC1078k> d(p288nj.d kindFilter, p308oi.l<? super f, Boolean> lVar) {
            l.g(kindFilter, "kindFilter");
            return this.f75742h.invoke();
        }

        @Override // p388sj.q, p288nj.m, p288nj.l
        public final Collection<a0> f(f name, Mi.a location) {
            l.g(name, "name");
            l.g(location, "location");
            s(name, location);
            return super.f(name, location);
        }

        @Override // p388sj.q, p288nj.m, p288nj.o
        public final InterfaceC1075h g(f name, Mi.a location) {
            InterfaceC1072e interfaceC1072eInvoke;
            l.g(name, "name");
            l.g(location, "location");
            s(name, location);
            c cVar = this.f75744j.f75724M;
            return (cVar == null || (interfaceC1072eInvoke = cVar.f75748b.invoke(name)) == null) ? super.g(name, location) : interfaceC1072eInvoke;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r0v3, types: [bi.x] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
        @Override // p388sj.q
        public final void h(ArrayList arrayList, p308oi.l lVar) {
            ?? arrayList2;
            c cVar = this.f75744j.f75724M;
            if (cVar != null) {
                Set<f> setKeySet = cVar.f75747a.keySet();
                arrayList2 = new ArrayList();
                for (f name : setKeySet) {
                    l.g(name, "name");
                    InterfaceC1072e interfaceC1072eInvoke = cVar.f75748b.invoke(name);
                    if (interfaceC1072eInvoke != null) {
                        arrayList2.add(interfaceC1072eInvoke);
                    }
                }
            } else {
                arrayList2 = 0;
            }
            if (arrayList2 == 0) {
                arrayList2 = x.f36258a;
            }
            arrayList.addAll(arrayList2);
        }

        @Override // p388sj.q
        public final void j(f name, ArrayList arrayList) {
            l.g(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<AbstractC6333z> it = this.f75743i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().f(name, Mi.c.FOR_ALREADY_TRACKED));
            }
            C6251n c6251n = this.f75756b;
            arrayList.addAll(c6251n.f74461a.f74453n.d(name, this.f75744j));
            ArrayList arrayList3 = new ArrayList(arrayList);
            c6251n.f74461a.f74456q.a().h(name, arrayList2, arrayList3, this.f75744j, new i(arrayList));
        }

        @Override // p388sj.q
        public final void k(f name, ArrayList arrayList) {
            l.g(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<AbstractC6333z> it = this.f75743i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().b(name, Mi.c.FOR_ALREADY_TRACKED));
            }
            ArrayList arrayList3 = new ArrayList(arrayList);
            this.f75756b.f74461a.f74456q.a().h(name, arrayList2, arrayList3, this.f75744j, new i(arrayList));
        }

        @Override // p388sj.q
        public final p087dj.b l(f name) {
            l.g(name, "name");
            return this.f75744j.f75736h.d(name);
        }

        @Override // p388sj.q
        public final Set<f> n() {
            List<AbstractC6333z> listB = this.f75744j.f75722H.b();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                Set<f> setE = ((AbstractC6333z) it.next()).l().e();
                if (setE == null) {
                    return null;
                }
                s.D(setE, linkedHashSet);
            }
            return linkedHashSet;
        }

        @Override // p388sj.q
        public final Set<f> o() {
            j jVar = this.f75744j;
            List<AbstractC6333z> listB = jVar.f75722H.b();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                s.D(((AbstractC6333z) it.next()).l().a(), linkedHashSet);
            }
            linkedHashSet.addAll(this.f75756b.f74461a.f74453n.c(jVar));
            return linkedHashSet;
        }

        @Override // p388sj.q
        public final Set<f> p() {
            List<AbstractC6333z> listB = this.f75744j.f75722H.b();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                s.D(((AbstractC6333z) it.next()).l().c(), linkedHashSet);
            }
            return linkedHashSet;
        }

        @Override // p388sj.q
        public final boolean r(v vVar) {
            return this.f75756b.f74461a.f74454o.a(this.f75744j, vVar);
        }

        public final void s(f name, Mi.a location) {
            l.g(name, "name");
            l.g(location, "location");
            C1059s.e(this.f75756b.f74461a.f74449i, location, this.f75744j, name);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC6310b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i<List<g0>> f75745c;

        public b() {
            super(j.this.f75739x.f74461a.f74441a);
            p408tj.c cVar = j.this.f75739x.f74461a.f74441a;
            C2025d c2025d = new C2025d(j.this, 1);
            cVar.getClass();
            this.f75745c = new tj.c.h(cVar, c2025d);
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final InterfaceC1075h d() {
            return j.this;
        }

        @Override // p426uj.Y
        public final boolean e() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        @Override // p426uj.AbstractC6314f
        public final Collection<AbstractC6333z> g() {
            String strE;
            p087dj.c cVarA;
            j jVar = j.this;
            Yi.b bVar = jVar.f75733e;
            C6251n c6251n = jVar.f75739x;
            p021aj.g gVar = c6251n.f74464d;
            l.g(bVar, "<this>");
            List<Yi.p> list = bVar.f27062h;
            boolean zIsEmpty = list.isEmpty();
            ?? arrayList = list;
            if (zIsEmpty) {
                arrayList = 0;
            }
            if (arrayList == 0) {
                List<Integer> list2 = bVar.f27065j;
                l.f(list2, "getSupertypeIdList(...)");
                List<Integer> list3 = list2;
                arrayList = new ArrayList(p.A(list3, 10));
                for (Integer num : list3) {
                    l.d(num);
                    arrayList.add(gVar.a(num.intValue()));
                }
            }
            Iterable iterable = (Iterable) arrayList;
            ArrayList arrayList2 = new ArrayList(p.A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(c6251n.f74468h.g((Yi.p) it.next()));
            }
            ArrayList arrayListU0 = v.u0(c6251n.f74461a.f74453n.b(jVar), arrayList2);
            ArrayList<Ei.H.b> arrayList3 = new ArrayList();
            Iterator it2 = arrayListU0.iterator();
            while (it2.hasNext()) {
                InterfaceC1075h interfaceC1075hD = ((AbstractC6333z) it2.next()).n0().d();
                Ei.H.b bVar2 = interfaceC1075hD instanceof Ei.H.b ? (Ei.H.b) interfaceC1075hD : null;
                if (bVar2 != null) {
                    arrayList3.add(bVar2);
                }
            }
            if (!arrayList3.isEmpty()) {
                r rVar = c6251n.f74461a.f74448h;
                ArrayList arrayList4 = new ArrayList(p.A(arrayList3, 10));
                for (Ei.H.b bVar3 : arrayList3) {
                    p087dj.b bVarF = p232kj.d.f(bVar3);
                    if (bVarF == null || (cVarA = bVarF.a()) == null || (strE = cVarA.f56897a.f56900a) == null) {
                        strE = bVar3.getName().e();
                        l.f(strE, "asString(...)");
                    }
                    arrayList4.add(strE);
                }
                rVar.b(jVar, arrayList4);
            }
            return v.M0(arrayListU0);
        }

        @Override // p426uj.Y
        public final List<g0> getParameters() {
            return this.f75745c.invoke();
        }

        @Override // p426uj.AbstractC6314f
        public final e0 k() {
            return e0.a.f3436a;
        }

        @Override // p426uj.AbstractC6310b
        /* JADX INFO: renamed from: p */
        public final InterfaceC1072e d() {
            return j.this;
        }

        public final String toString() {
            String str = j.this.getName().f56905a;
            l.f(str, "toString(...)");
            return str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f75747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p408tj.h<f, InterfaceC1072e> f75748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i<Set<f>> f75749c;

        public c() {
            List<Yi.f> list = j.this.f75733e.f27044V;
            l.f(list, "getEnumEntryList(...)");
            List<Yi.f> list2 = list;
            int iN = G.n(p.A(list2, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN < 16 ? 16 : iN);
            for (Object obj : list2) {
                linkedHashMap.put(F.b(j.this.f75739x.f74462b, ((Yi.f) obj).f27135d), obj);
            }
            this.f75747a = linkedHashMap;
            j jVar = j.this;
            this.f75748b = jVar.f75739x.f74461a.f74441a.f(new k(this, jVar));
            p408tj.c cVar = j.this.f75739x.f74461a.f74441a;
            C2028g c2028g = new C2028g(this, 1);
            cVar.getClass();
            this.f75749c = new tj.c.h(cVar, c2028g);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.l<vj.g, a> {
        @Override // p308oi.l
        public final a invoke(vj.g gVar) {
            vj.g p8 = gVar;
            l.g(p8, "p0");
            return new a((j) this.receiver, p8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C6251n outerContext, Yi.b classProto, p021aj.c nameResolver, p021aj.a metadataVersion, b0 sourceElement) {
        EnumC1073f enumC1073f;
        m qVar;
        super(outerContext.f74461a.f74441a, F.a(nameResolver, classProto.f27056e).f());
        l.g(outerContext, "outerContext");
        l.g(classProto, "classProto");
        l.g(nameResolver, "nameResolver");
        l.g(metadataVersion, "metadataVersion");
        l.g(sourceElement, "sourceElement");
        this.f75733e = classProto;
        this.f75734f = metadataVersion;
        this.f75735g = sourceElement;
        this.f75736h = F.a(nameResolver, classProto.f27056e);
        this.f75737j = I.a((Yi.j) p021aj.b.f29154e.c(classProto.f27054d));
        this.f75738k = J.a((w) p021aj.b.f29153d.c(classProto.f27054d));
        Yi.b.c cVar = (Yi.b.c) p021aj.b.f29155f.c(classProto.f27054d);
        switch (cVar == null ? -1 : I.a.f74402b[cVar.ordinal()]) {
            case 1:
                enumC1073f = EnumC1073f.CLASS;
                break;
            case 2:
                enumC1073f = EnumC1073f.INTERFACE;
                break;
            case 3:
                enumC1073f = EnumC1073f.ENUM_CLASS;
                break;
            case 4:
                enumC1073f = EnumC1073f.ENUM_ENTRY;
                break;
            case 5:
                enumC1073f = EnumC1073f.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                enumC1073f = EnumC1073f.OBJECT;
                break;
            default:
                enumC1073f = EnumC1073f.CLASS;
                break;
        }
        EnumC1073f enumC1073f2 = enumC1073f;
        this.l = enumC1073f2;
        List<Yi.r> list = classProto.f27060g;
        l.f(list, "getTypeParameterList(...)");
        Yi.s sVar = classProto.f27061g0;
        l.f(sVar, "getTypeTable(...)");
        p021aj.g gVar = new p021aj.g(sVar);
        p021aj.h hVar = p021aj.h.f29181b;
        Yi.v vVar = classProto.f27064i0;
        l.f(vVar, "getVersionRequirementTable(...)");
        C6251n c6251nA = outerContext.a(this, list, nameResolver, gVar, aj.h.a.a(vVar), metadataVersion);
        this.f75739x = c6251nA;
        boolean zBooleanValue = p021aj.b.f29161m.c(classProto.f27054d).booleanValue();
        EnumC1073f enumC1073f3 = EnumC1073f.ENUM_CLASS;
        C6249l c6249l = c6251nA.f74461a;
        if (enumC1073f2 == enumC1073f3) {
            qVar = new p288nj.q(c6249l.f74441a, this, zBooleanValue || l.c(c6249l.f74458s.a(), Boolean.TRUE));
        } else {
            qVar = nj.l.b.f66134b;
        }
        this.f75740y = qVar;
        this.f75722H = new b();
        Z.a aVar = Z.f3425e;
        p408tj.c storageManager = c6249l.f74441a;
        vj.g kotlinTypeRefinerForOwnerModule = c6249l.f74456q.b();
        d dVar = new d(1, this, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        aVar.getClass();
        l.g(storageManager, "storageManager");
        l.g(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.f75723L = new Z<>(this, storageManager, dVar, kotlinTypeRefinerForOwnerModule);
        this.f75724M = enumC1073f2 == enumC1073f3 ? new c() : null;
        InterfaceC1078k interfaceC1078k = outerContext.f74463c;
        this.f75725Q = interfaceC1078k;
        p408tj.c cVar2 = c6249l.f74441a;
        int i10 = 1;
        p288nj.r rVar = new p288nj.r(this, i10);
        cVar2.getClass();
        this.f75726T = new tj.c.f(cVar2, rVar);
        o oVar = new o(this, i10);
        cVar2.getClass();
        this.f75727U = new tj.c.h(cVar2, oVar);
        p388sj.d dVar2 = new p388sj.d(this, 0);
        cVar2.getClass();
        this.f75728V = new tj.c.f(cVar2, dVar2);
        y yVar = new y(this, 1);
        cVar2.getClass();
        this.f75729W = new tj.c.h(cVar2, yVar);
        e eVar = new e(this, 0);
        cVar2.getClass();
        this.f75730X = new tj.c.f(cVar2, eVar);
        j jVar = interfaceC1078k instanceof j ? (j) interfaceC1078k : null;
        this.f75731Y = new qj.H.a(classProto, c6251nA.f74462b, c6251nA.f74464d, sourceElement, jVar != null ? jVar.f75731Y : null);
        this.f75732Z = !p021aj.b.f29152c.c(classProto.f27054d).booleanValue() ? g.a.f4448a : new y(cVar2, new f(this, 0));
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return p021aj.b.f29156g.c(this.f75733e.f27054d).booleanValue();
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1071d F() {
        return this.f75726T.invoke();
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return p021aj.b.f29157h.c(this.f75733e.f27054d).booleanValue();
    }

    @Override // Ei.InterfaceC1072e
    public final l0<H> T() {
        return this.f75730X.invoke();
    }

    public final a U() {
        return (a) this.f75723L.a(this.f75739x.f74461a.f74456q.b());
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final List<X> Y() {
        C6251n c6251n = this.f75739x;
        p021aj.g gVar = c6251n.f74464d;
        Yi.b bVar = this.f75733e;
        l.g(bVar, "<this>");
        List<Yi.p> list = bVar.f27070y;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = bVar.f27038H;
            l.f(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(p.A(list3, 10));
            for (Integer num : list3) {
                l.d(num);
                arrayList.add(gVar.a(num.intValue()));
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(p.A(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(new W(H0(), new p309oj.a(this, c6251n.f74468h.g((Yi.p) it.next()), null), g.a.f4448a));
        }
        return arrayList2;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
        return p021aj.b.f29155f.c(this.f75733e.f27054d) == Yi.b.c.COMPANION_OBJECT;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
        return p021aj.b.l.c(this.f75733e.f27054d).booleanValue();
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return this.f75725Q;
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1071d> f() {
        return this.f75727U.invoke();
    }

    @Override // Fi.a
    public final g getAnnotations() {
        return this.f75732Z;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        return this.l;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        return this.f75738k;
    }

    @Override // Ei.InterfaceC1081n
    public final b0 h() {
        return this.f75735g;
    }

    @Override // Ei.A
    public final boolean h0() {
        return p021aj.b.f29159j.c(this.f75733e.f27054d).booleanValue();
    }

    @Override // Ei.InterfaceC1075h
    public final Y i() {
        return this.f75722H;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return p021aj.b.f29158i.c(this.f75733e.f27054d).booleanValue();
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
        if (!p021aj.b.f29160k.c(this.f75733e.f27054d).booleanValue()) {
            return false;
        }
        p021aj.a aVar = this.f75734f;
        int i10 = aVar.f29132b;
        if (i10 >= 1) {
            if (i10 > 1) {
                return false;
            }
            int i11 = aVar.f29133c;
            if (i11 >= 4 && (i11 > 4 || aVar.f29134d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
        return this.f75740y;
    }

    @Override // Ei.InterfaceC1072e
    public final InterfaceC1072e k0() {
        return this.f75728V.invoke();
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<g0> n() {
        return this.f75739x.f74468h.b();
    }

    public final H n0(f fVar) {
        Iterator it = U().b(fVar, Mi.c.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((U) next).O() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        U u9 = (U) obj;
        return (H) (u9 != null ? u9.getType() : null);
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final B p() {
        return this.f75737j;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return p021aj.b.f29160k.c(this.f75733e.f27054d).booleanValue() && this.f75734f.a(1, 4, 2);
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f75723L.a(kotlinTypeRefiner);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(h0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // Ei.InterfaceC1072e
    public final Collection<InterfaceC1072e> z() {
        return this.f75729W.invoke();
    }
}
