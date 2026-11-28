package p042bi;

import Bd.c;
import E.a;
import Fj.m;
import G.b;
import Gj.r;
import J3.C1358q;
import J3.C1366x;
import com.apple.android.music.library3.librarypin.q;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v extends s {
    public static <T> T A0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static <T> T B0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T> List<T> C0(List<? extends T> list, f indices) {
        l.g(list, "<this>");
        l.g(indices, "indices");
        if (indices.isEmpty()) {
            return x.f36258a;
        }
        return M0(list.subList(indices.f76976a, indices.f76977b + 1));
    }

    public static <T extends Comparable<? super T>> List<T> D0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listP0 = P0(iterable);
            s.O(listP0);
            return listP0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return M0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        l.g(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return C5335f0.d(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> E0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listP0 = P0(iterable);
            s.P(listP0, comparator);
            return listP0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return M0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C5335f0.H(array, comparator);
        return C5335f0.d(array);
    }

    public static <T> Set<T> F0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Set<T> setQ0 = Q0(iterable);
        setQ0.removeAll(s.G(other));
        return setQ0;
    }

    public static <T> List<T> G0(Iterable<? extends T> iterable, int i10) {
        l.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return x.f36258a;
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return M0(iterable);
            }
            if (i10 == 1) {
                return c.l(a0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return o.w(arrayList);
    }

    public static List H0(int i10, List list) {
        l.g(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return x.f36258a;
        }
        int size = list.size();
        if (i10 >= size) {
            return M0(list);
        }
        if (i10 == 1) {
            return c.l(l0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] I0(Collection<Boolean> collection) {
        l.g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = it.next().booleanValue();
            i10++;
        }
        return zArr;
    }

    public static void J0(Iterable iterable, AbstractCollection abstractCollection) {
        l.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] K0(Collection<Float> collection) {
        l.g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = it.next().floatValue();
            i10++;
        }
        return fArr;
    }

    public static int[] L0(Collection<Integer> collection) {
        l.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    public static <T> List<T> M0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o.w(P0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return x.f36258a;
        }
        if (size != 1) {
            return O0(collection);
        }
        return c.l(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] N0(Collection<Long> collection) {
        l.g(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    public static ArrayList O0(Collection collection) {
        l.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static <T> List<T> P0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return O0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        J0(iterable, arrayList);
        return arrayList;
    }

    public static u Q(Iterable iterable) {
        l.g(iterable, "<this>");
        return new u(iterable);
    }

    public static <T> Set<T> Q0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        J0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static double R(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i10++;
            if (i10 < 0) {
                o.y();
                throw null;
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    public static <T> Set<T> R0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        boolean z10 = iterable instanceof Collection;
        z zVar = z.f36260a;
        if (z10) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return b.m(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(collection.size()));
                J0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            J0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : b.m(linkedHashSet2.iterator().next());
            }
        }
        return zVar;
    }

    public static ArrayList S(Iterable iterable, int i10) {
        l.g(iterable, "<this>");
        a.c(i10, i10);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = iterable.iterator();
            l.g(iterator, "iterator");
            Iterator itL = !iterator.hasNext() ? w.f36257a : q.l(new M(i10, i10, iterator, null));
            while (itL.hasNext()) {
                arrayList.add((List) itL.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i10) + (size % i10 == 0 ? 0 : 1));
        int i11 = 0;
        while (i11 >= 0 && i11 < size) {
            int i12 = size - i11;
            if (i10 <= i12) {
                i12 = i10;
            }
            ArrayList arrayList3 = new ArrayList(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayList3.add(list.get(i13 + i11));
            }
            arrayList2.add(arrayList3);
            i11 += i10;
        }
        return arrayList2;
    }

    public static Set S0(Set set, Set other) {
        l.g(set, "<this>");
        l.g(other, "other");
        Set setQ0 = Q0(set);
        s.D(other, setQ0);
        return setQ0;
    }

    public static <T> boolean T(Iterable<? extends T> iterable, T t9) {
        int iIndexOf;
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t9);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(t9);
        } else {
            int i10 = 0;
            for (T t10 : iterable) {
                if (i10 < 0) {
                    o.z();
                    throw null;
                }
                if (l.c(t9, t10)) {
                    iIndexOf = i10;
                } else {
                    i10++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static B T0(Iterable iterable) {
        l.g(iterable, "<this>");
        return new B(new m(iterable, 6), 0);
    }

    public static <T> List<T> U(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        return M0(Q0(iterable));
    }

    public static ArrayList U0(Iterable iterable, Iterable other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p.A(iterable, 10), p.A(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static <T> List<T> V(Iterable<? extends T> iterable, int i10) {
        ArrayList arrayList;
        l.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return M0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return x.f36258a;
            }
            if (size == 1) {
                return c.l(k0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i10 < size2) {
                        arrayList.add(list.get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (T t9 : iterable) {
            if (i11 >= i10) {
                arrayList.add(t9);
            } else {
                i11++;
            }
        }
        return o.w(arrayList);
    }

    public static List W(List list) {
        l.g(list, "<this>");
        List list2 = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return G0(list2, size);
    }

    public static Object X(final int i10, Collection collection) {
        l.g(collection, "<this>");
        boolean z10 = collection instanceof List;
        if (z10) {
            return ((List) collection).get(i10);
        }
        p308oi.l lVar = new p308oi.l() { // from class: bi.t
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException(C1366x.d(new StringBuilder("Collection doesn't contain element at index "), i10, '.'));
            }
        };
        if (z10) {
            List list = (List) collection;
            if (i10 >= 0 && i10 < list.size()) {
                return list.get(i10);
            }
            lVar.invoke(Integer.valueOf(i10));
            throw null;
        }
        if (i10 < 0) {
            lVar.invoke(Integer.valueOf(i10));
            throw null;
        }
        int i11 = 0;
        for (Object obj : collection) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return obj;
            }
            i11 = i12;
        }
        lVar.invoke(Integer.valueOf(i10));
        throw null;
    }

    public static <T> T Y(Iterable<? extends T> iterable, int i10) {
        if (iterable instanceof List) {
            return (T) e0(i10, (List) iterable);
        }
        if (i10 < 0) {
            return null;
        }
        int i11 = 0;
        for (T t9 : iterable) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t9;
            }
            i11 = i12;
        }
        return null;
    }

    public static ArrayList Z(Iterable iterable) {
        l.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static <T> T a0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) b0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T b0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T c0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T> T d0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object e0(int i10, List list) {
        l.g(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static <T> Set<T> f0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        l.g(iterable, "<this>");
        l.g(other, "other");
        Set<T> setQ0 = Q0(iterable);
        setQ0.retainAll(s.G(other));
        return setQ0;
    }

    public static final void g0(Iterable iterable, StringBuilder buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, p308oi.l lVar) {
        l.g(iterable, "<this>");
        l.g(buffer, "buffer");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        buffer.append(prefix);
        int i10 = 0;
        for (Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            r.b(buffer, obj, lVar);
        }
        buffer.append(postfix);
    }

    public static /* synthetic */ void h0(Iterable iterable, StringBuilder sb2, String str, String str2, String str3, p308oi.l lVar, int i10) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        if ((i10 & 64) != 0) {
            lVar = null;
        }
        g0(iterable, sb2, str, str2, str3, lVar);
    }

    public static String i0(Iterable iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, p308oi.l lVar) {
        l.g(iterable, "<this>");
        l.g(separator, "separator");
        l.g(prefix, "prefix");
        l.g(postfix, "postfix");
        StringBuilder sb2 = new StringBuilder();
        g0(iterable, sb2, separator, prefix, postfix, lVar);
        return sb2.toString();
    }

    public static /* synthetic */ String j0(Iterable iterable, String str, String str2, String str3, p308oi.l lVar, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 32) != 0) {
            lVar = null;
        }
        return i0(iterable, str, str2, str3, lVar);
    }

    public static <T> T k0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) l0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T l0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.s(list));
    }

    public static <T> T m0(List<? extends T> list) {
        l.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return (T) C1366x.b(1, list);
    }

    public static <T extends Comparable<? super T>> T n0(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Float o0(Iterable<Float> iterable) {
        l.g(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static Float p0(Iterable<Float> iterable) {
        l.g(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static ArrayList q0(List list, Object obj) {
        l.g(list, "<this>");
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        boolean z10 = false;
        for (Object obj2 : list) {
            boolean z11 = true;
            if (!z10 && l.c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static <T> List<T> r0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        l.g(iterable, "<this>");
        l.g(elements, "elements");
        Collection collectionG = s.G(elements);
        if (collectionG.isEmpty()) {
            return M0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t9 : iterable) {
            if (!collectionG.contains(t9)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    public static ArrayList s0(Iterable iterable, Iterable iterable2) {
        l.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return u0(iterable2, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        s.D(iterable, arrayList);
        s.D(iterable2, arrayList);
        return arrayList;
    }

    public static ArrayList t0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return v0(obj, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        s.D(iterable, arrayList);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList u0(Iterable elements, Collection collection) {
        l.g(collection, "<this>");
        l.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            s.D(elements, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList v0(Object obj, Collection collection) {
        l.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object w0(Collection collection, si.c.a random) {
        l.g(collection, "<this>");
        l.g(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return X(p387si.c.f75703b.e(collection.size()), collection);
    }

    public static <T> List<T> x0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return M0(iterable);
        }
        List<T> listP0 = P0(iterable);
        Collections.reverse(listP0);
        return listP0;
    }

    public static <T> T y0(Iterable<? extends T> iterable) {
        l.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) z0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static <T> T z0(List<? extends T> list) {
        l.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }
}
