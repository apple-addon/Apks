package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p433v5.p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final java.lang.String[] f77270e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.graphics.Rect f77271f0 = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.animation.AnimatorListenerAdapter implements v5.p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Rect f77272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Rect f77273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.View f77274c;

        public a(android.view.View r1, android.graphics.Rect r2, android.graphics.Rect r3) {
                r0 = this;
                r0.<init>()
                r0.f77274c = r1
                r0.f77272a = r2
                r0.f77273b = r3
                return
        }

        @Override // v5.p.d
        public final void a() {
                r3 = this;
                android.view.View r0 = r3.f77274c
                android.graphics.Rect r1 = r0.getClipBounds()
                if (r1 != 0) goto La
                android.graphics.Rect r1 = p433v5.d.f77271f0
            La:
                r2 = 2131364633(0x7f0a0b19, float:1.8349109E38)
                r0.setTag(r2, r1)
                android.graphics.Rect r3 = r3.f77273b
                r0.setClipBounds(r3)
                return
        }

        @Override // v5.p.d
        public final void c(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void d() {
                r2 = this;
                android.view.View r2 = r2.f77274c
                r0 = 2131364633(0x7f0a0b19, float:1.8349109E38)
                java.lang.Object r1 = r2.getTag(r0)
                android.graphics.Rect r1 = (android.graphics.Rect) r1
                r2.setClipBounds(r1)
                r1 = 0
                r2.setTag(r0, r1)
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                r0 = 0
                r1.onAnimationEnd(r2, r0)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1, boolean r2) {
                r0 = this;
                android.view.View r1 = r0.f77274c
                if (r2 != 0) goto La
                android.graphics.Rect r0 = r0.f77273b
                r1.setClipBounds(r0)
                return
            La:
                android.graphics.Rect r0 = r0.f77272a
                r1.setClipBounds(r0)
                return
        }
    }

    static {
            java.lang.String r0 = "android:clipBounds:clip"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            p433v5.d.f77270e0 = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            p433v5.d.f77271f0 = r0
            return
    }

    public static void K(p433v5.v r3, boolean r4) {
            android.view.View r0 = r3.f77386b
            int r1 = r0.getVisibility()
            r2 = 8
            if (r1 != r2) goto Lb
            goto L41
        Lb:
            r1 = 0
            if (r4 == 0) goto L18
            r4 = 2131364633(0x7f0a0b19, float:1.8349109E38)
            java.lang.Object r4 = r0.getTag(r4)
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            goto L19
        L18:
            r4 = r1
        L19:
            if (r4 != 0) goto L1f
            android.graphics.Rect r4 = r0.getClipBounds()
        L1f:
            android.graphics.Rect r2 = p433v5.d.f77271f0
            if (r4 != r2) goto L24
            goto L25
        L24:
            r1 = r4
        L25:
            java.util.HashMap r3 = r3.f77385a
            java.lang.String r4 = "android:clipBounds:clip"
            r3.put(r4, r1)
            if (r1 != 0) goto L41
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            r2 = 0
            r4.<init>(r2, r2, r1, r0)
            java.lang.String r0 = "android:clipBounds:bounds"
            r3.put(r0, r4)
        L41:
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r1) {
            r0 = this;
            r0 = 0
            K(r1, r0)
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r1) {
            r0 = this;
            r0 = 1
            K(r1, r0)
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r5, p433v5.v r6, p433v5.v r7) {
            r4 = this;
            if (r6 == 0) goto L6c
            if (r7 == 0) goto L6c
            java.util.HashMap r5 = r6.f77385a
            java.lang.String r6 = "android:clipBounds:clip"
            boolean r0 = r5.containsKey(r6)
            if (r0 == 0) goto L6c
            java.util.HashMap r0 = r7.f77385a
            boolean r1 = r0.containsKey(r6)
            if (r1 != 0) goto L17
            goto L6c
        L17:
            java.lang.Object r1 = r5.get(r6)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r6 = r0.get(r6)
            android.graphics.Rect r6 = (android.graphics.Rect) r6
            if (r1 != 0) goto L28
            if (r6 != 0) goto L28
            goto L6c
        L28:
            java.lang.String r2 = "android:clipBounds:bounds"
            if (r1 != 0) goto L33
            java.lang.Object r5 = r5.get(r2)
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            goto L34
        L33:
            r5 = r1
        L34:
            if (r6 != 0) goto L3d
            java.lang.Object r0 = r0.get(r2)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            goto L3e
        L3d:
            r0 = r6
        L3e:
            boolean r2 = r5.equals(r0)
            if (r2 == 0) goto L45
            goto L6c
        L45:
            android.view.View r7 = r7.f77386b
            r7.setClipBounds(r1)
            v5.n r2 = new v5.n
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r2.<init>()
            r2.f77328a = r3
            v5.x$b r3 = p433v5.x.f77393b
            android.graphics.Rect[] r5 = new android.graphics.Rect[]{r5, r0}
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofObject(r7, r3, r2, r5)
            v5.d$a r0 = new v5.d$a
            r0.<init>(r7, r1, r6)
            r5.addListener(r0)
            r4.a(r0)
            return r5
        L6c:
            r4 = 0
            return r4
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p433v5.d.f77270e0
            return r0
    }
}
