package p268mh;

import Nj.InterfaceC1688a0;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E implements InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f65478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f65479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f65480c;

    public /* synthetic */ E(ViewTreeObserver viewTreeObserver, View view, D d10) {
        this.f65478a = viewTreeObserver;
        this.f65479b = view;
        this.f65480c = d10;
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
        ViewTreeObserver viewTreeObserver = this.f65478a;
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver == null) {
            viewTreeObserver = this.f65479b.getViewTreeObserver();
        }
        viewTreeObserver.removeOnPreDrawListener(this.f65480c);
    }
}
