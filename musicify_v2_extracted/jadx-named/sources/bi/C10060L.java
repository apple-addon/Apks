package bi;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;

/* JADX INFO: renamed from: bi.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10060L extends C1477b {
    /* JADX INFO: renamed from: p */
    public static HashSet m14333p(Object... objArr) {
        HashSet hashSet = new HashSet(C10055G.m14317n(objArr.length));
        C10075n.m14374h0(objArr, hashSet);
        return hashSet;
    }

    /* JADX INFO: renamed from: q */
    public static LinkedHashSet m14334q(Object... elements) {
        C19981l.m26525g(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(elements.length));
        C10075n.m14374h0(elements, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: r */
    public static LinkedHashSet m14335r(Set set, Object obj) {
        C19981l.m26525g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(set.size()));
        boolean z10 = false;
        for (Object obj2 : set) {
            boolean z11 = true;
            if (!z10 && C19981l.m26521c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: s */
    public static Set m14336s(Set set, Iterable iterable) {
        C19981l.m26525g(set, "<this>");
        Collection<?> collectionM14403G = C10080s.m14403G(iterable);
        if (collectionM14403G.isEmpty()) {
            return C10083v.m14433R0(set);
        }
        if (!(collectionM14403G instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM14403G);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionM14403G).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: t */
    public static Set m14337t(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(objArr.length));
        C10075n.m14374h0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: u */
    public static LinkedHashSet m14338u(Set set, Iterable elements) {
        int size;
        C19981l.m26525g(set, "<this>");
        C19981l.m26525g(elements, "elements");
        Integer numValueOf = elements instanceof Collection ? Integer.valueOf(((Collection) elements).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(size));
        linkedHashSet.addAll(set);
        C10080s.m14400D(elements, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: v */
    public static LinkedHashSet m14339v(Set set, Object obj) {
        C19981l.m26525g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
