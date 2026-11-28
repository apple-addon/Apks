package p579c8;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.AbstractC9457z;
import androidx.recyclerview.widget.C9452u;
import androidx.recyclerview.widget.C9455x;
import androidx.recyclerview.widget.C9456y;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: c8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10156g extends C9452u {

    /* JADX INFO: renamed from: f */
    public C9456y f37196f;

    /* JADX INFO: renamed from: g */
    public C9455x f37197g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.C9452u, androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: g */
    public final int mo13291g(RecyclerView.AbstractC9413n abstractC9413n, int i10, int i11) {
        int iM13588T;
        View viewMo13290f;
        int iM13566V;
        int i12;
        PointF pointFMo13393a;
        int iM14701m;
        int iM14701m2;
        boolean z10 = abstractC9413n instanceof RecyclerView.AbstractC9424y.b;
        if (z10 && (iM13588T = abstractC9413n.m13588T()) != 0 && (viewMo13290f = mo13290f(abstractC9413n)) != null && (iM13566V = RecyclerView.AbstractC9413n.m13566V(viewMo13290f)) != -1) {
            RecyclerView.AbstractC9424y.b bVar = z10 ? (RecyclerView.AbstractC9424y.b) abstractC9413n : null;
            if (bVar != null && (pointFMo13393a = bVar.mo13393a((i12 = iM13588T - 1))) != null) {
                if (abstractC9413n.mo13412r()) {
                    iM14701m = m14701m(abstractC9413n, m14702n(abstractC9413n), i10, 0);
                    if (pointFMo13393a.x < 0.0f) {
                        iM14701m = -iM14701m;
                    }
                } else {
                    iM14701m = 0;
                }
                if (abstractC9413n.mo13414s()) {
                    C9456y c9456y = this.f37196f;
                    if (c9456y == null || c9456y.f34116a != abstractC9413n) {
                        this.f37196f = new C9456y(abstractC9413n);
                    }
                    C9456y c9456y2 = this.f37196f;
                    C19981l.m26522d(c9456y2);
                    iM14701m2 = m14701m(abstractC9413n, c9456y2, 0, i11);
                    if (pointFMo13393a.y < 0.0f) {
                        iM14701m2 = -iM14701m2;
                    }
                } else {
                    iM14701m2 = 0;
                }
                if (abstractC9413n.mo13414s()) {
                    iM14701m = iM14701m2;
                }
                if (iM14701m != 0) {
                    GridLayoutManager gridLayoutManager = abstractC9413n instanceof GridLayoutManager ? (GridLayoutManager) abstractC9413n : null;
                    int i13 = (iM14701m * (gridLayoutManager != null ? gridLayoutManager.f33559i0 : 1)) + iM13566V;
                    int i14 = i13 >= 0 ? i13 : 0;
                    return i14 >= iM13588T ? i12 : i14;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final int m14701m(RecyclerView.AbstractC9413n abstractC9413n, AbstractC9457z abstractC9457z, int i10, int i11) {
        GridLayoutManager.AbstractC9388c abstractC9388c;
        GridLayoutManager.AbstractC9388c abstractC9388c2;
        int iM13566V;
        int[] iArrMo13320d = mo13320d(i10, i11);
        int iM13579J = abstractC9413n.m13579J();
        float f10 = 1.0f;
        if (iM13579J != 0) {
            int iM13367d = Log.LOG_LEVEL_OFF;
            int iM13367d2 = Integer.MIN_VALUE;
            View view = null;
            View view2 = null;
            for (int i12 = 0; i12 < iM13579J; i12++) {
                View viewM13578I = abstractC9413n.m13578I(i12);
                if (viewM13578I != null && (iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I)) != -1) {
                    if (iM13566V < iM13367d) {
                        view = viewM13578I;
                        iM13367d = iM13566V;
                    }
                    if (iM13566V > iM13367d2) {
                        view2 = viewM13578I;
                        iM13367d2 = iM13566V;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(abstractC9457z.mo13788b(view), abstractC9457z.mo13788b(view2)) - Math.min(abstractC9457z.mo13791e(view), abstractC9457z.mo13791e(view2));
                if (iMax != 0) {
                    boolean z10 = abstractC9413n instanceof GridLayoutManager;
                    GridLayoutManager gridLayoutManager = z10 ? (GridLayoutManager) abstractC9413n : null;
                    if (gridLayoutManager != null && (abstractC9388c2 = gridLayoutManager.f33564n0) != null) {
                        iM13367d2 = abstractC9388c2.m13367d(iM13367d2, ((GridLayoutManager) abstractC9413n).f33559i0);
                    }
                    GridLayoutManager gridLayoutManager2 = z10 ? (GridLayoutManager) abstractC9413n : null;
                    if (gridLayoutManager2 != null && (abstractC9388c = gridLayoutManager2.f33564n0) != null) {
                        iM13367d = abstractC9388c.m13367d(iM13367d, ((GridLayoutManager) abstractC9413n).f33559i0);
                    }
                    f10 = (iMax * 1.0f) / ((iM13367d2 - iM13367d) + 1);
                }
            }
        }
        if (f10 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrMo13320d[0]) > Math.abs(iArrMo13320d[1]) ? iArrMo13320d[0] : iArrMo13320d[1]) / f10);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC9457z m14702n(RecyclerView.AbstractC9413n abstractC9413n) {
        C9455x c9455x = this.f37197g;
        if (c9455x == null || c9455x.f34116a != abstractC9413n) {
            this.f37197g = new C9455x(abstractC9413n);
        }
        C9455x c9455x2 = this.f37197g;
        C19981l.m26522d(c9455x2);
        return c9455x2;
    }
}
