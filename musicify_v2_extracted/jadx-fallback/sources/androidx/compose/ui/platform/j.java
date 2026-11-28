package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.view.ViewGroup.LayoutParams f30174a = null;

    static {
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            androidx.compose.ui.platform.j.f30174a = r0
            return
    }

    public static final androidx.compose.ui.platform.h a(p312p1.AbstractC5643a r7, p506z0.AbstractC7007x r8, H0.h r9) {
            r0 = 1
            java.util.concurrent.atomic.AtomicBoolean r1 = p312p1.C5694y0.f68058a
            r2 = 0
            boolean r1 = r1.compareAndSet(r2, r0)
            r3 = 0
            if (r1 == 0) goto L41
            r1 = 6
            Pj.c r1 = Pj.k.a(r0, r1, r3)
            ai.t r4 = p312p1.T.f67837x
            java.lang.Object r4 = r4.getValue()
            ei.e r4 = (p108ei.e) r4
            Uj.d r4 = Nj.H.a(r4)
            p1.x0 r5 = new p1.x0
            r5.<init>(r1, r3)
            r6 = 3
            Nj.C1699g.c(r4, r3, r3, r5, r6)
            a6.d r4 = new a6.d
            r4.<init>(r1, r0)
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            java.lang.Object r1 = M0.n.f11914i     // Catch: java.lang.Throwable -> L3e
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L3e
            java.util.ArrayList r1 = p042bi.v.v0(r4, r1)     // Catch: java.lang.Throwable -> L3e
            M0.n.f11914i = r1     // Catch: java.lang.Throwable -> L3e
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            M0.n.a()
            goto L41
        L3e:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        L41:
            int r0 = r7.getChildCount()
            if (r0 <= 0) goto L54
            android.view.View r0 = r7.getChildAt(r2)
            boolean r1 = r0 instanceof androidx.compose.ui.platform.a
            if (r1 == 0) goto L52
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            goto L58
        L52:
            r0 = r3
            goto L58
        L54:
            r7.removeAllViews()
            goto L52
        L58:
            if (r0 != 0) goto L70
            androidx.compose.ui.platform.a r0 = new androidx.compose.ui.platform.a
            android.content.Context r1 = r7.getContext()
            ei.e r2 = r8.k()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = androidx.compose.ui.platform.j.f30174a
            r7.addView(r1, r2)
        L70:
            p1.G0$a r7 = p312p1.G0.f67799a
            android.view.View r7 = r0.getView()
            r1 = 2131364743(0x7f0a0b87, float:1.8349332E38)
            java.lang.Object r7 = r7.getTag(r1)
            boolean r2 = r7 instanceof androidx.compose.ui.platform.h
            if (r2 == 0) goto L84
            r3 = r7
            androidx.compose.ui.platform.h r3 = (androidx.compose.ui.platform.h) r3
        L84:
            if (r3 != 0) goto La0
            androidx.compose.ui.platform.h r3 = new androidx.compose.ui.platform.h
            o1.M0 r7 = new o1.M0
            o1.E r2 = r0.getRoot()
            r7.<init>(r2)
            z0.A r2 = new z0.A
            r2.<init>(r8, r7)
            r3.<init>(r0, r2)
            android.view.View r7 = r0.getView()
            r7.setTag(r1, r3)
        La0:
            r3.c(r9)
            ei.e r7 = r0.getCoroutineContext()
            ei.e r9 = r8.k()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r9)
            if (r7 != 0) goto Lb8
            ei.e r7 = r8.k()
            r0.setCoroutineContext(r7)
        Lb8:
            androidx.compose.ui.platform.i r7 = new androidx.compose.ui.platform.i
            r7.<init>(r8)
            r0.setFrameEndScheduler$ui(r7)
            return r3
    }
}
