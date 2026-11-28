package de;

import android.os.Looper;
import android.util.SparseIntArray;
import be.C10004n;
import be.C10006p;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import ge.C18731a;
import ge.C18732b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ke.InterfaceC19930k;
import ke.InterfaceC19931l;
import ne.C20856m;
import p195J3.C2495e;

/* JADX INFO: renamed from: de.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18123d {

    /* JADX INFO: renamed from: b */
    public long f58286b;

    /* JADX INFO: renamed from: c */
    public final C18127h f58287c;

    /* JADX INFO: renamed from: f */
    public final C18112P f58290f;

    /* JADX INFO: renamed from: l */
    public BasePendingResult f58296l;

    /* JADX INFO: renamed from: m */
    public BasePendingResult f58297m;

    /* JADX INFO: renamed from: n */
    public final Set f58298n = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a */
    public final C18732b f58285a = new C18732b("MediaQueue", null);

    /* JADX INFO: renamed from: i */
    public final int f58293i = Math.max(20, 1);

    /* JADX INFO: renamed from: d */
    public List f58288d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final SparseIntArray f58289e = new SparseIntArray();

    /* JADX INFO: renamed from: g */
    public final ArrayList f58291g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final ArrayDeque f58292h = new ArrayDeque(20);

    /* JADX INFO: renamed from: j */
    public final HandlerC16861s0 f58294j = new HandlerC16861s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    public final C18111O f58295k = new C18111O(this);

    public C18123d(C18127h c18127h) {
        this.f58287c = c18127h;
        c18127h.m24145t(new C18115T(this));
        this.f58290f = new C18112P(this);
        this.f58286b = m24098i();
        m24095f();
    }

    /* JADX INFO: renamed from: a */
    public final C10004n m24090a(int i10) {
        C20856m.m27423d("Must be called from the main thread.");
        if (i10 < 0 || i10 >= this.f58288d.size()) {
            return null;
        }
        Integer num = (Integer) this.f58288d.get(i10);
        num.getClass();
        C10004n c10004n = (C10004n) this.f58290f.get(num);
        if (c10004n == null) {
            ArrayDeque arrayDeque = this.f58292h;
            if (!arrayDeque.contains(num)) {
                while (arrayDeque.size() >= this.f58293i) {
                    arrayDeque.removeFirst();
                }
                arrayDeque.add(num);
                HandlerC16861s0 handlerC16861s0 = this.f58294j;
                C18111O c18111o = this.f58295k;
                handlerC16861s0.removeCallbacks(c18111o);
                handlerC16861s0.postDelayed(c18111o, 500L);
            }
        }
        return c10004n;
    }

    /* JADX INFO: renamed from: b */
    public final int m24091b() {
        C20856m.m27423d("Must be called from the main thread.");
        return this.f58288d.size();
    }

    /* JADX INFO: renamed from: c */
    public final int[] m24092c() {
        C20856m.m27423d("Must be called from the main thread.");
        return C18731a.m24854e(this.f58288d);
    }

    /* JADX INFO: renamed from: d */
    public final int m24093d(int i10) {
        C20856m.m27423d("Must be called from the main thread.");
        if (i10 < 0 || i10 >= this.f58288d.size()) {
            return 0;
        }
        return ((Integer) this.f58288d.get(i10)).intValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m24094e() {
        m24099j();
        this.f58288d.clear();
        this.f58289e.clear();
        this.f58290f.evictAll();
        this.f58291g.clear();
        this.f58294j.removeCallbacks(this.f58295k);
        this.f58292h.clear();
        BasePendingResult basePendingResult = this.f58297m;
        if (basePendingResult != null) {
            basePendingResult.m20346c();
            this.f58297m = null;
        }
        BasePendingResult basePendingResult2 = this.f58296l;
        if (basePendingResult2 != null) {
            basePendingResult2.m20346c();
            this.f58296l = null;
        }
        m24101l();
        m24100k();
    }

    /* JADX INFO: renamed from: f */
    public final void m24095f() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResultM24122A;
        C20856m.m27423d("Must be called from the main thread.");
        if (this.f58286b != 0 && (basePendingResult = this.f58297m) == null) {
            if (basePendingResult != null) {
                basePendingResult.m20346c();
                this.f58297m = null;
            }
            BasePendingResult basePendingResult2 = this.f58296l;
            if (basePendingResult2 != null) {
                basePendingResult2.m20346c();
                this.f58296l = null;
            }
            C18127h c18127h = this.f58287c;
            c18127h.getClass();
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127h.m24124B()) {
                C18135p c18135p = new C18135p(c18127h);
                C18127h.m24123D(c18135p);
                basePendingResultM24122A = c18135p;
            } else {
                basePendingResultM24122A = C18127h.m24122A();
            }
            this.f58297m = basePendingResultM24122A;
            basePendingResultM24122A.m20350h(new InterfaceC19931l() { // from class: de.S
                @Override // ke.InterfaceC19931l
                /* JADX INFO: renamed from: a */
                public final void mo17520a(InterfaceC19930k interfaceC19930k) {
                    C18123d c18123d = this.f58268a;
                    c18123d.getClass();
                    Status statusMo5443d = ((C18127h.c) interfaceC19930k).mo5443d();
                    int i10 = statusMo5443d.f54261a;
                    if (i10 != 0) {
                        StringBuilder sbM3981c = C2495e.m3981c(i10, "Error fetching queue item ids, statusCode=", ", statusMessage=");
                        sbM3981c.append(statusMo5443d.f54262b);
                        c18123d.f58285a.m24858c(sbM3981c.toString(), new Object[0]);
                    }
                    c18123d.f58297m = null;
                    if (c18123d.f58292h.isEmpty()) {
                        return;
                    }
                    HandlerC16861s0 handlerC16861s0 = c18123d.f58294j;
                    C18111O c18111o = c18123d.f58295k;
                    handlerC16861s0.removeCallbacks(c18111o);
                    handlerC16861s0.postDelayed(c18111o, 500L);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m24096g() {
        SparseIntArray sparseIntArray = this.f58289e;
        sparseIntArray.clear();
        for (int i10 = 0; i10 < this.f58288d.size(); i10++) {
            sparseIntArray.put(((Integer) this.f58288d.get(i10)).intValue(), i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m24097h(int[] iArr) {
        Set set = this.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).itemsUpdatedAtIndexes(iArr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final long m24098i() {
        C10006p c10006pM24132g = this.f58287c.m24132g();
        if (c10006pM24132g == null) {
            return 0L;
        }
        MediaInfo mediaInfo = c10006pM24132g.f36624a;
        int i10 = mediaInfo == null ? -1 : mediaInfo.f54206b;
        int i11 = c10006pM24132g.f36628e;
        int i12 = c10006pM24132g.f36629f;
        int i13 = c10006pM24132g.f36635x;
        if (i11 == 1) {
            if (i12 == 1) {
                if (i13 == 0) {
                    return 0L;
                }
            } else if (i12 != 2) {
                if (i12 != 3) {
                    return 0L;
                }
                if (i13 == 0) {
                    return 0L;
                }
            } else if (i10 != 2) {
                return 0L;
            }
        }
        return c10006pM24132g.f36625b;
    }

    /* JADX INFO: renamed from: j */
    public final void m24099j() {
        Set set = this.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mediaQueueWillChange();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m24100k() {
        Set set = this.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mediaQueueChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m24101l() {
        Set set = this.f58298n;
        synchronized (set) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).itemsReloaded();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: de.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public void itemsReloaded() {
        }

        public void mediaQueueChanged() {
        }

        public void mediaQueueWillChange() {
        }

        public void itemsRemovedAtIndexes(int[] iArr) {
        }

        public void itemsUpdatedAtIndexes(int[] iArr) {
        }

        public void itemsInsertedInRange(int i10, int i11) {
        }

        public void itemsReorderedAtIndexes(List<Integer> list, int i10) {
        }
    }
}
