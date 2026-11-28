package p082de;

import J3.C1334e;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p038be.C3125n;
import p038be.C3127p;
import p146ge.C4992a;
import p146ge.C4993b;
import p227ke.k;
import p227ke.l;
import p283ne.C5538m;

/* JADX INFO: renamed from: de.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4925d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f56780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4929h f56781c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final P f56784f;
    public BasePendingResult l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BasePendingResult f56790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Set f56791n = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4993b f56779a = new C4993b("MediaQueue", null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f56787i = Math.max(20, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f56782d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f56783e = new SparseIntArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f56785g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque f56786h = new ArrayDeque(20);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HandlerC4496s0 f56788j = new HandlerC4496s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O f56789k = new O(this);

    public C4925d(C4929h c4929h) {
        this.f56781c = c4929h;
        c4929h.t(new T(this));
        this.f56784f = new P(this);
        this.f56780b = i();
        f();
    }

    public final C3125n a(int i10) {
        C5538m.d("Must be called from the main thread.");
        if (i10 < 0 || i10 >= this.f56782d.size()) {
            return null;
        }
        Integer num = (Integer) this.f56782d.get(i10);
        num.getClass();
        C3125n c3125n = (C3125n) this.f56784f.get(num);
        if (c3125n == null) {
            ArrayDeque arrayDeque = this.f56786h;
            if (!arrayDeque.contains(num)) {
                while (arrayDeque.size() >= this.f56787i) {
                    arrayDeque.removeFirst();
                }
                arrayDeque.add(num);
                HandlerC4496s0 handlerC4496s0 = this.f56788j;
                O o10 = this.f56789k;
                handlerC4496s0.removeCallbacks(o10);
                handlerC4496s0.postDelayed(o10, 500L);
            }
        }
        return c3125n;
    }

    public final int b() {
        C5538m.d("Must be called from the main thread.");
        return this.f56782d.size();
    }

    public final int[] c() {
        C5538m.d("Must be called from the main thread.");
        return C4992a.e(this.f56782d);
    }

    public final int d(int i10) {
        C5538m.d("Must be called from the main thread.");
        if (i10 < 0 || i10 >= this.f56782d.size()) {
            return 0;
        }
        return ((Integer) this.f56782d.get(i10)).intValue();
    }

    public final void e() {
        j();
        this.f56782d.clear();
        this.f56783e.clear();
        this.f56784f.evictAll();
        this.f56785g.clear();
        this.f56788j.removeCallbacks(this.f56789k);
        this.f56786h.clear();
        BasePendingResult basePendingResult = this.f56790m;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.f56790m = null;
        }
        BasePendingResult basePendingResult2 = this.l;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.l = null;
        }
        l();
        k();
    }

    public final void f() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResultA;
        C5538m.d("Must be called from the main thread.");
        if (this.f56780b != 0 && (basePendingResult = this.f56790m) == null) {
            if (basePendingResult != null) {
                basePendingResult.c();
                this.f56790m = null;
            }
            BasePendingResult basePendingResult2 = this.l;
            if (basePendingResult2 != null) {
                basePendingResult2.c();
                this.l = null;
            }
            C4929h c4929h = this.f56781c;
            c4929h.getClass();
            C5538m.d("Must be called from the main thread.");
            if (c4929h.B()) {
                C4937p c4937p = new C4937p(c4929h);
                C4929h.D(c4937p);
                basePendingResultA = c4937p;
            } else {
                basePendingResultA = C4929h.A();
            }
            this.f56790m = basePendingResultA;
            basePendingResultA.h(new l() { // from class: de.S
                @Override // p227ke.l
                public final void a(k kVar) {
                    C4925d c4925d = this.f56762a;
                    c4925d.getClass();
                    Status statusD = ((C4929h.c) kVar).d();
                    int i10 = statusD.f52827a;
                    if (i10 != 0) {
                        StringBuilder sbC = C1334e.c(i10, "Error fetching queue item ids, statusCode=", ", statusMessage=");
                        sbC.append(statusD.f52828b);
                        c4925d.f56779a.c(sbC.toString(), new Object[0]);
                    }
                    c4925d.f56790m = null;
                    if (c4925d.f56786h.isEmpty()) {
                        return;
                    }
                    HandlerC4496s0 handlerC4496s0 = c4925d.f56788j;
                    O o10 = c4925d.f56789k;
                    handlerC4496s0.removeCallbacks(o10);
                    handlerC4496s0.postDelayed(o10, 500L);
                }
            });
        }
    }

    public final /* synthetic */ void g() {
        SparseIntArray sparseIntArray = this.f56783e;
        sparseIntArray.clear();
        for (int i10 = 0; i10 < this.f56782d.size(); i10++) {
            sparseIntArray.put(((Integer) this.f56782d.get(i10)).intValue(), i10);
        }
    }

    public final void h(int[] iArr) {
        Set set = this.f56791n;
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
    public final long i() {
        C3127p c3127pG = this.f56781c.g();
        if (c3127pG == null) {
            return 0L;
        }
        MediaInfo mediaInfo = c3127pG.f36065a;
        int i10 = mediaInfo == null ? -1 : mediaInfo.f52773b;
        int i11 = c3127pG.f36069e;
        int i12 = c3127pG.f36070f;
        int i13 = c3127pG.f36075x;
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
        return c3127pG.f36066b;
    }

    public final void j() {
        Set set = this.f56791n;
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

    public final void k() {
        Set set = this.f56791n;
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

    public final void l() {
        Set set = this.f56791n;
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
