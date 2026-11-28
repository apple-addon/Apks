package p037bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.CustomImageView.c f35882a;

    public j(com.apple.android.music.common.CustomImageView.c r1) {
            r0 = this;
            r0.<init>()
            r0.f35882a = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            com.apple.android.music.common.CustomImageView$c r0 = r0.f35882a
            ad.d r0 = r0.getRequest()
            if (r0 == 0) goto L11
            boolean r1 = r0.f()
            if (r1 == 0) goto L11
            r0.j()
        L11:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            com.apple.android.music.common.CustomImageView$c r1 = r1.f35882a
            ad.d r2 = r1.getRequest()
            if (r2 == 0) goto L11
            r0 = 1
            r1.f35888e = r0
            r2.clear()
            r2 = 0
            r1.f35888e = r2
        L11:
            return
    }
}
