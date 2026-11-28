package androidx.viewpager2.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.viewpager2.widget.ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.viewpager2.widget.ViewPager2.f f33993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2.i f33994b;

    public c(androidx.viewpager2.widget.ViewPager2.f r1) {
            r0 = this;
            r0.<init>()
            r0.f33993a = r1
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void a(int r1) {
            r0 = this;
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void b(float r4, int r5, int r6) {
            r3 = this;
            androidx.viewpager2.widget.ViewPager2$i r6 = r3.f33994b
            if (r6 != 0) goto L5
            goto L3a
        L5:
            float r4 = -r4
            r6 = 0
        L7:
            androidx.viewpager2.widget.ViewPager2$f r0 = r3.f33993a
            int r1 = r0.J()
            if (r6 >= r1) goto L3a
            android.view.View r1 = r0.I(r6)
            if (r1 == 0) goto L24
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            int r0 = r0 - r5
            float r0 = (float) r0
            float r0 = r0 + r4
            androidx.viewpager2.widget.ViewPager2$i r2 = r3.f33994b
            r2.a(r1, r0)
            int r6 = r6 + 1
            goto L7
        L24:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.util.Locale r4 = java.util.Locale.US
            int r4 = r0.J()
            java.lang.String r5 = "LayoutManager returned a null child at pos "
            java.lang.String r0 = "/"
            java.lang.String r1 = " while transforming pages"
            java.lang.String r4 = B3.b.a(r5, r6, r0, r4, r1)
            r3.<init>(r4)
            throw r3
        L3a:
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int r1) {
            r0 = this;
            return
    }
}
