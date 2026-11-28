package p110f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.view.ViewGroup.LayoutParams f57457a = null;

    static {
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            p110f.f.f57457a = r0
            return
    }

    public static void a(androidx.compose.ui.tooling.PreviewActivity r4, H0.h r5) {
            android.view.Window r0 = r4.getWindow()
            android.view.View r0 = r0.getDecorView()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.ComposeView
            r3 = 0
            if (r2 == 0) goto L1e
            androidx.compose.ui.platform.ComposeView r0 = (androidx.compose.ui.platform.ComposeView) r0
            goto L1f
        L1e:
            r0 = r3
        L1f:
            if (r0 == 0) goto L28
            r0.setParentCompositionContext(r3)
            r0.setContent(r5)
            return
        L28:
            androidx.compose.ui.platform.ComposeView r0 = new androidx.compose.ui.platform.ComposeView
            r2 = 6
            r0.<init>(r4, r3, r2, r1)
            r0.setParentCompositionContext(r3)
            r0.setContent(r5)
            android.view.Window r5 = r4.getWindow()
            android.view.View r5 = r5.getDecorView()
            androidx.lifecycle.C r1 = Jc.a.b(r5)
            if (r1 != 0) goto L45
            Jc.a.e(r5, r4)
        L45:
            androidx.lifecycle.g0 r1 = D1.v.d(r5)
            if (r1 != 0) goto L4e
            D1.v.k(r5, r4)
        L4e:
            k5.e r1 = W.K.d(r5)
            if (r1 != 0) goto L57
            W.K.h(r5, r4)
        L57:
            android.view.ViewGroup$LayoutParams r5 = p110f.f.f57457a
            r4.setContentView(r0, r5)
            return
    }
}
