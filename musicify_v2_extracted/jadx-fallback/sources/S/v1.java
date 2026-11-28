package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S.w1 f18862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f18863b;

    public v1(S.w1 r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f18862a = r1
            r0.f18863b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            S.w1 r0 = r2.f18862a
            int r1 = r0.f18887v
            int r1 = r1 + (-1)
            r0.f18887v = r1
            if (r1 != 0) goto L1a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            android.view.View r2 = r2.f18863b
            r1 = 0
            x2.E.d.m(r2, r1)
            r2.setWindowInsetsAnimationCallback(r1)
            S.i0 r0 = r0.w
            r2.removeOnAttachStateChangeListener(r0)
        L1a:
            return
    }
}
