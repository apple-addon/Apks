package p943x2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: x2.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC24898t implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f84728a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f84729b;

    /* JADX INFO: renamed from: c */
    public final Runnable f84730c;

    public ViewTreeObserverOnPreDrawListenerC24898t(View view, Runnable runnable) {
        this.f84728a = view;
        this.f84729b = view.getViewTreeObserver();
        this.f84730c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC24898t m31047a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC24898t viewTreeObserverOnPreDrawListenerC24898t = new ViewTreeObserverOnPreDrawListenerC24898t(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC24898t);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC24898t);
        return viewTreeObserverOnPreDrawListenerC24898t;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f84729b.isAlive();
        View view = this.f84728a;
        if (zIsAlive) {
            this.f84729b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f84730c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f84729b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f84729b.isAlive();
        View view2 = this.f84728a;
        if (zIsAlive) {
            this.f84729b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
