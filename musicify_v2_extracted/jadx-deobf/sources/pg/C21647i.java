package pg;

import ch.C10357a;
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
import p166Hg.InterfaceC1967a;
import p216K3.RunnableC3187l;
import p216K3.RunnableC3190o;
import p269Mg.C3743a;
import p269Mg.InterfaceC3745c;
import p269Mg.InterfaceC3746d;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import p835qg.EnumC22827p;
import p899ue.C23512a;

/* JADX INFO: renamed from: pg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21647i implements InterfaceC21640b, InterfaceC1967a {

    /* JADX INFO: renamed from: h */
    public static final C21643e f70266h = new C21643e();

    /* JADX INFO: renamed from: e */
    public final C21652n f70271e;

    /* JADX INFO: renamed from: g */
    public final C10357a f70273g;

    /* JADX INFO: renamed from: a */
    public final HashMap f70267a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f70268b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f70269c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashSet f70270d = new HashSet();

    /* JADX INFO: renamed from: f */
    public final AtomicReference<Boolean> f70272f = new AtomicReference<>();

    public C21647i(EnumC22827p enumC22827p, ArrayList arrayList, ArrayList arrayList2, C10357a c10357a) {
        C21652n c21652n = new C21652n(enumC22827p);
        this.f70271e = c21652n;
        this.f70273g = c10357a;
        ArrayList<C21639a> arrayList3 = new ArrayList();
        arrayList3.add(C21639a.m28298c(c21652n, C21652n.class, InterfaceC3746d.class, InterfaceC3745c.class));
        arrayList3.add(C21639a.m28298c(this, InterfaceC1967a.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C21639a c21639a = (C21639a) it.next();
            if (c21639a != null) {
                arrayList3.add(c21639a);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC4662b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f70273g.m14822a(componentRegistrar));
                        it3.remove();
                    }
                } catch (C21653o unused) {
                    it3.remove();
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((C21639a) it4.next()).f70247b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f70270d.contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        this.f70270d.add(obj.toString());
                    }
                }
            }
            if (this.f70267a.isEmpty()) {
                C21648j.m28313a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f70267a.keySet());
                arrayList6.addAll(arrayList3);
                C21648j.m28313a(arrayList6);
            }
            for (final C21639a c21639a2 : arrayList3) {
                this.f70267a.put(c21639a2, new C21654p(new InterfaceC4662b() { // from class: pg.f
                    @Override // p331Pg.InterfaceC4662b
                    public final Object get() {
                        C21647i c21647i = this.f70261a;
                        c21647i.getClass();
                        C21639a c21639a3 = c21639a2;
                        return c21639a3.f70251f.mo135c(new C21660v(c21639a3, c21647i));
                    }
                }));
            }
            arrayList5.addAll(m28311j(arrayList3));
            arrayList5.addAll(m28312k());
            m28310i();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = this.f70272f.get();
        if (bool != null) {
            m28309h(this.f70267a, bool.booleanValue());
        }
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: b */
    public final synchronized <T> InterfaceC4662b<Set<T>> mo28303b(C21659u<T> c21659u) {
        C21655q c21655q = (C21655q) this.f70269c.get(c21659u);
        if (c21655q != null) {
            return c21655q;
        }
        return f70266h;
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: d */
    public final synchronized <T> InterfaceC4662b<T> mo28305d(C21659u<T> c21659u) {
        C23512a.m29824d(c21659u, "Null interface requested.");
        return (InterfaceC4662b) this.f70268b.get(c21659u);
    }

    @Override // pg.InterfaceC21640b
    /* JADX INFO: renamed from: g */
    public final <T> InterfaceC4661a<T> mo28308g(C21659u<T> c21659u) {
        InterfaceC4662b<T> interfaceC4662bMo28305d = mo28305d(c21659u);
        if (interfaceC4662bMo28305d == null) {
            return new C21658t(C21658t.f70290c, C21658t.f70291d);
        }
        return interfaceC4662bMo28305d instanceof C21658t ? (C21658t) interfaceC4662bMo28305d : new C21658t(null, interfaceC4662bMo28305d);
    }

    /* JADX INFO: renamed from: h */
    public final void m28309h(HashMap map, boolean z10) {
        ArrayDeque<C3743a> arrayDeque;
        Set<Map.Entry> setEntrySet;
        for (Map.Entry entry : map.entrySet()) {
            C21639a c21639a = (C21639a) entry.getKey();
            InterfaceC4662b interfaceC4662b = (InterfaceC4662b) entry.getValue();
            int i10 = c21639a.f70249d;
            if (i10 == 1 || (i10 == 2 && z10)) {
                interfaceC4662b.get();
            }
        }
        C21652n c21652n = this.f70271e;
        synchronized (c21652n) {
            arrayDeque = c21652n.f70283b;
            if (arrayDeque != null) {
                c21652n.f70283b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            for (C3743a c3743a : arrayDeque) {
                c3743a.getClass();
                synchronized (c21652n) {
                    try {
                        ArrayDeque arrayDeque2 = c21652n.f70283b;
                        if (arrayDeque2 != null) {
                            arrayDeque2.add(c3743a);
                        } else {
                            synchronized (c21652n) {
                                try {
                                    Map map2 = (Map) c21652n.f70282a.get(null);
                                    setEntrySet = map2 == null ? Collections.EMPTY_SET : map2.entrySet();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            for (Map.Entry entry2 : setEntrySet) {
                                ((Executor) entry2.getValue()).execute(new RunnableC3190o(entry2, 1, c3743a));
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
    /* JADX INFO: renamed from: i */
    public final void m28310i() {
        for (C21639a c21639a : this.f70267a.keySet()) {
            for (C21649k c21649k : c21639a.f70248c) {
                boolean z10 = c21649k.f70280b == 2;
                C21659u<?> c21659u = c21649k.f70279a;
                if (z10) {
                    HashMap map = this.f70269c;
                    if (!map.containsKey(c21659u)) {
                        Set set = Collections.EMPTY_SET;
                        C21655q c21655q = new C21655q();
                        c21655q.f70289b = null;
                        c21655q.f70288a = Collections.newSetFromMap(new ConcurrentHashMap());
                        c21655q.f70288a.addAll(set);
                        map.put(c21659u, c21655q);
                    }
                }
                HashMap map2 = this.f70268b;
                if (map2.containsKey(c21659u)) {
                    continue;
                } else {
                    int i10 = c21649k.f70280b;
                    if (i10 == 1) {
                        throw new C21656r("Unsatisfied dependency for component " + c21639a + ": " + c21659u);
                    }
                    if (i10 != 2) {
                        map2.put(c21659u, new C21658t(C21658t.f70290c, C21658t.f70291d));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m28311j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C21639a c21639a = (C21639a) it.next();
            if (c21639a.f70250e == 0) {
                InterfaceC4662b interfaceC4662b = (InterfaceC4662b) this.f70267a.get(c21639a);
                Iterator it2 = c21639a.f70247b.iterator();
                while (it2.hasNext()) {
                    C21659u c21659u = (C21659u) it2.next();
                    HashMap map = this.f70268b;
                    if (map.containsKey(c21659u)) {
                        arrayList2.add(new RunnableC3187l((C21658t) ((InterfaceC4662b) map.get(c21659u)), 1, interfaceC4662b));
                    } else {
                        map.put(c21659u, interfaceC4662b);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: k */
    public final ArrayList m28312k() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f70267a.entrySet()) {
            C21639a c21639a = (C21639a) entry.getKey();
            if (c21639a.f70250e != 0) {
                InterfaceC4662b interfaceC4662b = (InterfaceC4662b) entry.getValue();
                Iterator it = c21639a.f70247b.iterator();
                while (it.hasNext()) {
                    C21659u c21659u = (C21659u) it.next();
                    if (!map.containsKey(c21659u)) {
                        map.put(c21659u, new HashSet());
                    }
                    ((Set) map.get(c21659u)).add(interfaceC4662b);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f70269c;
            if (map2.containsKey(key)) {
                final C21655q c21655q = (C21655q) map2.get(entry2.getKey());
                for (final InterfaceC4662b interfaceC4662b2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: pg.g
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // java.lang.Runnable
                        public final void run() {
                            C21655q c21655q2 = c21655q;
                            InterfaceC4662b interfaceC4662b3 = interfaceC4662b2;
                            synchronized (c21655q2) {
                                try {
                                    if (c21655q2.f70289b == 0) {
                                        c21655q2.f70288a.add((InterfaceC4662b<T>) interfaceC4662b3);
                                    } else {
                                        c21655q2.f70289b.add((T) interfaceC4662b3.get());
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                }
            } else {
                C21659u c21659u2 = (C21659u) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                C21655q c21655q2 = new C21655q();
                c21655q2.f70289b = null;
                c21655q2.f70288a = Collections.newSetFromMap(new ConcurrentHashMap());
                c21655q2.f70288a.addAll(set);
                map2.put(c21659u2, c21655q2);
            }
        }
        return arrayList;
    }
}
