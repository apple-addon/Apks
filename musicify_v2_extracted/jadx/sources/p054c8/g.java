package p054c8;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import androidx.recyclerview.widget.x;
import androidx.recyclerview.widget.y;
import androidx.recyclerview.widget.z;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class g extends u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f36626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f36627g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    public final int g(RecyclerView.n nVar, int i10, int i11) {
        int iT;
        View viewF;
        int iV;
        int i12;
        PointF pointFA;
        int iM;
        int iM2;
        boolean z10 = nVar instanceof RecyclerView.y.b;
        if (z10 && (iT = nVar.T()) != 0 && (viewF = f(nVar)) != null && (iV = RecyclerView.n.V(viewF)) != -1) {
            RecyclerView.y.b bVar = z10 ? (RecyclerView.y.b) nVar : null;
            if (bVar != null && (pointFA = bVar.a((i12 = iT - 1))) != null) {
                if (nVar.r()) {
                    iM = m(nVar, n(nVar), i10, 0);
                    if (pointFA.x < 0.0f) {
                        iM = -iM;
                    }
                } else {
                    iM = 0;
                }
                if (nVar.s()) {
                    y yVar = this.f36626f;
                    if (yVar == null || yVar.f33603a != nVar) {
                        this.f36626f = new y(nVar);
                    }
                    y yVar2 = this.f36626f;
                    l.d(yVar2);
                    iM2 = m(nVar, yVar2, 0, i11);
                    if (pointFA.y < 0.0f) {
                        iM2 = -iM2;
                    }
                } else {
                    iM2 = 0;
                }
                if (nVar.s()) {
                    iM = iM2;
                }
                if (iM != 0) {
                    GridLayoutManager gridLayoutManager = nVar instanceof GridLayoutManager ? (GridLayoutManager) nVar : null;
                    int i13 = (iM * (gridLayoutManager != null ? gridLayoutManager.f33058i0 : 1)) + iV;
                    int i14 = i13 >= 0 ? i13 : 0;
                    return i14 >= iT ? i12 : i14;
                }
            }
        }
        return -1;
    }

    public final int m(RecyclerView.n nVar, z zVar, int i10, int i11) {
        GridLayoutManager.c cVar;
        GridLayoutManager.c cVar2;
        int iV;
        int[] iArrD = d(i10, i11);
        int iJ = nVar.J();
        float f10 = 1.0f;
        if (iJ != 0) {
            int iD = Log.LOG_LEVEL_OFF;
            int iD2 = Integer.MIN_VALUE;
            View view = null;
            View view2 = null;
            for (int i12 = 0; i12 < iJ; i12++) {
                View viewI = nVar.I(i12);
                if (viewI != null && (iV = RecyclerView.n.V(viewI)) != -1) {
                    if (iV < iD) {
                        view = viewI;
                        iD = iV;
                    }
                    if (iV > iD2) {
                        view2 = viewI;
                        iD2 = iV;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(zVar.b(view), zVar.b(view2)) - Math.min(zVar.e(view), zVar.e(view2));
                if (iMax != 0) {
                    boolean z10 = nVar instanceof GridLayoutManager;
                    GridLayoutManager gridLayoutManager = z10 ? (GridLayoutManager) nVar : null;
                    if (gridLayoutManager != null && (cVar2 = gridLayoutManager.f33063n0) != null) {
                        iD2 = cVar2.d(iD2, ((GridLayoutManager) nVar).f33058i0);
                    }
                    GridLayoutManager gridLayoutManager2 = z10 ? (GridLayoutManager) nVar : null;
                    if (gridLayoutManager2 != null && (cVar = gridLayoutManager2.f33063n0) != null) {
                        iD = cVar.d(iD, ((GridLayoutManager) nVar).f33058i0);
                    }
                    f10 = (iMax * 1.0f) / ((iD2 - iD) + 1);
                }
            }
        }
        if (f10 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrD[0]) > Math.abs(iArrD[1]) ? iArrD[0] : iArrD[1]) / f10);
    }

    public final z n(RecyclerView.n nVar) {
        x xVar = this.f36627g;
        if (xVar == null || xVar.f33603a != nVar) {
            this.f36627g = new x(nVar);
        }
        x xVar2 = this.f36627g;
        l.d(xVar2);
        return xVar2;
    }
}
