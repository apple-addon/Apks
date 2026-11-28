package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class p0 extends android.view.ViewGroup implements com.apple.android.music.common.views.InterfaceC3539f0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42629d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f42631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xh.c<java.lang.Boolean> f42632c;

    public p0(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public p0(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public p0(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            r2 = 1
            java.lang.String r3 = "capacityHint"
            com.apple.android.music.library3.librarypin.j.i(r2, r3)
            Xh.c r3 = new Xh.c
            Xh.c$e r4 = new Xh.c$e
            r4.<init>()
            r3.<init>(r4)
            r1.f42632c = r3
            android.content.Context r3 = r1.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = r1.getLayoutRes()
            q8.W2 r0 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r3, r4, r1, r2, r0)
            r1.f42630a = r2
            android.view.View r2 = r2.f30564d
            r1.f42631b = r2
            r3 = 2131362069(0x7f0a0115, float:1.8343908E38)
            android.view.View r2 = r2.findViewById(r3)
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r2.setExtraImageLoadCallback(r1)
            r1.a()
            return
    }

    public void a() {
            r3 = this;
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            r3.setLayoutParams(r0)
            r0 = 0
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
            r3.measure(r1, r1)
            int r1 = r3.getMeasuredWidth()
            int r2 = r3.getMeasuredHeight()
            r3.layout(r0, r0, r1, r2)
            r3.getHeight()
            r3.getMeasuredHeight()
            return
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
            r1 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Xh.c<java.lang.Boolean> r1 = r1.f42632c
            r1.c(r0)
            return
    }

    public void d(android.graphics.Bitmap r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            Xh.c<java.lang.Boolean> r0 = r0.f42632c
            r0.c(r1)
            return
    }

    public java.lang.String getBitmapName() {
            r0 = this;
            java.lang.String r0 = "sticker.png"
            return r0
    }

    public int getLayoutRes() {
            r0 = this;
            r0 = 2131559372(0x7f0d03cc, float:1.8744086E38)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r2 = 0
        L1:
            int r0 = r1.getChildCount()
            if (r2 >= r0) goto L11
            android.view.View r0 = r1.getChildAt(r2)
            r0.layout(r3, r4, r5, r6)
            int r2 = r2 + 1
            goto L1
        L11:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            r4.measureChildren(r5, r6)
            int r5 = r4.getChildCount()
            r6 = 0
            r0 = r6
            r1 = r0
        La:
            if (r6 >= r5) goto L1d
            android.view.View r2 = r4.getChildAt(r6)
            int r3 = r2.getMeasuredHeight()
            int r0 = r0 + r3
            int r2 = r2.getMeasuredWidth()
            int r1 = r1 + r2
            int r6 = r6 + 1
            goto La
        L1d:
            r5 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r5)
            super.onMeasure(r5, r6)
            return
    }

    public void setItem(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            r0 = 92
            androidx.databinding.ViewDataBinding r1 = r1.f42630a
            r1.j0(r0, r2)
            r1.n()
            return
    }
}
