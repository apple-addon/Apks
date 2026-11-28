package p468x2;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f82807a;

    public Q(View view) {
        this.f82807a = new WeakReference<>(view);
    }

    public final void a(float f10) {
        View view = this.f82807a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = this.f82807a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j10) {
        View view = this.f82807a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    public final void d(S s10) {
        View view = this.f82807a.get();
        if (view != null) {
            if (s10 != null) {
                view.animate().setListener(new P(s10, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f10) {
        View view = this.f82807a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
