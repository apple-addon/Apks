package p943x2;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: x2.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24873Q {

    /* JADX INFO: renamed from: a */
    public final WeakReference<View> f84655a;

    public C24873Q(View view) {
        this.f84655a = new WeakReference<>(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m30970a(float f10) {
        View view = this.f84655a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30971b() {
        View view = this.f84655a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30972c(long j10) {
        View view = this.f84655a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30973d(InterfaceC24874S interfaceC24874S) {
        View view = this.f84655a.get();
        if (view != null) {
            if (interfaceC24874S != null) {
                view.animate().setListener(new C24872P(interfaceC24874S, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30974e(float f10) {
        View view = this.f84655a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
