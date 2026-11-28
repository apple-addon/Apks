package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static int a(RecyclerView.z zVar, z zVar2, View view, View view2, RecyclerView.n nVar, boolean z10) {
        if (nVar.J() == 0 || zVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(RecyclerView.n.V(view) - RecyclerView.n.V(view2)) + 1;
        }
        return Math.min(zVar2.l(), zVar2.b(view2) - zVar2.e(view));
    }

    public static int b(RecyclerView.z zVar, z zVar2, View view, View view2, RecyclerView.n nVar, boolean z10, boolean z11) {
        if (nVar.J() == 0 || zVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (zVar.b() - Math.max(RecyclerView.n.V(view), RecyclerView.n.V(view2))) - 1) : Math.max(0, Math.min(RecyclerView.n.V(view), RecyclerView.n.V(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(zVar2.b(view2) - zVar2.e(view)) / (Math.abs(RecyclerView.n.V(view) - RecyclerView.n.V(view2)) + 1))) + (zVar2.k() - zVar2.e(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.z zVar, z zVar2, View view, View view2, RecyclerView.n nVar, boolean z10) {
        if (nVar.J() == 0 || zVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return zVar.b();
        }
        return (int) (((zVar2.b(view2) - zVar2.e(view)) / (Math.abs(RecyclerView.n.V(view) - RecyclerView.n.V(view2)) + 1)) * zVar.b());
    }
}
