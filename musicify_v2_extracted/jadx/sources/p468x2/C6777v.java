package p468x2;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.collection.mediaapi.fragment.K;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: x2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6777v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82884a;

    /* JADX INFO: renamed from: x2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f82885a;

        public a(View view) {
            this.f82885a = view;
        }

        public void a() {
            View view = this.f82885a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }

        public void b() {
            View viewFindViewById;
            View view = this.f82885a;
            if (view == null) {
                return;
            }
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
                viewFindViewById = view;
            } else {
                viewFindViewById = view.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = view.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new K(viewFindViewById, 1));
        }
    }

    /* JADX INFO: renamed from: x2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f82886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WindowInsetsController f82887c;

        @Override // p468x2.C6777v.a
        public final void a() {
            View view = this.f82886b;
            WindowInsetsController windowInsetsController = this.f82887c;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: x2.w
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // p468x2.C6777v.a
        public final void b() {
            View view = this.f82886b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f82887c;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.b();
        }
    }

    /* JADX INFO: renamed from: x2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    public C6777v(View view) {
        b bVar = new b(view);
        bVar.f82886b = view;
        this.f82884a = bVar;
    }

    @Deprecated
    public C6777v(WindowInsetsController windowInsetsController) {
        b bVar = new b(null);
        bVar.f82887c = windowInsetsController;
        this.f82884a = bVar;
    }
}
