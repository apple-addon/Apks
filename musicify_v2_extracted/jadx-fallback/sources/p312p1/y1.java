package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f68060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.U0 f68061b;

    public y1(android.view.View r1, p506z0.U0 r2) {
            r0 = this;
            r0.<init>()
            r0.f68060a = r1
            r0.f68061b = r2
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            android.view.View r1 = r0.f68060a
            r1.removeOnAttachStateChangeListener(r0)
            z0.U0 r0 = r0.f68061b
            r0.z()
            return
    }
}
