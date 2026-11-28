package p808p1;

import android.view.View;
import p984z0.C25554U0;

/* JADX INFO: renamed from: p1.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC21502y1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f69747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25554U0 f69748b;

    public ViewOnAttachStateChangeListenerC21502y1(View view, C25554U0 c25554u0) {
        this.f69747a = view;
        this.f69748b = c25554u0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f69747a.removeOnAttachStateChangeListener(this);
        this.f69748b.m31747z();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
