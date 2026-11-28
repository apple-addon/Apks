package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: androidx.recyclerview.widget.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9452u extends AbstractC9385G {

    /* JADX INFO: renamed from: d */
    public C9456y f34111d;

    /* JADX INFO: renamed from: e */
    public C9455x f34112e;

    /* JADX INFO: renamed from: j */
    public static View m13782j(RecyclerView.AbstractC9413n abstractC9413n, AbstractC9457z abstractC9457z) {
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
    public int[] mo13288c(RecyclerView.AbstractC9413n abstractC9413n, View view) {
        int[] iArr = new int[2];
        if (abstractC9413n.mo13412r()) {
            AbstractC9457z abstractC9457zM13784k = m13784k(abstractC9413n);
            iArr[0] = ((abstractC9457zM13784k.mo13789c(view) / 2) + abstractC9457zM13784k.mo13791e(view)) - ((abstractC9457zM13784k.mo13798l() / 2) + abstractC9457zM13784k.mo13797k());
        } else {
            iArr[0] = 0;
        }
        if (!abstractC9413n.mo13414s()) {
            iArr[1] = 0;
            return iArr;
        }
        AbstractC9457z abstractC9457zM13785l = m13785l(abstractC9413n);
        iArr[1] = ((abstractC9457zM13785l.mo13789c(view) / 2) + abstractC9457zM13785l.mo13791e(view)) - ((abstractC9457zM13785l.mo13798l() / 2) + abstractC9457zM13785l.mo13797k());
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: f */
    public View mo13290f(RecyclerView.AbstractC9413n abstractC9413n) {
        if (abstractC9413n.mo13414s()) {
            return m13782j(abstractC9413n, m13785l(abstractC9413n));
        }
        if (abstractC9413n.mo13412r()) {
            return m13782j(abstractC9413n, m13784k(abstractC9413n));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: g */
    public int mo13291g(RecyclerView.AbstractC9413n abstractC9413n, int i10, int i11) {
        int iM13588T;
        View viewMo13290f;
        int iM13566V;
        int i12;
        PointF pointFMo13393a;
        int iM13783i;
        int iM13783i2;
        if ((abstractC9413n instanceof RecyclerView.AbstractC9424y.b) && (iM13588T = abstractC9413n.m13588T()) != 0 && (viewMo13290f = mo13290f(abstractC9413n)) != null && (iM13566V = RecyclerView.AbstractC9413n.m13566V(viewMo13290f)) != -1 && (pointFMo13393a = ((RecyclerView.AbstractC9424y.b) abstractC9413n).mo13393a((i12 = iM13588T - 1))) != null) {
            if (abstractC9413n.mo13412r()) {
                iM13783i = m13783i(abstractC9413n, m13784k(abstractC9413n), i10, 0);
                if (pointFMo13393a.x < 0.0f) {
                    iM13783i = -iM13783i;
                }
            } else {
                iM13783i = 0;
            }
            if (abstractC9413n.mo13414s()) {
                iM13783i2 = m13783i(abstractC9413n, m13785l(abstractC9413n), 0, i11);
                if (pointFMo13393a.y < 0.0f) {
                    iM13783i2 = -iM13783i2;
                }
            } else {
                iM13783i2 = 0;
            }
            if (abstractC9413n.mo13414s()) {
                iM13783i = iM13783i2;
            }
            if (iM13783i != 0) {
                int i13 = iM13566V + iM13783i;
                int i14 = i13 >= 0 ? i13 : 0;
                return i14 >= iM13588T ? i12 : i14;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public final int m13783i(RecyclerView.AbstractC9413n abstractC9413n, AbstractC9457z abstractC9457z, int i10, int i11) {
        int[] iArrMo13320d = mo13320d(i10, i11);
        int iM13579J = abstractC9413n.m13579J();
        float f10 = 1.0f;
        if (iM13579J != 0) {
            View view = null;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i14 = 0; i14 < iM13579J; i14++) {
                View viewM13578I = abstractC9413n.m13578I(i14);
                int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
                if (iM13566V != -1) {
                    if (iM13566V < i13) {
                        view = viewM13578I;
                        i13 = iM13566V;
                    }
                    if (iM13566V > i12) {
                        view2 = viewM13578I;
                        i12 = iM13566V;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(abstractC9457z.mo13788b(view), abstractC9457z.mo13788b(view2)) - Math.min(abstractC9457z.mo13791e(view), abstractC9457z.mo13791e(view2));
                if (iMax != 0) {
                    f10 = (iMax * 1.0f) / ((i12 - i13) + 1);
                }
            }
        }
        if (f10 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrMo13320d[0]) > Math.abs(iArrMo13320d[1]) ? iArrMo13320d[0] : iArrMo13320d[1]) / f10);
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC9457z m13784k(RecyclerView.AbstractC9413n abstractC9413n) {
        C9455x c9455x = this.f34112e;
        if (c9455x == null || c9455x.f34116a != abstractC9413n) {
            this.f34112e = new C9455x(abstractC9413n);
        }
        return this.f34112e;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC9457z m13785l(RecyclerView.AbstractC9413n abstractC9413n) {
        C9456y c9456y = this.f34111d;
        if (c9456y == null || c9456y.f34116a != abstractC9413n) {
            this.f34111d = new C9456y(abstractC9413n);
        }
        return this.f34111d;
    }
}
