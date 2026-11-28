package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal<o> f33515e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f33516f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33519c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView> f33517a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f33520d = new ArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f33528d;
            if ((recyclerView == null) == (cVar4.f33528d == null)) {
                boolean z10 = cVar3.f33525a;
                if (z10 == cVar4.f33525a) {
                    int i10 = cVar4.f33526b - cVar3.f33526b;
                    if (i10 != 0) {
                        return i10;
                    }
                    int i11 = cVar3.f33527c - cVar4.f33527c;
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

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"VisibleForTests"})
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f33523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33524d;

        public final void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f33524d;
            int i13 = i12 * 2;
            int[] iArr = this.f33523c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f33523c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f33523c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f33523c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f33524d++;
        }

        public final void b(RecyclerView recyclerView, boolean z10) {
            this.f33524d = 0;
            int[] iArr = this.f33523c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.n nVar = recyclerView.f33139H;
            if (recyclerView.f33204y == null || nVar == null || !nVar.f33259j) {
                return;
            }
            if (z10) {
                if (!recyclerView.f33177e.g()) {
                    nVar.w(recyclerView.f33204y.d(), this);
                }
            } else if (!recyclerView.R()) {
                nVar.v(this.f33521a, this.f33522b, recyclerView.f33143K0, this);
            }
            int i10 = this.f33524d;
            if (i10 > nVar.f33260k) {
                nVar.f33260k = i10;
                nVar.l = z10;
                recyclerView.f33172c.p();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f33528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33529e;
    }

    public static RecyclerView.D c(RecyclerView recyclerView, int i10, long j10) {
        int iH = recyclerView.f33179f.h();
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.D dO = RecyclerView.O(recyclerView.f33179f.g(i11));
            if (dO.f33217c == i10 && !dO.h()) {
                return null;
            }
        }
        RecyclerView.u uVar = recyclerView.f33172c;
        try {
            recyclerView.Z();
            RecyclerView.D dN = uVar.n(i10, j10);
            if (dN != null) {
                if (!dN.g() || dN.h()) {
                    uVar.a(dN, false);
                } else {
                    uVar.j(dN.f33215a);
                }
            }
            return dN;
        } finally {
            recyclerView.a0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.f33159V && this.f33518b == 0) {
            this.f33518b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f33142J0;
        bVar.f33521a = i10;
        bVar.f33522b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    public final void b(long j10) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.f33517a;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f33142J0;
                bVar.b(recyclerView3, false);
                i10 += bVar.f33524d;
            }
        }
        ArrayList<c> arrayList2 = this.f33520d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f33142J0;
                int iAbs = Math.abs(bVar2.f33522b) + Math.abs(bVar2.f33521a);
                for (int i14 = 0; i14 < bVar2.f33524d * 2; i14 += 2) {
                    if (i12 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i12);
                    }
                    int[] iArr = bVar2.f33523c;
                    int i15 = iArr[i14 + 1];
                    cVar2.f33525a = i15 <= iAbs;
                    cVar2.f33526b = iAbs;
                    cVar2.f33527c = i15;
                    cVar2.f33528d = recyclerView4;
                    cVar2.f33529e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList2, f33516f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i16)).f33528d) != null; i16++) {
            RecyclerView.D dC = c(recyclerView, cVar.f33529e, cVar.f33525a ? Long.MAX_VALUE : j10);
            if (dC != null && dC.f33216b != null && dC.g() && !dC.h() && (recyclerView2 = dC.f33216b.get()) != null) {
                if (recyclerView2.f33187j0 && recyclerView2.f33179f.h() != 0) {
                    RecyclerView.k kVar = recyclerView2.f33197s0;
                    if (kVar != null) {
                        kVar.f();
                    }
                    RecyclerView.n nVar = recyclerView2.f33139H;
                    RecyclerView.u uVar = recyclerView2.f33172c;
                    if (nVar != null) {
                        nVar.A0(uVar);
                        recyclerView2.f33139H.B0(uVar);
                    }
                    uVar.b();
                }
                b bVar3 = recyclerView2.f33142J0;
                bVar3.b(recyclerView2, true);
                if (bVar3.f33524d != 0) {
                    try {
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.z zVar = recyclerView2.f33143K0;
                        RecyclerView.f fVar = recyclerView2.f33204y;
                        zVar.f33306d = 1;
                        zVar.f33307e = fVar.d();
                        zVar.f33309g = false;
                        zVar.f33310h = false;
                        zVar.f33311i = false;
                        for (int i17 = 0; i17 < bVar3.f33524d * 2; i17 += 2) {
                            c(recyclerView2, bVar3.f33523c[i17], j10);
                        }
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            }
            cVar.f33525a = false;
            cVar.f33526b = 0;
            cVar.f33527c = 0;
            cVar.f33528d = null;
            cVar.f33529e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f33517a;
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
            b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f33519c);
        } finally {
            this.f33518b = 0L;
            Trace.endSection();
        }
    }
}
