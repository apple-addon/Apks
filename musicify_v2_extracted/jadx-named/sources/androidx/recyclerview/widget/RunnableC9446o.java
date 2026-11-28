package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9446o implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<RunnableC9446o> f34024e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f */
    public static final a f34025f = new a();

    /* JADX INFO: renamed from: b */
    public long f34027b;

    /* JADX INFO: renamed from: c */
    public long f34028c;

    /* JADX INFO: renamed from: a */
    public final ArrayList<RecyclerView> f34026a = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final ArrayList<c> f34029d = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f34037d;
            if ((recyclerView == null) == (cVar4.f34037d == null)) {
                boolean z10 = cVar3.f34034a;
                if (z10 == cVar4.f34034a) {
                    int i10 = cVar4.f34035b - cVar3.f34035b;
                    if (i10 != 0) {
                        return i10;
                    }
                    int i11 = cVar3.f34036c - cVar4.f34036c;
                    if (i11 != 0) {
                        return i11;
                    }
                    return 0;
                }
                if (z10) {
                    return -1;
                }
            } else if (recyclerView != null) {
                return -1;
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$b */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"VisibleForTests"})
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f34030a;

        /* JADX INFO: renamed from: b */
        public int f34031b;

        /* JADX INFO: renamed from: c */
        public int[] f34032c;

        /* JADX INFO: renamed from: d */
        public int f34033d;

        /* JADX INFO: renamed from: a */
        public final void m13749a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f34033d;
            int i13 = i12 * 2;
            int[] iArr = this.f34032c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f34032c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f34032c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f34032c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f34033d++;
        }

        /* JADX INFO: renamed from: b */
        public final void m13750b(RecyclerView recyclerView, boolean z10) {
            this.f34033d = 0;
            int[] iArr = this.f34032c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC9413n abstractC9413n = recyclerView.f33641H;
            if (recyclerView.f33707y == null || abstractC9413n == null || !abstractC9413n.f33763j) {
                return;
            }
            if (z10) {
                if (!recyclerView.f33679e.m13698g()) {
                    abstractC9413n.mo13421w(recyclerView.f33707y.mo8627d(), this);
                }
            } else if (!recyclerView.m13456R()) {
                abstractC9413n.mo13418v(this.f34030a, this.f34031b, recyclerView.f33645K0, this);
            }
            int i10 = this.f34033d;
            if (i10 > abstractC9413n.f33764k) {
                abstractC9413n.f33764k = i10;
                abstractC9413n.f33765l = z10;
                recyclerView.f33674c.m13627p();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f34034a;

        /* JADX INFO: renamed from: b */
        public int f34035b;

        /* JADX INFO: renamed from: c */
        public int f34036c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f34037d;

        /* JADX INFO: renamed from: e */
        public int f34038e;
    }

    /* JADX INFO: renamed from: c */
    public static RecyclerView.AbstractC9399D m13746c(RecyclerView recyclerView, int i10, long j10) {
        int iM13713h = recyclerView.f33681f.m13713h();
        for (int i11 = 0; i11 < iM13713h; i11++) {
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(recyclerView.f33681f.m13712g(i11));
            if (abstractC9399DM13435O.f33720c == i10 && !abstractC9399DM13435O.m13519h()) {
                return null;
            }
        }
        RecyclerView.C9420u c9420u = recyclerView.f33674c;
        try {
            recyclerView.m13464Z();
            RecyclerView.AbstractC9399D abstractC9399DM13625n = c9420u.m13625n(i10, j10);
            if (abstractC9399DM13625n != null) {
                if (!abstractC9399DM13625n.m13518g() || abstractC9399DM13625n.m13519h()) {
                    c9420u.m13612a(abstractC9399DM13625n, false);
                } else {
                    c9420u.m13621j(abstractC9399DM13625n.f33718a);
                }
            }
            return abstractC9399DM13625n;
        } finally {
            recyclerView.m13465a0(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13747a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.f33661V && this.f34027b == 0) {
            this.f34027b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f33644J0;
        bVar.f34030a = i10;
        bVar.f34031b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX INFO: renamed from: b */
    public final void m13748b(long j10) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.f34026a;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f33644J0;
                bVar.m13750b(recyclerView3, false);
                i10 += bVar.f34033d;
            }
        }
        ArrayList<c> arrayList2 = this.f34029d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f33644J0;
                int iAbs = Math.abs(bVar2.f34031b) + Math.abs(bVar2.f34030a);
                for (int i14 = 0; i14 < bVar2.f34033d * 2; i14 += 2) {
                    if (i12 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i12);
                    }
                    int[] iArr = bVar2.f34032c;
                    int i15 = iArr[i14 + 1];
                    cVar2.f34034a = i15 <= iAbs;
                    cVar2.f34035b = iAbs;
                    cVar2.f34036c = i15;
                    cVar2.f34037d = recyclerView4;
                    cVar2.f34038e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList2, f34025f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i16)).f34037d) != null; i16++) {
            RecyclerView.AbstractC9399D abstractC9399DM13746c = m13746c(recyclerView, cVar.f34038e, cVar.f34034a ? Long.MAX_VALUE : j10);
            if (abstractC9399DM13746c != null && abstractC9399DM13746c.f33719b != null && abstractC9399DM13746c.m13518g() && !abstractC9399DM13746c.m13519h() && (recyclerView2 = abstractC9399DM13746c.f33719b.get()) != null) {
                if (recyclerView2.f33689j0 && recyclerView2.f33681f.m13713h() != 0) {
                    RecyclerView.AbstractC9410k abstractC9410k = recyclerView2.f33700s0;
                    if (abstractC9410k != null) {
                        abstractC9410k.mo13552f();
                    }
                    RecyclerView.AbstractC9413n abstractC9413n = recyclerView2.f33641H;
                    RecyclerView.C9420u c9420u = recyclerView2.f33674c;
                    if (abstractC9413n != null) {
                        abstractC9413n.m13571A0(c9420u);
                        recyclerView2.f33641H.m13572B0(c9420u);
                    }
                    c9420u.m13613b();
                }
                b bVar3 = recyclerView2.f33644J0;
                bVar3.m13750b(recyclerView2, true);
                if (bVar3.f34033d != 0) {
                    try {
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.C9425z c9425z = recyclerView2.f33645K0;
                        RecyclerView.AbstractC9405f abstractC9405f = recyclerView2.f33707y;
                        c9425z.f33811d = 1;
                        c9425z.f33812e = abstractC9405f.mo8627d();
                        c9425z.f33814g = false;
                        c9425z.f33815h = false;
                        c9425z.f33816i = false;
                        for (int i17 = 0; i17 < bVar3.f34033d * 2; i17 += 2) {
                            m13746c(recyclerView2, bVar3.f34032c[i17], j10);
                        }
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            }
            cVar.f34034a = false;
            cVar.f34035b = 0;
            cVar.f34036c = 0;
            cVar.f34037d = null;
            cVar.f34038e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f34026a;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView recyclerView = arrayList.get(i10);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            m13748b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f34028c);
        } finally {
            this.f34027b = 0L;
            Trace.endSection();
        }
    }
}
