package p179i7;

import android.view.View;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<View> f59719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f59720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59723e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    public static a a(View view) {
        Object tag = view.getTag(R.id.view_resize_watcher);
        if (!(tag instanceof k)) {
            return null;
        }
        k kVar = (k) tag;
        a aVar = kVar.f59720b;
        kVar.f59720b = null;
        return aVar;
    }

    public final void b() {
        this.f59721c = -1;
        this.f59722d = -1;
        WeakReference<View> weakReference = this.f59719a;
        if (weakReference.get().getWindowToken() != null && !this.f59723e) {
            onViewAttachedToWindow(weakReference.get());
        }
        onPreDraw();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f59719a.get();
        if (view == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null && !viewTreeObserver.isAlive()) {
            return true;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            a aVar = this.f59720b;
            if (aVar == null) {
                a(view);
                return true;
            }
            int i10 = this.f59722d;
            if (i10 != height || this.f59721c != width) {
                int i11 = this.f59721c;
                e.b bVar = (e.b) aVar;
                bVar.getClass();
                if (i11 == -1 || i10 == -1) {
                    bVar.f59698a = false;
                    bVar.f59699b.c(width, height);
                }
                this.f59722d = height;
                this.f59721c = width;
            }
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnPreDrawListener(this);
        this.f59723e = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f59723e = false;
    }
}
