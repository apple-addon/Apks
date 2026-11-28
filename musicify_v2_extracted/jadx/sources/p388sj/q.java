package p388sj;

import D1.v;
import Ei.InterfaceC1075h;
import Ei.U;
import Ei.a0;
import Ei.f0;
import Mi.c;
import Ri.C2033l;
import Ri.C2036o;
import Vi.C2622t;
import Vi.C2623u;
import com.apple.android.music.library3.C3705p0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p042bi.s;
import p087dj.f;
import p109ej.e;
import p109ej.p;
import p151gj.k;
import p288nj.d;
import p288nj.m;
import p348qj.C6249l;
import p348qj.C6251n;
import p348qj.F;
import p408tj.g;
import p408tj.h;
import p408tj.i;
import p408tj.j;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f75755f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6251n f75756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f75758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f75759e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Set<f> a();

        Collection b(f fVar, c cVar);

        Set<f> c();

        f0 d(f fVar);

        Set<f> e();

        Collection f(f fVar, c cVar);

        void g(ArrayList arrayList, d dVar, p308oi.l lVar, c cVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ l<Object>[] f75760j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f75761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinkedHashMap f75762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f75763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g<f, Collection<a0>> f75764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g<f, Collection<U>> f75765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final h<f, f0> f75766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final i f75767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final i f75768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ q f75769i;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p109ej.b f75770a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ByteArrayInputStream f75771b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q f75772c;

            public a(p109ej.b bVar, ByteArrayInputStream byteArrayInputStream, q qVar) {
                this.f75770a = bVar;
                this.f75771b = byteArrayInputStream;
                this.f75772c = qVar;
            }

            @Override // p308oi.a
            public final Object invoke() {
                p109ej.f fVar = this.f75772c.f75756b.f74461a.f74455p;
                return this.f75770a.c(this.f75771b, fVar);
            }
        }

        static {
            x xVar = new x(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
            H h3 = G.f62970a;
            f75760j = new l[]{h3.g(xVar), H4.a.c(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, h3)};
        }

        public b(q qVar, List<Yi.h> functionList, List<Yi.m> propertyList, List<Yi.q> typeAliasList) {
            kotlin.jvm.internal.l.g(functionList, "functionList");
            kotlin.jvm.internal.l.g(propertyList, "propertyList");
            kotlin.jvm.internal.l.g(typeAliasList, "typeAliasList");
            this.f75769i = qVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                f fVarB = F.b(qVar.f75756b.f74462b, ((Yi.h) ((p) obj)).f27173f);
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f75761a = h(linkedHashMap);
            q qVar2 = this.f75769i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                f fVarB2 = F.b(qVar2.f75756b.f74462b, ((Yi.m) ((p) obj2)).f27237f);
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f75762b = h(linkedHashMap2);
            this.f75769i.f75756b.f74461a.f74443c.getClass();
            q qVar3 = this.f75769i;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj3 : typeAliasList) {
                f fVarB3 = F.b(qVar3.f75756b.f74462b, ((Yi.q) ((p) obj3)).f27339e);
                Object arrayList3 = linkedHashMap3.get(fVarB3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap3.put(fVarB3, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
            this.f75763c = h(linkedHashMap3);
            this.f75764d = this.f75769i.f75756b.f74461a.f74441a.e(new C2622t(this, 1));
            this.f75765e = this.f75769i.f75756b.f74461a.f74441a.e(new C2623u(this, 2));
            this.f75766f = this.f75769i.f75756b.f74461a.f74441a.f(new r(this, 0));
            q qVar4 = this.f75769i;
            p408tj.c cVar = qVar4.f75756b.f74461a.f74441a;
            C2036o c2036o = new C2036o(this, qVar4, 1);
            cVar.getClass();
            this.f75767g = new tj.c.h(cVar, c2036o);
            q qVar5 = this.f75769i;
            p408tj.c cVar2 = qVar5.f75756b.f74461a.f74441a;
            s sVar = new s(this, qVar5);
            cVar2.getClass();
            this.f75768h = new tj.c.h(cVar2, sVar);
        }

        public static LinkedHashMap h(LinkedHashMap linkedHashMap) throws IOException {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable<p109ej.a> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                for (p109ej.a aVar : iterable) {
                    int serializedSize = aVar.getSerializedSize();
                    int iF = e.f(serializedSize) + serializedSize;
                    if (iF > 4096) {
                        iF = 4096;
                    }
                    e eVarJ = e.j(byteArrayOutputStream, iF);
                    eVarJ.v(serializedSize);
                    aVar.a(eVarJ);
                    eVarJ.i();
                    arrayList.add(Unit.f62964a);
                }
                linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap2;
        }

        @Override // sj.q.a
        public final Set<f> a() {
            return (Set) v.f(this.f75767g, f75760j[0]);
        }

        @Override // sj.q.a
        public final Collection b(f name, c location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            return !c().contains(name) ? p042bi.x.f36258a : (Collection) ((tj.c.k) this.f75765e).invoke(name);
        }

        @Override // sj.q.a
        public final Set<f> c() {
            return (Set) v.f(this.f75768h, f75760j[1]);
        }

        @Override // sj.q.a
        public final f0 d(f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f75766f.invoke(name);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
        @Override // sj.q.a
        public final Set<f> e() {
            return this.f75763c.keySet();
        }

        @Override // sj.q.a
        public final Collection f(f name, c location) {
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(location, "location");
            return !a().contains(name) ? p042bi.x.f36258a : (Collection) ((tj.c.k) this.f75764d).invoke(name);
        }

        @Override // sj.q.a
        public final void g(ArrayList arrayList, d kindFilter, p308oi.l lVar, c location) {
            kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
            kotlin.jvm.internal.l.g(location, "location");
            boolean zA = kindFilter.a(d.f66107j);
            k kVar = k.f58875a;
            if (zA) {
                Set<f> setC = c();
                ArrayList arrayList2 = new ArrayList();
                for (f fVar : setC) {
                    if (((Boolean) lVar.invoke(fVar)).booleanValue()) {
                        arrayList2.addAll(b(fVar, location));
                    }
                }
                s.P(arrayList2, kVar);
                arrayList.addAll(arrayList2);
            }
            if (kindFilter.a(d.f66106i)) {
                Set<f> setA = a();
                ArrayList arrayList3 = new ArrayList();
                for (f fVar2 : setA) {
                    if (((Boolean) lVar.invoke(fVar2)).booleanValue()) {
                        arrayList3.addAll(f(fVar2, location));
                    }
                }
                s.P(arrayList3, kVar);
                arrayList.addAll(arrayList3);
            }
        }
    }

    static {
        x xVar = new x(q.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        H h3 = G.f62970a;
        f75755f = new l[]{h3.g(xVar), H4.a.c(q.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, h3)};
    }

    public q(C6251n c10, List<Yi.h> functionList, List<Yi.m> propertyList, List<Yi.q> typeAliasList, p308oi.a<? extends Collection<f>> aVar) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(functionList, "functionList");
        kotlin.jvm.internal.l.g(propertyList, "propertyList");
        kotlin.jvm.internal.l.g(typeAliasList, "typeAliasList");
        this.f75756b = c10;
        C6249l c6249l = c10.f74461a;
        c6249l.f74443c.getClass();
        this.f75757c = new b(this, functionList, propertyList, typeAliasList);
        p408tj.c cVar = c6249l.f74441a;
        C3705p0 c3705p0 = new C3705p0(aVar, 1);
        cVar.getClass();
        this.f75758d = new tj.c.h(cVar, c3705p0);
        C2033l c2033l = new C2033l(this, 2);
        cVar.getClass();
        this.f75759e = new tj.c.f(cVar, c2033l);
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> a() {
        return this.f75757c.a();
    }

    @Override // p288nj.m, p288nj.l
    public Collection b(f name, c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return this.f75757c.b(name, location);
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> c() {
        return this.f75757c.c();
    }

    @Override // p288nj.m, p288nj.l
    public final Set<f> e() {
        l<Object> p8 = f75755f[1];
        j jVar = this.f75759e;
        kotlin.jvm.internal.l.g(jVar, "<this>");
        kotlin.jvm.internal.l.g(p8, "p");
        return (Set) jVar.invoke();
    }

    @Override // p288nj.m, p288nj.l
    public Collection<a0> f(f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return this.f75757c.f(name, (c) location);
    }

    @Override // p288nj.m, p288nj.o
    public InterfaceC1075h g(f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        if (q(name)) {
            return this.f75756b.f74461a.b(l(name));
        }
        a aVar = this.f75757c;
        if (aVar.e().contains(name)) {
            return aVar.d(name);
        }
        return null;
    }

    public abstract void h(ArrayList arrayList, p308oi.l lVar);

    public final Collection i(d kindFilter, p308oi.l lVar, c location) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(d.f66103f)) {
            h(arrayList, lVar);
        }
        a aVar = this.f75757c;
        aVar.g(arrayList, kindFilter, lVar, location);
        if (kindFilter.a(d.l)) {
            for (f fVar : m()) {
                if (((Boolean) lVar.invoke(fVar)).booleanValue()) {
                    B3.h.e(arrayList, this.f75756b.f74461a.b(l(fVar)));
                }
            }
        }
        if (kindFilter.a(d.f66104g)) {
            for (f fVar2 : aVar.e()) {
                if (((Boolean) lVar.invoke(fVar2)).booleanValue()) {
                    B3.h.e(arrayList, aVar.d(fVar2));
                }
            }
        }
        return B3.h.h(arrayList);
    }

    public void j(f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
    }

    public void k(f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
    }

    public abstract p087dj.b l(f fVar);

    public final Set<f> m() {
        return (Set) v.f(this.f75758d, f75755f[0]);
    }

    public abstract Set<f> n();

    public abstract Set<f> o();

    public abstract Set<f> p();

    public boolean q(f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return m().contains(name);
    }

    public boolean r(v vVar) {
        return true;
    }
}
