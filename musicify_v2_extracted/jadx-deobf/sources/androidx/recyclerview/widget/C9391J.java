package androidx.recyclerview.widget;

import p108F.C1202b0;
import p108F.C1226u;
import p108F.C1227v;
import p922w2.C24288c;

/* JADX INFO: renamed from: androidx.recyclerview.widget.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9391J {

    /* JADX INFO: renamed from: a */
    public final C1202b0<RecyclerView.AbstractC9399D, a> f33580a = new C1202b0<>();

    /* JADX INFO: renamed from: b */
    public final C1226u<RecyclerView.AbstractC9399D> f33581b = new C1226u<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: d */
        public static final C24288c f33582d = new C24288c(20);

        /* JADX INFO: renamed from: a */
        public int f33583a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC9410k.b f33584b;

        /* JADX INFO: renamed from: c */
        public RecyclerView.AbstractC9410k.b f33585c;

        /* JADX INFO: renamed from: a */
        public static a m13381a() {
            a aVar = (a) f33582d.mo30512a();
            return aVar == null ? new a() : aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13377a(RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9410k.b bVar) {
        C1202b0<RecyclerView.AbstractC9399D, a> c1202b0 = this.f33580a;
        a aVarM13381a = c1202b0.get(abstractC9399D);
        if (aVarM13381a == null) {
            aVarM13381a = a.m13381a();
            c1202b0.put(abstractC9399D, aVarM13381a);
        }
        aVarM13381a.f33585c = bVar;
        aVarM13381a.f33583a |= 8;
    }

    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9410k.b m13378b(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        a aVarM2099l;
        RecyclerView.AbstractC9410k.b bVar;
        C1202b0<RecyclerView.AbstractC9399D, a> c1202b0 = this.f33580a;
        int iM2093d = c1202b0.m2093d(abstractC9399D);
        if (iM2093d >= 0 && (aVarM2099l = c1202b0.m2099l(iM2093d)) != null) {
            int i11 = aVarM2099l.f33583a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                aVarM2099l.f33583a = i12;
                if (i10 == 4) {
                    bVar = aVarM2099l.f33584b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVarM2099l.f33585c;
                }
                if ((i12 & 12) == 0) {
                    c1202b0.mo2097j(iM2093d);
                    aVarM2099l.f33583a = 0;
                    aVarM2099l.f33584b = null;
                    aVarM2099l.f33585c = null;
                    a.f33582d.mo30513b(aVarM2099l);
                }
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m13379c(RecyclerView.AbstractC9399D abstractC9399D) {
        a aVar = this.f33580a.get(abstractC9399D);
        if (aVar == null) {
            return;
        }
        aVar.f33583a &= -2;
    }

    /* JADX INFO: renamed from: d */
    public final void m13380d(RecyclerView.AbstractC9399D abstractC9399D) {
        C1226u<RecyclerView.AbstractC9399D> c1226u = this.f33581b;
        for (int iM2131k = c1226u.m2131k() - 1; iM2131k >= 0; iM2131k--) {
            if (abstractC9399D == c1226u.m2132l(iM2131k)) {
                Object[] objArr = c1226u.f3686c;
                Object obj = objArr[iM2131k];
                Object obj2 = C1227v.f3688a;
                if (obj == obj2) {
                    break;
                }
                objArr[iM2131k] = obj2;
                c1226u.f3684a = true;
                break;
            }
        }
        a aVarRemove = this.f33580a.remove(abstractC9399D);
        if (aVarRemove != null) {
            aVarRemove.f33583a = 0;
            aVarRemove.f33584b = null;
            aVarRemove.f33585c = null;
            a.f33582d.mo30513b(aVarRemove);
        }
    }
}
