package p042bi;

import B3.b;
import Bd.c;
import J3.C1358q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o extends c {
    public static <T> ArrayList<T> p(T... tArr) {
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new C3147k(tArr, true));
    }

    public static int q(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        l.g(arrayList, "<this>");
        x(arrayList.size(), size);
        int i10 = size - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int iG = com.apple.android.music.library3.librarypin.o.g((Comparable) arrayList.get(i12), comparable);
            if (iG < 0) {
                i11 = i12 + 1;
            } else {
                if (iG <= 0) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static f r(Collection<?> collection) {
        l.g(collection, "<this>");
        return new f(0, collection.size() - 1, 1);
    }

    public static <T> int s(List<? extends T> list) {
        l.g(list, "<this>");
        return list.size() - 1;
    }

    public static <T> List<T> t(T... elements) {
        l.g(elements, "elements");
        return elements.length > 0 ? C5335f0.d(elements) : x.f36258a;
    }

    public static <T> List<T> u(T t9) {
        return t9 != null ? c.l(t9) : x.f36258a;
    }

    public static ArrayList v(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C3147k(objArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> w(List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : c.l(list.get(0));
        }
        return x.f36258a;
    }

    public static final void x(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(C1358q.d(i11, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (i11 > i10) {
            throw new IndexOutOfBoundsException(b.a("toIndex (", i11, ") is greater than size (", i10, ")."));
        }
    }

    public static void y() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void z() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
