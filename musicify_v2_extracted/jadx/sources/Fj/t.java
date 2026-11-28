package Fj;

import J3.C1358q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p042bi.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class t extends p {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> i<T> A(i<? extends T> iVar, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return iVar;
        }
        return iVar instanceof c ? ((c) iVar).a(i10) : new b(iVar, i10);
    }

    public static <T> T B(i<? extends T> iVar, int i10) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i10 + '.');
        }
        int i11 = 0;
        for (T t9 : iVar) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t9;
            }
            i11 = i12;
        }
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i10 + '.');
    }

    public static e C(i iVar, p308oi.l predicate) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(predicate, "predicate");
        return new e(iVar, false, predicate);
    }

    public static <T> T D(i<? extends T> iVar) {
        Iterator<? extends T> it = iVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static <T> T E(i<? extends T> iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Iterator<? extends T> it = iVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static String F(i iVar, String separator, com.apple.android.music.data.emoji.db.dao.d dVar, int i10) {
        if ((i10 & 1) != 0) {
            separator = ", ";
        }
        if ((i10 & 32) != 0) {
            dVar = null;
        }
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(separator, "separator");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i11 = 0;
        for (Object obj : iVar) {
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) separator);
            }
            Gj.r.b(sb2, obj, dVar);
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static <T> T G(i<? extends T> iVar) {
        Iterator<? extends T> it = iVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static x H(i iVar, p308oi.l transform) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(transform, "transform");
        return new x(iVar, transform);
    }

    public static e I(i iVar, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return C(new x(iVar, lVar), new q(0));
    }

    public static f J(i iVar, i iVar2) {
        return p.v(p042bi.n.L(new i[]{iVar, iVar2}), new Ec.a(1));
    }

    public static f K(i iVar, Object obj) {
        return p.v(p042bi.n.L(new i[]{iVar, p042bi.n.L(new Object[]{obj})}), new Ec.a(1));
    }

    public static <T> i<T> L(i<? extends T> iVar, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        if (i10 == 0) {
            return d.f4468a;
        }
        return iVar instanceof c ? ((c) iVar).b(i10) : new v(iVar, i10);
    }

    public static <T> List<T> M(i<? extends T> iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Iterator<? extends T> it = iVar.iterator();
        if (!it.hasNext()) {
            return p042bi.x.f36258a;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return Bd.c.l(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static <T> Set<T> N(i<? extends T> iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Iterator<? extends T> it = iVar.iterator();
        if (!it.hasNext()) {
            return z.f36260a;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return G.b.m(next);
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
    public static <T> boolean y(i<? extends T> iVar, T t9) {
        int i10 = 0;
        for (T t10 : iVar) {
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            if (kotlin.jvm.internal.l.c(t9, t10)) {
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

    public static <T> int z(i<? extends T> iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        Iterator<? extends T> it = iVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                p042bi.o.y();
                throw null;
            }
        }
        return i10;
    }
}
