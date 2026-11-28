package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G f33071p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(G g10, Context context) {
        super(context);
        this.f33071p = g10;
    }

    @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
    public final void e(View view, RecyclerView.z zVar, RecyclerView.y.a aVar) {
        G g10 = this.f33071p;
        RecyclerView recyclerView = g10.f33052a;
        if (recyclerView == null) {
            return;
        }
        int[] iArrC = g10.c(recyclerView.getLayoutManager(), view);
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
}
