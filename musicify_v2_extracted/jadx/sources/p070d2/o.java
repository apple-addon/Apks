package p070d2;

import A.c;
import G8.m;
import V1.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p048c2.b;
import p048c2.e;
import p048c2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f56553f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<e> f56554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f56557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56558e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public final void a(ArrayList<o> arrayList) {
        int size = this.f56554a.size();
        if (this.f56558e != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = arrayList.get(i10);
                if (this.f56558e == oVar.f56555b) {
                    c(this.f56556c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(d dVar, int i10) {
        int iN;
        int iN2;
        ArrayList<e> arrayList = this.f56554a;
        if (arrayList.size() == 0) {
            return 0;
        }
        f fVar = (f) arrayList.get(0).f36423W;
        dVar.t();
        fVar.f(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).f(dVar, false);
        }
        if (i10 == 0 && fVar.f36477E0 > 0) {
            b.a(fVar, dVar, arrayList, 0);
        }
        if (i10 == 1 && fVar.f36478F0 > 0) {
            b.a(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.p();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f56557d = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            e eVar = arrayList.get(i12);
            a aVar = new a();
            new WeakReference(eVar);
            d.n(eVar.f36411K);
            d.n(eVar.f36412L);
            d.n(eVar.f36413M);
            d.n(eVar.f36414N);
            d.n(eVar.f36415O);
            this.f56557d.add(aVar);
        }
        if (i10 == 0) {
            iN = d.n(fVar.f36411K);
            iN2 = d.n(fVar.f36413M);
            dVar.t();
        } else {
            iN = d.n(fVar.f36412L);
            iN2 = d.n(fVar.f36414N);
            dVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i10, o oVar) {
        for (e eVar : this.f56554a) {
            ArrayList<e> arrayList = oVar.f56554a;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            int i11 = oVar.f56555b;
            if (i10 == 0) {
                eVar.f36465t0 = i11;
            } else {
                eVar.f36467u0 = i11;
            }
        }
        this.f56558e = oVar.f56555b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f56556c;
        if (i10 == 0) {
            str = "Horizontal";
        } else if (i10 == 1) {
            str = "Vertical";
        } else {
            str = i10 == 2 ? "Both" : "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String strB = m.b(this.f56555b, "] <", sb2);
        for (e eVar : this.f56554a) {
            StringBuilder sbE = A.e.e(strB, " ");
            sbE.append(eVar.f36449l0);
            strB = sbE.toString();
        }
        return c.d(strB, " >");
    }
}
