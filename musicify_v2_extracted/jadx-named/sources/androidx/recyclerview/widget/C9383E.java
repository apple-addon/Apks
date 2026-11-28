package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9383E {
    /* JADX INFO: renamed from: a */
    public static int m13306a(RecyclerView.C9425z c9425z, AbstractC9457z abstractC9457z, View view, View view2, RecyclerView.AbstractC9413n abstractC9413n, boolean z10) {
        if (abstractC9413n.m13579J() == 0 || c9425z.m13638b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(RecyclerView.AbstractC9413n.m13566V(view) - RecyclerView.AbstractC9413n.m13566V(view2)) + 1;
        }
        return Math.min(abstractC9457z.mo13798l(), abstractC9457z.mo13788b(view2) - abstractC9457z.mo13791e(view));
    }

    /* JADX INFO: renamed from: b */
    public static int m13307b(RecyclerView.C9425z c9425z, AbstractC9457z abstractC9457z, View view, View view2, RecyclerView.AbstractC9413n abstractC9413n, boolean z10, boolean z11) {
        if (abstractC9413n.m13579J() == 0 || c9425z.m13638b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (c9425z.m13638b() - Math.max(RecyclerView.AbstractC9413n.m13566V(view), RecyclerView.AbstractC9413n.m13566V(view2))) - 1) : Math.max(0, Math.min(RecyclerView.AbstractC9413n.m13566V(view), RecyclerView.AbstractC9413n.m13566V(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(abstractC9457z.mo13788b(view2) - abstractC9457z.mo13791e(view)) / (Math.abs(RecyclerView.AbstractC9413n.m13566V(view) - RecyclerView.AbstractC9413n.m13566V(view2)) + 1))) + (abstractC9457z.mo13797k() - abstractC9457z.mo13791e(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    public static int m13308c(RecyclerView.C9425z c9425z, AbstractC9457z abstractC9457z, View view, View view2, RecyclerView.AbstractC9413n abstractC9413n, boolean z10) {
        if (abstractC9413n.m13579J() == 0 || c9425z.m13638b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return c9425z.m13638b();
        }
        return (int) (((abstractC9457z.mo13788b(view2) - abstractC9457z.mo13791e(view)) / (Math.abs(RecyclerView.AbstractC9413n.m13566V(view) - RecyclerView.AbstractC9413n.m13566V(view2)) + 1)) * c9425z.m13638b());
    }
}
