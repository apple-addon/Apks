package p412u2;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f76397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f76398b;

    public a(e eVar, View view) {
        this.f76397a = eVar;
        this.f76398b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e eVar = this.f76397a;
        if (eVar.f76406b.b()) {
            return false;
        }
        this.f76398b.getViewTreeObserver().removeOnPreDrawListener(this);
        eVar.getClass();
        return true;
    }
}
