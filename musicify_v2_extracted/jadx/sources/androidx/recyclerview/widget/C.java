package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f33046a;

    public C(RecyclerView recyclerView) {
        this.f33046a = recyclerView;
    }

    public final void a(C2957a.C0398a c0398a) {
        int i10 = c0398a.f33378a;
        RecyclerView recyclerView = this.f33046a;
        if (i10 == 1) {
            recyclerView.f33139H.n0(c0398a.f33379b, c0398a.f33381d);
            return;
        }
        if (i10 == 2) {
            recyclerView.f33139H.q0(c0398a.f33379b, c0398a.f33381d);
        } else if (i10 == 4) {
            recyclerView.f33139H.s0(recyclerView, c0398a.f33379b, c0398a.f33381d);
        } else {
            if (i10 != 8) {
                return;
            }
            recyclerView.f33139H.p0(c0398a.f33379b, c0398a.f33381d);
        }
    }

    public final RecyclerView.D b(int i10) {
        RecyclerView recyclerView = this.f33046a;
        int iH = recyclerView.f33179f.h();
        RecyclerView.D d10 = null;
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.D dO = RecyclerView.O(recyclerView.f33179f.g(i11));
            if (dO != null && !dO.j() && dO.f33217c == i10) {
                if (!recyclerView.f33179f.f33406c.contains(dO.f33215a)) {
                    d10 = dO;
                    break;
                }
                d10 = dO;
            }
        }
        if (d10 == null || recyclerView.f33179f.f33406c.contains(d10.f33215a)) {
            return null;
        }
        return d10;
    }

    public final void c(int i10, int i11, Object obj) {
        int i12;
        int i13;
        RecyclerView recyclerView = this.f33046a;
        int iH = recyclerView.f33179f.h();
        int i14 = i11 + i10;
        for (int i15 = 0; i15 < iH; i15++) {
            View viewG = recyclerView.f33179f.g(i15);
            RecyclerView.D dO = RecyclerView.O(viewG);
            if (dO != null && !dO.q() && (i13 = dO.f33217c) >= i10 && i13 < i14) {
                dO.a(2);
                if (obj == null) {
                    dO.a(1024);
                } else if ((1024 & dO.f33224j) == 0) {
                    if (dO.f33225k == null) {
                        ArrayList arrayList = new ArrayList();
                        dO.f33225k = arrayList;
                        dO.l = Collections.unmodifiableList(arrayList);
                    }
                    dO.f33225k.add(obj);
                }
                ((RecyclerView.o) viewG.getLayoutParams()).f33271c = true;
            }
        }
        RecyclerView.u uVar = recyclerView.f33172c;
        ArrayList<RecyclerView.D> arrayList2 = uVar.f33282c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.D d10 = arrayList2.get(size);
            if (d10 != null && (i12 = d10.f33217c) >= i10 && i12 < i14) {
                d10.a(2);
                uVar.i(size);
            }
        }
        recyclerView.f33149O0 = true;
    }

    public final void d(int i10, int i11) {
        RecyclerView recyclerView = this.f33046a;
        int iH = recyclerView.f33179f.h();
        for (int i12 = 0; i12 < iH; i12++) {
            RecyclerView.D dO = RecyclerView.O(recyclerView.f33179f.g(i12));
            if (dO != null && !dO.q() && dO.f33217c >= i10) {
                dO.n(i11, false);
                recyclerView.f33143K0.f33308f = true;
            }
        }
        ArrayList<RecyclerView.D> arrayList = recyclerView.f33172c.f33282c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.D d10 = arrayList.get(i13);
            if (d10 != null && d10.f33217c >= i10) {
                d10.n(i11, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f33148N0 = true;
    }

    public final void e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        RecyclerView recyclerView = this.f33046a;
        int iH = recyclerView.f33179f.h();
        int i19 = -1;
        if (i10 < i11) {
            i13 = i10;
            i12 = i11;
            i14 = -1;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i20 = 0; i20 < iH; i20++) {
            RecyclerView.D dO = RecyclerView.O(recyclerView.f33179f.g(i20));
            if (dO != null && (i18 = dO.f33217c) >= i13 && i18 <= i12) {
                if (i18 == i10) {
                    dO.n(i11 - i10, false);
                } else {
                    dO.n(i14, false);
                }
                recyclerView.f33143K0.f33308f = true;
            }
        }
        RecyclerView.u uVar = recyclerView.f33172c;
        uVar.getClass();
        if (i10 < i11) {
            i16 = i10;
            i15 = i11;
        } else {
            i15 = i10;
            i16 = i11;
            i19 = 1;
        }
        ArrayList<RecyclerView.D> arrayList = uVar.f33282c;
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            RecyclerView.D d10 = arrayList.get(i21);
            if (d10 != null && (i17 = d10.f33217c) >= i16 && i17 <= i15) {
                if (i17 == i10) {
                    d10.n(i11 - i10, false);
                } else {
                    d10.n(i19, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f33148N0 = true;
    }
}
