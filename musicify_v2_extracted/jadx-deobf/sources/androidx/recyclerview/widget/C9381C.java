package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: androidx.recyclerview.widget.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9381C {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f33547a;

    public C9381C(RecyclerView recyclerView) {
        this.f33547a = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m13298a(C9432a.a aVar) {
        int i10 = aVar.f33884a;
        RecyclerView recyclerView = this.f33547a;
        if (i10 == 1) {
            recyclerView.f33641H.mo13349n0(aVar.f33885b, aVar.f33887d);
            return;
        }
        if (i10 == 2) {
            recyclerView.f33641H.mo13354q0(aVar.f33885b, aVar.f33887d);
        } else if (i10 == 4) {
            recyclerView.f33641H.mo13355s0(recyclerView, aVar.f33885b, aVar.f33887d);
        } else {
            if (i10 != 8) {
                return;
            }
            recyclerView.f33641H.mo13352p0(aVar.f33885b, aVar.f33887d);
        }
    }

    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9399D m13299b(int i10) {
        RecyclerView recyclerView = this.f33547a;
        int iM13713h = recyclerView.f33681f.m13713h();
        RecyclerView.AbstractC9399D abstractC9399D = null;
        for (int i11 = 0; i11 < iM13713h; i11++) {
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(recyclerView.f33681f.m13712g(i11));
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13521j() && abstractC9399DM13435O.f33720c == i10) {
                if (!recyclerView.f33681f.f33912c.contains(abstractC9399DM13435O.f33718a)) {
                    abstractC9399D = abstractC9399DM13435O;
                    break;
                }
                abstractC9399D = abstractC9399DM13435O;
            }
        }
        if (abstractC9399D == null || recyclerView.f33681f.f33912c.contains(abstractC9399D.f33718a)) {
            return null;
        }
        return abstractC9399D;
    }

    /* JADX INFO: renamed from: c */
    public final void m13300c(int i10, int i11, Object obj) {
        int i12;
        int i13;
        RecyclerView recyclerView = this.f33547a;
        int iM13713h = recyclerView.f33681f.m13713h();
        int i14 = i11 + i10;
        for (int i15 = 0; i15 < iM13713h; i15++) {
            View viewM13712g = recyclerView.f33681f.m13712g(i15);
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(viewM13712g);
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13528q() && (i13 = abstractC9399DM13435O.f33720c) >= i10 && i13 < i14) {
                abstractC9399DM13435O.m13512a(2);
                if (obj == null) {
                    abstractC9399DM13435O.m13512a(1024);
                } else if ((1024 & abstractC9399DM13435O.f33727j) == 0) {
                    if (abstractC9399DM13435O.f33728k == null) {
                        ArrayList arrayList = new ArrayList();
                        abstractC9399DM13435O.f33728k = arrayList;
                        abstractC9399DM13435O.f33729l = Collections.unmodifiableList(arrayList);
                    }
                    abstractC9399DM13435O.f33728k.add(obj);
                }
                ((RecyclerView.C9414o) viewM13712g.getLayoutParams()).f33776c = true;
            }
        }
        RecyclerView.C9420u c9420u = recyclerView.f33674c;
        ArrayList<RecyclerView.AbstractC9399D> arrayList2 = c9420u.f33787c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC9399D abstractC9399D = arrayList2.get(size);
            if (abstractC9399D != null && (i12 = abstractC9399D.f33720c) >= i10 && i12 < i14) {
                abstractC9399D.m13512a(2);
                c9420u.m13620i(size);
            }
        }
        recyclerView.f33651O0 = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m13301d(int i10, int i11) {
        RecyclerView recyclerView = this.f33547a;
        int iM13713h = recyclerView.f33681f.m13713h();
        for (int i12 = 0; i12 < iM13713h; i12++) {
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(recyclerView.f33681f.m13712g(i12));
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13528q() && abstractC9399DM13435O.f33720c >= i10) {
                abstractC9399DM13435O.m13525n(i11, false);
                recyclerView.f33645K0.f33813f = true;
            }
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList = recyclerView.f33674c.f33787c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.AbstractC9399D abstractC9399D = arrayList.get(i13);
            if (abstractC9399D != null && abstractC9399D.f33720c >= i10) {
                abstractC9399D.m13525n(i11, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f33650N0 = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m13302e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        RecyclerView recyclerView = this.f33547a;
        int iM13713h = recyclerView.f33681f.m13713h();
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
        for (int i20 = 0; i20 < iM13713h; i20++) {
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(recyclerView.f33681f.m13712g(i20));
            if (abstractC9399DM13435O != null && (i18 = abstractC9399DM13435O.f33720c) >= i13 && i18 <= i12) {
                if (i18 == i10) {
                    abstractC9399DM13435O.m13525n(i11 - i10, false);
                } else {
                    abstractC9399DM13435O.m13525n(i14, false);
                }
                recyclerView.f33645K0.f33813f = true;
            }
        }
        RecyclerView.C9420u c9420u = recyclerView.f33674c;
        c9420u.getClass();
        if (i10 < i11) {
            i16 = i10;
            i15 = i11;
        } else {
            i15 = i10;
            i16 = i11;
            i19 = 1;
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList = c9420u.f33787c;
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            RecyclerView.AbstractC9399D abstractC9399D = arrayList.get(i21);
            if (abstractC9399D != null && (i17 = abstractC9399D.f33720c) >= i16 && i17 <= i15) {
                if (i17 == i10) {
                    abstractC9399D.m13525n(i11 - i10, false);
                } else {
                    abstractC9399D.m13525n(i19, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f33650N0 = true;
    }
}
