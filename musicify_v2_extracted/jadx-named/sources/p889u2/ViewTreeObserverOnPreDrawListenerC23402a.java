package p889u2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: u2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC23402a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23406e f78143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f78144b;

    public ViewTreeObserverOnPreDrawListenerC23402a(C23406e c23406e, View view) {
        this.f78143a = c23406e;
        this.f78144b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C23406e c23406e = this.f78143a;
        if (c23406e.f78152b.mo2295b()) {
            return false;
        }
        this.f78144b.getViewTreeObserver().removeOnPreDrawListener(this);
        c23406e.getClass();
        return true;
    }
}
