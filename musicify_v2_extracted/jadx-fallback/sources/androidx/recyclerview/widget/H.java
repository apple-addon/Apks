package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends androidx.recyclerview.widget.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.G f33071p;

    public H(androidx.recyclerview.widget.G r1, android.content.Context r2) {
            r0 = this;
            r0.f33071p = r1
            r0.<init>(r2)
            return
    }

    @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
    public final void e(android.view.View r3, androidx.recyclerview.widget.RecyclerView.z r4, androidx.recyclerview.widget.RecyclerView.y.a r5) {
            r2 = this;
            androidx.recyclerview.widget.G r4 = r2.f33071p
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33052a
            if (r0 != 0) goto L7
            goto L2c
        L7:
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            int[] r3 = r4.c(r0, r3)
            r4 = 0
            r4 = r3[r4]
            r0 = 1
            r3 = r3[r0]
            int r0 = java.lang.Math.abs(r4)
            int r1 = java.lang.Math.abs(r3)
            int r0 = java.lang.Math.max(r0, r1)
            int r0 = r2.k(r0)
            if (r0 <= 0) goto L2c
            android.view.animation.DecelerateInterpolator r2 = r2.f33592i
            r5.b(r4, r3, r0, r2)
        L2c:
            return
    }

    @Override // androidx.recyclerview.widget.t
    public final float j(android.util.DisplayMetrics r1) {
            r0 = this;
            int r0 = r1.densityDpi
            float r0 = (float) r0
            r1 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
            return r1
    }
}
