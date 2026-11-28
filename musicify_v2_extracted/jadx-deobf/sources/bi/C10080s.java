package bi;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p195J3.C2495e;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21666b;
import p902ui.C23535f;

/* JADX INFO: renamed from: bi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10080s extends C10079r {
    /* JADX INFO: renamed from: B */
    public static final int m14398B(int i10, List list) {
        if (i10 >= 0 && i10 <= C10076o.m14389s(list)) {
            return C10076o.m14389s(list) - i10;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Element index ", " must be in range [");
        sbM3981c.append(new C23535f(0, C10076o.m14389s(list), 1));
        sbM3981c.append("].");
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: C */
    public static final int m14399C(int i10, List list) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Position index ", " must be in range [");
        sbM3981c.append(new C23535f(0, list.size(), 1));
        sbM3981c.append("].");
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: D */
    public static void m14400D(Iterable elements, Collection collection) {
        C19981l.m26525g(collection, "<this>");
        C19981l.m26525g(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m14401E(Collection collection, Object[] elements) {
        C19981l.m26525g(collection, "<this>");
        C19981l.m26525g(elements, "elements");
        collection.addAll(C20236f0.m26722d(elements));
    }

    /* JADX INFO: renamed from: F */
    public static C10058J m14402F(List list) {
        C19981l.m26525g(list, "<this>");
        return new C10058J(list);
    }

    /* JADX INFO: renamed from: G */
    public static final Collection m14403G(Iterable iterable) {
        C19981l.m26525g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : C10083v.m14426M0(iterable);
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m14404H(Iterable iterable, InterfaceC21233l interfaceC21233l, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC21233l.invoke(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m14405I(List list, InterfaceC21233l interfaceC21233l, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            C19981l.m26523e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            if ((list instanceof InterfaceC21665a) && !(list instanceof InterfaceC21666b)) {
                C19968J.m26510h(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                return m14404H(list, interfaceC21233l, z10);
            } catch (ClassCastException e10) {
                C19981l.m26529k(e10, C19968J.class.getName());
                throw e10;
            }
        }
        int iM14389s = C10076o.m14389s(list);
        if (iM14389s >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                Object obj = list.get(i11);
                if (((Boolean) interfaceC21233l.invoke(obj)).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, obj);
                    }
                    i10++;
                }
                if (i11 == iM14389s) {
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
        int iM14389s2 = C10076o.m14389s(list);
        if (i10 > iM14389s2) {
            return true;
        }
        while (true) {
            list.remove(iM14389s2);
            if (iM14389s2 == i10) {
                return true;
            }
            iM14389s2--;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m14406J(Iterable iterable, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(iterable, "<this>");
        m14404H(iterable, interfaceC21233l, true);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m14407K(List list, InterfaceC21233l predicate) {
        C19981l.m26525g(list, "<this>");
        C19981l.m26525g(predicate, "predicate");
        return m14405I(list, predicate, true);
    }

    /* JADX INFO: renamed from: L */
    public static Object m14408L(List list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: M */
    public static Object m14409M(List list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(C10076o.m14389s(list));
    }

    /* JADX INFO: renamed from: N */
    public static Object m14410N(AbstractList abstractList) {
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(C10076o.m14389s(abstractList));
    }

    /* JADX INFO: renamed from: O */
    public static void m14411O(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m14412P(List list, Comparator comparator) {
        C19981l.m26525g(list, "<this>");
        C19981l.m26525g(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
