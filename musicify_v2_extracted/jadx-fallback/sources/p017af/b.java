package p017af;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p488y2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.behavior.SwipeDismissBehavior f29074a;

    public b(com.google.android.material.behavior.SwipeDismissBehavior r1) {
            r0 = this;
            r0.<init>()
            r0.f29074a = r1
            return
    }

    @Override // p488y2.l
    public final boolean a(android.view.View r4) {
            r3 = this;
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r3.f29074a
            boolean r0 = r3.x(r4)
            r1 = 0
            if (r0 == 0) goto L36
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r4.getLayoutDirection()
            r2 = 1
            if (r0 != r2) goto L13
            r1 = r2
        L13:
            int r0 = r3.f54319e
            if (r0 != 0) goto L19
            if (r1 != 0) goto L1d
        L19:
            if (r0 != r2) goto L23
            if (r1 != 0) goto L23
        L1d:
            int r0 = r4.getWidth()
            int r0 = -r0
            goto L27
        L23:
            int r0 = r4.getWidth()
        L27:
            r4.offsetLeftAndRight(r0)
            r0 = 0
            r4.setAlpha(r0)
            com.google.android.material.snackbar.f r3 = r3.f54316b
            if (r3 == 0) goto L35
            r3.a(r4)
        L35:
            return r2
        L36:
            return r1
    }
}
