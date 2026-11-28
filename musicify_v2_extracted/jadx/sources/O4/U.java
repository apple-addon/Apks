package O4;

import Qj.l0;
import Qj.y0;
import Qj.z0;
import android.os.Bundle;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O2.j f14698a = new O2.j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0 f14699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f14700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f14702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0 f14703f;

    public U() {
        y0 y0VarA = z0.a(p042bi.x.f36258a);
        this.f14699b = y0VarA;
        y0 y0VarA2 = z0.a(p042bi.z.f36260a);
        this.f14700c = y0VarA2;
        this.f14702e = Q0.f(y0VarA);
        this.f14703f = Q0.f(y0VarA2);
    }

    public abstract C1808s a(G g10, Bundle bundle);

    public void b(C1808s entry) {
        kotlin.jvm.internal.l.g(entry, "entry");
        y0 y0Var = this.f14700c;
        LinkedHashSet linkedHashSetR = p042bi.L.r((Set) y0Var.getValue(), entry);
        y0Var.getClass();
        y0Var.j(null, linkedHashSetR);
    }

    public final void c(C1808s c1808s) {
        int iNextIndex;
        synchronized (this.f14698a) {
            try {
                ArrayList arrayListO0 = p042bi.v.O0((Collection) this.f14702e.f16135a.getValue());
                ListIterator listIterator = arrayListO0.listIterator(arrayListO0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (kotlin.jvm.internal.l.c(((C1808s) listIterator.previous()).f14725f, c1808s.f14725f)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListO0.set(iNextIndex, c1808s);
                y0 y0Var = this.f14699b;
                y0Var.getClass();
                y0Var.j(null, arrayListO0);
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(C1808s c1808s) {
        List list = (List) this.f14702e.f16135a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            C1808s c1808s2 = (C1808s) listIterator.previous();
            if (kotlin.jvm.internal.l.c(c1808s2.f14725f, c1808s.f14725f)) {
                y0 y0Var = this.f14700c;
                LinkedHashSet linkedHashSetV = p042bi.L.v(p042bi.L.v((Set) y0Var.getValue(), c1808s2), c1808s);
                y0Var.getClass();
                y0Var.j(null, linkedHashSetV);
                c(c1808s);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void e(C1808s c1808s, boolean z10) {
        synchronized (this.f14698a) {
            try {
                y0 y0Var = this.f14699b;
                Iterable iterable = (Iterable) y0Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (kotlin.jvm.internal.l.c((C1808s) obj, c1808s)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                y0Var.getClass();
                y0Var.j(null, arrayList);
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void f(C1808s c1808s, boolean z10) {
        Object objPrevious;
        y0 y0Var = this.f14700c;
        Iterable iterable = (Iterable) y0Var.getValue();
        boolean z11 = iterable instanceof Collection;
        l0 l0Var = this.f14702e;
        if (!z11 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C1808s) it.next()) == c1808s) {
                    Iterable iterable2 = (Iterable) l0Var.f16135a.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C1808s) it2.next()) == c1808s) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        LinkedHashSet linkedHashSetV = p042bi.L.v((Set) y0Var.getValue(), c1808s);
        y0Var.getClass();
        y0Var.j(null, linkedHashSetV);
        List list = (List) l0Var.f16135a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C1808s c1808s2 = (C1808s) objPrevious;
            if (!kotlin.jvm.internal.l.c(c1808s2, c1808s) && ((List) l0Var.f16135a.getValue()).lastIndexOf(c1808s2) < ((List) l0Var.f16135a.getValue()).lastIndexOf(c1808s)) {
                break;
            }
        }
        C1808s c1808s3 = (C1808s) objPrevious;
        if (c1808s3 != null) {
            LinkedHashSet linkedHashSetV2 = p042bi.L.v((Set) y0Var.getValue(), c1808s3);
            y0Var.getClass();
            y0Var.j(null, linkedHashSetV2);
        }
        e(c1808s, z10);
    }

    public void g(C1808s c1808s) {
        y0 y0Var = this.f14700c;
        LinkedHashSet linkedHashSetV = p042bi.L.v((Set) y0Var.getValue(), c1808s);
        y0Var.getClass();
        y0Var.j(null, linkedHashSetV);
    }

    public void h(C1808s backStackEntry) {
        kotlin.jvm.internal.l.g(backStackEntry, "backStackEntry");
        synchronized (this.f14698a) {
            y0 y0Var = this.f14699b;
            ArrayList arrayListV0 = p042bi.v.v0(backStackEntry, (Collection) y0Var.getValue());
            y0Var.getClass();
            y0Var.j(null, arrayListV0);
            Unit unit = Unit.f62964a;
        }
    }

    public final void i(C1808s c1808s) {
        y0 y0Var = this.f14700c;
        Iterable iterable = (Iterable) y0Var.getValue();
        boolean z10 = iterable instanceof Collection;
        l0 l0Var = this.f14702e;
        if (!z10 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C1808s) it.next()) == c1808s) {
                    Iterable iterable2 = (Iterable) l0Var.f16135a.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((C1808s) it2.next()) == c1808s) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        C1808s c1808s2 = (C1808s) p042bi.v.m0((List) l0Var.f16135a.getValue());
        if (c1808s2 != null) {
            LinkedHashSet linkedHashSetV = p042bi.L.v((Set) y0Var.getValue(), c1808s2);
            y0Var.getClass();
            y0Var.j(null, linkedHashSetV);
        }
        LinkedHashSet linkedHashSetV2 = p042bi.L.v((Set) y0Var.getValue(), c1808s);
        y0Var.getClass();
        y0Var.j(null, linkedHashSetV2);
        h(c1808s);
    }
}
