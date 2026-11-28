package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f33042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f33043e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends t {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
        public final void e(View view, RecyclerView.z zVar, RecyclerView.y.a aVar) {
            A a10 = A.this;
            int[] iArrC = a10.c(a10.f33052a.getLayoutManager(), view);
            int i10 = iArrC[0];
            int i11 = iArrC[1];
            int iK = k(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iK > 0) {
                aVar.b(i10, i11, iK, this.f33592i);
            }
        }

        @Override // androidx.recyclerview.widget.t
        public final float j(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.t
        public final int l(int i10) {
            return Math.min(100, super.l(i10));
        }
    }

    public static int i(View view, z zVar) {
        return ((zVar.c(view) / 2) + zVar.e(view)) - ((zVar.l() / 2) + zVar.k());
    }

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
    public final int[] c(RecyclerView.n nVar, View view) {
        int[] iArr = new int[2];
        if (nVar.r()) {
            iArr[0] = i(view, k(nVar));
        } else {
            iArr[0] = 0;
        }
        if (nVar.s()) {
            iArr[1] = i(view, l(nVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.G
    public final RecyclerView.y e(RecyclerView.n nVar) {
        if (nVar instanceof RecyclerView.y.b) {
            return new a(this.f33052a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.G
    @SuppressLint({"UnknownNullness"})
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
    @SuppressLint({"UnknownNullness"})
    public final int g(RecyclerView.n nVar, int i10, int i11) {
        PointF pointFA;
        int iT = nVar.T();
        if (iT != 0) {
            View view = null;
            z zVarL = nVar.s() ? l(nVar) : nVar.r() ? k(nVar) : null;
            if (zVarL != null) {
                int iJ = nVar.J();
                boolean z10 = false;
                int i12 = Integer.MAX_VALUE;
                int i13 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i14 = 0; i14 < iJ; i14++) {
                    View viewI = nVar.I(i14);
                    if (viewI != null) {
                        int i15 = i(viewI, zVarL);
                        if (i15 <= 0 && i15 > i13) {
                            view2 = viewI;
                            i13 = i15;
                        }
                        if (i15 >= 0 && i15 < i12) {
                            view = viewI;
                            i12 = i15;
                        }
                    }
                }
                boolean z11 = !nVar.r() ? i11 <= 0 : i10 <= 0;
                if (z11 && view != null) {
                    return RecyclerView.n.V(view);
                }
                if (!z11 && view2 != null) {
                    return RecyclerView.n.V(view2);
                }
                if (z11) {
                    view = view2;
                }
                if (view != null) {
                    int iV = RecyclerView.n.V(view);
                    int iT2 = nVar.T();
                    if ((nVar instanceof RecyclerView.y.b) && (pointFA = ((RecyclerView.y.b) nVar).a(iT2 - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
                        z10 = true;
                    }
                    int i16 = iV + (z10 == z11 ? -1 : 1);
                    if (i16 >= 0 && i16 < iT) {
                        return i16;
                    }
                }
            }
        }
        return -1;
    }

    public final z k(RecyclerView.n nVar) {
        x xVar = this.f33043e;
        if (xVar == null || xVar.f33603a != nVar) {
            this.f33043e = new x(nVar);
        }
        return this.f33043e;
    }

    public final z l(RecyclerView.n nVar) {
        y yVar = this.f33042d;
        if (yVar == null || yVar.f33603a != nVar) {
            this.f33042d = new y(nVar);
        }
        return this.f33042d;
    }
}
