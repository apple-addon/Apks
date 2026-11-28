package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Snackbar extends com.google.android.material.snackbar.BaseTransientBottomBar<com.google.android.material.snackbar.Snackbar> {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f55069E = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f55070C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f55071D;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SnackbarLayout extends com.google.android.material.snackbar.BaseTransientBottomBar.g {
        public SnackbarLayout(android.content.Context r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public SnackbarLayout(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.widget.FrameLayout, android.view.View
        public final void onMeasure(int r6, int r7) {
                r5 = this;
                super.onMeasure(r6, r7)
                int r6 = r5.getChildCount()
                int r7 = r5.getMeasuredWidth()
                int r0 = r5.getPaddingLeft()
                int r7 = r7 - r0
                int r0 = r5.getPaddingRight()
                int r7 = r7 - r0
                r0 = 0
            L16:
                if (r0 >= r6) goto L39
                android.view.View r1 = r5.getChildAt(r0)
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                int r2 = r2.width
                r3 = -1
                if (r2 != r3) goto L36
                r2 = 1073741824(0x40000000, float:2.0)
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
                int r4 = r1.getMeasuredHeight()
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
                r1.measure(r3, r2)
            L36:
                int r0 = r0 + 1
                goto L16
            L39:
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(android.graphics.drawable.Drawable r1) {
                r0 = this;
                super.setBackground(r1)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
                r0 = this;
                super.setBackgroundDrawable(r1)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(android.content.res.ColorStateList r1) {
                r0 = this;
                super.setBackgroundTintList(r1)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
                r0 = this;
                super.setBackgroundTintMode(r1)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(android.view.ViewGroup.LayoutParams r1) {
                r0 = this;
                super.setLayoutParams(r1)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(android.view.View.OnClickListener r1) {
                r0 = this;
                super.setOnClickListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends com.google.android.material.snackbar.BaseTransientBottomBar.e<com.google.android.material.snackbar.Snackbar> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.e
        public /* bridge */ /* synthetic */ void a(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
                r0 = this;
                com.google.android.material.snackbar.Snackbar r1 = (com.google.android.material.snackbar.Snackbar) r1
                r0.c(r1, r2)
                return
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.e
        public /* bridge */ /* synthetic */ void b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0 = this;
                com.google.android.material.snackbar.Snackbar r1 = (com.google.android.material.snackbar.Snackbar) r1
                r0.d(r1)
                return
        }

        public void c(com.google.android.material.snackbar.Snackbar r1, int r2) {
                r0 = this;
                return
        }

        public void d(com.google.android.material.snackbar.Snackbar r1) {
                r0 = this;
                return
        }
    }

    static {
            r0 = 2130969868(0x7f04050c, float:1.754843E38)
            r1 = 2130969870(0x7f04050e, float:1.7548434E38)
            int[] r0 = new int[]{r0, r1}
            com.google.android.material.snackbar.Snackbar.f55069E = r0
            return
    }

    public Snackbar(android.content.Context r1, android.view.ViewGroup r2, com.google.android.material.snackbar.SnackbarContentLayout r3, com.google.android.material.snackbar.SnackbarContentLayout r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            android.content.Context r1 = r2.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r0.f55070C = r1
            return
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void b() {
            r1 = this;
            r0 = 3
            r1.c(r0)
            return
    }

    public final void k(int r4, android.view.View.OnClickListener r5) {
            r3 = this;
            android.content.Context r0 = r3.f55038h
            java.lang.CharSequence r4 = r0.getText(r4)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r3.f55039i
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            com.google.android.material.snackbar.SnackbarContentLayout r0 = (com.google.android.material.snackbar.SnackbarContentLayout) r0
            android.widget.Button r0 = r0.getActionView()
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L2e
            if (r5 != 0) goto L1c
            goto L2e
        L1c:
            r2 = 1
            r3.f55071D = r2
            r0.setVisibility(r1)
            r0.setText(r4)
            Df.g r4 = new Df.g
            r4.<init>(r3, r5)
            r0.setOnClickListener(r4)
            return
        L2e:
            r4 = 8
            r0.setVisibility(r4)
            r4 = 0
            r0.setOnClickListener(r4)
            r3.f55071D = r1
            return
    }

    public final void l() {
            r6 = this;
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.b()
            int r1 = r6.f55041k
            r2 = 0
            r3 = 4
            r4 = -2
            if (r1 != r4) goto Lc
            goto L1b
        Lc:
            boolean r4 = r6.f55071D
            if (r4 == 0) goto L12
            r4 = r3
            goto L13
        L12:
            r4 = r2
        L13:
            r4 = r4 | 3
            android.view.accessibility.AccessibilityManager r5 = r6.f55070C
            int r4 = r5.getRecommendedTimeoutMillis(r1, r4)
        L1b:
            com.google.android.material.snackbar.BaseTransientBottomBar$c r6 = r6.w
            java.lang.Object r1 = r0.f55084a
            monitor-enter(r1)
            boolean r5 = r0.c(r6)     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L38
            com.google.android.material.snackbar.h$c r6 = r0.f55086c     // Catch: java.lang.Throwable -> L36
            r6.f55090b = r4     // Catch: java.lang.Throwable -> L36
            android.os.Handler r2 = r0.f55085b     // Catch: java.lang.Throwable -> L36
            r2.removeCallbacksAndMessages(r6)     // Catch: java.lang.Throwable -> L36
            com.google.android.material.snackbar.h$c r6 = r0.f55086c     // Catch: java.lang.Throwable -> L36
            r0.f(r6)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            return
        L36:
            r6 = move-exception
            goto L7c
        L38:
            com.google.android.material.snackbar.h$c r5 = r0.f55087d     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L45
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r5 = r5.f55089a     // Catch: java.lang.Throwable -> L36
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L36
            if (r5 != r6) goto L45
            r2 = 1
        L45:
            if (r2 == 0) goto L4c
            com.google.android.material.snackbar.h$c r6 = r0.f55087d     // Catch: java.lang.Throwable -> L36
            r6.f55090b = r4     // Catch: java.lang.Throwable -> L36
            goto L53
        L4c:
            com.google.android.material.snackbar.h$c r2 = new com.google.android.material.snackbar.h$c     // Catch: java.lang.Throwable -> L36
            r2.<init>(r4, r6)     // Catch: java.lang.Throwable -> L36
            r0.f55087d = r2     // Catch: java.lang.Throwable -> L36
        L53:
            com.google.android.material.snackbar.h$c r6 = r0.f55086c     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto L5f
            boolean r6 = r0.a(r6, r3)     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto L5f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            return
        L5f:
            r6 = 0
            r0.f55086c = r6     // Catch: java.lang.Throwable -> L36
            com.google.android.material.snackbar.h$c r2 = r0.f55087d     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L7a
            r0.f55086c = r2     // Catch: java.lang.Throwable -> L36
            r0.f55087d = r6     // Catch: java.lang.Throwable -> L36
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r2 = r2.f55089a     // Catch: java.lang.Throwable -> L36
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L36
            com.google.android.material.snackbar.h$b r2 = (com.google.android.material.snackbar.h.b) r2     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L78
            r2.a()     // Catch: java.lang.Throwable -> L36
            goto L7a
        L78:
            r0.f55086c = r6     // Catch: java.lang.Throwable -> L36
        L7a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            return
        L7c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            throw r6
    }
}
