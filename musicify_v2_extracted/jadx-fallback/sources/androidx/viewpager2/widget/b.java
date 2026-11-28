package androidx.viewpager2.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.viewpager2.widget.ViewPager2.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33992a;

    public b(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 < 0) goto L8
            r0.f33992a = r1
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Margin must be non-negative"
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public final void a(android.view.View r3, float r4) {
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L2e
            boolean r0 = r1 instanceof androidx.viewpager2.widget.ViewPager2
            if (r0 == 0) goto L2e
            androidx.viewpager2.widget.ViewPager2 r1 = (androidx.viewpager2.widget.ViewPager2) r1
            int r2 = r2.f33992a
            float r2 = (float) r2
            float r2 = r2 * r4
            int r4 = r1.getOrientation()
            if (r4 != 0) goto L2a
            androidx.viewpager2.widget.ViewPager2$f r4 = r1.f33968g
            int r4 = r4.U()
            r0 = 1
            if (r4 != r0) goto L26
            float r2 = -r2
        L26:
            r3.setTranslationX(r2)
            return
        L2a:
            r3.setTranslationY(r2)
            return
        L2e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Expected the page view to be managed by a ViewPager2 instance."
            r2.<init>(r3)
            throw r2
    }
}
