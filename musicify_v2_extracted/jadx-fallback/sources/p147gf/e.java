package p147gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p147gf.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.carousel.CarouselLayoutManager f58841b;

    public e(com.google.android.material.carousel.CarouselLayoutManager r1) {
            r0 = this;
            r0.f58841b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p147gf.f
    public final void a(android.graphics.RectF r3, android.graphics.RectF r4, android.graphics.RectF r5) {
            r2 = this;
            float r2 = r4.left
            float r0 = r5.left
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 >= 0) goto L19
            float r1 = r4.right
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L19
            float r0 = r0 - r2
            float r2 = r3.left
            float r2 = r2 + r0
            r3.left = r2
            float r2 = r4.left
            float r2 = r2 + r0
            r4.left = r2
        L19:
            float r2 = r4.right
            float r5 = r5.right
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L3e
            float r0 = r4.left
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L3e
            float r2 = r2 - r5
            float r5 = r3.right
            float r5 = r5 - r2
            float r0 = r3.left
            float r5 = java.lang.Math.max(r5, r0)
            r3.right = r5
            float r3 = r4.right
            float r3 = r3 - r2
            float r2 = r4.left
            float r2 = java.lang.Math.max(r3, r2)
            r4.right = r2
        L3e:
            return
    }

    @Override // p147gf.f
    public final float b(androidx.recyclerview.widget.RecyclerView.o r1) {
            r0 = this;
            int r0 = r1.rightMargin
            int r1 = r1.leftMargin
            int r0 = r0 + r1
            float r0 = (float) r0
            return r0
    }

    @Override // p147gf.f
    public final android.graphics.RectF c(float r1, float r2, float r3, float r4) {
            r0 = this;
            android.graphics.RectF r0 = new android.graphics.RectF
            r3 = 0
            float r2 = r2 - r4
            r0.<init>(r4, r3, r2, r1)
            return r0
    }

    @Override // p147gf.f
    public final int d() {
            r1 = this;
            com.google.android.material.carousel.CarouselLayoutManager r1 = r1.f58841b
            int r0 = r1.f33250L
            int r1 = r1.getPaddingBottom()
            int r0 = r0 - r1
            return r0
    }

    @Override // p147gf.f
    public final int e() {
            r1 = this;
            com.google.android.material.carousel.CarouselLayoutManager r1 = r1.f58841b
            boolean r0 = r1.i1()
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            int r1 = r1.f33249H
            return r1
    }

    @Override // p147gf.f
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p147gf.f
    public final int g() {
            r0 = this;
            com.google.android.material.carousel.CarouselLayoutManager r0 = r0.f58841b
            int r0 = r0.f33249H
            return r0
    }

    @Override // p147gf.f
    public final int h() {
            r1 = this;
            com.google.android.material.carousel.CarouselLayoutManager r1 = r1.f58841b
            boolean r0 = r1.i1()
            if (r0 == 0) goto Lb
            int r1 = r1.f33249H
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // p147gf.f
    public final int i() {
            r0 = this;
            com.google.android.material.carousel.CarouselLayoutManager r0 = r0.f58841b
            int r0 = r0.getPaddingTop()
            return r0
    }

    @Override // p147gf.f
    public final void j(android.view.View r5, int r6, int r7) {
            r4 = this;
            com.google.android.material.carousel.CarouselLayoutManager r4 = r4.f58841b
            int r0 = r4.getPaddingTop()
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            int r2 = androidx.recyclerview.widget.RecyclerView.n.P(r5)
            int r3 = r1.topMargin
            int r2 = r2 + r3
            int r1 = r1.bottomMargin
            int r2 = r2 + r1
            int r2 = r2 + r0
            r4.getClass()
            androidx.recyclerview.widget.RecyclerView.n.b0(r5, r6, r0, r7, r2)
            return
    }

    @Override // p147gf.f
    public final void k(android.graphics.RectF r4, android.graphics.RectF r5, android.graphics.RectF r6) {
            r3 = this;
            float r3 = r5.right
            float r0 = r6.left
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r3 > 0) goto L1d
            float r3 = r4.right
            double r1 = (double) r3
            double r1 = java.lang.Math.floor(r1)
            float r3 = (float) r1
            float r3 = r3 - r0
            r4.right = r3
            float r1 = r4.left
            float r3 = java.lang.Math.min(r1, r3)
            r4.left = r3
        L1d:
            float r3 = r5.left
            float r5 = r6.right
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L38
            float r3 = r4.left
            double r5 = (double) r3
            double r5 = java.lang.Math.ceil(r5)
            float r3 = (float) r5
            float r3 = r3 + r0
            r4.left = r3
            float r5 = r4.right
            float r3 = java.lang.Math.max(r3, r5)
            r4.right = r3
        L38:
            return
    }

    @Override // p147gf.f
    public final void l(android.view.View r1, android.graphics.Rect r2, float r3, float r4) {
            r0 = this;
            int r0 = r2.left
            float r0 = (float) r0
            float r0 = r0 + r3
            float r4 = r4 - r0
            int r0 = (int) r4
            r1.offsetLeftAndRight(r0)
            return
    }
}
