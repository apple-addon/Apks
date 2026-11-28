package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f33598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f33599e;

    public static View j(RecyclerView.n nVar, z zVar) {
        int iJ = nVar.J();
        View view = null;
        if (iJ == 0) {
            return null;
        }
        int iL = (zVar.l() / 2) + zVar.k();
        int i10 = Log.LOG_LEVEL_OFF;
        for (int i11 = 0; i11 < iJ; i11++) {
            View viewI = nVar.I(i11);
            int iAbs = Math.abs(((zVar.c(viewI) / 2) + zVar.e(viewI)) - iL);
            if (iAbs < i10) {
                view = viewI;
                i10 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.G
    public int[] c(RecyclerView.n nVar, View view) {
        int[] iArr = new int[2];
        if (nVar.r()) {
            z zVarK = k(nVar);
            iArr[0] = ((zVarK.c(view) / 2) + zVarK.e(view)) - ((zVarK.l() / 2) + zVarK.k());
        } else {
            iArr[0] = 0;
        }
        if (!nVar.s()) {
            iArr[1] = 0;
            return iArr;
        }
        z zVarL = l(nVar);
        iArr[1] = ((zVarL.c(view) / 2) + zVarL.e(view)) - ((zVarL.l() / 2) + zVarL.k());
        return iArr;
    }

    @Override // androidx.recyclerview.widget.G
    public View f(RecyclerView.n nVar) {
        if (nVar.s()) {
            return j(nVar, l(nVar));
        }
        if (nVar.r()) {
            return j(nVar, k(nVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.G
    public int g(RecyclerView.n nVar, int i10, int i11) {
        int iT;
        View viewF;
        int iV;
        int i12;
        PointF pointFA;
        int i13;
        int i14;
        if ((nVar instanceof RecyclerView.y.b) && (iT = nVar.T()) != 0 && (viewF = f(nVar)) != null && (iV = RecyclerView.n.V(viewF)) != -1 && (pointFA = ((RecyclerView.y.b) nVar).a((i12 = iT - 1))) != null) {
            if (nVar.r()) {
                i13 = i(nVar, k(nVar), i10, 0);
                if (pointFA.x < 0.0f) {
                    i13 = -i13;
                }
            } else {
                i13 = 0;
            }
            if (nVar.s()) {
                i14 = i(nVar, l(nVar), 0, i11);
                if (pointFA.y < 0.0f) {
                    i14 = -i14;
                }
            } else {
                i14 = 0;
            }
            if (nVar.s()) {
                i13 = i14;
            }
            if (i13 != 0) {
                int i15 = iV + i13;
                int i16 = i15 >= 0 ? i15 : 0;
                return i16 >= iT ? i12 : i16;
            }
        }
        return -1;
    }

    public final int i(RecyclerView.n nVar, z zVar, int i10, int i11) {
        int[] iArrD = d(i10, i11);
        int iJ = nVar.J();
        float f10 = 1.0f;
        if (iJ != 0) {
            View view = null;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i14 = 0; i14 < iJ; i14++) {
                View viewI = nVar.I(i14);
                int iV = RecyclerView.n.V(viewI);
                if (iV != -1) {
                    if (iV < i13) {
                        view = viewI;
                        i13 = iV;
                    }
                    if (iV > i12) {
                        view2 = viewI;
                        i12 = iV;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(zVar.b(view), zVar.b(view2)) - Math.min(zVar.e(view), zVar.e(view2));
                if (iMax != 0) {
                    f10 = (iMax * 1.0f) / ((i12 - i13) + 1);
                }
            }
        }
        if (f10 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrD[0]) > Math.abs(iArrD[1]) ? iArrD[0] : iArrD[1]) / f10);
    }

    public final z k(RecyclerView.n nVar) {
        x xVar = this.f33599e;
        if (xVar == null || xVar.f33603a != nVar) {
            this.f33599e = new x(nVar);
        }
        return this.f33599e;
    }

    public final z l(RecyclerView.n nVar) {
        y yVar = this.f33598d;
        if (yVar == null || yVar.f33603a != nVar) {
            this.f33598d = new y(nVar);
        }
        return this.f33598d;
    }
}
