package p042bi;

import G.b;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends b {
    public static HashSet p(Object... objArr) {
        HashSet hashSet = new HashSet(G.n(objArr.length));
        n.h0(objArr, hashSet);
        return hashSet;
    }

    public static LinkedHashSet q(Object... elements) {
        l.g(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(elements.length));
        n.h0(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet r(Set set, Object obj) {
        l.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(set.size()));
        boolean z10 = false;
        for (Object obj2 : set) {
            boolean z11 = true;
            if (!z10 && l.c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set s(Set set, Iterable iterable) {
        l.g(set, "<this>");
        Collection<?> collectionG = s.G(iterable);
        if (collectionG.isEmpty()) {
            return v.R0(set);
        }
        if (!(collectionG instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionG);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionG).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set t(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(objArr.length));
        n.h0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet u(Set set, Iterable elements) {
        int size;
        l.g(set, "<this>");
        l.g(elements, "elements");
        Integer numValueOf = elements instanceof Collection ? Integer.valueOf(((Collection) elements).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(size));
        linkedHashSet.addAll(set);
        s.D(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet v(Set set, Object obj) {
        l.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
