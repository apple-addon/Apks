package V0;

/* JADX INFO: renamed from: V0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC2539e implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0.C2540f f23244a;

    public ViewOnAttachStateChangeListenerC2539e(V0.C2540f r1) {
            r0 = this;
            r0.<init>()
            r0.f23244a = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r2) {
            r1 = this;
            android.content.Context r2 = r2.getContext()
            V0.f r1 = r1.f23244a
            boolean r0 = r1.f23251c
            if (r0 != 0) goto L16
            android.content.Context r2 = r2.getApplicationContext()
            V0.d r0 = r1.f23253e
            r2.registerComponentCallbacks(r0)
            r2 = 1
            r1.f23251c = r2
        L16:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r3) {
            r2 = this;
            android.content.Context r3 = r3.getContext()
            V0.f r2 = r2.f23244a
            boolean r0 = r2.f23251c
            if (r0 == 0) goto L16
            android.content.Context r3 = r3.getApplicationContext()
            V0.d r0 = r2.f23253e
            r3.unregisterComponentCallbacks(r0)
            r3 = 0
            r2.f23251c = r3
        L16:
            a1.a r3 = r2.f23252d
            r0 = 0
            if (r3 == 0) goto L35
            monitor-enter(r3)
            F.K<a1.a$a, a1.e> r1 = r3.f28636c     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r1.g()     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r2 = move-exception
            goto L33
        L26:
            F.K<a1.a$a, a1.h> r1 = r3.f28637d     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L2d
            r1.g()     // Catch: java.lang.Throwable -> L24
        L2d:
            r3.f28638e = r0     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)
            goto L35
        L33:
            monitor-exit(r3)
            throw r2
        L35:
            r2.f23252d = r0
            return
    }
}
