package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3979z0 extends androidx.recyclerview.widget.p.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f47174H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p100ea.a f47175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.player.queuefa.NewPlayerQueueViewModel f47176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.drawable.ColorDrawable f47177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f47178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47179h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f47180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47181k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f47182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f47183y;

    public C3979z0(android.content.Context r2, p100ea.a r3, com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r4) {
            r1 = this;
            java.lang.String r0 = "playerAdapter"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f47175d = r3
            r1.f47176e = r4
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>()
            r1.f47177f = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = r3.getDimension(r4)
            int r3 = (int) r3
            r1.f47179h = r3
            r3 = 2131231515(0x7f08031b, float:1.8079113E38)
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            r1.f47178g = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131166727(0x7f070607, float:1.7947708E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r1.f47180j = r3
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131099706(0x7f06003a, float:1.7811773E38)
            int r2 = r2.getColor(r3)
            r1.f47181k = r2
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean a(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r1 = this;
            java.lang.String r1 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "current"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "target"
            kotlin.jvm.internal.l.g(r4, r1)
            boolean r1 = r3 instanceof p142ga.k
            r2 = 0
            if (r1 == 0) goto L2b
            boolean r1 = r4 instanceof p142ga.k
            if (r1 == 0) goto L2b
            ga.k r3 = (p142ga.k) r3
            ga.k r4 = (p142ga.k) r4
            r1 = 1
            int r3 = r3.w
            int r4 = r4.w
            if (r3 != r4) goto L24
            return r1
        L24:
            r0 = 7
            if (r3 != r0) goto L2b
            r3 = 4
            if (r4 != r3) goto L2b
            return r1
        L2b:
            return r2
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r2 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            super.c(r3, r4)
            boolean r3 = r2.l
            if (r3 == 0) goto L20
            int r3 = r2.f47182x
            int r4 = r2.f47183y
            ea.a r0 = r2.f47175d
            r1 = 1
            r0.A(r3, r4, r1)
            r3 = -1
            r2.f47182x = r3
            r2.f47183y = r3
        L20:
            r3 = 0
            r2.l = r3
            boolean r4 = r2.f47174H
            if (r4 == 0) goto L3a
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r4 = r2.f47176e
            androidx.lifecycle.MutableLiveData r0 = r4.getDataItems()
            androidx.lifecycle.MutableLiveData r4 = r4.getDataItems()
            java.lang.Object r4 = r4.getValue()
            r0.setValue(r4)
            r2.f47174H = r3
        L3a:
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r2)
            ea.a r1 = r1.f47175d
            boolean r1 = r1.f57195k
            r2 = 0
            if (r1 != 0) goto L12
            return r2
        L12:
            boolean r1 = r3 instanceof p142ga.k
            if (r1 == 0) goto L18
            r2 = 48
        L18:
            r1 = 3
            int r1 = androidx.recyclerview.widget.p.d.n(r1, r2)
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int k(androidx.recyclerview.widget.RecyclerView r8, int r9, int r10, int r11, long r12) {
            r7 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r8, r0)
            if (r10 >= 0) goto L2b
            androidx.recyclerview.widget.RecyclerView$n r0 = r8.getLayoutManager()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.e1()
            ea.a r1 = r7.f47175d
            int r1 = r1.f57196m
            int r1 = r1 + (-1)
            if (r0 >= r1) goto L20
            r7 = 0
            return r7
        L20:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            int r7 = super.k(r1, r2, r3, r4, r5)
            return r7
        L2b:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            int r7 = super.k(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean l() {
            r0 = this;
            ea.a r0 = r0.f47175d
            boolean r0 = r0.f57195k
            return r0
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(android.graphics.Canvas r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.D r11, float r12, float r13, int r14, boolean r15) {
            r8 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r11, r0)
            ea.a r0 = r8.f47175d
            int r1 = r0.f57197n
            androidx.recyclerview.widget.RecyclerView$n r2 = r10.getLayoutManager()
            if (r2 == 0) goto L19
            android.view.View r1 = r2.E(r1)
            goto L1a
        L19:
            r1 = 0
        L1a:
            android.view.View r2 = r11.f33215a
            if (r1 == 0) goto L2f
            int r3 = r2.getBottom()
            float r3 = (float) r3
            float r3 = r3 + r13
            int r1 = r1.getTop()
            float r1 = (float) r1
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2f
            goto Ld8
        L2f:
            java.lang.String r1 = "itemView"
            kotlin.jvm.internal.l.f(r2, r1)
            r1 = 1
            if (r14 != r1) goto Ld9
            if (r15 == 0) goto Ld9
            int r1 = r11.c()
            r3 = -1
            if (r1 == r3) goto Ld8
            int r1 = r11.c()
            int r0 = r0.f57196m
            if (r1 >= r0) goto L4a
            goto Ld8
        L4a:
            int r0 = r2.getBottom()
            int r1 = r2.getTop()
            int r0 = r0 - r1
            android.graphics.drawable.ColorDrawable r1 = r8.f47177f
            java.lang.String r3 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
            kotlin.jvm.internal.l.e(r1, r3)
            android.content.Context r3 = r10.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r4)
            r1.setColor(r3)
            r3 = 0
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 >= 0) goto L87
            int r4 = r2.getRight()
            int r5 = (int) r12
            int r4 = r4 + r5
            int r5 = r2.getTop()
            int r6 = r2.getRight()
            int r7 = r2.getBottom()
            r1.setBounds(r4, r5, r6, r7)
            goto L9c
        L87:
            int r4 = r2.getLeft()
            int r5 = r2.getTop()
            int r6 = r2.getLeft()
            int r7 = (int) r12
            int r6 = r6 + r7
            int r7 = r2.getBottom()
            r1.setBounds(r4, r5, r6, r7)
        L9c:
            r1.draw(r9)
            android.graphics.drawable.Drawable r1 = r8.f47178g
            kotlin.jvm.internal.l.d(r1)
            int r4 = r1.getIntrinsicWidth()
            int r5 = r1.getIntrinsicWidth()
            int r6 = r2.getTop()
            r7 = 2
            int r0 = G3.f.a(r0, r5, r7, r6)
            int r5 = r5 + r0
            int r6 = r8.f47179h
            if (r3 >= 0) goto Lc6
            int r3 = r2.getRight()
            int r3 = r3 - r6
            int r3 = r3 - r4
            int r2 = r2.getRight()
            int r2 = r2 - r6
            goto Ld1
        Lc6:
            int r3 = r2.getLeft()
            int r3 = r3 + r6
            int r2 = r2.getLeft()
            int r2 = r2 + r6
            int r2 = r2 + r4
        Ld1:
            r1.setBounds(r3, r0, r2, r5)
            r1.draw(r9)
            goto Ld9
        Ld8:
            return
        Ld9:
            super.o(r9, r10, r11, r12, r13, r14, r15)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void p(android.graphics.Canvas r26, androidx.recyclerview.widget.RecyclerView r27, androidx.recyclerview.widget.RecyclerView.D r28, float r29, int r30, boolean r31) {
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r28
            r3 = r29
            r4 = 2
            java.lang.String r5 = "c"
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r5 = "viewHolder"
            kotlin.jvm.internal.l.g(r2, r5)
            android.view.View r2 = r2.f33215a
            java.lang.String r5 = "itemView"
            kotlin.jvm.internal.l.f(r2, r5)
            r5 = r30
            if (r5 != r4) goto Lcb
            if (r31 == 0) goto Lcb
            androidx.recyclerview.widget.RecyclerView$n r5 = r27.getLayoutManager()
            if (r5 == 0) goto L31
            ea.a r6 = r0.f47175d
            int r6 = r6.f57196m
            int r6 = r6 + (-1)
            android.view.View r5 = r5.E(r6)
            goto L32
        L31:
            r5 = 0
        L32:
            if (r5 == 0) goto L4a
            int r6 = r2.getTop()
            float r6 = (float) r6
            float r6 = r6 + r3
            int r7 = r5.getTop()
            int r5 = r5.getHeight()
            int r5 = r5 + r7
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L4a
            goto Lcb
        L4a:
            int r3 = (int) r3
            int r5 = r2.getTop()
            int r6 = r0.f47180j
            int r5 = r5 - r6
            int r5 = r5 + r3
            int r7 = r2.getTop()
            int r7 = r7 + r3
            int r8 = r2.getBottom()
            int r8 = r8 + r3
            int r9 = r2.getBottom()
            int r9 = r9 + r6
            int r9 = r9 + r3
            android.graphics.Rect r3 = new android.graphics.Rect
            int r6 = r2.getLeft()
            int r10 = r2.getRight()
            r3.<init>(r6, r5, r10, r7)
            android.graphics.Rect r6 = new android.graphics.Rect
            int r10 = r2.getLeft()
            int r2 = r2.getRight()
            r6.<init>(r10, r8, r2, r9)
            android.graphics.LinearGradient r11 = new android.graphics.LinearGradient
            float r13 = (float) r7
            float r15 = (float) r5
            int r0 = r0.f47181k
            r2 = 0
            int[] r16 = new int[]{r0, r2}
            float[] r5 = new float[r4]
            r5 = {x00cc: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.Shader$TileMode r18 = android.graphics.Shader.TileMode.CLAMP
            r12 = 0
            r14 = 0
            r17 = r5
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            android.graphics.Paint r5 = new android.graphics.Paint
            r7 = 4
            r5.<init>(r7)
            r5.setShader(r11)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.FILL
            r5.setStyle(r7)
            r1.drawRect(r3, r5)
            android.graphics.LinearGradient r17 = new android.graphics.LinearGradient
            float r3 = (float) r8
            float r7 = (float) r9
            int[] r22 = new int[]{r0, r2}
            float[] r0 = new float[r4]
            r0 = {x00d4: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            r24 = r18
            r18 = 0
            r20 = 0
            r23 = r0
            r19 = r3
            r21 = r7
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            r0 = r17
            r5.setShader(r0)
            r1.drawRect(r6, r5)
        Lcb:
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "source"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.c()
            int r3 = r4.c()
            r1.f47183y = r3
            ea.a r1 = r1.f47175d
            r4 = 0
            r1.A(r2, r3, r4)
            r1 = 1
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void s(androidx.recyclerview.widget.RecyclerView.D r2, int r3) {
            r1 = this;
            r0 = 2
            if (r3 != r0) goto L1a
            if (r2 == 0) goto Le
            int r2 = r2.c()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto Lf
        Le:
            r2 = 0
        Lf:
            if (r2 == 0) goto L1a
            r3 = 1
            r1.l = r3
            int r2 = r2.intValue()
            r1.f47182x = r2
        L1a:
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(androidx.recyclerview.widget.RecyclerView.D r3, int r4) {
            r2 = this;
            java.lang.String r4 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r4)
            int r3 = r3.c()
            ea.a r2 = r2.f47175d
            java.lang.Object r3 = r2.w(r3)
            fa.a r3 = (p121fa.a) r3
            boolean r4 = r3 instanceof p121fa.e
            if (r4 == 0) goto L45
            fa.e r3 = (p121fa.e) r3
            z3.w r3 = r3.f58065b
            com.apple.android.music.player.e1 r2 = r2.f57191g
            r2.getClass()
            z3.y r3 = r3.f86992d
            android.os.Bundle r3 = r3.f87167J
            J4.x r2 = r2.getMediaBrowser()
            if (r3 == 0) goto L45
            if (r2 == 0) goto L45
            java.lang.String r4 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r3 = r3.getLong(r4)
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 1
            r0.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"
            r0.putLong(r1, r3)
            J4.r4 r3 = new J4.r4
            java.lang.String r4 = "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"
            r3.<init>(r4, r0)
            r2.q0(r3, r0)
        L45:
            return
    }
}
