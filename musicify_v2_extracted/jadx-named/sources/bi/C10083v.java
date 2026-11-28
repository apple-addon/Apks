package bi;

import com.apple.android.music.library3.librarypin.C13019q;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p087E.C0911a;
import p128Fj.C1464m;
import p129G.C1477b;
import p149Gj.C1727r;
import p195J3.C2519q;
import p195J3.C2533x;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import si.AbstractC23209c;

/* JADX INFO: renamed from: bi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10083v extends C10080s {
    /* JADX INFO: renamed from: A0 */
    public static <T> T m14414A0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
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

    /* JADX INFO: renamed from: B0 */
    public static <T> T m14415B0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public static <T> List<T> m14416C0(List<? extends T> list, C23535f indices) {
        C19981l.m26525g(list, "<this>");
        C19981l.m26525g(indices, "indices");
        if (indices.isEmpty()) {
            return C10085x.f36819a;
        }
        return m14426M0(list.subList(indices.f78732a, indices.f78733b + 1));
    }

    /* JADX INFO: renamed from: D0 */
    public static <T extends Comparable<? super T>> List<T> m14417D0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM14429P0 = m14429P0(iterable);
            C10080s.m14411O(listM14429P0);
            return listM14429P0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m14426M0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        C19981l.m26525g(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return C20236f0.m26722d(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E0 */
    public static <T> List<T> m14418E0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        C19981l.m26525g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM14429P0 = m14429P0(iterable);
            C10080s.m14412P(listM14429P0, comparator);
            return listM14429P0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m14426M0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C20236f0.m26717H(array, comparator);
        return C20236f0.m26722d(array);
    }

    /* JADX INFO: renamed from: F0 */
    public static <T> Set<T> m14419F0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(other, "other");
        Set<T> setM14431Q0 = m14431Q0(iterable);
        setM14431Q0.removeAll(C10080s.m14403G(other));
        return setM14431Q0;
    }

    /* JADX INFO: renamed from: G0 */
    public static <T> List<T> m14420G0(Iterable<? extends T> iterable, int i10) {
        C19981l.m26525g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C10085x.f36819a;
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return m14426M0(iterable);
            }
            if (i10 == 1) {
                return C0354c.m568l(m14445a0(iterable));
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
        return C10076o.m14393w(arrayList);
    }

    /* JADX INFO: renamed from: H0 */
    public static List m14421H0(int i10, List list) {
        C19981l.m26525g(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C10085x.f36819a;
        }
        int size = list.size();
        if (i10 >= size) {
            return m14426M0(list);
        }
        if (i10 == 1) {
            return C0354c.m568l(m14456l0(list));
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

    /* JADX INFO: renamed from: I0 */
    public static boolean[] m14422I0(Collection<Boolean> collection) {
        C19981l.m26525g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = it.next().booleanValue();
            i10++;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: J0 */
    public static void m14423J0(Iterable iterable, AbstractCollection abstractCollection) {
        C19981l.m26525g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: K0 */
    public static float[] m14424K0(Collection<Float> collection) {
        C19981l.m26525g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = it.next().floatValue();
            i10++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: L0 */
    public static int[] m14425L0(Collection<Integer> collection) {
        C19981l.m26525g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: M0 */
    public static <T> List<T> m14426M0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C10076o.m14393w(m14429P0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C10085x.f36819a;
        }
        if (size != 1) {
            return m14428O0(collection);
        }
        return C0354c.m568l(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: N0 */
    public static long[] m14427N0(Collection<Long> collection) {
        C19981l.m26525g(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: O0 */
    public static ArrayList m14428O0(Collection collection) {
        C19981l.m26525g(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: P0 */
    public static <T> List<T> m14429P0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m14428O0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m14423J0(iterable, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public static C10082u m14430Q(Iterable iterable) {
        C19981l.m26525g(iterable, "<this>");
        return new C10082u(iterable);
    }

    /* JADX INFO: renamed from: Q0 */
    public static <T> Set<T> m14431Q0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m14423J0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: R */
    public static double m14432R(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i10++;
            if (i10 < 0) {
                C10076o.m14395y();
                throw null;
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    /* JADX INFO: renamed from: R0 */
    public static <T> Set<T> m14433R0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        boolean z10 = iterable instanceof Collection;
        C10087z c10087z = C10087z.f36821a;
        if (z10) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return C1477b.m2539m(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(collection.size()));
                m14423J0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m14423J0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : C1477b.m2539m(linkedHashSet2.iterator().next());
            }
        }
        return c10087z;
    }

    /* JADX INFO: renamed from: S */
    public static ArrayList m14434S(Iterable iterable, int i10) {
        C19981l.m26525g(iterable, "<this>");
        C0911a.m1571c(i10, i10);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = iterable.iterator();
            C19981l.m26525g(iterator, "iterator");
            Iterator itM16764l = !iterator.hasNext() ? C10084w.f36818a : C13019q.m16764l(new C10061M(i10, i10, iterator, null));
            while (itM16764l.hasNext()) {
                arrayList.add((List) itM16764l.next());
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

    /* JADX INFO: renamed from: S0 */
    public static Set m14435S0(Set set, Set other) {
        C19981l.m26525g(set, "<this>");
        C19981l.m26525g(other, "other");
        Set setM14431Q0 = m14431Q0(set);
        C10080s.m14400D(other, setM14431Q0);
        return setM14431Q0;
    }

    /* JADX INFO: renamed from: T */
    public static <T> boolean m14436T(Iterable<? extends T> iterable, T t9) {
        int iIndexOf;
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t9);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(t9);
        } else {
            int i10 = 0;
            for (T t10 : iterable) {
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                if (C19981l.m26521c(t9, t10)) {
                    iIndexOf = i10;
                } else {
                    i10++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    /* JADX INFO: renamed from: T0 */
    public static C10050B m14437T0(Iterable iterable) {
        C19981l.m26525g(iterable, "<this>");
        return new C10050B(new C1464m(iterable, 6), 0);
    }

    /* JADX INFO: renamed from: U */
    public static <T> List<T> m14438U(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        return m14426M0(m14431Q0(iterable));
    }

    /* JADX INFO: renamed from: U0 */
    public static ArrayList m14439U0(Iterable iterable, Iterable other) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C10077p.m14397A(iterable, 10), C10077p.m14397A(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V */
    public static <T> List<T> m14440V(Iterable<? extends T> iterable, int i10) {
        ArrayList arrayList;
        C19981l.m26525g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return m14426M0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return C10085x.f36819a;
            }
            if (size == 1) {
                return C0354c.m568l(m14455k0(iterable));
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
        return C10076o.m14393w(arrayList);
    }

    /* JADX INFO: renamed from: W */
    public static List m14441W(List list) {
        C19981l.m26525g(list, "<this>");
        List list2 = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return m14420G0(list2, size);
    }

    /* JADX INFO: renamed from: X */
    public static Object m14442X(final int i10, Collection collection) {
        C19981l.m26525g(collection, "<this>");
        boolean z10 = collection instanceof List;
        if (z10) {
            return ((List) collection).get(i10);
        }
        InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: bi.t
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException(C2533x.m4043d(new StringBuilder("Collection doesn't contain element at index "), i10, '.'));
            }
        };
        if (z10) {
            List list = (List) collection;
            if (i10 >= 0 && i10 < list.size()) {
                return list.get(i10);
            }
            interfaceC21233l.invoke(Integer.valueOf(i10));
            throw null;
        }
        if (i10 < 0) {
            interfaceC21233l.invoke(Integer.valueOf(i10));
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
        interfaceC21233l.invoke(Integer.valueOf(i10));
        throw null;
    }

    /* JADX INFO: renamed from: Y */
    public static <T> T m14443Y(Iterable<? extends T> iterable, int i10) {
        if (iterable instanceof List) {
            return (T) m14449e0(i10, (List) iterable);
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

    /* JADX INFO: renamed from: Z */
    public static ArrayList m14444Z(Iterable iterable) {
        C19981l.m26525g(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> T m14445a0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m14446b0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> T m14446b0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> T m14447c0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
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

    /* JADX INFO: renamed from: d0 */
    public static <T> T m14448d0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: e0 */
    public static Object m14449e0(int i10, List list) {
        C19981l.m26525g(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> Set<T> m14450f0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(other, "other");
        Set<T> setM14431Q0 = m14431Q0(iterable);
        setM14431Q0.retainAll(C10080s.m14403G(other));
        return setM14431Q0;
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m14451g0(Iterable iterable, StringBuilder buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(buffer, "buffer");
        C19981l.m26525g(separator, "separator");
        C19981l.m26525g(prefix, "prefix");
        C19981l.m26525g(postfix, "postfix");
        buffer.append(prefix);
        int i10 = 0;
        for (Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            C1727r.m2952b(buffer, obj, interfaceC21233l);
        }
        buffer.append(postfix);
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ void m14452h0(Iterable iterable, StringBuilder sb2, String str, String str2, String str3, InterfaceC21233l interfaceC21233l, int i10) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        if ((i10 & 64) != 0) {
            interfaceC21233l = null;
        }
        m14451g0(iterable, sb2, str, str2, str3, interfaceC21233l);
    }

    /* JADX INFO: renamed from: i0 */
    public static String m14453i0(Iterable iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(separator, "separator");
        C19981l.m26525g(prefix, "prefix");
        C19981l.m26525g(postfix, "postfix");
        StringBuilder sb2 = new StringBuilder();
        m14451g0(iterable, sb2, separator, prefix, postfix, interfaceC21233l);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ String m14454j0(Iterable iterable, String str, String str2, String str3, InterfaceC21233l interfaceC21233l, int i10) {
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
            interfaceC21233l = null;
        }
        return m14453i0(iterable, str, str2, str3, interfaceC21233l);
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> T m14455k0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m14456l0((List) iterable);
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

    /* JADX INFO: renamed from: l0 */
    public static <T> T m14456l0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C10076o.m14389s(list));
    }

    /* JADX INFO: renamed from: m0 */
    public static <T> T m14457m0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return (T) C2533x.m4042b(1, list);
    }

    /* JADX INFO: renamed from: n0 */
    public static <T extends Comparable<? super T>> T m14458n0(Iterable<? extends T> iterable) {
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

    /* JADX INFO: renamed from: o0 */
    public static Float m14459o0(Iterable<Float> iterable) {
        C19981l.m26525g(iterable, "<this>");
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

    /* JADX INFO: renamed from: p0 */
    public static Float m14460p0(Iterable<Float> iterable) {
        C19981l.m26525g(iterable, "<this>");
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

    /* JADX INFO: renamed from: q0 */
    public static ArrayList m14461q0(List list, Object obj) {
        C19981l.m26525g(list, "<this>");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        boolean z10 = false;
        for (Object obj2 : list) {
            boolean z11 = true;
            if (!z10 && C19981l.m26521c(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r0 */
    public static <T> List<T> m14462r0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        C19981l.m26525g(iterable, "<this>");
        C19981l.m26525g(elements, "elements");
        Collection collectionM14403G = C10080s.m14403G(elements);
        if (collectionM14403G.isEmpty()) {
            return m14426M0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t9 : iterable) {
            if (!collectionM14403G.contains(t9)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s0 */
    public static ArrayList m14463s0(Iterable iterable, Iterable iterable2) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m14465u0(iterable2, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        C10080s.m14400D(iterable, arrayList);
        C10080s.m14400D(iterable2, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: t0 */
    public static ArrayList m14464t0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return m14466v0(obj, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        C10080s.m14400D(iterable, arrayList);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: u0 */
    public static ArrayList m14465u0(Iterable elements, Collection collection) {
        C19981l.m26525g(collection, "<this>");
        C19981l.m26525g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C10080s.m14400D(elements, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: v0 */
    public static ArrayList m14466v0(Object obj, Collection collection) {
        C19981l.m26525g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: w0 */
    public static Object m14467w0(Collection collection, AbstractC23209c.a random) {
        C19981l.m26525g(collection, "<this>");
        C19981l.m26525g(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return m14442X(AbstractC23209c.f77437b.m29504e(collection.size()), collection);
    }

    /* JADX INFO: renamed from: x0 */
    public static <T> List<T> m14468x0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m14426M0(iterable);
        }
        List<T> listM14429P0 = m14429P0(iterable);
        Collections.reverse(listM14429P0);
        return listM14429P0;
    }

    /* JADX INFO: renamed from: y0 */
    public static <T> T m14469y0(Iterable<? extends T> iterable) {
        C19981l.m26525g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m14470z0((List) iterable);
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

    /* JADX INFO: renamed from: z0 */
    public static <T> T m14470z0(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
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
