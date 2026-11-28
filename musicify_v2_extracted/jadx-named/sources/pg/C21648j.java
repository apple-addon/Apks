package pg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: pg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21648j {

    /* JADX INFO: renamed from: pg.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final C21639a<?> f70274a;

        /* JADX INFO: renamed from: b */
        public final HashSet f70275b = new HashSet();

        /* JADX INFO: renamed from: c */
        public final HashSet f70276c = new HashSet();

        public a(C21639a<?> c21639a) {
            this.f70274a = c21639a;
        }
    }

    /* JADX INFO: renamed from: pg.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C21659u<?> f70277a;

        /* JADX INFO: renamed from: b */
        public final boolean f70278b;

        public b() {
            throw null;
        }

        public b(C21659u c21659u, boolean z10) {
            this.f70277a = c21659u;
            this.f70278b = z10;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.f70277a.equals(this.f70277a) && bVar.f70278b == this.f70278b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.valueOf(this.f70278b).hashCode() ^ ((this.f70277a.hashCode() ^ 1000003) * 1000003);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28313a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar : (Set) it2.next()) {
                        for (C21649k c21649k : aVar.f70274a.f70248c) {
                            if (c21649k.f70281c == 0) {
                                Set<a> set = (Set) map.get(new b(c21649k.f70279a, c21649k.f70280b == 2));
                                if (set != null) {
                                    for (a aVar2 : set) {
                                        aVar.f70275b.add(aVar2);
                                        aVar2.f70276c.add(aVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<a> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (a aVar3 : hashSet) {
                    if (aVar3.f70276c.isEmpty()) {
                        hashSet2.add(aVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar4 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar4);
                    i10++;
                    for (a aVar5 : aVar4.f70275b) {
                        aVar5.f70276c.remove(aVar4);
                        if (aVar5.f70276c.isEmpty()) {
                            hashSet2.add(aVar5);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (a aVar6 : hashSet) {
                    if (!aVar6.f70276c.isEmpty() && !aVar6.f70275b.isEmpty()) {
                        arrayList2.add(aVar6.f70274a);
                    }
                }
                throw new C21650l("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            C21639a c21639a = (C21639a) it.next();
            a aVar7 = new a(c21639a);
            Iterator it4 = c21639a.f70247b.iterator();
            while (it4.hasNext()) {
                C21659u c21659u = (C21659u) it4.next();
                boolean z10 = c21639a.f70250e == 0;
                b bVar = new b(c21659u, !z10);
                if (!map.containsKey(bVar)) {
                    map.put(bVar, new HashSet());
                }
                Set set2 = (Set) map.get(bVar);
                if (!set2.isEmpty() && z10) {
                    throw new IllegalArgumentException("Multiple components provide " + c21659u + ".");
                }
                set2.add(aVar7);
            }
        }
    }
}
