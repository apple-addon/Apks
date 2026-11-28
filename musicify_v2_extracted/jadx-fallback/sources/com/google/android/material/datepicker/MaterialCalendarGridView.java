package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends android.widget.GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Calendar f54634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54635b;

    public MaterialCalendarGridView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            r2 = 0
            java.util.Calendar r2 = com.google.android.material.datepicker.E.e(r2)
            r1.f54634a = r2
            android.content.Context r2 = r1.getContext()
            r3 = 16843277(0x101020d, float:2.369503E-38)
            boolean r2 = com.google.android.material.datepicker.r.f1(r2, r3)
            if (r2 == 0) goto L24
            r2 = 2131362235(0x7f0a01bb, float:1.8344245E38)
            r1.setNextFocusLeftId(r2)
            r2 = 2131362465(0x7f0a02a1, float:1.8344711E38)
            r1.setNextFocusRightId(r2)
        L24:
            android.content.Context r2 = r1.getContext()
            r3 = 2130969655(0x7f040437, float:1.7547998E38)
            boolean r2 = com.google.android.material.datepicker.r.f1(r2, r3)
            r1.f54635b = r2
            com.google.android.material.datepicker.q r2 = new com.google.android.material.datepicker.q
            r2.<init>()
            p468x2.E.k(r1, r2)
            return
    }

    public final com.google.android.material.datepicker.w a() {
            r0 = this;
            android.widget.ListAdapter r0 = super.getAdapter()
            com.google.android.material.datepicker.w r0 = (com.google.android.material.datepicker.w) r0
            return r0
    }

    public final android.view.View b(int r2) {
            r1 = this;
            int r0 = r1.getFirstVisiblePosition()
            int r2 = r2 - r0
            android.view.View r1 = r1.getChildAt(r2)
            return r1
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final android.widget.Adapter getAdapter() {
            r0 = this;
            android.widget.ListAdapter r0 = super.getAdapter()
            com.google.android.material.datepicker.w r0 = (com.google.android.material.datepicker.w) r0
            return r0
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final android.widget.ListAdapter getAdapter() {
            r0 = this;
            android.widget.ListAdapter r0 = super.getAdapter()
            com.google.android.material.datepicker.w r0 = (com.google.android.material.datepicker.w) r0
            return r0
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            android.widget.ListAdapter r0 = super.getAdapter()
            com.google.android.material.datepicker.w r0 = (com.google.android.material.datepicker.w) r0
            r0.notifyDataSetChanged()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r28) {
            r27 = this;
            r0 = r27
            super.onDraw(r28)
            android.widget.ListAdapter r1 = super.getAdapter()
            com.google.android.material.datepicker.w r1 = (com.google.android.material.datepicker.w) r1
            com.google.android.material.datepicker.d<?> r2 = r1.f54742b
            com.google.android.material.datepicker.c r3 = r1.f54744d
            int r4 = r1.b()
            int r5 = r0.getFirstVisiblePosition()
            int r4 = java.lang.Math.max(r4, r5)
            int r5 = r1.d()
            int r6 = r0.getLastVisiblePosition()
            int r5 = java.lang.Math.min(r5, r6)
            java.lang.Long r6 = r1.c(r4)
            java.lang.Long r7 = r1.c(r5)
            java.util.Collection r2 = r2.P()
            java.util.Iterator r2 = r2.iterator()
        L37:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L196
            java.lang.Object r8 = r2.next()
            w2.b r8 = (p448w2.b) r8
            F r9 = r8.f80194a
            if (r9 == 0) goto L18a
            S r8 = r8.f80195b
            if (r8 != 0) goto L4c
            goto L37
        L4c:
            java.lang.Long r9 = (java.lang.Long) r9
            long r10 = r9.longValue()
            java.lang.Long r8 = (java.lang.Long) r8
            long r12 = r8.longValue()
            if (r6 == 0) goto L74
            if (r7 == 0) goto L74
            long r14 = r9.longValue()
            long r16 = r7.longValue()
            int r9 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r9 > 0) goto L74
            long r8 = r8.longValue()
            long r14 = r6.longValue()
            int r8 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r8 >= 0) goto L7a
        L74:
            r18 = r1
            r19 = r2
            goto L18e
        L7a:
            boolean r8 = p365rf.A.d(r0)
            long r14 = r6.longValue()
            int r9 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            java.util.Calendar r15 = r0.f54634a
            com.google.android.material.datepicker.v r14 = r1.f54741a
            if (r9 >= 0) goto Lac
            int r9 = r14.f54735d
            int r9 = r4 % r9
            if (r9 != 0) goto L92
            r9 = 0
            goto La9
        L92:
            if (r8 != 0) goto L9f
            int r9 = r4 + (-1)
            android.view.View r9 = r0.b(r9)
            int r9 = r9.getRight()
            goto La9
        L9f:
            int r9 = r4 + (-1)
            android.view.View r9 = r0.b(r9)
            int r9 = r9.getLeft()
        La9:
            r10 = r9
            r9 = r4
            goto Lca
        Lac:
            r15.setTimeInMillis(r10)
            r9 = 5
            int r10 = r15.get(r9)
            int r10 = r10 + (-1)
            int r9 = r1.b()
            int r9 = r9 + r10
            android.view.View r10 = r0.b(r9)
            int r11 = r10.getLeft()
            int r10 = r10.getWidth()
            int r10 = r10 / 2
            int r10 = r10 + r11
        Lca:
            long r18 = r7.longValue()
            int r11 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r11 <= 0) goto Lf3
            int r11 = r5 + 1
            int r12 = r14.f54735d
            int r11 = r11 % r12
            if (r11 != 0) goto Lde
            int r11 = r0.getWidth()
            goto Lf1
        Lde:
            if (r8 != 0) goto Le9
            android.view.View r11 = r0.b(r5)
            int r11 = r11.getRight()
            goto Lf1
        Le9:
            android.view.View r11 = r0.b(r5)
            int r11 = r11.getLeft()
        Lf1:
            r12 = r5
            goto L111
        Lf3:
            r15.setTimeInMillis(r12)
            r11 = 5
            int r11 = r15.get(r11)
            int r11 = r11 + (-1)
            int r12 = r1.b()
            int r12 = r12 + r11
            android.view.View r11 = r0.b(r12)
            int r13 = r11.getLeft()
            int r11 = r11.getWidth()
            int r11 = r11 / 2
            int r11 = r11 + r13
        L111:
            long r13 = r1.getItemId(r9)
            int r13 = (int) r13
            long r14 = r1.getItemId(r12)
            int r14 = (int) r14
        L11b:
            if (r13 > r14) goto L18a
            int r15 = r0.getNumColumns()
            int r15 = r15 * r13
            int r17 = r0.getNumColumns()
            int r17 = r17 + r15
            r18 = r1
            int r1 = r17 + (-1)
            android.view.View r17 = r0.b(r15)
            int r19 = r17.getTop()
            com.google.android.material.datepicker.b r0 = r3.f54652a
            android.graphics.Rect r0 = r0.f54646a
            int r0 = r0.top
            int r0 = r19 + r0
            int r17 = r17.getBottom()
            r19 = r2
            com.google.android.material.datepicker.b r2 = r3.f54652a
            android.graphics.Rect r2 = r2.f54646a
            int r2 = r2.bottom
            int r2 = r17 - r2
            if (r8 != 0) goto L15a
            if (r15 <= r9) goto L150
            r15 = 0
            goto L151
        L150:
            r15 = r10
        L151:
            if (r12 <= r1) goto L158
            int r1 = r27.getWidth()
            goto L16c
        L158:
            r1 = r11
            goto L16c
        L15a:
            if (r12 <= r1) goto L15e
            r1 = 0
            goto L15f
        L15e:
            r1 = r11
        L15f:
            if (r15 <= r9) goto L166
            int r15 = r27.getWidth()
            goto L167
        L166:
            r15 = r10
        L167:
            r26 = r15
            r15 = r1
            r1 = r26
        L16c:
            float r15 = (float) r15
            float r0 = (float) r0
            float r1 = (float) r1
            float r2 = (float) r2
            r22 = r0
            android.graphics.Paint r0 = r3.f54659h
            r20 = r28
            r25 = r0
            r23 = r1
            r24 = r2
            r21 = r15
            r20.drawRect(r21, r22, r23, r24, r25)
            int r13 = r13 + 1
            r0 = r27
            r1 = r18
            r2 = r19
            goto L11b
        L18a:
            r0 = r27
            goto L37
        L18e:
            r0 = r27
            r1 = r18
            r2 = r19
            goto L37
        L196:
            return
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean r1, int r2, android.graphics.Rect r3) {
            r0 = this;
            if (r1 == 0) goto L2b
            r1 = 33
            if (r2 != r1) goto L14
            android.widget.ListAdapter r1 = super.getAdapter()
            com.google.android.material.datepicker.w r1 = (com.google.android.material.datepicker.w) r1
            int r1 = r1.d()
            r0.setSelection(r1)
            return
        L14:
            r1 = 130(0x82, float:1.82E-43)
            if (r2 != r1) goto L26
            android.widget.ListAdapter r1 = super.getAdapter()
            com.google.android.material.datepicker.w r1 = (com.google.android.material.datepicker.w) r1
            int r1 = r1.b()
            r0.setSelection(r1)
            return
        L26:
            r1 = 1
            super.onFocusChanged(r1, r2, r3)
            return
        L2b:
            r1 = 0
            super.onFocusChanged(r1, r2, r3)
            return
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int r4, android.view.KeyEvent r5) {
            r3 = this;
            boolean r5 = super.onKeyDown(r4, r5)
            r0 = 0
            if (r5 != 0) goto L8
            return r0
        L8:
            int r5 = r3.getSelectedItemPosition()
            r1 = -1
            r2 = 1
            if (r5 == r1) goto L34
            int r5 = r3.getSelectedItemPosition()
            android.widget.ListAdapter r1 = super.getAdapter()
            com.google.android.material.datepicker.w r1 = (com.google.android.material.datepicker.w) r1
            int r1 = r1.b()
            if (r5 < r1) goto L21
            goto L34
        L21:
            r5 = 19
            if (r5 != r4) goto L33
            android.widget.ListAdapter r4 = super.getAdapter()
            com.google.android.material.datepicker.w r4 = (com.google.android.material.datepicker.w) r4
            int r4 = r4.b()
            r3.setSelection(r4)
            return r2
        L33:
            return r0
        L34:
            return r2
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f54635b
            if (r0 == 0) goto L1b
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            super.onMeasure(r2, r3)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            int r1 = r1.getMeasuredHeight()
            r2.height = r1
            return
        L1b:
            super.onMeasure(r2, r3)
            return
    }

    @Override // android.widget.AdapterView
    public final /* bridge */ /* synthetic */ void setAdapter(android.widget.Adapter r1) {
            r0 = this;
            android.widget.ListAdapter r1 = (android.widget.ListAdapter) r1
            r0.setAdapter(r1)
            return
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public final void setAdapter(android.widget.ListAdapter r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.datepicker.w
            if (r0 == 0) goto L8
            super.setAdapter(r2)
            return
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.Class<com.google.android.material.datepicker.MaterialCalendarGridView> r2 = com.google.android.material.datepicker.MaterialCalendarGridView.class
            java.lang.String r2 = r2.getCanonicalName()
            java.lang.Class<com.google.android.material.datepicker.w> r0 = com.google.android.material.datepicker.w.class
            java.lang.String r0 = r0.getCanonicalName()
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0}
            java.lang.String r0 = "%1$s must have its Adapter set to a %2$s"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            r1.<init>(r2)
            throw r1
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int r2) {
            r1 = this;
            android.widget.ListAdapter r0 = super.getAdapter()
            com.google.android.material.datepicker.w r0 = (com.google.android.material.datepicker.w) r0
            int r0 = r0.b()
            if (r2 >= r0) goto L1a
            android.widget.ListAdapter r2 = super.getAdapter()
            com.google.android.material.datepicker.w r2 = (com.google.android.material.datepicker.w) r2
            int r2 = r2.b()
            super.setSelection(r2)
            return
        L1a:
            super.setSelection(r2)
            return
    }
}
