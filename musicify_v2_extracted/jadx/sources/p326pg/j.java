package p326pg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p326pg.a<?> f68583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f68584b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f68585c = new HashSet();

        public a(p326pg.a<?> aVar) {
            this.f68583a = aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u<?> f68586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f68587b;

        public b() {
            throw null;
        }

        public b(u uVar, boolean z10) {
            this.f68586a = uVar;
            this.f68587b = z10;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.f68586a.equals(this.f68586a) && bVar.f68587b == this.f68587b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.valueOf(this.f68587b).hashCode() ^ ((this.f68586a.hashCode() ^ 1000003) * 1000003);
        }
    }

    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar : (Set) it2.next()) {
                        for (k kVar : aVar.f68583a.f68557c) {
                            if (kVar.f68590c == 0) {
                                Set<a> set = (Set) map.get(new b(kVar.f68588a, kVar.f68589b == 2));
                                if (set != null) {
                                    for (a aVar2 : set) {
                                        aVar.f68584b.add(aVar2);
                                        aVar2.f68585c.add(aVar);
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
                    if (aVar3.f68585c.isEmpty()) {
                        hashSet2.add(aVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar4 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar4);
                    i10++;
                    for (a aVar5 : aVar4.f68584b) {
                        aVar5.f68585c.remove(aVar4);
                        if (aVar5.f68585c.isEmpty()) {
                            hashSet2.add(aVar5);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (a aVar6 : hashSet) {
                    if (!aVar6.f68585c.isEmpty() && !aVar6.f68584b.isEmpty()) {
                        arrayList2.add(aVar6.f68583a);
                    }
                }
                throw new l("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            p326pg.a aVar7 = (p326pg.a) it.next();
            a aVar8 = new a(aVar7);
            Iterator it4 = aVar7.f68556b.iterator();
            while (it4.hasNext()) {
                u uVar = (u) it4.next();
                boolean z10 = aVar7.f68559e == 0;
                b bVar = new b(uVar, !z10);
                if (!map.containsKey(bVar)) {
                    map.put(bVar, new HashSet());
                }
                Set set2 = (Set) map.get(bVar);
                if (!set2.isEmpty() && z10) {
                    throw new IllegalArgumentException("Multiple components provide " + uVar + ".");
                }
                set2.add(aVar8);
            }
        }
    }
}
