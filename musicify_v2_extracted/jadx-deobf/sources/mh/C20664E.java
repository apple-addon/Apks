package mh;

import android.view.View;
import android.view.ViewTreeObserver;
import p292Nj.InterfaceC4090a0;

/* JADX INFO: renamed from: mh.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C20664E implements InterfaceC4090a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserver f67134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f67135b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC20663D f67136c;

    public /* synthetic */ C20664E(ViewTreeObserver viewTreeObserver, View view, ViewTreeObserverOnPreDrawListenerC20663D viewTreeObserverOnPreDrawListenerC20663D) {
        this.f67134a = viewTreeObserver;
        this.f67135b = view;
        this.f67136c = viewTreeObserverOnPreDrawListenerC20663D;
    }

    @Override // p292Nj.InterfaceC4090a0
    public final void dispose() {
        ViewTreeObserver viewTreeObserver = this.f67134a;
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver == null) {
            viewTreeObserver = this.f67135b.getViewTreeObserver();
        }
        viewTreeObserver.removeOnPreDrawListener(this.f67136c);
    }
}
