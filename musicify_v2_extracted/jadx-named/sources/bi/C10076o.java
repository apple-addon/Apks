package bi;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p025B3.C0230b;
import p035Bd.C0354c;
import p195J3.C2519q;
import p902ui.C23535f;

/* JADX INFO: renamed from: bi.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10076o extends C0354c {
    /* JADX INFO: renamed from: p */
    public static <T> ArrayList<T> m14386p(T... tArr) {
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new C10072k(tArr, true));
    }

    /* JADX INFO: renamed from: q */
    public static int m14387q(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        C19981l.m26525g(arrayList, "<this>");
        m14394x(arrayList.size(), size);
        int i10 = size - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int iM16732g = C13017o.m16732g((Comparable) arrayList.get(i12), comparable);
            if (iM16732g < 0) {
                i11 = i12 + 1;
            } else {
                if (iM16732g <= 0) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: r */
    public static C23535f m14388r(Collection<?> collection) {
        C19981l.m26525g(collection, "<this>");
        return new C23535f(0, collection.size() - 1, 1);
    }

    /* JADX INFO: renamed from: s */
    public static <T> int m14389s(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: t */
    public static <T> List<T> m14390t(T... elements) {
        C19981l.m26525g(elements, "elements");
        return elements.length > 0 ? C20236f0.m26722d(elements) : C10085x.f36819a;
    }

    /* JADX INFO: renamed from: u */
    public static <T> List<T> m14391u(T t9) {
        return t9 != null ? C0354c.m568l(t9) : C10085x.f36819a;
    }

    /* JADX INFO: renamed from: v */
    public static ArrayList m14392v(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C10072k(objArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public static final <T> List<T> m14393w(List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C0354c.m568l(list.get(0));
        }
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: x */
    public static final void m14394x(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i11, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (i11 > i10) {
            throw new IndexOutOfBoundsException(C0230b.m479a("toIndex (", i11, ") is greater than size (", i10, ")."));
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m14395y() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: z */
    public static void m14396z() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
