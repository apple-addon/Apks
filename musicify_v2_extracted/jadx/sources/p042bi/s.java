package p042bi;

import J3.C1334e;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p328pi.a;
import p328pi.b;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class s extends r {
    public static final int B(int i10, List list) {
        if (i10 >= 0 && i10 <= o.s(list)) {
            return o.s(list) - i10;
        }
        StringBuilder sbC = C1334e.c(i10, "Element index ", " must be in range [");
        sbC.append(new f(0, o.s(list), 1));
        sbC.append("].");
        throw new IndexOutOfBoundsException(sbC.toString());
    }

    public static final int C(int i10, List list) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        StringBuilder sbC = C1334e.c(i10, "Position index ", " must be in range [");
        sbC.append(new f(0, list.size(), 1));
        sbC.append("].");
        throw new IndexOutOfBoundsException(sbC.toString());
    }

    public static void D(Iterable elements, Collection collection) {
        l.g(collection, "<this>");
        l.g(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void E(Collection collection, Object[] elements) {
        l.g(collection, "<this>");
        l.g(elements, "elements");
        collection.addAll(C5335f0.d(elements));
    }

    public static J F(List list) {
        l.g(list, "<this>");
        return new J(list);
    }

    public static final Collection G(Iterable iterable) {
        l.g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : v.M0(iterable);
    }

    public static final boolean H(Iterable iterable, p308oi.l lVar, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.invoke(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static final boolean I(List list, p308oi.l lVar, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            l.e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            if ((list instanceof a) && !(list instanceof b)) {
                J.h(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                return H(list, lVar, z10);
            } catch (ClassCastException e10) {
                l.k(e10, J.class.getName());
                throw e10;
            }
        }
        int iS = o.s(list);
        if (iS >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                Object obj = list.get(i11);
                if (((Boolean) lVar.invoke(obj)).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, obj);
                    }
                    i10++;
                }
                if (i11 == iS) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = 0;
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iS2 = o.s(list);
        if (i10 > iS2) {
            return true;
        }
        while (true) {
            list.remove(iS2);
            if (iS2 == i10) {
                return true;
            }
            iS2--;
        }
    }

    public static void J(Iterable iterable, p308oi.l lVar) {
        l.g(iterable, "<this>");
        H(iterable, lVar, true);
    }

    public static boolean K(List list, p308oi.l predicate) {
        l.g(list, "<this>");
        l.g(predicate, "predicate");
        return I(list, predicate, true);
    }

    public static Object L(List list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static Object M(List list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(o.s(list));
    }

    public static Object N(AbstractList abstractList) {
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(o.s(abstractList));
    }

    public static void O(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void P(List list, Comparator comparator) {
        l.g(list, "<this>");
        l.g(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
