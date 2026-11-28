package androidx.recyclerview.widget;

import H.C1151a;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.Q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2962f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f33404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f33405b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f33406c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f33407a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f33408b;

        public final void a(int i10) {
            if (i10 < 64) {
                this.f33407a &= ~(1 << i10);
                return;
            }
            a aVar = this.f33408b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        public final int b(int i10) {
            a aVar = this.f33408b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f33407a);
                }
                return Long.bitCount(((1 << i10) - 1) & this.f33407a);
            }
            if (i10 < 64) {
                return Long.bitCount(((1 << i10) - 1) & this.f33407a);
            }
            return Long.bitCount(this.f33407a) + aVar.b(i10 - 64);
        }

        public final void c() {
            if (this.f33408b == null) {
                this.f33408b = new a();
            }
        }

        public final boolean d(int i10) {
            if (i10 < 64) {
                return ((1 << i10) & this.f33407a) != 0;
            }
            c();
            return this.f33408b.d(i10 - 64);
        }

        public final void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f33408b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f33407a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f33407a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f33408b != null) {
                c();
                this.f33408b.e(0, z11);
            }
        }

        public final boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f33408b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f33407a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f33407a = j12;
            long j13 = j10 - 1;
            this.f33407a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f33408b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f33408b.f(0);
            }
            return z10;
        }

        public final void g() {
            this.f33407a = 0L;
            a aVar = this.f33408b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i10) {
            if (i10 < 64) {
                this.f33407a |= 1 << i10;
            } else {
                c();
                this.f33408b.h(i10 - 64);
            }
        }

        public final String toString() {
            if (this.f33408b == null) {
                return Long.toBinaryString(this.f33407a);
            }
            return this.f33408b.toString() + "xx" + Long.toBinaryString(this.f33407a);
        }
    }

    public C2962f(B b10) {
        this.f33404a = b10;
    }

    public final void a(View view, int i10, boolean z10) {
        RecyclerView recyclerView = this.f33404a.f33045a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : f(i10);
        this.f33405b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.D dO = RecyclerView.O(view);
        recyclerView.X(view);
        RecyclerView.f fVar = recyclerView.f33204y;
        if (fVar != null && dO != null) {
            fVar.q(dO);
        }
        ArrayList arrayList = recyclerView.f33185i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((RecyclerView.p) recyclerView.f33185i0.get(size)).d(view);
            }
        }
    }

    public final void b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        RecyclerView recyclerView = this.f33404a.f33045a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : f(i10);
        this.f33405b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        RecyclerView.D dO = RecyclerView.O(view);
        if (dO != null) {
            if (!dO.l() && !dO.q()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(dO);
                throw new IllegalArgumentException(C1151a.c(recyclerView, sb2));
            }
            dO.f33224j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i10) {
        RecyclerView.D dO;
        int iF = f(i10);
        this.f33405b.f(iF);
        RecyclerView recyclerView = this.f33404a.f33045a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (dO = RecyclerView.O(childAt)) != null) {
            if (dO.l() && !dO.q()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(dO);
                throw new IllegalArgumentException(C1151a.c(recyclerView, sb2));
            }
            dO.a(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i10) {
        return this.f33404a.f33045a.getChildAt(f(i10));
    }

    public final int e() {
        return this.f33404a.f33045a.getChildCount() - this.f33406c.size();
    }

    public final int f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = this.f33404a.f33045a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            a aVar = this.f33405b;
            int iB = i10 - (i11 - aVar.b(i11));
            if (iB == 0) {
                while (aVar.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    public final View g(int i10) {
        return this.f33404a.f33045a.getChildAt(i10);
    }

    public final int h() {
        return this.f33404a.f33045a.getChildCount();
    }

    public final void i(View view) {
        this.f33406c.add(view);
        B b10 = this.f33404a;
        RecyclerView.D dO = RecyclerView.O(view);
        if (dO != null) {
            int i10 = dO.f33230q;
            View view2 = dO.f33215a;
            if (i10 != -1) {
                dO.f33229p = i10;
            } else {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                dO.f33229p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = b10.f33045a;
            if (recyclerView.T()) {
                dO.f33230q = 4;
                recyclerView.f33163X0.add(dO);
            } else {
                WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public final int j(View view) {
        int iIndexOfChild = this.f33404a.f33045a.indexOfChild(view);
        if (iIndexOfChild != -1) {
            a aVar = this.f33405b;
            if (!aVar.d(iIndexOfChild)) {
                return iIndexOfChild - aVar.b(iIndexOfChild);
            }
        }
        return -1;
    }

    public final void k(int i10) {
        int iF = f(i10);
        B b10 = this.f33404a;
        View childAt = b10.f33045a.getChildAt(iF);
        if (childAt == null) {
            return;
        }
        if (this.f33405b.f(iF)) {
            l(childAt);
        }
        b10.a(iF);
    }

    public final void l(View view) {
        if (this.f33406c.remove(view)) {
            B b10 = this.f33404a;
            RecyclerView.D dO = RecyclerView.O(view);
            if (dO != null) {
                int i10 = dO.f33229p;
                RecyclerView recyclerView = b10.f33045a;
                if (recyclerView.T()) {
                    dO.f33230q = i10;
                    recyclerView.f33163X0.add(dO);
                } else {
                    WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                    dO.f33215a.setImportantForAccessibility(i10);
                }
                dO.f33229p = 0;
            }
        }
    }

    public final String toString() {
        return this.f33405b.toString() + ", hidden list:" + this.f33406c.size();
    }
}
