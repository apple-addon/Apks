package p412u2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f76401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f76402b;

    public c(d dVar, View view) {
        this.f76401a = dVar;
        this.f76402b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.f76401a.f76406b.b()) {
            return false;
        }
        this.f76402b.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
