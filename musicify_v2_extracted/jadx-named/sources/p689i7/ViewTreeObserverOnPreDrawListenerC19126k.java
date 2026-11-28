package p689i7;

import android.view.View;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: i7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnPreDrawListenerC19126k implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public WeakReference<View> f61287a;

    /* JADX INFO: renamed from: b */
    public a f61288b;

    /* JADX INFO: renamed from: c */
    public int f61289c;

    /* JADX INFO: renamed from: d */
    public int f61290d;

    /* JADX INFO: renamed from: e */
    public boolean f61291e;

    /* JADX INFO: renamed from: i7.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public static a m25370a(View view) {
        Object tag = view.getTag(R.id.view_resize_watcher);
        if (!(tag instanceof ViewTreeObserverOnPreDrawListenerC19126k)) {
            return null;
        }
        ViewTreeObserverOnPreDrawListenerC19126k viewTreeObserverOnPreDrawListenerC19126k = (ViewTreeObserverOnPreDrawListenerC19126k) tag;
        a aVar = viewTreeObserverOnPreDrawListenerC19126k.f61288b;
        viewTreeObserverOnPreDrawListenerC19126k.f61288b = null;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m25371b() {
        this.f61289c = -1;
        this.f61290d = -1;
        WeakReference<View> weakReference = this.f61287a;
        if (weakReference.get().getWindowToken() != null && !this.f61291e) {
            onViewAttachedToWindow(weakReference.get());
        }
        onPreDraw();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f61287a.get();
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
            a aVar = this.f61288b;
            if (aVar == null) {
                m25370a(view);
                return true;
            }
            int i10 = this.f61290d;
            if (i10 != height || this.f61289c != width) {
                int i11 = this.f61289c;
                C19120e.b bVar = (C19120e.b) aVar;
                bVar.getClass();
                if (i11 == -1 || i10 == -1) {
                    bVar.f61266a = false;
                    bVar.f61267b.mo11004c(width, height);
                }
                this.f61290d = height;
                this.f61289c = width;
            }
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnPreDrawListener(this);
        this.f61291e = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f61291e = false;
    }
}
