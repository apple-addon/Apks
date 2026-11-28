package p412u2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.view.ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p412u2.d f76399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f76400b;

    public b(p412u2.d r1, com.apple.android.music.common.MainActivity r2) {
            r0 = this;
            r0.<init>()
            r0.f76399a = r1
            r0.f76400b = r2
            return
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(android.view.View r4, android.view.View r5) {
            r3 = this;
            boolean r4 = J3.V.b(r5)
            if (r4 == 0) goto L4f
            android.window.SplashScreenView r4 = J3.W.a(r5)
            u2.d r5 = r3.f76399a
            r5.getClass()
            java.lang.String r5 = "child"
            kotlin.jvm.internal.l.g(r4, r5)
            android.view.WindowInsets$Builder r5 = new android.view.WindowInsets$Builder
            r5.<init>()
            android.view.WindowInsets r5 = r5.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.<init>(r1, r1, r2, r2)
            android.view.View r4 = J3.U.a(r4)
            android.view.WindowInsets r4 = r4.computeSystemWindowInsets(r5, r0)
            if (r5 != r4) goto L3a
            boolean r4 = r0.isEmpty()
        L3a:
            com.apple.android.music.common.MainActivity r3 = r3.f76400b
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r3, r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r4 = 0
            r3.setOnHierarchyChangeListener(r4)
        L4f:
            return
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(android.view.View r1, android.view.View r2) {
            r0 = this;
            return
    }
}
