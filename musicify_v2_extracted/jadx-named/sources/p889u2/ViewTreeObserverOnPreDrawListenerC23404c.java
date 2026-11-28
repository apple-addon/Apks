package p889u2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: u2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC23404c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23405d f78147a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f78148b;

    public ViewTreeObserverOnPreDrawListenerC23404c(C23405d c23405d, View view) {
        this.f78147a = c23405d;
        this.f78148b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.f78147a.f78152b.mo2295b()) {
            return false;
        }
        this.f78148b.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
