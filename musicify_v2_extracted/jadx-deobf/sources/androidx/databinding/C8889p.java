package androidx.databinding;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: renamed from: androidx.databinding.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8889p {

    /* JADX INFO: renamed from: a */
    public ViewStub f31048a;

    /* JADX INFO: renamed from: b */
    public ViewDataBinding f31049b;

    /* JADX INFO: renamed from: c */
    public View f31050c;

    /* JADX INFO: renamed from: d */
    public ViewStub.OnInflateListener f31051d;

    /* JADX INFO: renamed from: e */
    public ViewDataBinding f31052e;

    /* JADX INFO: renamed from: androidx.databinding.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewStub.OnInflateListener {
        public a() {
        }

        @Override // android.view.ViewStub.OnInflateListener
        public final void onInflate(ViewStub viewStub, View view) {
            C8889p c8889p = C8889p.this;
            c8889p.f31050c = view;
            c8889p.f31049b = C8878g.f31038a.getDataBinder(c8889p.f31052e.f31023k, view, viewStub.getLayoutResource());
            c8889p.f31048a = null;
            ViewStub.OnInflateListener onInflateListener = c8889p.f31051d;
            if (onInflateListener != null) {
                onInflateListener.onInflate(viewStub, view);
                c8889p.f31051d = null;
            }
            c8889p.f31052e.mo11697x();
            c8889p.f31052e.mo11691l();
        }
    }

    public C8889p(ViewStub viewStub) {
        a aVar = new a();
        this.f31048a = viewStub;
        viewStub.setOnInflateListener(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11719a() {
        return this.f31050c != null;
    }
}
