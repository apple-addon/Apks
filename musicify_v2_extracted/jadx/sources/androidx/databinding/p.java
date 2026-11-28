package androidx.databinding;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewStub f30594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewDataBinding f30595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f30596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewStub.OnInflateListener f30597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewDataBinding f30598e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewStub.OnInflateListener {
        public a() {
        }

        @Override // android.view.ViewStub.OnInflateListener
        public final void onInflate(ViewStub viewStub, View view) {
            p pVar = p.this;
            pVar.f30596c = view;
            pVar.f30595b = g.f30584a.getDataBinder(pVar.f30598e.f30570k, view, viewStub.getLayoutResource());
            pVar.f30594a = null;
            ViewStub.OnInflateListener onInflateListener = pVar.f30597d;
            if (onInflateListener != null) {
                onInflateListener.onInflate(viewStub, view);
                pVar.f30597d = null;
            }
            pVar.f30598e.x();
            pVar.f30598e.l();
        }
    }

    public p(ViewStub viewStub) {
        a aVar = new a();
        this.f30594a = viewStub;
        viewStub.setOnInflateListener(aVar);
    }

    public final boolean a() {
        return this.f30596c != null;
    }
}
