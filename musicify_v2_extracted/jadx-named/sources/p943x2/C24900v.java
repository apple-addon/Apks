package p943x2;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.collection.mediaapi.fragment.RunnableC10830K;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: x2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24900v {

    /* JADX INFO: renamed from: a */
    public final b f84733a;

    /* JADX INFO: renamed from: x2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {

        /* JADX INFO: renamed from: a */
        public final View f84734a;

        public a(View view) {
            this.f84734a = view;
        }

        /* JADX INFO: renamed from: a */
        public void mo31050a() {
            View view = this.f84734a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo31051b() {
            View viewFindViewById;
            View view = this.f84734a;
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
            viewFindViewById.post(new RunnableC10830K(viewFindViewById, 1));
        }
    }

    /* JADX INFO: renamed from: x2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {

        /* JADX INFO: renamed from: b */
        public View f84735b;

        /* JADX INFO: renamed from: c */
        public WindowInsetsController f84736c;

        @Override // p943x2.C24900v.a
        /* JADX INFO: renamed from: a */
        public final void mo31050a() {
            View view = this.f84735b;
            WindowInsetsController windowInsetsController = this.f84736c;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo31050a();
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

        @Override // p943x2.C24900v.a
        /* JADX INFO: renamed from: b */
        public final void mo31051b() {
            View view = this.f84735b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f84736c;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo31051b();
        }
    }

    /* JADX INFO: renamed from: x2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    public C24900v(View view) {
        b bVar = new b(view);
        bVar.f84735b = view;
        this.f84733a = bVar;
    }

    @Deprecated
    public C24900v(WindowInsetsController windowInsetsController) {
        b bVar = new b(null);
        bVar.f84736c = windowInsetsController;
        this.f84733a = bVar;
    }
}
