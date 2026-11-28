package p808p1;

import android.view.View;
import p292Nj.C4059J0;

/* JADX INFO: renamed from: p1.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC21493v1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4059J0 f69732a;

    public ViewOnAttachStateChangeListenerC21493v1(C4059J0 c4059j0) {
        this.f69732a = c4059j0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        this.f69732a.mo6132a(null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
