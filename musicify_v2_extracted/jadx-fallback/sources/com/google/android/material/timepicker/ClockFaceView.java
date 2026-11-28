package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends com.google.android.material.timepicker.a implements com.google.android.material.timepicker.ClockHandView.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.google.android.material.timepicker.ClockHandView f55308a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.graphics.Rect f55309b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.graphics.RectF f55310c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.graphics.Rect f55311d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.util.SparseArray<android.widget.TextView> f55312e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.google.android.material.timepicker.ClockFaceView.b f55313f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f55314g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float[] f55315h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f55316i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f55317j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f55318k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f55319l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final java.lang.String[] f55320m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f55321n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final android.content.res.ColorStateList f55322o0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.timepicker.ClockFaceView f55323a;

        public a(com.google.android.material.timepicker.ClockFaceView r1) {
                r0 = this;
                r0.<init>()
                r0.f55323a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r3 = this;
                com.google.android.material.timepicker.ClockFaceView r0 = r3.f55323a
                boolean r1 = r0.isShown()
                r2 = 1
                if (r1 != 0) goto La
                return r2
            La:
                android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
                r1.removeOnPreDrawListener(r3)
                int r3 = r0.getHeight()
                int r3 = r3 / 2
                com.google.android.material.timepicker.ClockHandView r1 = r0.f55308a0
                int r1 = r1.f55328d
                int r3 = r3 - r1
                int r1 = r0.f55316i0
                int r3 = r3 - r1
                int r1 = r0.f55341V
                if (r3 == r1) goto L31
                r0.f55341V = r3
                r0.q()
                int r3 = r0.f55341V
                com.google.android.material.timepicker.ClockHandView r0 = r0.f55308a0
                r0.f55335x = r3
                r0.invalidate()
            L31:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.timepicker.ClockFaceView f55324d;

        public b(com.google.android.material.timepicker.ClockFaceView r1) {
                r0 = this;
                r0.f55324d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r9, p488y2.j r10) {
                r8 = this;
                android.view.View$AccessibilityDelegate r0 = r8.f82839a
                android.view.accessibility.AccessibilityNodeInfo r1 = r10.f84798a
                r0.onInitializeAccessibilityNodeInfo(r9, r1)
                r0 = 2131363686(0x7f0a0766, float:1.8347188E38)
                java.lang.Object r0 = r9.getTag(r0)
                java.lang.Integer r0 = (java.lang.Integer) r0
                int r4 = r0.intValue()
                if (r4 <= 0) goto L25
                com.google.android.material.timepicker.ClockFaceView r8 = r8.f55324d
                android.util.SparseArray<android.widget.TextView> r8 = r8.f55312e0
                int r0 = r4 + (-1)
                java.lang.Object r8 = r8.get(r0)
                android.view.View r8 = (android.view.View) r8
                r1.setTraversalAfter(r8)
            L25:
                boolean r7 = r9.isSelected()
                r3 = 1
                r5 = 1
                r2 = 0
                r6 = 0
                y2.j$e r8 = y2.j.e.a(r2, r3, r4, r5, r6, r7)
                r10.j(r8)
                r8 = 1
                r1.setClickable(r8)
                y2.j$a r8 = y2.j.a.f84803g
                r10.b(r8)
                return
        }

        @Override // p468x2.C6757a
        public final boolean g(android.view.View r10, int r11, android.os.Bundle r12) {
                r9 = this;
                r0 = 16
                if (r11 != r0) goto L37
                long r1 = android.os.SystemClock.uptimeMillis()
                com.google.android.material.timepicker.ClockFaceView r9 = r9.f55324d
                android.graphics.Rect r11 = r9.f55309b0
                r10.getHitRect(r11)
                android.graphics.Rect r10 = r9.f55309b0
                int r10 = r10.centerX()
                float r6 = (float) r10
                android.graphics.Rect r10 = r9.f55309b0
                int r10 = r10.centerY()
                float r7 = (float) r10
                com.google.android.material.timepicker.ClockHandView r10 = r9.f55308a0
                r5 = 0
                r8 = 0
                r3 = r1
                android.view.MotionEvent r11 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8)
                r10.onTouchEvent(r11)
                com.google.android.material.timepicker.ClockHandView r9 = r9.f55308a0
                r5 = 1
                r8 = 0
                r3 = r1
                android.view.MotionEvent r10 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8)
                r9.onTouchEvent(r10)
                r9 = 1
                return r9
            L37:
                boolean r9 = super.g(r10, r11, r12)
                return r9
        }
    }

    public ClockFaceView(android.content.Context r12, android.util.AttributeSet r13) {
            r11 = this;
            r0 = 12
            r1 = 1
            r2 = 0
            r3 = 2130969528(0x7f0403b8, float:1.754774E38)
            r11.<init>(r12, r13, r3)
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r11.f55309b0 = r4
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r11.f55310c0 = r4
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r11.f55311d0 = r4
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>()
            r11.f55312e0 = r4
            r5 = 3
            float[] r5 = new float[r5]
            r5 = {x014a: FILL_ARRAY_DATA , data: [0, 1063675494, 1065353216} // fill-array
            r11.f55315h0 = r5
            int[] r5 = We.a.l
            r6 = 2132084213(0x7f1505f5, float:1.980859E38)
            android.content.res.TypedArray r13 = r12.obtainStyledAttributes(r13, r5, r3, r6)
            android.content.res.Resources r3 = r11.getResources()
            android.content.res.ColorStateList r5 = p480xf.c.a(r12, r13, r1)
            r11.f55322o0 = r5
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r12)
            r7 = 2131559471(0x7f0d042f, float:1.8744287E38)
            r6.inflate(r7, r11, r1)
            r6 = 2131363669(0x7f0a0755, float:1.8347153E38)
            android.view.View r6 = r11.findViewById(r6)
            com.google.android.material.timepicker.ClockHandView r6 = (com.google.android.material.timepicker.ClockHandView) r6
            r11.f55308a0 = r6
            r7 = 2131166159(0x7f0703cf, float:1.7946555E38)
            int r7 = r3.getDimensionPixelSize(r7)
            r11.f55316i0 = r7
            r7 = 16842913(0x10100a1, float:2.369401E-38)
            int[] r7 = new int[]{r7}
            int r8 = r5.getDefaultColor()
            int r7 = r5.getColorForState(r7, r8)
            int r5 = r5.getDefaultColor()
            int[] r5 = new int[]{r7, r7, r5}
            r11.f55314g0 = r5
            java.util.ArrayList r5 = r6.f55327c
            r5.add(r11)
            r5 = 2131100526(0x7f06036e, float:1.7813436E38)
            android.content.res.ColorStateList r5 = p235l2.a.b(r12, r5)
            int r5 = r5.getDefaultColor()
            android.content.res.ColorStateList r12 = p480xf.c.a(r12, r13, r2)
            if (r12 != 0) goto L8f
            goto L93
        L8f:
            int r5 = r12.getDefaultColor()
        L93:
            r11.setBackgroundColor(r5)
            android.view.ViewTreeObserver r12 = r11.getViewTreeObserver()
            com.google.android.material.timepicker.ClockFaceView$a r5 = new com.google.android.material.timepicker.ClockFaceView$a
            r5.<init>(r11)
            r12.addOnPreDrawListener(r5)
            r11.setFocusable(r1)
            r13.recycle()
            com.google.android.material.timepicker.ClockFaceView$b r12 = new com.google.android.material.timepicker.ClockFaceView$b
            r12.<init>(r11)
            r11.f55313f0 = r12
            java.lang.String[] r12 = new java.lang.String[r0]
            java.lang.String r13 = ""
            java.util.Arrays.fill(r12, r13)
            r11.f55320m0 = r12
            android.content.Context r12 = r11.getContext()
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r12)
            int r13 = r4.size()
            r5 = r2
            r6 = r5
        Lc6:
            java.lang.String[] r7 = r11.f55320m0
            int r7 = r7.length
            int r7 = java.lang.Math.max(r7, r13)
            if (r5 >= r7) goto L11f
            java.lang.Object r7 = r4.get(r5)
            android.widget.TextView r7 = (android.widget.TextView) r7
            java.lang.String[] r8 = r11.f55320m0
            int r8 = r8.length
            if (r5 < r8) goto Le1
            r11.removeView(r7)
            r4.remove(r5)
            goto L11d
        Le1:
            if (r7 != 0) goto Lf2
            r7 = 2131559470(0x7f0d042e, float:1.8744285E38)
            android.view.View r7 = r12.inflate(r7, r11, r2)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r4.put(r5, r7)
            r11.addView(r7)
        Lf2:
            java.lang.String[] r8 = r11.f55320m0
            r8 = r8[r5]
            r7.setText(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r9 = 2131363686(0x7f0a0766, float:1.8347188E38)
            r7.setTag(r9, r8)
            int r8 = r5 / 12
            int r8 = r8 + r1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10 = 2131363670(0x7f0a0756, float:1.8347155E38)
            r7.setTag(r10, r9)
            if (r8 <= r1) goto L113
            r6 = r1
        L113:
            com.google.android.material.timepicker.ClockFaceView$b r8 = r11.f55313f0
            p468x2.E.k(r7, r8)
            android.content.res.ColorStateList r8 = r11.f55322o0
            r7.setTextColor(r8)
        L11d:
            int r5 = r5 + r1
            goto Lc6
        L11f:
            com.google.android.material.timepicker.ClockHandView r12 = r11.f55308a0
            boolean r13 = r12.f55326b
            if (r13 == 0) goto L129
            if (r6 != 0) goto L129
            r12.f55336y = r1
        L129:
            r12.f55326b = r6
            r12.invalidate()
            r12 = 2131166187(0x7f0703eb, float:1.7946612E38)
            int r12 = r3.getDimensionPixelSize(r12)
            r11.f55317j0 = r12
            r12 = 2131166188(0x7f0703ec, float:1.7946614E38)
            int r12 = r3.getDimensionPixelSize(r12)
            r11.f55318k0 = r12
            r12 = 2131166166(0x7f0703d6, float:1.794657E38)
            int r12 = r3.getDimensionPixelSize(r12)
            r11.f55319l0 = r12
            return
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float r3) {
            r2 = this;
            float r0 = r2.f55321n0
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            r1 = 981668463(0x3a83126f, float:0.001)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L13
            r2.f55321n0 = r3
            r2.r()
        L13:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r2) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2)
            java.lang.String[] r1 = r1.f55320m0
            int r1 = r1.length
            r0 = 1
            y2.j$d r1 = y2.j.d.a(r0, r1, r0)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r1 = r1.f84818a
            r2.setCollectionInfo(r1)
            return
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            r0.r()
            return
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int r3, int r4) {
            r2 = this;
            android.content.res.Resources r3 = r2.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r4 = r3.heightPixels
            float r4 = (float) r4
            int r3 = r3.widthPixels
            float r3 = (float) r3
            int r0 = r2.f55319l0
            float r0 = (float) r0
            int r1 = r2.f55317j0
            float r1 = (float) r1
            float r1 = r1 / r4
            int r4 = r2.f55318k0
            float r4 = (float) r4
            float r4 = r4 / r3
            float r3 = java.lang.Math.max(r1, r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = java.lang.Math.max(r3, r4)
            float r0 = r0 / r3
            int r3 = (int) r0
            r4 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r4)
            r2.setMeasuredDimension(r3, r3)
            super.onMeasure(r4, r4)
            return
    }

    @Override // com.google.android.material.timepicker.a
    public final void q() {
            r4 = this;
            super.q()
            r0 = 0
            r1 = r0
        L5:
            android.util.SparseArray<android.widget.TextView> r2 = r4.f55312e0
            int r3 = r2.size()
            if (r1 >= r3) goto L19
            java.lang.Object r2 = r2.get(r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setVisibility(r0)
            int r1 = r1 + 1
            goto L5
        L19:
            return
    }

    public final void r() {
            r18 = this;
            r0 = r18
            com.google.android.material.timepicker.ClockHandView r1 = r0.f55308a0
            android.graphics.RectF r1 = r1.f55331g
            r2 = 0
            r3 = 0
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r6 = r2
            r5 = r3
        Ld:
            android.util.SparseArray<android.widget.TextView> r7 = r0.f55312e0
            int r8 = r7.size()
            android.graphics.RectF r9 = r0.f55310c0
            android.graphics.Rect r10 = r0.f55309b0
            if (r5 >= r8) goto L3d
            java.lang.Object r7 = r7.get(r5)
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 != 0) goto L22
            goto L3a
        L22:
            r7.getHitRect(r10)
            r9.set(r10)
            r9.union(r1)
            float r8 = r9.width()
            float r9 = r9.height()
            float r9 = r9 * r8
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 >= 0) goto L3a
            r6 = r7
            r4 = r9
        L3a:
            int r5 = r5 + 1
            goto Ld
        L3d:
            r4 = r3
        L3e:
            int r5 = r7.size()
            if (r4 >= r5) goto La2
            java.lang.Object r5 = r7.get(r4)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 != 0) goto L4d
            goto L9f
        L4d:
            if (r5 != r6) goto L51
            r8 = 1
            goto L52
        L51:
            r8 = r3
        L52:
            r5.setSelected(r8)
            r5.getHitRect(r10)
            r9.set(r10)
            android.graphics.Rect r8 = r0.f55311d0
            r5.getLineBounds(r3, r8)
            int r11 = r8.left
            float r11 = (float) r11
            int r8 = r8.top
            float r8 = (float) r8
            r9.inset(r11, r8)
            boolean r8 = android.graphics.RectF.intersects(r1, r9)
            if (r8 != 0) goto L71
            r11 = r2
            goto L95
        L71:
            android.graphics.RadialGradient r11 = new android.graphics.RadialGradient
            float r8 = r1.centerX()
            float r12 = r9.left
            float r12 = r8 - r12
            float r8 = r1.centerY()
            float r13 = r9.top
            float r13 = r8 - r13
            float r8 = r1.width()
            r14 = 1056964608(0x3f000000, float:0.5)
            float r14 = r14 * r8
            android.graphics.Shader$TileMode r17 = android.graphics.Shader.TileMode.CLAMP
            int[] r15 = r0.f55314g0
            float[] r8 = r0.f55315h0
            r16 = r8
            r11.<init>(r12, r13, r14, r15, r16, r17)
        L95:
            android.text.TextPaint r8 = r5.getPaint()
            r8.setShader(r11)
            r5.invalidate()
        L9f:
            int r4 = r4 + 1
            goto L3e
        La2:
            return
    }
}
