package p708j6;

import android.view.View;
import android.view.ViewTreeObserver;
import p292Nj.C4111l;

/* JADX INFO: renamed from: j6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC19324j implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public boolean f61801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC19325k<View> f61802b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewTreeObserver f61803c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4111l f61804d;

    public ViewTreeObserverOnPreDrawListenerC19324j(InterfaceC19325k interfaceC19325k, ViewTreeObserver viewTreeObserver, C4111l c4111l) {
        this.f61802b = interfaceC19325k;
        this.f61803c = viewTreeObserver;
        this.f61804d = c4111l;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        InterfaceC19325k<View> interfaceC19325k = this.f61802b;
        C19321g size = interfaceC19325k.getSize();
        if (size != null) {
            interfaceC19325k.m25648p(this.f61803c, this);
            if (!this.f61801a) {
                this.f61801a = true;
                this.f61804d.resumeWith(size);
            }
        }
        return true;
    }
}
