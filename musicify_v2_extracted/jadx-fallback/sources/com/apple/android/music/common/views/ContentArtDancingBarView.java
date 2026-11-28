package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContentArtDancingBarView extends com.apple.android.music.common.views.N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f42225e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f42226f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f42227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f42228d;

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 17170444(0x106000c, float:2.4611947E-38)
            int r0 = r0.getColor(r1)
            com.apple.android.music.common.views.ContentArtDancingBarView.f42225e = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 17170443(0x106000b, float:2.4611944E-38)
            int r0 = r0.getColor(r1)
            com.apple.android.music.common.views.ContentArtDancingBarView.f42226f = r0
            return
    }

    public ContentArtDancingBarView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public ContentArtDancingBarView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ContentArtDancingBarView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r4.<init>(r5, r6, r7)
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.f42228d = r0
            r1 = 2131362437(0x7f0a0285, float:1.8344655E38)
            android.view.View r1 = r4.findViewById(r1)
            r4.f42227c = r1
            android.content.res.Resources$Theme r5 = r5.getTheme()
            int[] r2 = com.apple.android.music.P0.f38140d
            r3 = 0
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r2, r7, r3)
            float r5 = r5.getFloat(r3, r0)
            r4.f42228d = r5
            com.apple.android.music.common.views.DancingProgressBar r5 = r4.f42406a
            int r6 = com.apple.android.music.common.views.ContentArtDancingBarView.f42226f
            r5.setBarColor(r6)
            android.content.Context r4 = r4.getContext()
            r5 = 2131231603(0x7f080373, float:1.8079292E38)
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r5)
            boolean r5 = r4 instanceof android.graphics.drawable.GradientDrawable
            if (r5 == 0) goto L49
            android.graphics.drawable.Drawable r5 = r4.mutate()
            android.graphics.drawable.GradientDrawable r5 = (android.graphics.drawable.GradientDrawable) r5
            int r6 = com.apple.android.music.common.views.ContentArtDancingBarView.f42225e
            r7 = 1050924810(0x3ea3d70a, float:0.32)
            int r6 = com.apple.android.music.utils.F.e(r7, r6)
            r5.setColor(r6)
        L49:
            r1.setBackground(r4)
            return
    }

    @Override // com.apple.android.music.common.views.N
    public final void a() {
            r1 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r1.f42406a
            com.apple.android.music.utils.f1.m(r0)
            android.view.View r1 = r1.f42227c
            com.apple.android.music.utils.f1.m(r1)
            return
    }

    @Override // com.apple.android.music.common.views.N
    public final void b() {
            r1 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r1.f42406a
            com.apple.android.music.utils.f1.n(r0)
            android.view.View r1 = r1.f42227c
            com.apple.android.music.utils.f1.n(r1)
            return
    }

    public android.widget.ImageView getImageView() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.views.N
    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560344(0x7f0d0798, float:1.8746058E38)
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            android.view.ViewParent r0 = r1.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto Lc
            super.onMeasure(r2, r3)
            return
        Lc:
            float r0 = r1.f42228d
            android.util.Pair r2 = W7.e.a(r0, r2, r3)
            java.lang.Object r3 = r2.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            super.onMeasure(r3, r2)
            return
    }

    public void setAspectRatio(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            float r0 = r2.f42228d
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto Lf
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L18
        Lf:
            r2.f42228d = r3
            r3 = 0
            r2.setBottom(r3)
            r2.forceLayout()
        L18:
            return
    }

    public void setContentItemForDancingBar(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.lang.String r0 = r2.getId()
            r2.getPersistentId()
            r1.f42407b = r0
            return
    }
}
