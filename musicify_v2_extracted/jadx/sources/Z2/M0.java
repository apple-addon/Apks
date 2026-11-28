package Z2;

import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p135g3.r, X2.s.b, p135g3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27663a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.r] */
        @Override // p308oi.p
        public final p135g3.r invoke(p135g3.r rVar, X2.s.b bVar) {
            X2.s.b bVar2 = bVar;
            return bVar2 instanceof p135g3.r ? bVar2 : rVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p135g3.E, X2.s.b, p135g3.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27664a = new b();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.E] */
        @Override // p308oi.p
        public final p135g3.E invoke(p135g3.E e10, X2.s.b bVar) {
            X2.s.b bVar2 = bVar;
            return bVar2 instanceof p135g3.E ? bVar2 : e10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p135g3.r, X2.s.b, p135g3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f27665a = new c();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.r] */
        @Override // p308oi.p
        public final p135g3.r invoke(p135g3.r rVar, X2.s.b bVar) {
            X2.s.b bVar2 = bVar;
            return bVar2 instanceof p135g3.r ? bVar2 : rVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p135g3.E, X2.s.b, p135g3.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f27666a = new d();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.E] */
        @Override // p308oi.p
        public final p135g3.E invoke(p135g3.E e10, X2.s.b bVar) {
            X2.s.b bVar2 = bVar;
            return bVar2 instanceof p135g3.E ? bVar2 : e10;
        }
    }

    public static final X2.s a(ArrayList arrayList) {
        X2.s sVarD;
        X2.s.a aVar = X2.s.a.f25535a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            X2.s sVar = (X2.s) it.next();
            if (sVar != null && (sVarD = aVar.d(sVar)) != null) {
                aVar = sVarD;
            }
        }
        return aVar;
    }

    public static final boolean b(X2.k kVar) {
        if ((kVar instanceof T) || (kVar instanceof Q) || (kVar instanceof M)) {
            return true;
        }
        return (kVar instanceof X2.l) && Build.VERSION.SDK_INT >= 31;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    public static void c(a1 a1Var) {
        boolean zIsEmpty = a1Var.f25531c.isEmpty();
        ArrayList<X2.k> arrayList = a1Var.f25531c;
        if (!zIsEmpty) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!(((X2.k) it.next()) instanceof S)) {
                            if (arrayList.size() != 1) {
                                p135g3.n nVar = new p135g3.n();
                                p042bi.s.D(arrayList, nVar.f25531c);
                                arrayList.clear();
                                arrayList.add(nVar);
                            }
                        }
                    }
                }
            }
            for (X2.k kVar : arrayList) {
                kotlin.jvm.internal.l.e(kVar, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                ArrayList arrayList2 = ((S) kVar).f25531c;
                if (arrayList2.size() != 1) {
                    p135g3.n nVar2 = new p135g3.n();
                    p042bi.s.D(arrayList2, nVar2.f25531c);
                    arrayList2.clear();
                    arrayList2.add(nVar2);
                }
            }
        } else if (arrayList.size() != 1) {
            p135g3.n nVar3 = new p135g3.n();
            p042bi.s.D(arrayList, nVar3.f25531c);
            arrayList.clear();
            arrayList.add(nVar3);
        }
        d(a1Var);
        e(a1Var, new Sa.T(3));
    }

    public static final void d(X2.p pVar) {
        p254m3.b bVar;
        p254m3.b bVar2;
        for (X2.k kVar : pVar.f25531c) {
            if (kVar instanceof X2.p) {
                d((X2.p) kVar);
            }
        }
        p135g3.r rVar = (p135g3.r) pVar.a().b(null, a.f27663a);
        if (rVar == null || (bVar = rVar.f58581a) == null) {
            bVar = m3.b.e.f65081a;
        }
        boolean z10 = bVar instanceof m3.b.e;
        ArrayList arrayList = pVar.f25531c;
        if (z10 && (arrayList == null || !arrayList.isEmpty())) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p135g3.r rVar2 = (p135g3.r) ((X2.k) it.next()).a().b(null, c.f27665a);
                if ((rVar2 != null ? rVar2.f58581a : null) instanceof m3.b.c) {
                    pVar.c(p135g3.B.a(pVar.a()));
                    break;
                }
            }
        }
        p135g3.E e10 = (p135g3.E) pVar.a().b(null, b.f27664a);
        if (e10 == null || (bVar2 = e10.f58545a) == null) {
            bVar2 = m3.b.e.f65081a;
        }
        if (bVar2 instanceof m3.b.e) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    p135g3.E e11 = (p135g3.E) ((X2.k) it2.next()).a().b(null, d.f27666a);
                    if ((e11 != null ? e11.f58545a : null) instanceof m3.b.c) {
                        pVar.c(p135g3.B.c(pVar.a()));
                        return;
                    }
                }
            }
        }
    }

    public static final void e(X2.p pVar, Sa.T t9) {
        int i10 = 0;
        for (Object obj : pVar.f25531c) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            X2.k kVar = (X2.k) t9.invoke((X2.k) obj);
            pVar.f25531c.set(i10, kVar);
            if (kVar instanceof X2.p) {
                e((X2.p) kVar, t9);
            }
            i10 = i11;
        }
    }

    public static final LinkedHashMap f(X2.p pVar) {
        Pair pair;
        ArrayList arrayList = pVar.f25531c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            X2.k kVar = (X2.k) obj;
            X2.s sVarA = kVar.a();
            Pair pair2 = sVarA.a(K0.f27657a) ? (Pair) sVarA.b(new Pair(null, X2.s.a.f25535a), L0.f27661a) : new Pair(null, sVarA);
            Y2.b bVar = (Y2.b) pair2.component1();
            X2.s sVar = (X2.s) pair2.component2();
            Y2.a aVar = bVar != null ? bVar.f26602a : null;
            if (aVar instanceof Y2.e) {
                pair = new Pair(aVar, sVar);
            } else {
                if (aVar instanceof p005a3.f) {
                    ((p005a3.f) aVar).getClass();
                }
                pair = new Pair(null, sVar);
            }
            Y2.e eVar = (Y2.e) pair.component1();
            X2.s sVar2 = (X2.s) pair.component2();
            if (eVar != null && !(kVar instanceof S) && !(kVar instanceof X2.o)) {
                String str = eVar.f26604a + '+' + i10;
                Y2.e eVar2 = new Y2.e(str, eVar.f26605b);
                Object arrayList2 = linkedHashMap.get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(str, arrayList2);
                }
                ((List) arrayList2).add(eVar2);
                kVar.c(sVar2.d(new Y2.b(eVar2)));
            }
            if (kVar instanceof X2.p) {
                for (Map.Entry entry : f((X2.p) kVar).entrySet()) {
                    String str2 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Object arrayList3 = linkedHashMap.get(str2);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(str2, arrayList3);
                    }
                    ((List) arrayList3).addAll(list);
                }
            }
            i10 = i11;
        }
        return linkedHashMap;
    }
}
