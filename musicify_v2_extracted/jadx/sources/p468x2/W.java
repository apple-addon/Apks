package p468x2;

import F.b0;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82834a;

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        @Override // x2.W.a
        public final void c() {
            this.f82835a.setSystemBarsBehavior(2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
        @Override // x2.W.a
        public final boolean a() {
            return (this.f82835a.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // x2.W.a
        public final boolean b() {
            return (this.f82835a.getSystemBarsAppearance() & 8) != 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    @Deprecated
    public W(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f82834a = new c(windowInsetsController, new C6777v(windowInsetsController));
        } else {
            this.f82834a = new a(windowInsetsController, new C6777v(windowInsetsController));
        }
    }

    public final void a(boolean z10) {
        a aVar = this.f82834a;
        WindowInsetsController windowInsetsController = aVar.f82835a;
        Window window = aVar.f82837c;
        if (z10) {
            if (window != null) {
                aVar.d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                aVar.e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    public final void b(boolean z10) {
        a aVar = this.f82834a;
        WindowInsetsController windowInsetsController = aVar.f82835a;
        Window window = aVar.f82837c;
        if (z10) {
            if (window != null) {
                aVar.d(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                aVar.e(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f82835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C6777v f82836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Window f82837c;

        public a(WindowInsetsController windowInsetsController, C6777v c6777v) {
            new b0();
            this.f82835a = windowInsetsController;
            this.f82836b = c6777v;
        }

        public boolean a() {
            WindowInsetsController windowInsetsController = this.f82835a;
            windowInsetsController.setSystemBarsAppearance(0, 0);
            return (windowInsetsController.getSystemBarsAppearance() & 16) != 0;
        }

        public boolean b() {
            WindowInsetsController windowInsetsController = this.f82835a;
            windowInsetsController.setSystemBarsAppearance(0, 0);
            return (windowInsetsController.getSystemBarsAppearance() & 8) != 0;
        }

        public void c() {
            Window window = this.f82837c;
            if (window == null) {
                this.f82835a.setSystemBarsBehavior(2);
                return;
            }
            window.getDecorView().setTag(356039078, 2);
            e(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
            d(4096);
        }

        public final void d(int i10) {
            View decorView = this.f82837c.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        public final void e(int i10) {
            View decorView = this.f82837c.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public a(Window window, C6777v c6777v) {
            this(window.getInsetsController(), c6777v);
            this.f82837c = window;
        }
    }

    public W(Window window, View view) {
        C6777v c6777v = new C6777v(view);
        if (Build.VERSION.SDK_INT >= 35) {
            this.f82834a = new c(window, c6777v);
        } else {
            this.f82834a = new a(window, c6777v);
        }
    }
}
