package p468x2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: x2.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC6775t implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f82880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f82881c;

    public ViewTreeObserverOnPreDrawListenerC6775t(View view, Runnable runnable) {
        this.f82879a = view;
        this.f82880b = view.getViewTreeObserver();
        this.f82881c = runnable;
    }

    public static ViewTreeObserverOnPreDrawListenerC6775t a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC6775t viewTreeObserverOnPreDrawListenerC6775t = new ViewTreeObserverOnPreDrawListenerC6775t(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC6775t);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC6775t);
        return viewTreeObserverOnPreDrawListenerC6775t;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f82880b.isAlive();
        View view = this.f82879a;
        if (zIsAlive) {
            this.f82880b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f82881c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f82880b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f82880b.isAlive();
        View view2 = this.f82879a;
        if (zIsAlive) {
            this.f82880b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
