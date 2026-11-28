package de;

import android.util.SparseIntArray;
import be.C10004n;
import ge.C18731a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: de.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18115T extends C18127h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18123d f58269a;

    public C18115T(C18123d c18123d) {
        Objects.requireNonNull(c18123d);
        this.f58269a = c18123d;
    }

    @Override // de.C18127h.a
    public final void onStatusUpdated() {
        C18123d c18123d = this.f58269a;
        long jM24098i = c18123d.m24098i();
        if (jM24098i != c18123d.f58286b) {
            c18123d.f58286b = jM24098i;
            c18123d.m24094e();
            if (c18123d.f58286b != 0) {
                c18123d.m24095f();
            }
        }
    }

    @Override // de.C18127h.a
    public final void zzb(int[] iArr) {
        ArrayList arrayListM24855f = C18731a.m24855f(iArr);
        C18123d c18123d = this.f58269a;
        if (c18123d.f58288d.equals(arrayListM24855f)) {
            return;
        }
        c18123d.m24099j();
        c18123d.f58290f.evictAll();
        c18123d.f58291g.clear();
        c18123d.f58288d = arrayListM24855f;
        c18123d.m24096g();
        c18123d.m24101l();
        c18123d.m24100k();
    }

    @Override // de.C18127h.a
    public final void zzc(int[] iArr, int i10) {
        int size;
        if (i10 == 0) {
            size = this.f58269a.f58288d.size();
        } else {
            C18123d c18123d = this.f58269a;
            size = c18123d.f58289e.get(i10, -1);
            if (size == -1) {
                c18123d.m24095f();
                return;
            }
        }
        int length = iArr.length;
        C18123d c18123d2 = this.f58269a;
        c18123d2.m24099j();
        c18123d2.f58288d.addAll(size, C18731a.m24855f(iArr));
        c18123d2.m24096g();
        Set set = c18123d2.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((C18123d.a) it.next()).itemsInsertedInRange(size, length);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c18123d2.m24100k();
    }

    @Override // de.C18127h.a
    public final void zzd(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int length = iArr.length;
            C18123d c18123d = this.f58269a;
            if (i10 >= length) {
                Collections.sort(arrayList);
                c18123d.m24099j();
                c18123d.m24097h(C18731a.m24854e(arrayList));
                c18123d.m24100k();
                return;
            }
            int i11 = iArr[i10];
            c18123d.f58290f.remove(Integer.valueOf(i11));
            int i12 = c18123d.f58289e.get(i11, -1);
            if (i12 == -1) {
                c18123d.m24095f();
                return;
            } else {
                arrayList.add(Integer.valueOf(i12));
                i10++;
            }
        }
    }

    @Override // de.C18127h.a
    public final void zze(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            C18123d c18123d = this.f58269a;
            c18123d.f58290f.remove(Integer.valueOf(i10));
            SparseIntArray sparseIntArray = c18123d.f58289e;
            int i11 = sparseIntArray.get(i10, -1);
            if (i11 == -1) {
                c18123d.m24095f();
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
        C18123d c18123d2 = this.f58269a;
        c18123d2.m24099j();
        c18123d2.f58288d.removeAll(C18731a.m24855f(iArr));
        c18123d2.m24096g();
        int[] iArrM24854e = C18731a.m24854e(arrayList);
        Set set = c18123d2.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((C18123d.a) it.next()).itemsRemovedAtIndexes(iArrM24854e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c18123d2.m24100k();
    }

    @Override // de.C18127h.a
    public final void zzf(C10004n[] c10004nArr) {
        HashSet hashSet = new HashSet();
        C18123d c18123d = this.f58269a;
        ArrayList arrayList = c18123d.f58291g;
        arrayList.clear();
        int i10 = 0;
        while (true) {
            int length = c10004nArr.length;
            SparseIntArray sparseIntArray = c18123d.f58289e;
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
                c18123d.m24099j();
                c18123d.m24097h(C18731a.m24854e(arrayList2));
                c18123d.m24100k();
                return;
            }
            C10004n c10004n = c10004nArr[i10];
            int i12 = c10004n.f36601b;
            c18123d.f58290f.put(Integer.valueOf(i12), c10004n);
            int i13 = sparseIntArray.get(i12, -1);
            if (i13 == -1) {
                c18123d.m24095f();
                return;
            } else {
                hashSet.add(Integer.valueOf(i13));
                i10++;
            }
        }
    }

    @Override // de.C18127h.a
    public final void zzg(List list, List list2, int i10) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (i10 == 0) {
            size = this.f58269a.f58288d.size();
        } else if (list2.isEmpty()) {
            this.f58269a.f58285a.m24858c("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]);
            size = -1;
        } else {
            SparseIntArray sparseIntArray = this.f58269a.f58289e;
            size = sparseIntArray.get(i10, -1);
            if (size == -1) {
                size = sparseIntArray.get(((Integer) list2.get(0)).intValue(), -1);
            }
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            C18123d c18123d = this.f58269a;
            int i11 = c18123d.f58289e.get(iIntValue, -1);
            if (i11 == -1) {
                c18123d.m24095f();
                return;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        C18123d c18123d2 = this.f58269a;
        c18123d2.m24099j();
        c18123d2.f58288d = list;
        c18123d2.m24096g();
        Set set = c18123d2.f58298n;
        synchronized (set) {
            try {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((C18123d.a) it2.next()).itemsReorderedAtIndexes(arrayList, size);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c18123d2.m24100k();
    }

    @Override // de.C18127h.a
    public final void zzh() {
        this.f58269a.m24095f();
    }
}
