package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends android.view.animation.Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f76102c;

    public g(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1, int r2, int r3) {
            r0 = this;
            r0.f76102c = r1
            r0.f76100a = r2
            r0.f76101b = r3
            r0.<init>()
            return
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float r3, android.view.animation.Transformation r4) {
            r2 = this;
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r4 = r2.f76102c
            t5.d r4 = r4.f33865d0
            int r0 = r2.f76100a
            float r1 = (float) r0
            int r2 = r2.f76101b
            int r2 = r2 - r0
            float r2 = (float) r2
            float r2 = r2 * r3
            float r2 = r2 + r1
            int r2 = (int) r2
            r4.setAlpha(r2)
            return
    }
}
