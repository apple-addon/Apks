package p128Fj;

import bi.C10075n;
import bi.C10076o;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.music.data.emoji.p584db.dao.C12327d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p100Ec.C1058a;
import p129G.C1477b;
import p149Gj.C1727r;
import p195J3.C2519q;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Fj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1471t extends C1467p {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public static <T> InterfaceC1460i<T> m2509A(InterfaceC1460i<? extends T> interfaceC1460i, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return interfaceC1460i;
        }
        return interfaceC1460i instanceof InterfaceC1454c ? ((InterfaceC1454c) interfaceC1460i).mo2496a(i10) : new C1453b(interfaceC1460i, i10);
    }

    /* JADX INFO: renamed from: B */
    public static <T> T m2510B(InterfaceC1460i<? extends T> interfaceC1460i, int i10) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i10 + '.');
        }
        int i11 = 0;
        for (T t9 : interfaceC1460i) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t9;
            }
            i11 = i12;
        }
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i10 + '.');
    }

    /* JADX INFO: renamed from: C */
    public static C1456e m2511C(InterfaceC1460i interfaceC1460i, InterfaceC21233l predicate) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        C19981l.m26525g(predicate, "predicate");
        return new C1456e(interfaceC1460i, false, predicate);
    }

    /* JADX INFO: renamed from: D */
    public static <T> T m2512D(InterfaceC1460i<? extends T> interfaceC1460i) {
        Iterator<? extends T> it = interfaceC1460i.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    /* JADX INFO: renamed from: E */
    public static <T> T m2513E(InterfaceC1460i<? extends T> interfaceC1460i) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        Iterator<? extends T> it = interfaceC1460i.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static String m2514F(InterfaceC1460i interfaceC1460i, String separator, C12327d c12327d, int i10) {
        if ((i10 & 1) != 0) {
            separator = ", ";
        }
        if ((i10 & 32) != 0) {
            c12327d = null;
        }
        C19981l.m26525g(interfaceC1460i, "<this>");
        C19981l.m26525g(separator, "separator");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i11 = 0;
        for (Object obj : interfaceC1460i) {
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) separator);
            }
            C1727r.m2952b(sb2, obj, c12327d);
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: G */
    public static <T> T m2515G(InterfaceC1460i<? extends T> interfaceC1460i) {
        Iterator<? extends T> it = interfaceC1460i.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: H */
    public static C1475x m2516H(InterfaceC1460i interfaceC1460i, InterfaceC21233l transform) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        C19981l.m26525g(transform, "transform");
        return new C1475x(interfaceC1460i, transform);
    }

    /* JADX INFO: renamed from: I */
    public static C1456e m2517I(InterfaceC1460i interfaceC1460i, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        return m2511C(new C1475x(interfaceC1460i, interfaceC21233l), new C1468q(0));
    }

    /* JADX INFO: renamed from: J */
    public static C1457f m2518J(InterfaceC1460i interfaceC1460i, InterfaceC1460i interfaceC1460i2) {
        return C1467p.m2506v(C10075n.m14352L(new InterfaceC1460i[]{interfaceC1460i, interfaceC1460i2}), new C1058a(1));
    }

    /* JADX INFO: renamed from: K */
    public static C1457f m2519K(InterfaceC1460i interfaceC1460i, Object obj) {
        return C1467p.m2506v(C10075n.m14352L(new InterfaceC1460i[]{interfaceC1460i, C10075n.m14352L(new Object[]{obj})}), new C1058a(1));
    }

    /* JADX INFO: renamed from: L */
    public static <T> InterfaceC1460i<T> m2520L(InterfaceC1460i<? extends T> interfaceC1460i, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return C1455d.f4488a;
        }
        return interfaceC1460i instanceof InterfaceC1454c ? ((InterfaceC1454c) interfaceC1460i).mo2497b(i10) : new C1473v(interfaceC1460i, i10);
    }

    /* JADX INFO: renamed from: M */
    public static <T> List<T> m2521M(InterfaceC1460i<? extends T> interfaceC1460i) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        Iterator<? extends T> it = interfaceC1460i.iterator();
        if (!it.hasNext()) {
            return C10085x.f36819a;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C0354c.m568l(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N */
    public static <T> Set<T> m2522N(InterfaceC1460i<? extends T> interfaceC1460i) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        Iterator<? extends T> it = interfaceC1460i.iterator();
        if (!it.hasNext()) {
            return C10087z.f36821a;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C1477b.m2539m(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026 A[RETURN] */
    /* JADX INFO: renamed from: y */
    public static <T> boolean m2523y(InterfaceC1460i<? extends T> interfaceC1460i, T t9) {
        int i10 = 0;
        for (T t10 : interfaceC1460i) {
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            if (C19981l.m26521c(t9, t10)) {
                if (i10 >= 0) {
                    return true;
                }
                return false;
            }
            i10++;
        }
        i10 = -1;
        if (i10 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static <T> int m2524z(InterfaceC1460i<? extends T> interfaceC1460i) {
        C19981l.m26525g(interfaceC1460i, "<this>");
        Iterator<? extends T> it = interfaceC1460i.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                C10076o.m14395y();
                throw null;
            }
        }
        return i10;
    }
}
