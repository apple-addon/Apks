package p412u2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p412u2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p412u2.c f76403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p412u2.b f76404d;

    public d(com.apple.android.music.common.MainActivity r2) {
            r1 = this;
            r1.<init>(r2)
            u2.b r0 = new u2.b
            r0.<init>(r1, r2)
            r1.f76404d = r0
            return
    }

    @Override // p412u2.e
    public final void a() {
            r3 = this;
            com.apple.android.music.common.MainActivity r0 = r3.f76405a
            android.content.res.Resources$Theme r1 = r0.getTheme()
            java.lang.String r2 = "getTheme(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r3.c(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 >= r2) goto L2d
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r0, r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            u2.b r3 = r3.f76404d
            r0.setOnHierarchyChangeListener(r3)
        L2d:
            return
    }

    @Override // p412u2.e
    public final void b(J4.C1420k0 r3) {
            r2 = this;
            r2.f76406b = r3
            com.apple.android.music.common.MainActivity r3 = r2.f76405a
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r3 = r3.findViewById(r0)
            android.view.ViewTreeObserver r0 = r3.getViewTreeObserver()
            u2.c r1 = r2.f76403c
            if (r1 == 0) goto L1e
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L1e
            u2.c r1 = r2.f76403c
            r0.removeOnPreDrawListener(r1)
        L1e:
            u2.c r1 = new u2.c
            r1.<init>(r2, r3)
            r2.f76403c = r1
            r0.addOnPreDrawListener(r1)
            return
    }
}
