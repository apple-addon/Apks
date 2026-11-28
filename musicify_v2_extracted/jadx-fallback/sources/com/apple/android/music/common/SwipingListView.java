package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingListView extends android.view.ViewGroup {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.lifecycle.CoroutineLiveData f40688j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.LayoutInflater f40691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.R0 f40692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p338q8.InterfaceC6171w0 f40693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<com.apple.android.music.model.CollectionItemView> f40694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.player.C3882a f40695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.common.H0 f40696h;

    static {
            Qj.l0 r0 = com.apple.android.music.player.C3890e.f46365g
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 3
            r2 = 0
            androidx.lifecycle.CoroutineLiveData r0 = androidx.lifecycle.C2916n.b(r0, r2, r1)
            com.apple.android.music.common.SwipingListView.f40688j = r0
            return
    }

    public SwipingListView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public SwipingListView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public SwipingListView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            com.apple.android.music.player.a r2 = com.apple.android.music.player.C3882a.f46318g
            r0.f40695g = r2
            com.apple.android.music.common.H0 r2 = new com.apple.android.music.common.H0
            r2.<init>(r0)
            r0.f40696h = r2
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r0.f40691c = r1
            return
    }

    public final void a() {
            r6 = this;
            r0 = 1
            java.util.List<com.apple.android.music.model.CollectionItemView> r1 = r6.f40694f
            if (r1 == 0) goto L94
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L94
            q8.w0 r1 = r6.f40693e
            if (r1 != 0) goto L11
            goto L94
        L11:
            r1 = 0
            r2 = r1
        L13:
            int r3 = r6.f40689a
            if (r2 >= r3) goto L82
            int r3 = r6.getChildCount()
            if (r3 > r2) goto L33
            q8.w0 r3 = r6.f40693e
            android.view.LayoutInflater r4 = r6.f40691c
            if (r3 == 0) goto L2a
            int r5 = r6.f40690b
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r4, r5, r6, r0, r3)
            goto L3d
        L2a:
            int r3 = r6.f40690b
            q8.W2 r5 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r4, r3, r6, r0, r5)
            goto L3d
        L33:
            android.view.View r3 = r6.getChildAt(r2)
            androidx.databinding.DataBinderMapperImpl r4 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.ViewDataBinding.o(r3)
        L3d:
            java.util.List<com.apple.android.music.model.CollectionItemView> r4 = r6.f40694f
            java.lang.Object r4 = r4.get(r2)
            r5 = 92
            r3.j0(r5, r4)
            r4 = 95
            com.apple.android.music.common.R0 r5 = r6.f40692d
            r3.j0(r4, r5)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r5 = 264(0x108, float:3.7E-43)
            r3.j0(r5, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r5 = 336(0x150, float:4.71E-43)
            r3.j0(r5, r4)
            java.util.List<com.apple.android.music.model.CollectionItemView> r4 = r6.f40694f
            java.lang.Object r4 = r4.get(r2)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            if (r4 == 0) goto L73
            com.apple.android.music.player.a r5 = r6.f40695g
            boolean r4 = r5.d(r4)
            if (r4 == 0) goto L73
            r4 = r0
            goto L74
        L73:
            r4 = r1
        L74:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5 = 240(0xf0, float:3.36E-43)
            r3.j0(r5, r4)
            r3.n()
            int r2 = r2 + r0
            goto L13
        L82:
            int r0 = r6.getChildCount()
            if (r3 >= r0) goto L94
            int r0 = r6.f40689a
            int r1 = r6.getChildCount()
            int r2 = r6.f40689a
            int r1 = r1 - r2
            r6.removeViews(r0, r1)
        L94:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            androidx.lifecycle.C r0 = Jc.a.b(r2)
            if (r0 == 0) goto L10
            androidx.lifecycle.CoroutineLiveData r1 = com.apple.android.music.common.SwipingListView.f40688j
            com.apple.android.music.common.H0 r2 = r2.f40696h
            r1.observe(r0, r2)
        L10:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            androidx.lifecycle.CoroutineLiveData r0 = com.apple.android.music.common.SwipingListView.f40688j
            com.apple.android.music.common.H0 r1 = r1.f40696h
            r0.removeObserver(r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            int r2 = r1.getChildCount()
            if (r2 != 0) goto L7
            goto L3f
        L7:
            int r2 = r1.getChildCount()
            r3 = 0
            r4 = r3
            r5 = r4
            r6 = r5
        Lf:
            if (r4 >= r2) goto L2c
            android.view.View r0 = r1.getChildAt(r4)
            int r0 = r0.getMeasuredHeight()
            int r5 = java.lang.Math.max(r0, r5)
            android.view.View r0 = r1.getChildAt(r4)
            int r0 = r0.getMeasuredWidth()
            int r6 = java.lang.Math.max(r0, r6)
            int r4 = r4 + 1
            goto Lf
        L2c:
            r2 = r3
        L2d:
            int r4 = r1.f40689a
            if (r2 >= r4) goto L3f
            android.view.View r4 = r1.getChildAt(r2)
            if (r4 == 0) goto L3c
            int r0 = r5 * r2
            com.apple.android.music.utils.f1.k(r4, r3, r0, r6, r5)
        L3c:
            int r2 = r2 + 1
            goto L2d
        L3f:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            r4.measureChildren(r5, r6)
            int r0 = r4.getChildCount()
            if (r0 <= 0) goto L45
            int r6 = r4.getChildCount()
            r0 = 0
            r1 = r0
            r2 = r1
        L10:
            if (r1 >= r6) goto L21
            android.view.View r3 = r4.getChildAt(r1)
            int r3 = r3.getMeasuredHeight()
            int r2 = java.lang.Math.max(r3, r2)
            int r1 = r1 + 1
            goto L10
        L21:
            android.content.Context r6 = r4.getContext()
            boolean r6 = com.apple.android.music.utils.f1.j(r6)
            if (r6 == 0) goto L3b
            android.content.Context r6 = r4.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r0 = 2131166719(0x7f0705ff, float:1.7947691E38)
            float r6 = r6.getDimension(r0)
            int r0 = (int) r6
        L3b:
            int r6 = r4.f40689a
            int r6 = r6 * r2
            int r6 = r6 + r0
            r0 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r0)
        L45:
            super.onMeasure(r5, r6)
            return
    }

    public void setBindingComponent(p338q8.InterfaceC6171w0 r1) {
            r0 = this;
            r0.f40693e = r1
            r0.a()
            return
    }

    public void setChartGroupItem(java.util.List<com.apple.android.music.model.CollectionItemView> r6) {
            r5 = this;
            if (r6 == 0) goto L52
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L9
            goto L52
        L9:
            r0 = 0
            java.lang.Object r0 = r6.get(r0)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            int r0 = r0.getContentType()
            r1 = 42
            r2 = 36
            r3 = 1
            if (r0 == r3) goto L2f
            r4 = 9
            if (r0 == r4) goto L29
            if (r0 == r2) goto L2f
            if (r0 == r1) goto L2f
            r4 = 2131559400(0x7f0d03e8, float:1.8744143E38)
            r5.f40690b = r4
            goto L34
        L29:
            r4 = 2131559393(0x7f0d03e1, float:1.8744129E38)
            r5.f40690b = r4
            goto L34
        L2f:
            r4 = 2131560295(0x7f0d0767, float:1.8745958E38)
            r5.f40690b = r4
        L34:
            if (r0 == r3) goto L3d
            if (r0 == r1) goto L3d
            if (r0 != r2) goto L3b
            goto L3d
        L3b:
            r0 = 3
            goto L43
        L3d:
            q8.w0 r0 = r5.f40693e
            r0.getClass()
            r0 = 4
        L43:
            int r1 = r6.size()
            int r0 = java.lang.Math.min(r0, r1)
            r5.f40689a = r0
            r5.f40694f = r6
            r5.a()
        L52:
            return
    }

    public void setController(com.apple.android.music.common.R0 r1) {
            r0 = this;
            r0.f40692d = r1
            r0.a()
            return
    }
}
