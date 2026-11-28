package p326pg;

import Hg.a;
import K3.RunnableC1609l;
import K3.RunnableC1612o;
import Mg.c;
import Mg.d;
import Pg.b;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p345qg.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements b, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f68575h = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f68580e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p063ch.a f68582g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f68576a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f68577b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f68578c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f68579d = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<Boolean> f68581f = new AtomicReference<>();

    public i(p pVar, ArrayList arrayList, ArrayList arrayList2, p063ch.a aVar) {
        n nVar = new n(pVar);
        this.f68580e = nVar;
        this.f68582g = aVar;
        ArrayList<a> arrayList3 = new ArrayList();
        arrayList3.add(a.c(nVar, n.class, d.class, c.class));
        arrayList3.add(a.c(this, a.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2 != null) {
                arrayList3.add(aVar2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f68582g.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (o unused) {
                    it3.remove();
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((a) it4.next()).f68556b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f68579d.contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        this.f68579d.add(obj.toString());
                    }
                }
            }
            if (this.f68576a.isEmpty()) {
                j.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f68576a.keySet());
                arrayList6.addAll(arrayList3);
                j.a(arrayList6);
            }
            for (final a aVar3 : arrayList3) {
                this.f68576a.put(aVar3, new p(new b() { // from class: pg.f
                    @Override // Pg.b
                    public final Object get() {
                        i iVar = this.f68570a;
                        iVar.getClass();
                        a aVar4 = aVar3;
                        return aVar4.f68560f.c(new v(aVar4, iVar));
                    }
                }));
            }
            arrayList5.addAll(j(arrayList3));
            arrayList5.addAll(k());
            i();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = this.f68581f.get();
        if (bool != null) {
            h(this.f68576a, bool.booleanValue());
        }
    }

    @Override // p326pg.b
    public final synchronized <T> b<Set<T>> b(u<T> uVar) {
        q qVar = (q) this.f68578c.get(uVar);
        if (qVar != null) {
            return qVar;
        }
        return f68575h;
    }

    @Override // p326pg.b
    public final synchronized <T> b<T> d(u<T> uVar) {
        p423ue.a.d(uVar, "Null interface requested.");
        return (b) this.f68577b.get(uVar);
    }

    @Override // p326pg.b
    public final <T> Pg.a<T> g(u<T> uVar) {
        b<T> bVarD = d(uVar);
        if (bVarD == null) {
            return new t(t.f68599c, t.f68600d);
        }
        return bVarD instanceof t ? (t) bVarD : new t(null, bVarD);
    }

    public final void h(HashMap map, boolean z10) {
        ArrayDeque<Mg.a> arrayDeque;
        Set<Map.Entry> setEntrySet;
        for (Map.Entry entry : map.entrySet()) {
            a aVar = (a) entry.getKey();
            b bVar = (b) entry.getValue();
            int i10 = aVar.f68558d;
            if (i10 == 1 || (i10 == 2 && z10)) {
                bVar.get();
            }
        }
        n nVar = this.f68580e;
        synchronized (nVar) {
            arrayDeque = nVar.f68592b;
            if (arrayDeque != null) {
                nVar.f68592b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            for (Mg.a aVar2 : arrayDeque) {
                aVar2.getClass();
                synchronized (nVar) {
                    try {
                        ArrayDeque arrayDeque2 = nVar.f68592b;
                        if (arrayDeque2 != null) {
                            arrayDeque2.add(aVar2);
                        } else {
                            synchronized (nVar) {
                                try {
                                    Map map2 = (Map) nVar.f68591a.get(null);
                                    setEntrySet = map2 == null ? Collections.EMPTY_SET : map2.entrySet();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            for (Map.Entry entry2 : setEntrySet) {
                                ((Executor) entry2.getValue()).execute(new RunnableC1612o(entry2, 1, aVar2));
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void i() {
        for (a aVar : this.f68576a.keySet()) {
            for (k kVar : aVar.f68557c) {
                boolean z10 = kVar.f68589b == 2;
                u<?> uVar = kVar.f68588a;
                if (z10) {
                    HashMap map = this.f68578c;
                    if (!map.containsKey(uVar)) {
                        Set set = Collections.EMPTY_SET;
                        q qVar = new q();
                        qVar.f68598b = null;
                        qVar.f68597a = Collections.newSetFromMap(new ConcurrentHashMap());
                        qVar.f68597a.addAll(set);
                        map.put(uVar, qVar);
                    }
                }
                HashMap map2 = this.f68577b;
                if (map2.containsKey(uVar)) {
                    continue;
                } else {
                    int i10 = kVar.f68589b;
                    if (i10 == 1) {
                        throw new r("Unsatisfied dependency for component " + aVar + ": " + uVar);
                    }
                    if (i10 != 2) {
                        map2.put(uVar, new t(t.f68599c, t.f68600d));
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f68559e == 0) {
                b bVar = (b) this.f68576a.get(aVar);
                Iterator it2 = aVar.f68556b.iterator();
                while (it2.hasNext()) {
                    u uVar = (u) it2.next();
                    HashMap map = this.f68577b;
                    if (map.containsKey(uVar)) {
                        arrayList2.add(new RunnableC1609l((t) ((b) map.get(uVar)), 1, bVar));
                    } else {
                        map.put(uVar, bVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f68576a.entrySet()) {
            a aVar = (a) entry.getKey();
            if (aVar.f68559e != 0) {
                b bVar = (b) entry.getValue();
                Iterator it = aVar.f68556b.iterator();
                while (it.hasNext()) {
                    u uVar = (u) it.next();
                    if (!map.containsKey(uVar)) {
                        map.put(uVar, new HashSet());
                    }
                    ((Set) map.get(uVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f68578c;
            if (map2.containsKey(key)) {
                final q qVar = (q) map2.get(entry2.getKey());
                for (final b bVar2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: pg.g
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // java.lang.Runnable
                        public final void run() {
                            q qVar2 = qVar;
                            b bVar3 = bVar2;
                            synchronized (qVar2) {
                                try {
                                    if (qVar2.f68598b == 0) {
                                        qVar2.f68597a.add((b<T>) bVar3);
                                    } else {
                                        qVar2.f68598b.add((T) bVar3.get());
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                }
            } else {
                u uVar2 = (u) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                q qVar2 = new q();
                qVar2.f68598b = null;
                qVar2.f68597a = Collections.newSetFromMap(new ConcurrentHashMap());
                qVar2.f68597a.addAll(set);
                map2.put(uVar2, qVar2);
            }
        }
        return arrayList;
    }
}
