package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46437d;

    public C(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
            r0 = this;
            r0.f46437d = r1
            r0.<init>()
            r1 = 2131364120(0x7f0a0918, float:1.8348068E38)
            r0.f46434a = r1
            r1 = 2131364122(0x7f0a091a, float:1.8348072E38)
            r0.f46435b = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r13, int r14, int r15) {
            r12 = this;
            r14 = -1
            r15 = 1
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r12.f46437d
            boolean r1 = r0.f46505x0
            r2 = 0
            if (r1 == 0) goto L11
            r0.f46505x0 = r2
            return
        L11:
            androidx.recyclerview.widget.RecyclerView$n r1 = r13.getLayoutManager()
            if (r1 == 0) goto L200
            android.view.View r1 = r1.I(r2)
            if (r1 != 0) goto L1f
            goto L200
        L1f:
            int r1 = androidx.recyclerview.widget.RecyclerView.M(r1)
            if (r1 != r14) goto L27
            goto L200
        L27:
            ea.a r3 = r0.f46501t0
            r4 = 0
            java.lang.String r5 = "adapter"
            if (r3 == 0) goto L1fc
            int r1 = r1 - r15
        L2f:
            if (r1 >= 0) goto L33
            r6 = r15
            goto L39
        L33:
            java.lang.Object r6 = r3.w(r1)
            boolean r6 = r6 instanceof p121fa.c
        L39:
            if (r6 == 0) goto L3c
            goto L40
        L3c:
            int r1 = r1 + r14
            if (r1 >= 0) goto L2f
            r1 = r2
        L40:
            q8.oa r14 = r0.f46499r0
            java.lang.String r3 = "queueSheetBinding"
            if (r14 == 0) goto L1f8
            android.widget.FrameLayout r14 = r14.f73142f0
            android.view.View r14 = r14.getChildAt(r2)
            int r6 = r12.f46434a
            if (r14 == 0) goto L98
            ea.a r7 = r0.f46501t0
            if (r7 == 0) goto L94
            java.lang.Integer r7 = r7.y(r1)
            java.lang.Object r8 = r14.getTag(r6)
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L63
            goto Lc0
        L63:
            int[] r14 = new int[r2]
            android.view.View r14 = r12.e(r1, r13, r14)
            q8.oa r7 = r0.f46499r0
            if (r7 == 0) goto L90
            android.widget.FrameLayout r7 = r7.f73142f0
            r7.removeAllViews()
            q8.oa r7 = r0.f46499r0
            if (r7 == 0) goto L8c
            android.widget.FrameLayout r7 = r7.f73142f0
            r7.addView(r14)
            java.lang.Object r6 = r14.getTag(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r15)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            r0.f46753g0 = r6
            r0.f46755i0 = r2
            goto Lc0
        L8c:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L90:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L94:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L98:
            int[] r14 = new int[r2]
            android.view.View r14 = r12.e(r1, r13, r14)
            q8.oa r7 = r0.f46499r0
            if (r7 == 0) goto L1f4
            android.widget.FrameLayout r7 = r7.f73142f0
            r7.removeAllViews()
            q8.oa r7 = r0.f46499r0
            if (r7 == 0) goto L1f0
            android.widget.FrameLayout r7 = r7.f73142f0
            r7.addView(r14)
            java.lang.Object r6 = r14.getTag(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r15)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            r0.f46753g0 = r6
            r0.f46755i0 = r2
        Lc0:
            int r6 = r13.getWidth()
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            int r7 = r13.getHeight()
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
            int r8 = r13.getPaddingLeft()
            int r9 = r13.getPaddingRight()
            int r9 = r9 + r8
            android.view.ViewGroup$LayoutParams r8 = r14.getLayoutParams()
            int r8 = r8.width
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r6, r9, r8)
            int r8 = r13.getPaddingTop()
            int r9 = r13.getPaddingBottom()
            int r9 = r9 + r8
            android.view.ViewGroup$LayoutParams r8 = r14.getLayoutParams()
            int r8 = r8.height
            int r7 = android.view.ViewGroup.getChildMeasureSpec(r7, r9, r8)
            r14.measure(r6, r7)
            int r6 = r14.getMeasuredWidth()
            int r7 = r14.getMeasuredHeight()
            r12.f46436c = r7
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r14.layout(r2, r2, r6, r7)
            int r6 = r13.getChildCount()
            r7 = r2
        L10f:
            if (r7 >= r6) goto L163
            androidx.recyclerview.widget.RecyclerView$n r8 = r13.getLayoutManager()
            if (r8 == 0) goto L15b
            android.view.View r8 = r8.I(r7)
            if (r8 == 0) goto L15b
            if (r1 == r7) goto L13f
            ea.a r9 = r0.f46501t0
            if (r9 == 0) goto L13b
            int r10 = androidx.recyclerview.widget.RecyclerView.M(r8)
            if (r10 >= 0) goto L12b
            r9 = r15
            goto L131
        L12b:
            java.lang.Object r9 = r9.w(r10)
            boolean r9 = r9 instanceof p121fa.c
        L131:
            if (r9 == 0) goto L13f
            int r9 = r12.f46436c
            int r10 = r8.getHeight()
            int r9 = r9 - r10
            goto L140
        L13b:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L13f:
            r9 = r2
        L140:
            int r10 = r8.getTop()
            if (r10 <= 0) goto L14c
            int r10 = r8.getBottom()
            int r10 = r10 + r9
            goto L150
        L14c:
            int r10 = r8.getBottom()
        L150:
            if (r10 <= 0) goto L159
            int r9 = r8.getTop()
            if (r9 > 0) goto L159
            goto L164
        L159:
            int r7 = r7 + r15
            goto L10f
        L15b:
            java.lang.Exception r12 = new java.lang.Exception
            java.lang.String r13 = "child is null"
            r12.<init>(r13)
            throw r12
        L163:
            r8 = r4
        L164:
            if (r8 != 0) goto L168
            goto L200
        L168:
            int r1 = androidx.recyclerview.widget.RecyclerView.M(r8)
            q8.oa r6 = r0.f46499r0
            if (r6 == 0) goto L1ec
            android.widget.FrameLayout r6 = r6.f73142f0
            java.lang.String r7 = "stickyHeaderContainer"
            kotlin.jvm.internal.l.f(r6, r7)
            int r7 = r6.getChildCount()
        L17b:
            int r9 = r12.f46435b
            if (r2 >= r7) goto L18c
            android.view.View r10 = r6.getChildAt(r2)
            java.lang.Object r11 = r10.getTag(r9)
            if (r11 == 0) goto L18a
            goto L18d
        L18a:
            int r2 = r2 + r15
            goto L17b
        L18c:
            r10 = r4
        L18d:
            ea.a r2 = r0.f46501t0
            if (r2 == 0) goto L1e8
            if (r1 >= 0) goto L194
            goto L19a
        L194:
            java.lang.Object r15 = r2.w(r1)
            boolean r15 = r15 instanceof p121fa.c
        L19a:
            if (r15 == 0) goto L1cb
            if (r10 != 0) goto L1b4
            int[] r15 = new int[]{r9}
            android.view.View r10 = r12.e(r1, r13, r15)
            q8.oa r12 = r0.f46499r0
            if (r12 == 0) goto L1b0
            android.widget.FrameLayout r12 = r12.f73142f0
            r12.addView(r10)
            goto L1b4
        L1b0:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1b4:
            int r12 = r8.getTop()
            float r12 = (float) r12
            r14.setTranslationY(r12)
            int r12 = r8.getTop()
            float r12 = (float) r12
            int r13 = r14.getHeight()
            float r13 = (float) r13
            float r12 = r12 + r13
            r10.setTranslationY(r12)
            return
        L1cb:
            float r12 = r14.getTranslationY()
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 != 0) goto L1d5
            goto L1d8
        L1d5:
            r14.setTranslationY(r13)
        L1d8:
            if (r10 == 0) goto L200
            q8.oa r12 = r0.f46499r0
            if (r12 == 0) goto L1e4
            android.widget.FrameLayout r12 = r12.f73142f0
            r12.removeView(r10)
            return
        L1e4:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1e8:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L1ec:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1f0:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1f4:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1f8:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1fc:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L200:
            return
    }

    public final android.view.View e(int r19, androidx.recyclerview.widget.RecyclerView r20, int... r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r4 = r0.f46437d
            ea.a r5 = r4.f46501t0
            java.lang.String r7 = "adapter"
            if (r5 == 0) goto L118
            java.lang.String r8 = " is a header case not supported as sticky header"
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 0
            r13 = 2131559348(0x7f0d03b4, float:1.8744038E38)
            java.lang.String r14 = "inflate(...)"
            android.view.LayoutInflater r15 = r5.f57193i
            if (r1 >= 0) goto L2b
            q8.W2 r5 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r13, r2, r12, r5)
            kotlin.jvm.internal.l.f(r2, r14)
            r17 = 0
            goto L83
        L2b:
            java.lang.Object r16 = r5.w(r1)
            r17 = 0
            r6 = r16
            fa.a r6 = (p121fa.a) r6
            boolean r13 = r6 instanceof p121fa.c
            if (r13 == 0) goto L77
            fa.c r6 = (p121fa.c) r6
            int r13 = r6.f58063b
            com.apple.android.music.player.E0 r5 = r5.f57194j
            if (r13 == r11) goto L6c
            if (r13 == r10) goto L61
            if (r13 != r9) goto L50
            r6 = 2131559347(0x7f0d03b3, float:1.8744035E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r6, r2, r12, r5)
            kotlin.jvm.internal.l.f(r2, r14)
            goto L83
        L50:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r6.f58063b
            java.lang.String r1 = G8.m.b(r2, r8, r1)
            r0.<init>(r1)
            throw r0
        L61:
            r6 = 2131559350(0x7f0d03b6, float:1.8744042E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r6, r2, r12, r5)
            kotlin.jvm.internal.l.f(r2, r14)
            goto L83
        L6c:
            r6 = 2131559349(0x7f0d03b5, float:1.874404E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r6, r2, r12, r5)
            kotlin.jvm.internal.l.f(r2, r14)
            goto L83
        L77:
            q8.W2 r5 = androidx.databinding.g.f30585b
            r6 = 2131559348(0x7f0d03b4, float:1.8744038E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r6, r2, r12, r5)
            kotlin.jvm.internal.l.f(r2, r14)
        L83:
            ea.a r5 = r4.f46501t0
            if (r5 == 0) goto L114
            com.apple.android.music.player.e1 r6 = r5.f57191g
            if (r1 >= 0) goto L92
            r5 = r2
            q8.D6 r5 = (p338q8.D6) r5
            r5.o0(r6)
            goto Lf0
        L92:
            java.lang.Object r5 = r5.w(r1)
            fa.a r5 = (p121fa.a) r5
            boolean r13 = r5 instanceof p121fa.c
            if (r13 == 0) goto Lea
            r13 = r5
            fa.c r13 = (p121fa.c) r13
            int r13 = r13.f58063b
            if (r13 == r11) goto Le3
            if (r13 == r10) goto Lbd
            if (r13 != r9) goto La8
            goto Lf0
        La8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lbd:
            boolean r6 = r5 instanceof p121fa.b
            if (r6 == 0) goto Lcc
            r6 = r2
            q8.H6 r6 = (p338q8.H6) r6
            fa.b r5 = (p121fa.b) r5
            androidx.lifecycle.H<java.lang.String> r5 = r5.f58062c
            r6.o0(r5)
            goto Lf0
        Lcc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            java.lang.String r2 = " is not a ContinuePlayingHeaderItem"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Le3:
            r5 = r2
            q8.F6 r5 = (p338q8.F6) r5
            r5.o0(r6)
            goto Lf0
        Lea:
            r5 = r2
            q8.D6 r5 = (p338q8.D6) r5
            r5.o0(r6)
        Lf0:
            android.view.View r2 = r2.f30564d
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r5)
            ea.a r4 = r4.f46501t0
            if (r4 == 0) goto L110
            java.lang.Integer r1 = r4.y(r1)
            int r0 = r0.f46434a
            r2.setTag(r0, r1)
            int r0 = r3.length
            if (r0 != 0) goto L108
            return r2
        L108:
            r0 = r3[r12]
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2.setTag(r0, r1)
            return r2
        L110:
            kotlin.jvm.internal.l.m(r7)
            throw r17
        L114:
            kotlin.jvm.internal.l.m(r7)
            throw r17
        L118:
            r17 = 0
            kotlin.jvm.internal.l.m(r7)
            throw r17
    }
}
