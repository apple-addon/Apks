package p298O4;

import android.os.Bundle;
import bi.C10060L;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.music.library3.C12947Q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p296O2.C4315j;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;

/* JADX INFO: renamed from: O4.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4363U {

    /* JADX INFO: renamed from: a */
    public final C4315j f14886a = new C4315j();

    /* JADX INFO: renamed from: b */
    public final C4901y0 f14887b;

    /* JADX INFO: renamed from: c */
    public final C4901y0 f14888c;

    /* JADX INFO: renamed from: d */
    public boolean f14889d;

    /* JADX INFO: renamed from: e */
    public final C4875l0 f14890e;

    /* JADX INFO: renamed from: f */
    public final C4875l0 f14891f;

    public AbstractC4363U() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(C10085x.f36819a);
        this.f14887b = c4901y0M7132a;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(C10087z.f36821a);
        this.f14888c = c4901y0M7132a2;
        this.f14890e = C12947Q0.m16676f(c4901y0M7132a);
        this.f14891f = C12947Q0.m16676f(c4901y0M7132a2);
    }

    /* JADX INFO: renamed from: a */
    public abstract C4386s mo6699a(C4350G c4350g, Bundle bundle);

    /* JADX INFO: renamed from: b */
    public void mo6700b(C4386s entry) {
        C19981l.m26525g(entry, "entry");
        C4901y0 c4901y0 = this.f14888c;
        LinkedHashSet linkedHashSetM14335r = C10060L.m14335r((Set) c4901y0.getValue(), entry);
        c4901y0.getClass();
        c4901y0.m7131j(null, linkedHashSetM14335r);
    }

    /* JADX INFO: renamed from: c */
    public final void m6701c(C4386s c4386s) {
        int iNextIndex;
        synchronized (this.f14886a) {
            try {
                ArrayList arrayListM14428O0 = C10083v.m14428O0((Collection) this.f14890e.f16334a.getValue());
                ListIterator listIterator = arrayListM14428O0.listIterator(arrayListM14428O0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (C19981l.m26521c(((C4386s) listIterator.previous()).f14913f, c4386s.f14913f)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayListM14428O0.set(iNextIndex, c4386s);
                C4901y0 c4901y0 = this.f14887b;
                c4901y0.getClass();
                c4901y0.m7131j(null, arrayListM14428O0);
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6702d(C4386s c4386s) {
        List list = (List) this.f14890e.f16334a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            C4386s c4386s2 = (C4386s) listIterator.previous();
            if (C19981l.m26521c(c4386s2.f14913f, c4386s.f14913f)) {
                C4901y0 c4901y0 = this.f14888c;
                LinkedHashSet linkedHashSetM14339v = C10060L.m14339v(C10060L.m14339v((Set) c4901y0.getValue(), c4386s2), c4386s);
                c4901y0.getClass();
                c4901y0.m7131j(null, linkedHashSetM14339v);
                m6701c(c4386s);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: e */
    public void mo6703e(C4386s c4386s, boolean z10) {
        synchronized (this.f14886a) {
            try {
                C4901y0 c4901y0 = this.f14887b;
                Iterable iterable = (Iterable) c4901y0.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (C19981l.m26521c((C4386s) obj, c4386s)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                c4901y0.getClass();
                c4901y0.m7131j(null, arrayList);
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m6704f(C4386s c4386s, boolean z10) {
        Object objPrevious;
        C4901y0 c4901y0 = this.f14888c;
        Iterable iterable = (Iterable) c4901y0.getValue();
        boolean z11 = iterable instanceof Collection;
        C4875l0 c4875l0 = this.f14890e;
        if (!z11 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C4386s) it.next()) == c4386s) {
                    Iterable iterable2 = (Iterable) c4875l0.f16334a.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C4386s) it2.next()) == c4386s) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        LinkedHashSet linkedHashSetM14339v = C10060L.m14339v((Set) c4901y0.getValue(), c4386s);
        c4901y0.getClass();
        c4901y0.m7131j(null, linkedHashSetM14339v);
        List list = (List) c4875l0.f16334a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C4386s c4386s2 = (C4386s) objPrevious;
            if (!C19981l.m26521c(c4386s2, c4386s) && ((List) c4875l0.f16334a.getValue()).lastIndexOf(c4386s2) < ((List) c4875l0.f16334a.getValue()).lastIndexOf(c4386s)) {
                break;
            }
        }
        C4386s c4386s3 = (C4386s) objPrevious;
        if (c4386s3 != null) {
            LinkedHashSet linkedHashSetM14339v2 = C10060L.m14339v((Set) c4901y0.getValue(), c4386s3);
            c4901y0.getClass();
            c4901y0.m7131j(null, linkedHashSetM14339v2);
        }
        mo6703e(c4386s, z10);
    }

    /* JADX INFO: renamed from: g */
    public void mo6705g(C4386s c4386s) {
        C4901y0 c4901y0 = this.f14888c;
        LinkedHashSet linkedHashSetM14339v = C10060L.m14339v((Set) c4901y0.getValue(), c4386s);
        c4901y0.getClass();
        c4901y0.m7131j(null, linkedHashSetM14339v);
    }

    /* JADX INFO: renamed from: h */
    public void mo6706h(C4386s backStackEntry) {
        C19981l.m26525g(backStackEntry, "backStackEntry");
        synchronized (this.f14886a) {
            C4901y0 c4901y0 = this.f14887b;
            ArrayList arrayListM14466v0 = C10083v.m14466v0(backStackEntry, (Collection) c4901y0.getValue());
            c4901y0.getClass();
            c4901y0.m7131j(null, arrayListM14466v0);
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6707i(C4386s c4386s) {
        C4901y0 c4901y0 = this.f14888c;
        Iterable iterable = (Iterable) c4901y0.getValue();
        boolean z10 = iterable instanceof Collection;
        C4875l0 c4875l0 = this.f14890e;
        if (!z10 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C4386s) it.next()) == c4386s) {
                    Iterable iterable2 = (Iterable) c4875l0.f16334a.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((C4386s) it2.next()) == c4386s) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        C4386s c4386s2 = (C4386s) C10083v.m14457m0((List) c4875l0.f16334a.getValue());
        if (c4386s2 != null) {
            LinkedHashSet linkedHashSetM14339v = C10060L.m14339v((Set) c4901y0.getValue(), c4386s2);
            c4901y0.getClass();
            c4901y0.m7131j(null, linkedHashSetM14339v);
        }
        LinkedHashSet linkedHashSetM14339v2 = C10060L.m14339v((Set) c4901y0.getValue(), c4386s);
        c4901y0.getClass();
        c4901y0.m7131j(null, linkedHashSetM14339v2);
        mo6706h(c4386s);
    }
}
