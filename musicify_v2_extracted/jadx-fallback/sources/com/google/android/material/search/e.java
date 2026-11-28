package com.google.android.material.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.search.SearchView f54981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f54982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.internal.ClippableRoundedCornerLayout f54983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.widget.FrameLayout f54984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.widget.FrameLayout f54985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.appbar.MaterialToolbar f54986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.appcompat.widget.Toolbar f54987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.widget.TextView f54988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.widget.EditText f54989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.widget.ImageButton f54990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.view.View f54991k;
    public final com.google.android.material.internal.TouchObserverFrameLayout l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p404tf.h f54992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.animation.AnimatorSet f54993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.material.search.SearchBar f54994o;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f54995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.search.e f54996b;

        public a(com.google.android.material.search.e r1, boolean r2) {
                r0 = this;
                r0.f54996b = r1
                r0.f54995a = r2
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f54995a
                r0 = 0
                if (r2 == 0) goto L8
                r2 = 1065353216(0x3f800000, float:1.0)
                goto L9
            L8:
                r2 = r0
            L9:
                com.google.android.material.search.e r1 = r1.f54996b
                com.google.android.material.search.e.a(r1, r2)
                r2 = 0
                com.google.android.material.internal.ClippableRoundedCornerLayout r1 = r1.f54983c
                r1.f54892a = r2
                r1.f54893b = r0
                r1.invalidate()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                boolean r1 = r0.f54995a
                if (r1 == 0) goto L6
                r1 = 0
                goto L8
            L6:
                r1 = 1065353216(0x3f800000, float:1.0)
            L8:
                com.google.android.material.search.e r0 = r0.f54996b
                com.google.android.material.search.e.a(r0, r1)
                return
        }
    }

    public e(com.google.android.material.search.SearchView r3) {
            r2 = this;
            r2.<init>()
            r2.f54981a = r3
            android.view.View r0 = r3.f54955a
            r2.f54982b = r0
            com.google.android.material.internal.ClippableRoundedCornerLayout r0 = r3.f54957b
            r2.f54983c = r0
            android.widget.FrameLayout r1 = r3.f54963e
            r2.f54984d = r1
            android.widget.FrameLayout r1 = r3.f54965f
            r2.f54985e = r1
            com.google.android.material.appbar.MaterialToolbar r1 = r3.f54967g
            r2.f54986f = r1
            androidx.appcompat.widget.Toolbar r1 = r3.f54969h
            r2.f54987g = r1
            android.widget.TextView r1 = r3.f54971j
            r2.f54988h = r1
            android.widget.EditText r1 = r3.f54972k
            r2.f54989i = r1
            android.widget.ImageButton r1 = r3.l
            r2.f54990j = r1
            android.view.View r1 = r3.f54973x
            r2.f54991k = r1
            com.google.android.material.internal.TouchObserverFrameLayout r3 = r3.f54974y
            r2.l = r3
            tf.h r3 = new tf.h
            r3.<init>(r0)
            r2.f54992m = r3
            return
    }

    public static void a(com.google.android.material.search.e r1, float r2) {
            android.widget.ImageButton r0 = r1.f54990j
            r0.setAlpha(r2)
            android.view.View r0 = r1.f54991k
            r0.setAlpha(r2)
            com.google.android.material.internal.TouchObserverFrameLayout r0 = r1.l
            r0.setAlpha(r2)
            com.google.android.material.search.SearchView r0 = r1.f54981a
            boolean r0 = r0.f54958b0
            if (r0 == 0) goto L20
            com.google.android.material.appbar.MaterialToolbar r1 = r1.f54986f
            androidx.appcompat.widget.ActionMenuView r1 = p365rf.y.a(r1)
            if (r1 == 0) goto L20
            r1.setAlpha(r2)
        L20:
            return
    }

    public final void b(android.animation.AnimatorSet r7) {
            r6 = this;
            r0 = 0
            r1 = 1
            r2 = 2
            com.google.android.material.appbar.MaterialToolbar r3 = r6.f54986f
            android.widget.ImageButton r3 = p365rf.y.b(r3)
            if (r3 != 0) goto Lc
            goto L6d
        Lc:
            android.graphics.drawable.Drawable r3 = r3.getDrawable()
            android.graphics.drawable.Drawable r3 = p292o2.a.b(r3)
            com.google.android.material.search.SearchView r6 = r6.f54981a
            boolean r6 = r6.f54956a0
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L5a
            boolean r6 = r3 instanceof p250m.b
            if (r6 == 0) goto L3b
            r6 = r3
            m.b r6 = (p250m.b) r6
            float[] r4 = new float[r2]
            r4 = {x006e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            zf.h r5 = new zf.h
            r5.<init>(r6)
            r4.addUpdateListener(r5)
            android.animation.Animator[] r6 = new android.animation.Animator[r1]
            r6[r0] = r4
            r7.playTogether(r6)
        L3b:
            boolean r6 = r3 instanceof p365rf.e
            if (r6 == 0) goto L6d
            rf.e r3 = (p365rf.e) r3
            float[] r6 = new float[r2]
            r6 = {x0076: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofFloat(r6)
            zf.i r2 = new zf.i
            r2.<init>(r3)
            r6.addUpdateListener(r2)
            android.animation.Animator[] r1 = new android.animation.Animator[r1]
            r1[r0] = r6
            r7.playTogether(r1)
            return
        L5a:
            boolean r6 = r3 instanceof p250m.b
            if (r6 == 0) goto L64
            r6 = r3
            m.b r6 = (p250m.b) r6
            r6.setProgress(r4)
        L64:
            boolean r6 = r3 instanceof p365rf.e
            if (r6 == 0) goto L6d
            rf.e r3 = (p365rf.e) r3
            r3.a(r4)
        L6d:
            return
    }

    public final android.animation.AnimatorSet c(boolean r12) {
            r11 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            com.google.android.material.appbar.MaterialToolbar r4 = r11.f54986f
            android.widget.ImageButton r5 = p365rf.y.b(r4)
            r6 = 0
            if (r5 != 0) goto L12
            goto L55
        L12:
            int r7 = r11.f(r5)
            float r7 = (float) r7
            float[] r8 = new float[r0]
            r8[r2] = r7
            r8[r1] = r6
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r8)
            android.view.View[] r8 = new android.view.View[r1]
            r8[r2] = r5
            rf.j r9 = new rf.j
            J4.w1 r10 = new J4.w1
            r10.<init>()
            r9.<init>(r10, r8)
            r7.addUpdateListener(r9)
            int r8 = r11.g()
            float r8 = (float) r8
            float[] r9 = new float[r0]
            r9[r2] = r8
            r9[r1] = r6
            android.animation.ValueAnimator r8 = android.animation.ValueAnimator.ofFloat(r9)
            android.view.View[] r9 = new android.view.View[r1]
            r9[r2] = r5
            rf.j r5 = p365rf.j.a(r9)
            r8.addUpdateListener(r5)
            android.animation.Animator[] r5 = new android.animation.Animator[r0]
            r5[r2] = r7
            r5[r1] = r8
            r3.playTogether(r5)
        L55:
            androidx.appcompat.widget.ActionMenuView r4 = p365rf.y.a(r4)
            if (r4 != 0) goto L5c
            goto L9f
        L5c:
            int r5 = r11.e(r4)
            float r5 = (float) r5
            float[] r7 = new float[r0]
            r7[r2] = r5
            r7[r1] = r6
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofFloat(r7)
            android.view.View[] r7 = new android.view.View[r1]
            r7[r2] = r4
            rf.j r8 = new rf.j
            J4.w1 r9 = new J4.w1
            r9.<init>()
            r8.<init>(r9, r7)
            r5.addUpdateListener(r8)
            int r11 = r11.g()
            float r11 = (float) r11
            float[] r7 = new float[r0]
            r7[r2] = r11
            r7[r1] = r6
            android.animation.ValueAnimator r11 = android.animation.ValueAnimator.ofFloat(r7)
            android.view.View[] r6 = new android.view.View[r1]
            r6[r2] = r4
            rf.j r4 = p365rf.j.a(r6)
            r11.addUpdateListener(r4)
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r2] = r5
            r0[r1] = r11
            r3.playTogether(r0)
        L9f:
            if (r12 == 0) goto La4
            r0 = 300(0x12c, double:1.48E-321)
            goto La6
        La4:
            r0 = 250(0xfa, double:1.235E-321)
        La6:
            r3.setDuration(r0)
            o3.b r11 = Xe.b.f26356b
            android.animation.TimeInterpolator r11 = p365rf.q.a(r12, r11)
            r3.setInterpolator(r11)
            return r3
    }

    public final android.animation.AnimatorSet d(boolean r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            r3 = 11
            r4 = 1
            r5 = 0
            r6 = 2
            android.animation.AnimatorSet r7 = new android.animation.AnimatorSet
            r7.<init>()
            android.animation.AnimatorSet r8 = r0.f54993n
            if (r8 == 0) goto L13
            goto L3b
        L13:
            android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
            r8.<init>()
            r0.b(r8)
            if (r1 == 0) goto L20
            r13 = 300(0x12c, double:1.48E-321)
            goto L22
        L20:
            r13 = 250(0xfa, double:1.235E-321)
        L22:
            r8.setDuration(r13)
            o3.b r13 = Xe.b.f26356b
            android.animation.TimeInterpolator r13 = p365rf.q.a(r1, r13)
            r8.setInterpolator(r13)
            android.animation.AnimatorSet r13 = r23.c(r24)
            android.animation.Animator[] r14 = new android.animation.Animator[r6]
            r14[r5] = r8
            r14[r4] = r13
            r7.playTogether(r14)
        L3b:
            if (r1 == 0) goto L40
            android.view.animation.LinearInterpolator r8 = Xe.b.f26355a
            goto L42
        L40:
            o3.b r8 = Xe.b.f26356b
        L42:
            float[] r14 = new float[r6]
            r14 = {x024e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r14 = android.animation.ValueAnimator.ofFloat(r14)
            if (r1 == 0) goto L50
            r9 = 300(0x12c, double:1.48E-321)
            goto L52
        L50:
            r9 = 250(0xfa, double:1.235E-321)
        L52:
            r14.setDuration(r9)
            android.animation.TimeInterpolator r8 = p365rf.q.a(r1, r8)
            r14.setInterpolator(r8)
            android.view.View r8 = r0.f54982b
            android.view.View[] r8 = new android.view.View[]{r8}
            rf.j r9 = new rf.j
            H.a r10 = new H.a
            r10.<init>(r3)
            r9.<init>(r10, r8)
            r14.addUpdateListener(r9)
            tf.h r8 = r0.f54992m
            android.graphics.Rect r9 = r8.f76270j
            android.graphics.Rect r10 = r8.f76271k
            com.google.android.material.search.SearchView r11 = r0.f54981a
            if (r9 == 0) goto L7e
            r16 = r5
            r17 = 0
            goto L97
        L7e:
            android.graphics.Rect r9 = new android.graphics.Rect
            int r12 = r11.getLeft()
            r17 = 0
            int r13 = r11.getTop()
            int r15 = r11.getRight()
            r16 = r5
            int r5 = r11.getBottom()
            r9.<init>(r12, r13, r15, r5)
        L97:
            com.google.android.material.internal.ClippableRoundedCornerLayout r5 = r0.f54983c
            if (r10 == 0) goto L9c
            goto La2
        L9c:
            com.google.android.material.search.SearchBar r10 = r0.f54994o
            android.graphics.Rect r10 = p365rf.A.a(r5, r10)
        La2:
            android.graphics.Rect r12 = new android.graphics.Rect
            r12.<init>(r10)
            com.google.android.material.search.SearchBar r13 = r0.f54994o
            float r13 = r13.getCornerSize()
            float r5 = r5.getCornerRadius()
            int r8 = r8.b()
            float r8 = (float) r8
            float r5 = java.lang.Math.max(r5, r8)
            rf.p r8 = new rf.p
            r8.<init>(r12)
            java.lang.Object[] r9 = new java.lang.Object[]{r10, r9}
            android.animation.ValueAnimator r8 = android.animation.ValueAnimator.ofObject(r8, r9)
            zf.g r9 = new zf.g
            r9.<init>(r0, r13, r5, r12)
            r8.addUpdateListener(r9)
            if (r1 == 0) goto Ld4
            r9 = 300(0x12c, double:1.48E-321)
            goto Ld6
        Ld4:
            r9 = 250(0xfa, double:1.235E-321)
        Ld6:
            r8.setDuration(r9)
            o3.b r5 = Xe.b.f26356b
            android.animation.TimeInterpolator r9 = p365rf.q.a(r1, r5)
            r8.setInterpolator(r9)
            float[] r9 = new float[r6]
            r9 = {x0256: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r9 = android.animation.ValueAnimator.ofFloat(r9)
            if (r1 == 0) goto Lf0
            r12 = 50
            goto Lf2
        Lf0:
            r12 = 42
        Lf2:
            r9.setDuration(r12)
            if (r1 == 0) goto Lfa
            r12 = 250(0xfa, double:1.235E-321)
            goto Lfc
        Lfa:
            r12 = 0
        Lfc:
            r9.setStartDelay(r12)
            android.view.animation.LinearInterpolator r10 = Xe.b.f26355a
            android.animation.TimeInterpolator r12 = p365rf.q.a(r1, r10)
            r9.setInterpolator(r12)
            android.widget.ImageButton r12 = r0.f54990j
            android.view.View[] r13 = new android.view.View[r4]
            r13[r16] = r12
            rf.j r12 = new rf.j
            H.a r15 = new H.a
            r15.<init>(r3)
            r12.<init>(r15, r13)
            r9.addUpdateListener(r12)
            android.animation.AnimatorSet r12 = new android.animation.AnimatorSet
            r12.<init>()
            float[] r13 = new float[r6]
            r13 = {x025e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r13 = android.animation.ValueAnimator.ofFloat(r13)
            if (r1 == 0) goto L133
            r20 = 150(0x96, double:7.4E-322)
        L12d:
            r15 = r4
            r22 = r5
            r4 = r20
            goto L136
        L133:
            r20 = 83
            goto L12d
        L136:
            r13.setDuration(r4)
            if (r1 == 0) goto L13e
            r4 = 75
            goto L140
        L13e:
            r4 = 0
        L140:
            r13.setStartDelay(r4)
            android.animation.TimeInterpolator r4 = p365rf.q.a(r1, r10)
            r13.setInterpolator(r4)
            android.view.View r4 = r0.f54991k
            com.google.android.material.internal.TouchObserverFrameLayout r5 = r0.l
            android.view.View[] r10 = new android.view.View[r6]
            r10[r16] = r4
            r10[r15] = r5
            r18 = r15
            rf.j r15 = new rf.j
            H.a r2 = new H.a
            r2.<init>(r3)
            r15.<init>(r2, r10)
            r13.addUpdateListener(r15)
            int r2 = r5.getHeight()
            float r2 = (float) r2
            r3 = 1028443344(0x3d4cccd0, float:0.050000012)
            float r2 = r2 * r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float[] r3 = new float[r6]
            r3[r16] = r2
            r3[r18] = r17
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r3)
            r10 = r7
            if (r1 == 0) goto L17f
            r6 = 300(0x12c, double:1.48E-321)
            goto L181
        L17f:
            r6 = 250(0xfa, double:1.235E-321)
        L181:
            r2.setDuration(r6)
            r6 = r22
            android.animation.TimeInterpolator r7 = p365rf.q.a(r1, r6)
            r2.setInterpolator(r7)
            android.view.View[] r4 = new android.view.View[]{r4}
            rf.j r4 = p365rf.j.a(r4)
            r2.addUpdateListener(r4)
            r3 = 2
            float[] r4 = new float[r3]
            r4 = {x0266: FILL_ARRAY_DATA , data: [1064514355, 1065353216} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            r7 = r2
            if (r1 == 0) goto L1a8
            r2 = 300(0x12c, double:1.48E-321)
            goto L1aa
        L1a8:
            r2 = 250(0xfa, double:1.235E-321)
        L1aa:
            r4.setDuration(r2)
            android.animation.TimeInterpolator r2 = p365rf.q.a(r1, r6)
            r4.setInterpolator(r2)
            r15 = r18
            android.view.View[] r2 = new android.view.View[r15]
            r2[r16] = r5
            rf.j r3 = new rf.j
            C3.J r5 = new C3.J
            r5.<init>()
            r3.<init>(r5, r2)
            r4.addUpdateListener(r3)
            r2 = 3
            android.animation.Animator[] r3 = new android.animation.Animator[r2]
            r3[r16] = r13
            r15 = 1
            r3[r15] = r7
            r2 = 2
            r3[r2] = r4
            r12.playTogether(r3)
            android.widget.FrameLayout r3 = r0.f54984d
            r4 = r16
            android.animation.AnimatorSet r5 = r0.i(r1, r4, r3)
            androidx.appcompat.widget.Toolbar r7 = r0.f54987g
            android.animation.AnimatorSet r13 = r0.i(r1, r4, r7)
            float[] r4 = new float[r2]
            r4 = {x026e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r4)
            if (r1 == 0) goto L1f1
            r3 = 300(0x12c, double:1.48E-321)
            goto L1f3
        L1f1:
            r3 = 250(0xfa, double:1.235E-321)
        L1f3:
            r2.setDuration(r3)
            android.animation.TimeInterpolator r3 = p365rf.q.a(r1, r6)
            r2.setInterpolator(r3)
            boolean r3 = r11.f54958b0
            if (r3 == 0) goto L213
            androidx.appcompat.widget.ActionMenuView r3 = p365rf.y.a(r7)
            com.google.android.material.appbar.MaterialToolbar r4 = r0.f54986f
            androidx.appcompat.widget.ActionMenuView r4 = p365rf.y.a(r4)
            rf.f r6 = new rf.f
            r6.<init>(r3, r4)
            r2.addUpdateListener(r6)
        L213:
            android.widget.EditText r3 = r0.f54989i
            r15 = 1
            android.animation.AnimatorSet r3 = r0.i(r1, r15, r3)
            android.widget.TextView r4 = r0.f54988h
            android.animation.AnimatorSet r4 = r0.i(r1, r15, r4)
            r6 = 9
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r16 = 0
            r6[r16] = r14
            r6[r15] = r8
            r17 = 2
            r6[r17] = r9
            r19 = 3
            r6[r19] = r12
            r7 = 4
            r6[r7] = r5
            r5 = 5
            r6[r5] = r13
            r5 = 6
            r6[r5] = r2
            r2 = 7
            r6[r2] = r3
            r2 = 8
            r6[r2] = r4
            r10.playTogether(r6)
            com.google.android.material.search.e$a r2 = new com.google.android.material.search.e$a
            r2.<init>(r0, r1)
            r10.addListener(r2)
            return r10
    }

    public final int e(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginEnd()
            com.google.android.material.search.SearchBar r0 = r1.f54994o
            boolean r0 = p365rf.A.d(r0)
            if (r0 == 0) goto L1a
            com.google.android.material.search.SearchBar r1 = r1.f54994o
            int r1 = r1.getLeft()
            int r1 = r1 - r2
            return r1
        L1a:
            com.google.android.material.search.SearchBar r0 = r1.f54994o
            int r0 = r0.getRight()
            com.google.android.material.search.SearchView r1 = r1.f54981a
            int r1 = r1.getWidth()
            int r0 = r0 - r1
            int r0 = r0 + r2
            return r0
    }

    public final int f(android.view.View r3) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r3 = r3.getMarginStart()
            com.google.android.material.search.SearchBar r0 = r2.f54994o
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r0 = r0.getPaddingStart()
            com.google.android.material.search.SearchBar r1 = r2.f54994o
            boolean r1 = p365rf.A.d(r1)
            if (r1 == 0) goto L2a
            com.google.android.material.search.SearchBar r1 = r2.f54994o
            int r1 = r1.getWidth()
            com.google.android.material.search.SearchBar r2 = r2.f54994o
            int r2 = r2.getRight()
            int r1 = r1 - r2
            int r1 = r1 + r3
            int r1 = r1 - r0
            return r1
        L2a:
            com.google.android.material.search.SearchBar r2 = r2.f54994o
            int r2 = r2.getLeft()
            int r2 = r2 - r3
            int r2 = r2 + r0
            return r2
    }

    public final int g() {
            r2 = this;
            android.widget.FrameLayout r0 = r2.f54985e
            int r1 = r0.getTop()
            int r0 = r0.getBottom()
            int r0 = r0 + r1
            int r0 = r0 / 2
            com.google.android.material.search.SearchBar r1 = r2.f54994o
            int r1 = r1.getTop()
            com.google.android.material.search.SearchBar r2 = r2.f54994o
            int r2 = r2.getBottom()
            int r2 = r2 + r1
            int r2 = r2 / 2
            int r2 = r2 - r0
            return r2
    }

    public final android.animation.AnimatorSet h(boolean r7) {
            r6 = this;
            r0 = 1
            r1 = 0
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            com.google.android.material.internal.ClippableRoundedCornerLayout r3 = r6.f54983c
            int r4 = r3.getHeight()
            float r4 = (float) r4
            r5 = 2
            float[] r5 = new float[r5]
            r5[r1] = r4
            r4 = 0
            r5[r0] = r4
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r5)
            android.view.View[] r5 = new android.view.View[r0]
            r5[r1] = r3
            rf.j r3 = p365rf.j.a(r5)
            r4.addUpdateListener(r3)
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r1] = r4
            r2.playTogether(r0)
            r6.b(r2)
            o3.b r6 = Xe.b.f26356b
            android.animation.TimeInterpolator r6 = p365rf.q.a(r7, r6)
            r2.setInterpolator(r6)
            if (r7 == 0) goto L3d
            r6 = 350(0x15e, double:1.73E-321)
            goto L3f
        L3d:
            r6 = 300(0x12c, double:1.48E-321)
        L3f:
            r2.setDuration(r6)
            return r2
    }

    public final android.animation.AnimatorSet i(boolean r8, boolean r9, android.view.View r10) {
            r7 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            if (r9 == 0) goto La
            int r9 = r7.f(r10)
            goto Le
        La:
            int r9 = r7.e(r10)
        Le:
            float r9 = (float) r9
            r3 = 0
            float[] r4 = new float[r2]
            r4[r1] = r9
            r4[r0] = r3
            android.animation.ValueAnimator r9 = android.animation.ValueAnimator.ofFloat(r4)
            android.view.View[] r4 = new android.view.View[]{r10}
            rf.j r5 = new rf.j
            J4.w1 r6 = new J4.w1
            r6.<init>()
            r5.<init>(r6, r4)
            r9.addUpdateListener(r5)
            int r7 = r7.g()
            float r7 = (float) r7
            float[] r4 = new float[r2]
            r4[r1] = r7
            r4[r0] = r3
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r4)
            android.view.View[] r10 = new android.view.View[]{r10}
            rf.j r10 = p365rf.j.a(r10)
            r7.addUpdateListener(r10)
            android.animation.AnimatorSet r10 = new android.animation.AnimatorSet
            r10.<init>()
            android.animation.Animator[] r2 = new android.animation.Animator[r2]
            r2[r1] = r9
            r2[r0] = r7
            r10.playTogether(r2)
            if (r8 == 0) goto L58
            r0 = 300(0x12c, double:1.48E-321)
            goto L5a
        L58:
            r0 = 250(0xfa, double:1.235E-321)
        L5a:
            r10.setDuration(r0)
            o3.b r7 = Xe.b.f26356b
            android.animation.TimeInterpolator r7 = p365rf.q.a(r8, r7)
            r10.setInterpolator(r7)
            return r10
    }

    public final android.animation.AnimatorSet j() {
            r3 = this;
            com.google.android.material.search.SearchBar r0 = r3.f54994o
            com.google.android.material.search.SearchView r1 = r3.f54981a
            r2 = 0
            if (r0 == 0) goto L20
            boolean r0 = r1.g()
            if (r0 == 0) goto L10
            r1.f()
        L10:
            android.animation.AnimatorSet r0 = r3.d(r2)
            com.google.android.material.search.b r1 = new com.google.android.material.search.b
            r1.<init>(r3)
            r0.addListener(r1)
            r0.start()
            return r0
        L20:
            boolean r0 = r1.g()
            if (r0 == 0) goto L29
            r1.f()
        L29:
            android.animation.AnimatorSet r0 = r3.h(r2)
            com.google.android.material.search.d r1 = new com.google.android.material.search.d
            r1.<init>(r3)
            r0.addListener(r1)
            r0.start()
            return r0
    }
}
