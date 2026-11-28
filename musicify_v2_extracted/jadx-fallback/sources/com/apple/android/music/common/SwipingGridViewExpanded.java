package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingGridViewExpanded extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.LayoutInflater f40683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.R0 f40684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p338q8.InterfaceC6171w0 f40685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<com.apple.android.music.model.CollectionItemView> f40686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40687f;

    public SwipingGridViewExpanded(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public SwipingGridViewExpanded(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public SwipingGridViewExpanded(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r1)
            r0.f40683b = r2
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131166195(0x7f0703f3, float:1.7946628E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r0.f40682a = r2
            boolean r1 = com.apple.android.music.utils.f1.j(r1)
            if (r1 != 0) goto L20
            int r2 = r2 / 2
            r0.f40682a = r2
        L20:
            return
    }

    public final void a() {
            r5 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r5.f40686e
            if (r0 == 0) goto L76
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L76
            q8.w0 r0 = r5.f40685d
            if (r0 != 0) goto Lf
            goto L76
        Lf:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r5.f40686e
            int r0 = r0.size()
            r1 = 4
            int r0 = java.lang.Math.min(r1, r0)
            r5.f40687f = r0
            r0 = 0
            r1 = r0
        L1e:
            int r2 = r5.f40687f
            if (r1 >= r2) goto L64
            int r2 = r5.getChildCount()
            if (r2 > r1) goto L42
            q8.w0 r2 = r5.f40685d
            r3 = 2131559318(0x7f0d0396, float:1.8743977E38)
            android.view.LayoutInflater r4 = r5.f40683b
            if (r2 == 0) goto L36
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r4, r3, r5, r0, r2)
            goto L3c
        L36:
            q8.W2 r2 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r4, r3, r5, r0, r2)
        L3c:
            android.view.View r3 = r2.f30564d
            r5.addView(r3, r1)
            goto L4c
        L42:
            android.view.View r2 = r5.getChildAt(r1)
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.o(r2)
        L4c:
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r5.f40686e
            java.lang.Object r3 = r3.get(r1)
            r4 = 92
            r2.j0(r4, r3)
            r3 = 95
            com.apple.android.music.common.R0 r4 = r5.f40684c
            r2.j0(r3, r4)
            r2.n()
            int r1 = r1 + 1
            goto L1e
        L64:
            int r0 = r5.getChildCount()
            if (r2 >= r0) goto L76
            int r0 = r5.f40687f
            int r1 = r5.getChildCount()
            int r2 = r5.f40687f
            int r1 = r1 - r2
            r5.removeViews(r0, r1)
        L76:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
            r3 = this;
            int r4 = r3.getPaddingLeft()
            int r5 = r3.getPaddingTop()
            r6 = 0
            android.view.View r7 = r3.getChildAt(r6)
            r8 = 1
            android.view.View r8 = r3.getChildAt(r8)
            r0 = 2
            android.view.View r0 = r3.getChildAt(r0)
            r1 = 3
            android.view.View r1 = r3.getChildAt(r1)
            if (r7 == 0) goto L2c
            int r6 = r7.getMeasuredHeight()
            int r2 = r7.getMeasuredWidth()
            com.apple.android.music.utils.f1.k(r7, r4, r5, r2, r6)
            r7 = r6
            r6 = r2
            goto L2d
        L2c:
            r7 = r6
        L2d:
            int r3 = r3.f40682a
            if (r8 == 0) goto L37
            int r2 = r4 + r6
            int r2 = r2 + r3
            com.apple.android.music.utils.f1.k(r8, r2, r5, r6, r7)
        L37:
            if (r0 == 0) goto L3f
            int r8 = r5 + r7
            int r8 = r8 + r3
            com.apple.android.music.utils.f1.k(r0, r4, r8, r6, r7)
        L3f:
            if (r1 == 0) goto L48
            int r4 = r4 + r6
            int r4 = r4 + r3
            int r5 = r5 + r7
            int r5 = r5 + r3
            com.apple.android.music.utils.f1.k(r1, r4, r5, r6, r7)
        L48:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r6, int r7) {
            r5 = this;
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = r5.f40682a
            int r0 = r0 - r1
            float r0 = (float) r0
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            int r0 = (int) r0
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            r5.measureChildren(r0, r7)
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L36
            r7 = 0
            android.view.View r0 = r5.getChildAt(r7)
            int r0 = r0.getMeasuredHeight()
            int r3 = r5.f40687f
            r4 = 2
            if (r3 == 0) goto L2f
            r7 = 1
            if (r3 == r7) goto L2f
            if (r3 == r4) goto L2f
            r7 = r4
        L2f:
            int r7 = r7 * r0
            int r1 = r1 * r4
            int r1 = r1 + r7
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
        L36:
            super.onMeasure(r6, r7)
            return
    }

    public void setBindingComponent(p338q8.InterfaceC6171w0 r1) {
            r0 = this;
            r0.f40685d = r1
            r0.a()
            return
    }

    public void setController(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f40684c = r5
            int r0 = r4.getChildCount()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1e
            android.view.View r2 = r4.getChildAt(r1)
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.o(r2)
            r3 = 95
            r2.j0(r3, r5)
            r2.n()
            int r1 = r1 + 1
            goto L7
        L1e:
            return
    }

    public void setGroupItem(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            if (r2 == 0) goto L11
            boolean r0 = r2 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L11
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.util.List r2 = r2.getContentItems()
            r1.f40686e = r2
            r1.a()
        L11:
            return
    }

    public void setGroupItemList(java.util.List<com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.f40686e = r1
            r0.a()
            return
    }
}
