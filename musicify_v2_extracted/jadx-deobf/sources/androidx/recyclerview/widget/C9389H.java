package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9389H extends C9451t {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AbstractC9385G f33572p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9389H(AbstractC9385G abstractC9385G, Context context) {
        super(context);
        this.f33572p = abstractC9385G;
    }

    @Override // androidx.recyclerview.widget.C9451t, androidx.recyclerview.widget.RecyclerView.AbstractC9424y
    /* JADX INFO: renamed from: e */
    public final void mo13294e(View view, RecyclerView.C9425z c9425z, RecyclerView.AbstractC9424y.a aVar) {
        AbstractC9385G abstractC9385G = this.f33572p;
        RecyclerView recyclerView = abstractC9385G.f33553a;
        if (recyclerView == null) {
            return;
        }
        int[] iArrMo13288c = abstractC9385G.mo13288c(recyclerView.getLayoutManager(), view);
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
}
