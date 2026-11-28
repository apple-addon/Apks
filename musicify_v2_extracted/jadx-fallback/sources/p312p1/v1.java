package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f68045a;

    public v1(Nj.J0 r1) {
            r0 = this;
            r0.<init>()
            r0.f68045a = r1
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
            r1.removeOnAttachStateChangeListener(r0)
            Nj.J0 r0 = r0.f68045a
            r1 = 0
            r0.a(r1)
            return
    }
}
