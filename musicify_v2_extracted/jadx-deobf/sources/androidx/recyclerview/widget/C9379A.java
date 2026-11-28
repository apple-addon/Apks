package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: androidx.recyclerview.widget.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9379A extends AbstractC9385G {

    /* JADX INFO: renamed from: d */
    public C9456y f33543d;

    /* JADX INFO: renamed from: e */
    public C9455x f33544e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C9451t {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C9451t, androidx.recyclerview.widget.RecyclerView.AbstractC9424y
        /* JADX INFO: renamed from: e */
        public final void mo13294e(View view, RecyclerView.C9425z c9425z, RecyclerView.AbstractC9424y.a aVar) {
            C9379A c9379a = C9379A.this;
            int[] iArrMo13288c = c9379a.mo13288c(c9379a.f33553a.getLayoutManager(), view);
            int i10 = iArrMo13288c[0];
            int i11 = iArrMo13288c[1];
            int iM13781k = m13781k(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iM13781k > 0) {
                aVar.m13636b(i10, i11, iM13781k, this.f34104i);
            }
        }

        @Override // androidx.recyclerview.widget.C9451t
        /* JADX INFO: renamed from: j */
        public final float mo13295j(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C9451t
        /* JADX INFO: renamed from: l */
        public final int mo13296l(int i10) {
            return Math.min(100, super.mo13296l(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m13286i(View view, AbstractC9457z abstractC9457z) {
        return ((abstractC9457z.mo13789c(view) / 2) + abstractC9457z.mo13791e(view)) - ((abstractC9457z.mo13798l() / 2) + abstractC9457z.mo13797k());
    }

    /* JADX INFO: renamed from: j */
    public static View m13287j(RecyclerView.AbstractC9413n abstractC9413n, AbstractC9457z abstractC9457z) {
        int iM13579J = abstractC9413n.m13579J();
        View view = null;
        if (iM13579J == 0) {
            return null;
        }
        int iMo13798l = (abstractC9457z.mo13798l() / 2) + abstractC9457z.mo13797k();
        int i10 = Log.LOG_LEVEL_OFF;
        for (int i11 = 0; i11 < iM13579J; i11++) {
            View viewM13578I = abstractC9413n.m13578I(i11);
            int iAbs = Math.abs(((abstractC9457z.mo13789c(viewM13578I) / 2) + abstractC9457z.mo13791e(viewM13578I)) - iMo13798l);
            if (iAbs < i10) {
                view = viewM13578I;
                i10 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: c */
    public final int[] mo13288c(RecyclerView.AbstractC9413n abstractC9413n, View view) {
        int[] iArr = new int[2];
        if (abstractC9413n.mo13412r()) {
            iArr[0] = m13286i(view, m13292k(abstractC9413n));
        } else {
            iArr[0] = 0;
        }
        if (abstractC9413n.mo13414s()) {
            iArr[1] = m13286i(view, m13293l(abstractC9413n));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: e */
    public final RecyclerView.AbstractC9424y mo13289e(RecyclerView.AbstractC9413n abstractC9413n) {
        if (abstractC9413n instanceof RecyclerView.AbstractC9424y.b) {
            return new a(this.f33553a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: f */
    public View mo13290f(RecyclerView.AbstractC9413n abstractC9413n) {
        if (abstractC9413n.mo13414s()) {
            return m13287j(abstractC9413n, m13293l(abstractC9413n));
        }
        if (abstractC9413n.mo13412r()) {
            return m13287j(abstractC9413n, m13292k(abstractC9413n));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC9385G
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public final int mo13291g(RecyclerView.AbstractC9413n abstractC9413n, int i10, int i11) {
        PointF pointFMo13393a;
        int iM13588T = abstractC9413n.m13588T();
        if (iM13588T != 0) {
            View view = null;
            AbstractC9457z abstractC9457zM13293l = abstractC9413n.mo13414s() ? m13293l(abstractC9413n) : abstractC9413n.mo13412r() ? m13292k(abstractC9413n) : null;
            if (abstractC9457zM13293l != null) {
                int iM13579J = abstractC9413n.m13579J();
                boolean z10 = false;
                int i12 = Integer.MAX_VALUE;
                int i13 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i14 = 0; i14 < iM13579J; i14++) {
                    View viewM13578I = abstractC9413n.m13578I(i14);
                    if (viewM13578I != null) {
                        int iM13286i = m13286i(viewM13578I, abstractC9457zM13293l);
                        if (iM13286i <= 0 && iM13286i > i13) {
                            view2 = viewM13578I;
                            i13 = iM13286i;
                        }
                        if (iM13286i >= 0 && iM13286i < i12) {
                            view = viewM13578I;
                            i12 = iM13286i;
                        }
                    }
                }
                boolean z11 = !abstractC9413n.mo13412r() ? i11 <= 0 : i10 <= 0;
                if (z11 && view != null) {
                    return RecyclerView.AbstractC9413n.m13566V(view);
                }
                if (!z11 && view2 != null) {
                    return RecyclerView.AbstractC9413n.m13566V(view2);
                }
                if (z11) {
                    view = view2;
                }
                if (view != null) {
                    int iM13566V = RecyclerView.AbstractC9413n.m13566V(view);
                    int iM13588T2 = abstractC9413n.m13588T();
                    if ((abstractC9413n instanceof RecyclerView.AbstractC9424y.b) && (pointFMo13393a = ((RecyclerView.AbstractC9424y.b) abstractC9413n).mo13393a(iM13588T2 - 1)) != null && (pointFMo13393a.x < 0.0f || pointFMo13393a.y < 0.0f)) {
                        z10 = true;
                    }
                    int i15 = iM13566V + (z10 == z11 ? -1 : 1);
                    if (i15 >= 0 && i15 < iM13588T) {
                        return i15;
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC9457z m13292k(RecyclerView.AbstractC9413n abstractC9413n) {
        C9455x c9455x = this.f33544e;
        if (c9455x == null || c9455x.f34116a != abstractC9413n) {
            this.f33544e = new C9455x(abstractC9413n);
        }
        return this.f33544e;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC9457z m13293l(RecyclerView.AbstractC9413n abstractC9413n) {
        C9456y c9456y = this.f33543d;
        if (c9456y == null || c9456y.f34116a != abstractC9413n) {
            this.f33543d = new C9456y(abstractC9413n);
        }
        return this.f33543d;
    }
}
