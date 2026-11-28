package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.navigation.NavigationView f76971a;

    public k(com.google.android.material.navigation.NavigationView r1) {
            r0 = this;
            r0.<init>()
            r0.f76971a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r7 = this;
            com.google.android.material.navigation.NavigationView r7 = r7.f76971a
            int[] r0 = r7.f54923x
            r7.getLocationOnScreen(r0)
            r1 = 1
            r2 = r0[r1]
            r3 = 0
            if (r2 != 0) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = r3
        L10:
            rf.l r4 = r7.f54921j
            boolean r5 = r4.f75063Z
            if (r5 == r2) goto L32
            r4.f75063Z = r2
            android.widget.LinearLayout r5 = r4.f75066b
            int r5 = r5.getChildCount()
            if (r5 <= 0) goto L21
            goto L28
        L21:
            boolean r5 = r4.f75063Z
            if (r5 == 0) goto L28
            int r5 = r4.f75067b0
            goto L29
        L28:
            r5 = r3
        L29:
            com.google.android.material.internal.NavigationMenuView r4 = r4.f75064a
            int r6 = r4.getPaddingBottom()
            r4.setPadding(r3, r5, r3, r6)
        L32:
            if (r2 == 0) goto L3a
            boolean r2 = r7.f54911L
            if (r2 == 0) goto L3a
            r2 = r1
            goto L3b
        L3a:
            r2 = r3
        L3b:
            r7.setDrawTopInsetForeground(r2)
            r2 = r0[r3]
            if (r2 == 0) goto L4c
            int r4 = r7.getWidth()
            int r4 = r4 + r2
            if (r4 != 0) goto L4a
            goto L4c
        L4a:
            r2 = r3
            goto L4d
        L4c:
            r2 = r1
        L4d:
            r7.setDrawLeftInsetForeground(r2)
            android.content.Context r2 = r7.getContext()
        L54:
            boolean r4 = r2 instanceof android.content.ContextWrapper
            if (r4 == 0) goto L66
            boolean r4 = r2 instanceof android.app.Activity
            if (r4 == 0) goto L5f
            android.app.Activity r2 = (android.app.Activity) r2
            goto L67
        L5f:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            goto L54
        L66:
            r2 = 0
        L67:
            if (r2 == 0) goto Lc2
            java.lang.String r4 = "window"
            java.lang.Object r4 = r2.getSystemService(r4)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            android.view.WindowMetrics r4 = r4.getCurrentWindowMetrics()
            android.graphics.Rect r4 = r4.getBounds()
            int r5 = r4.height()
            int r6 = r7.getHeight()
            int r5 = r5 - r6
            r6 = r0[r1]
            if (r5 != r6) goto L88
            r5 = r1
            goto L89
        L88:
            r5 = r3
        L89:
            android.view.Window r2 = r2.getWindow()
            int r2 = r2.getNavigationBarColor()
            int r2 = android.graphics.Color.alpha(r2)
            if (r2 == 0) goto L99
            r2 = r1
            goto L9a
        L99:
            r2 = r3
        L9a:
            if (r5 == 0) goto La4
            if (r2 == 0) goto La4
            boolean r2 = r7.f54912M
            if (r2 == 0) goto La4
            r2 = r1
            goto La5
        La4:
            r2 = r3
        La5:
            r7.setDrawBottomInsetForeground(r2)
            int r2 = r4.width()
            r5 = r0[r3]
            if (r2 == r5) goto Lbf
            int r2 = r4.width()
            int r4 = r7.getWidth()
            int r2 = r2 - r4
            r0 = r0[r3]
            if (r2 != r0) goto Lbe
            goto Lbf
        Lbe:
            r1 = r3
        Lbf:
            r7.setDrawRightInsetForeground(r1)
        Lc2:
            return
    }
}
