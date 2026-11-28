package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class B extends p433v5.p {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final java.lang.String[] f77234f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f77235e0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.animation.AnimatorListenerAdapter implements v5.p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f77236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f77237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.ViewGroup f77238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f77239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f77240e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f77241f;

        public a(android.view.View r2, int r3) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f77241f = r0
                r1.f77236a = r2
                r1.f77237b = r3
                android.view.ViewParent r2 = r2.getParent()
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                r1.f77238c = r2
                r2 = 1
                r1.f77239d = r2
                r1.h(r2)
                return
        }

        @Override // v5.p.d
        public final void a() {
                r1 = this;
                r0 = 0
                r1.h(r0)
                boolean r0 = r1.f77241f
                if (r0 != 0) goto L11
                v5.x$a r0 = p433v5.x.f77392a
                android.view.View r0 = r1.f77236a
                int r1 = r1.f77237b
                r0.setTransitionVisibility(r1)
            L11:
                return
        }

        @Override // v5.p.d
        public final void c(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void d() {
                r1 = this;
                r0 = 1
                r1.h(r0)
                boolean r0 = r1.f77241f
                if (r0 != 0) goto L10
                v5.x$a r0 = p433v5.x.f77392a
                android.view.View r1 = r1.f77236a
                r0 = 0
                r1.setTransitionVisibility(r0)
            L10:
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r1) {
                r0 = this;
                r1.y(r0)
                return
        }

        @Override // v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                return
        }

        public final void h(boolean r2) {
                r1 = this;
                boolean r0 = r1.f77239d
                if (r0 == 0) goto L11
                boolean r0 = r1.f77240e
                if (r0 == r2) goto L11
                android.view.ViewGroup r0 = r1.f77238c
                if (r0 == 0) goto L11
                r1.f77240e = r2
                r0.suppressLayout(r2)
            L11:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f77241f = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f77241f
                if (r2 != 0) goto L14
                v5.x$a r2 = p433v5.x.f77392a
                android.view.View r2 = r1.f77236a
                int r0 = r1.f77237b
                r2.setTransitionVisibility(r0)
                android.view.ViewGroup r2 = r1.f77238c
                if (r2 == 0) goto L14
                r2.invalidate()
            L14:
                r2 = 0
                r1.h(r2)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1, boolean r2) {
                r0 = this;
                if (r2 != 0) goto L1a
                boolean r1 = r0.f77241f
                if (r1 != 0) goto L16
                v5.x$a r1 = p433v5.x.f77392a
                android.view.View r1 = r0.f77236a
                int r2 = r0.f77237b
                r1.setTransitionVisibility(r2)
                android.view.ViewGroup r1 = r0.f77238c
                if (r1 == 0) goto L16
                r1.invalidate()
            L16:
                r1 = 0
                r0.h(r1)
            L1a:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1, boolean r2) {
                r0 = this;
                if (r2 == 0) goto L11
                v5.x$a r1 = p433v5.x.f77392a
                android.view.View r1 = r0.f77236a
                r2 = 0
                r1.setTransitionVisibility(r2)
                android.view.ViewGroup r0 = r0.f77238c
                if (r0 == 0) goto L11
                r0.invalidate()
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.animation.AnimatorListenerAdapter implements v5.p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ViewGroup f77242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.View f77243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.View f77244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f77245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p433v5.B f77246e;

        public b(p433v5.B r1, android.view.ViewGroup r2, android.view.View r3, android.view.View r4) {
                r0 = this;
                r0.f77246e = r1
                r0.<init>()
                r1 = 1
                r0.f77245d = r1
                r0.f77242a = r2
                r0.f77243b = r3
                r0.f77244c = r4
                return
        }

        @Override // v5.p.d
        public final void a() {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void c(p433v5.p r1) {
                r0 = this;
                boolean r1 = r0.f77245d
                if (r1 == 0) goto L7
                r0.h()
            L7:
                return
        }

        @Override // v5.p.d
        public final void d() {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r1) {
                r0 = this;
                r1.y(r0)
                return
        }

        @Override // v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                return
        }

        public final void h() {
                r3 = this;
                r0 = 2131364195(0x7f0a0963, float:1.834822E38)
                r1 = 0
                android.view.View r2 = r3.f77244c
                r2.setTag(r0, r1)
                android.view.ViewGroup r0 = r3.f77242a
                android.view.ViewGroupOverlay r0 = r0.getOverlay()
                android.view.View r1 = r3.f77243b
                r0.remove(r1)
                r0 = 0
                r3.f77245d = r0
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                r0.h()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1, boolean r2) {
                r0 = this;
                if (r2 != 0) goto L5
                r0.h()
            L5:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(android.animation.Animator r1) {
                r0 = this;
                android.view.ViewGroup r1 = r0.f77242a
                android.view.ViewGroupOverlay r1 = r1.getOverlay()
                android.view.View r0 = r0.f77243b
                r1.remove(r0)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(android.animation.Animator r2) {
                r1 = this;
                android.view.View r2 = r1.f77243b
                android.view.ViewParent r0 = r2.getParent()
                if (r0 != 0) goto Le
                android.view.ViewGroup r1 = r1.f77242a
                p468x2.E.a(r1, r2)
                return
            Le:
                v5.B r1 = r1.f77246e
                r1.cancel()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2, boolean r3) {
                r1 = this;
                if (r3 == 0) goto L14
                android.view.View r2 = r1.f77244c
                r3 = 2131364195(0x7f0a0963, float:1.834822E38)
                android.view.View r0 = r1.f77243b
                r2.setTag(r3, r0)
                android.view.ViewGroup r2 = r1.f77242a
                p468x2.E.a(r2, r0)
                r2 = 1
                r1.f77245d = r2
            L14:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f77248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77250d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.view.ViewGroup f77251e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.view.ViewGroup f77252f;
    }

    static {
            java.lang.String r0 = "android:visibility:visibility"
            java.lang.String r1 = "android:visibility:parent"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            p433v5.B.f77234f0 = r0
            return
    }

    public B() {
            r1 = this;
            r1.<init>()
            r0 = 3
            r1.f77235e0 = r0
            return
    }

    public static void K(p433v5.v r3) {
            android.view.View r0 = r3.f77386b
            int r0 = r0.getVisibility()
            java.util.HashMap r1 = r3.f77385a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "android:visibility:visibility"
            r1.put(r2, r0)
            android.view.View r3 = r3.f77386b
            android.view.ViewParent r0 = r3.getParent()
            java.lang.String r2 = "android:visibility:parent"
            r1.put(r2, r0)
            r0 = 2
            int[] r0 = new int[r0]
            r3.getLocationOnScreen(r0)
            java.lang.String r3 = "android:visibility:screenLocation"
            r1.put(r3, r0)
            return
    }

    public static v5.B.c M(p433v5.v r8, p433v5.v r9) {
            v5.B$c r0 = new v5.B$c
            r0.<init>()
            r1 = 0
            r0.f77247a = r1
            r0.f77248b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f77385a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f77249c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f77251e = r6
            goto L33
        L2f:
            r0.f77249c = r3
            r0.f77251e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f77385a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f77250d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f77252f = r2
            goto L56
        L52:
            r0.f77250d = r3
            r0.f77252f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f77249c
            int r9 = r0.f77250d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f77251e
            android.view.ViewGroup r4 = r0.f77252f
            if (r3 != r4) goto L68
            goto L9f
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f77248b = r1
            r0.f77247a = r2
            return r0
        L71:
            if (r9 != 0) goto L9f
            r0.f77248b = r2
            r0.f77247a = r2
            return r0
        L78:
            android.view.ViewGroup r8 = r0.f77252f
            if (r8 != 0) goto L81
            r0.f77248b = r1
            r0.f77247a = r2
            return r0
        L81:
            android.view.ViewGroup r8 = r0.f77251e
            if (r8 != 0) goto L9f
            r0.f77248b = r2
            r0.f77247a = r2
            return r0
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f77250d
            if (r8 != 0) goto L95
            r0.f77248b = r2
            r0.f77247a = r2
            return r0
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f77249c
            if (r8 != 0) goto L9f
            r0.f77248b = r1
            r0.f77247a = r2
        L9f:
            return r0
    }

    @Override // p433v5.p
    public final void e(p433v5.v r1) {
            r0 = this;
            K(r1)
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r25, p433v5.v r26, p433v5.v r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            v5.B$c r4 = M(r26, r27)
            boolean r5 = r4.f77247a
            if (r5 == 0) goto L19
            android.view.ViewGroup r5 = r4.f77251e
            if (r5 != 0) goto L1d
            android.view.ViewGroup r5 = r4.f77252f
            if (r5 == 0) goto L19
            goto L1d
        L19:
            r16 = 0
            goto L2b0
        L1d:
            boolean r5 = r4.f77248b
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            r10 = 1
            if (r5 == 0) goto L56
            int r1 = r0.f77235e0
            r1 = r1 & r10
            if (r1 != r10) goto L19
            if (r3 != 0) goto L2e
            goto L19
        L2e:
            android.view.View r1 = r3.f77386b
            if (r2 != 0) goto L49
            android.view.ViewParent r3 = r1.getParent()
            android.view.View r3 = (android.view.View) r3
            v5.v r4 = r0.o(r3, r9)
            v5.v r3 = r0.s(r3, r9)
            v5.B$c r3 = M(r4, r3)
            boolean r3 = r3.f77247a
            if (r3 == 0) goto L49
            goto L19
        L49:
            v5.f r0 = (p433v5.f) r0
            v5.x$a r3 = p433v5.x.f77392a
            float r2 = p433v5.f.O(r2, r7)
            android.animation.ObjectAnimator r0 = r0.N(r1, r2, r8)
            return r0
        L56:
            int r4 = r4.f77250d
            int r5 = r0.f77235e0
            r11 = 2
            r5 = r5 & r11
            if (r5 == r11) goto L5f
            goto L19
        L5f:
            if (r2 != 0) goto L62
            goto L19
        L62:
            if (r3 == 0) goto L67
            android.view.View r5 = r3.f77386b
            goto L68
        L67:
            r5 = 0
        L68:
            android.view.View r12 = r2.f77386b
            r13 = 2131364195(0x7f0a0963, float:1.834822E38)
            java.lang.Object r14 = r12.getTag(r13)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L81
            r22 = r4
            r17 = r9
            r9 = r10
            r18 = r9
            r6 = 0
            r16 = 0
            goto L1fc
        L81:
            if (r5 == 0) goto L98
            android.view.ViewParent r14 = r5.getParent()
            if (r14 != 0) goto L8a
            goto L98
        L8a:
            r14 = 4
            if (r4 != r14) goto L8e
            goto L90
        L8e:
            if (r12 != r5) goto L94
        L90:
            r14 = r5
            r15 = r9
            r5 = 0
            goto L9c
        L94:
            r15 = r10
            r5 = 0
        L96:
            r14 = 0
            goto L9c
        L98:
            if (r5 == 0) goto L94
            r15 = r9
            goto L96
        L9c:
            if (r15 == 0) goto L1f0
            android.view.ViewParent r15 = r12.getParent()
            if (r15 != 0) goto Lb0
            r22 = r4
            r17 = r9
            r18 = r10
            r6 = r14
            r16 = 0
            r14 = r12
            goto L1fc
        Lb0:
            android.view.ViewParent r15 = r12.getParent()
            boolean r15 = r15 instanceof android.view.View
            if (r15 == 0) goto L1f0
            android.view.ViewParent r15 = r12.getParent()
            android.view.View r15 = (android.view.View) r15
            r16 = 0
            v5.v r6 = r0.s(r15, r10)
            r17 = r9
            v5.v r9 = r0.o(r15, r10)
            v5.B$c r6 = M(r6, r9)
            boolean r6 = r6.f77247a
            if (r6 != 0) goto L1d9
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            int r6 = r15.getScrollX()
            int r6 = -r6
            float r6 = (float) r6
            int r9 = r15.getScrollY()
            int r9 = -r9
            float r9 = (float) r9
            r5.setTranslate(r6, r9)
            v5.x$a r6 = p433v5.x.f77392a
            r12.transformMatrixToGlobal(r5)
            r1.transformMatrixToLocal(r5)
            android.graphics.RectF r6 = new android.graphics.RectF
            int r9 = r12.getWidth()
            float r9 = (float) r9
            int r15 = r12.getHeight()
            float r15 = (float) r15
            r6.<init>(r7, r7, r9, r15)
            r5.mapRect(r6)
            float r9 = r6.left
            int r9 = java.lang.Math.round(r9)
            float r15 = r6.top
            int r15 = java.lang.Math.round(r15)
            r18 = r10
            float r10 = r6.right
            int r10 = java.lang.Math.round(r10)
            float r13 = r6.bottom
            int r13 = java.lang.Math.round(r13)
            android.widget.ImageView r7 = new android.widget.ImageView
            android.content.Context r11 = r12.getContext()
            r7.<init>(r11)
            android.widget.ImageView$ScaleType r11 = android.widget.ImageView.ScaleType.CENTER_CROP
            r7.setScaleType(r11)
            boolean r11 = r12.isAttachedToWindow()
            boolean r19 = r1.isAttachedToWindow()
            if (r11 != 0) goto L152
            if (r19 != 0) goto L13c
            r22 = r4
            r21 = r14
            r0 = r16
            goto L1ba
        L13c:
            android.view.ViewParent r19 = r12.getParent()
            r8 = r19
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r19 = r8.indexOfChild(r12)
            p468x2.E.a(r1, r12)
            r23 = r19
            r19 = r11
            r11 = r23
            goto L158
        L152:
            r19 = r11
            r8 = r16
            r11 = r17
        L158:
            float r20 = r6.width()
            r21 = r14
            int r14 = java.lang.Math.round(r20)
            float r20 = r6.height()
            r22 = r4
            int r4 = java.lang.Math.round(r20)
            if (r14 <= 0) goto L1ac
            if (r4 <= 0) goto L1ac
            int r0 = r14 * r4
            float r0 = (float) r0
            r20 = 1233125376(0x49800000, float:1048576.0)
            float r0 = r20 / r0
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.min(r3, r0)
            float r3 = (float) r14
            float r3 = r3 * r0
            int r3 = java.lang.Math.round(r3)
            float r4 = (float) r4
            float r4 = r4 * r0
            int r4 = java.lang.Math.round(r4)
            float r14 = r6.left
            float r14 = -r14
            float r6 = r6.top
            float r6 = -r6
            r5.postTranslate(r14, r6)
            r5.postScale(r0, r0)
            android.graphics.Picture r0 = new android.graphics.Picture
            r0.<init>()
            android.graphics.Canvas r3 = r0.beginRecording(r3, r4)
            r3.concat(r5)
            r12.draw(r3)
            r0.endRecording()
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0)
            goto L1ae
        L1ac:
            r0 = r16
        L1ae:
            if (r19 != 0) goto L1ba
            android.view.ViewGroupOverlay r3 = r1.getOverlay()
            r3.remove(r12)
            r8.addView(r12, r11)
        L1ba:
            if (r0 == 0) goto L1bf
            r7.setImageBitmap(r0)
        L1bf:
            int r0 = r10 - r9
            r3 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            int r4 = r13 - r15
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r3)
            r7.measure(r0, r3)
            r7.layout(r9, r15, r10, r13)
            r14 = r7
        L1d4:
            r9 = r17
            r6 = r21
            goto L1fc
        L1d9:
            r22 = r4
            r18 = r10
            r21 = r14
            int r0 = r15.getId()
            android.view.ViewParent r3 = r15.getParent()
            if (r3 != 0) goto L1fa
            r3 = -1
            if (r0 == r3) goto L1fa
            r1.findViewById(r0)
            goto L1fa
        L1f0:
            r22 = r4
            r17 = r9
            r18 = r10
            r21 = r14
            r16 = 0
        L1fa:
            r14 = r5
            goto L1d4
        L1fc:
            if (r14 == 0) goto L270
            if (r9 != 0) goto L22d
            java.util.HashMap r0 = r2.f77385a
            java.lang.String r3 = "android:visibility:screenLocation"
            java.lang.Object r0 = r0.get(r3)
            int[] r0 = (int[]) r0
            r3 = r0[r17]
            r0 = r0[r18]
            r4 = 2
            int[] r4 = new int[r4]
            r1.getLocationOnScreen(r4)
            r5 = r4[r17]
            int r3 = r3 - r5
            int r5 = r14.getLeft()
            int r3 = r3 - r5
            r14.offsetLeftAndRight(r3)
            r3 = r4[r18]
            int r0 = r0 - r3
            int r3 = r14.getTop()
            int r0 = r0 - r3
            r14.offsetTopAndBottom(r0)
            p468x2.E.a(r1, r14)
        L22d:
            r0 = r24
            v5.f r0 = (p433v5.f) r0
            v5.x$a r3 = p433v5.x.f77392a
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = p433v5.f.O(r2, r3)
            r4 = 0
            android.animation.ObjectAnimator r0 = r0.N(r14, r2, r4)
            if (r0 != 0) goto L249
            r4 = r27
            float r2 = p433v5.f.O(r4, r3)
            r14.setTransitionAlpha(r2)
        L249:
            if (r9 != 0) goto L26f
            if (r0 != 0) goto L255
            android.view.ViewGroupOverlay r1 = r1.getOverlay()
            r1.remove(r14)
            return r0
        L255:
            r2 = 2131364195(0x7f0a0963, float:1.834822E38)
            r12.setTag(r2, r14)
            v5.B$b r2 = new v5.B$b
            r3 = r24
            r2.<init>(r3, r1, r14, r12)
            r0.addListener(r2)
            r0.addPauseListener(r2)
            v5.p r1 = r3.p()
            r1.a(r2)
        L26f:
            return r0
        L270:
            r3 = r24
            r4 = r27
            if (r6 == 0) goto L2b0
            int r0 = r6.getVisibility()
            v5.x$a r1 = p433v5.x.f77392a
            r1 = r17
            r6.setTransitionVisibility(r1)
            r1 = r3
            v5.f r1 = (p433v5.f) r1
            r5 = 1065353216(0x3f800000, float:1.0)
            float r2 = p433v5.f.O(r2, r5)
            r7 = 0
            android.animation.ObjectAnimator r1 = r1.N(r6, r2, r7)
            if (r1 != 0) goto L298
            float r2 = p433v5.f.O(r4, r5)
            r6.setTransitionAlpha(r2)
        L298:
            if (r1 == 0) goto L2ac
            v5.B$a r0 = new v5.B$a
            r2 = r22
            r0.<init>(r6, r2)
            r1.addListener(r0)
            v5.p r2 = r3.p()
            r2.a(r0)
            return r1
        L2ac:
            r6.setTransitionVisibility(r0)
            return r1
        L2b0:
            return r16
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p433v5.B.f77234f0
            return r0
    }

    @Override // p433v5.p
    public final boolean t(p433v5.v r3, p433v5.v r4) {
            r2 = this;
            if (r3 != 0) goto L5
            if (r4 != 0) goto L5
            goto L2c
        L5:
            if (r3 == 0) goto L1a
            if (r4 == 0) goto L1a
            java.util.HashMap r2 = r4.f77385a
            java.lang.String r0 = "android:visibility:visibility"
            boolean r2 = r2.containsKey(r0)
            java.util.HashMap r1 = r3.f77385a
            boolean r0 = r1.containsKey(r0)
            if (r2 == r0) goto L1a
            goto L2c
        L1a:
            v5.B$c r2 = M(r3, r4)
            boolean r3 = r2.f77247a
            if (r3 == 0) goto L2c
            int r3 = r2.f77249c
            if (r3 == 0) goto L2a
            int r2 = r2.f77250d
            if (r2 != 0) goto L2c
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }
}
