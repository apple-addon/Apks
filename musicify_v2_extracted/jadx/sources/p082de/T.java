package p082de;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p038be.C3125n;
import p146ge.C4992a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends C4929h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4925d f56763a;

    public T(C4925d c4925d) {
        Objects.requireNonNull(c4925d);
        this.f56763a = c4925d;
    }

    @Override // p082de.C4929h.a
    public final void onStatusUpdated() {
        C4925d c4925d = this.f56763a;
        long jI = c4925d.i();
        if (jI != c4925d.f56780b) {
            c4925d.f56780b = jI;
            c4925d.e();
            if (c4925d.f56780b != 0) {
                c4925d.f();
            }
        }
    }

    @Override // p082de.C4929h.a
    public final void zzb(int[] iArr) {
        ArrayList arrayListF = C4992a.f(iArr);
        C4925d c4925d = this.f56763a;
        if (c4925d.f56782d.equals(arrayListF)) {
            return;
        }
        c4925d.j();
        c4925d.f56784f.evictAll();
        c4925d.f56785g.clear();
        c4925d.f56782d = arrayListF;
        c4925d.g();
        c4925d.l();
        c4925d.k();
    }

    @Override // p082de.C4929h.a
    public final void zzc(int[] iArr, int i10) {
        int size;
        if (i10 == 0) {
            size = this.f56763a.f56782d.size();
        } else {
            C4925d c4925d = this.f56763a;
            size = c4925d.f56783e.get(i10, -1);
            if (size == -1) {
                c4925d.f();
                return;
            }
        }
        int length = iArr.length;
        C4925d c4925d2 = this.f56763a;
        c4925d2.j();
        c4925d2.f56782d.addAll(size, C4992a.f(iArr));
        c4925d2.g();
        Set set = c4925d2.f56791n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((C4925d.a) it.next()).itemsInsertedInRange(size, length);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c4925d2.k();
    }

    @Override // p082de.C4929h.a
    public final void zzd(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int length = iArr.length;
            C4925d c4925d = this.f56763a;
            if (i10 >= length) {
                Collections.sort(arrayList);
                c4925d.j();
                c4925d.h(C4992a.e(arrayList));
                c4925d.k();
                return;
            }
            int i11 = iArr[i10];
            c4925d.f56784f.remove(Integer.valueOf(i11));
            int i12 = c4925d.f56783e.get(i11, -1);
            if (i12 == -1) {
                c4925d.f();
                return;
            } else {
                arrayList.add(Integer.valueOf(i12));
                i10++;
            }
        }
    }

    @Override // p082de.C4929h.a
    public final void zze(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            C4925d c4925d = this.f56763a;
            c4925d.f56784f.remove(Integer.valueOf(i10));
            SparseIntArray sparseIntArray = c4925d.f56783e;
            int i11 = sparseIntArray.get(i10, -1);
            if (i11 == -1) {
                c4925d.f();
                return;
            } else {
                sparseIntArray.delete(i10);
                arrayList.add(Integer.valueOf(i11));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList);
        C4925d c4925d2 = this.f56763a;
        c4925d2.j();
        c4925d2.f56782d.removeAll(C4992a.f(iArr));
        c4925d2.g();
        int[] iArrE = C4992a.e(arrayList);
        Set set = c4925d2.f56791n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((C4925d.a) it.next()).itemsRemovedAtIndexes(iArrE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c4925d2.k();
    }

    @Override // p082de.C4929h.a
    public final void zzf(C3125n[] c3125nArr) {
        HashSet hashSet = new HashSet();
        C4925d c4925d = this.f56763a;
        ArrayList arrayList = c4925d.f56785g;
        arrayList.clear();
        int i10 = 0;
        while (true) {
            int length = c3125nArr.length;
            SparseIntArray sparseIntArray = c4925d.f56783e;
            if (i10 >= length) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int i11 = sparseIntArray.get(((Integer) it.next()).intValue(), -1);
                    if (i11 != -1) {
                        hashSet.add(Integer.valueOf(i11));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                c4925d.j();
                c4925d.h(C4992a.e(arrayList2));
                c4925d.k();
                return;
            }
            C3125n c3125n = c3125nArr[i10];
            int i12 = c3125n.f36042b;
            c4925d.f56784f.put(Integer.valueOf(i12), c3125n);
            int i13 = sparseIntArray.get(i12, -1);
            if (i13 == -1) {
                c4925d.f();
                return;
            } else {
                hashSet.add(Integer.valueOf(i13));
                i10++;
            }
        }
    }

    @Override // p082de.C4929h.a
    public final void zzg(List list, List list2, int i10) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (i10 == 0) {
            size = this.f56763a.f56782d.size();
        } else if (list2.isEmpty()) {
            this.f56763a.f56779a.c("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]);
            size = -1;
        } else {
            SparseIntArray sparseIntArray = this.f56763a.f56783e;
            size = sparseIntArray.get(i10, -1);
            if (size == -1) {
                size = sparseIntArray.get(((Integer) list2.get(0)).intValue(), -1);
            }
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            C4925d c4925d = this.f56763a;
            int i11 = c4925d.f56783e.get(iIntValue, -1);
            if (i11 == -1) {
                c4925d.f();
                return;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        C4925d c4925d2 = this.f56763a;
        c4925d2.j();
        c4925d2.f56782d = list;
        c4925d2.g();
        Set set = c4925d2.f56791n;
        synchronized (set) {
            try {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((C4925d.a) it2.next()).itemsReorderedAtIndexes(arrayList, size);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c4925d2.k();
    }

    @Override // p082de.C4929h.a
    public final void zzh() {
        this.f56763a.f();
    }
}
