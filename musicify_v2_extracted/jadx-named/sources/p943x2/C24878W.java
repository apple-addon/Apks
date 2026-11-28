package p943x2;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.exoplayer2.C16311C;
import p108F.C1202b0;

/* JADX INFO: renamed from: x2.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24878W {

    /* JADX INFO: renamed from: a */
    public final a f84683a;

    /* JADX INFO: renamed from: x2.W$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        @Override // p943x2.C24878W.a
        /* JADX INFO: renamed from: c */
        public final void mo31026c() {
            this.f84684a.setSystemBarsBehavior(2);
        }
    }

    /* JADX INFO: renamed from: x2.W$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
        @Override // p943x2.C24878W.a
        /* JADX INFO: renamed from: a */
        public final boolean mo31024a() {
            return (this.f84684a.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // p943x2.C24878W.a
        /* JADX INFO: renamed from: b */
        public final boolean mo31025b() {
            return (this.f84684a.getSystemBarsAppearance() & 8) != 0;
        }
    }

    /* JADX INFO: renamed from: x2.W$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    @Deprecated
    public C24878W(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f84683a = new c(windowInsetsController, new C24900v(windowInsetsController));
        } else {
            this.f84683a = new a(windowInsetsController, new C24900v(windowInsetsController));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31022a(boolean z10) {
        a aVar = this.f84683a;
        WindowInsetsController windowInsetsController = aVar.f84684a;
        Window window = aVar.f84686c;
        if (z10) {
            if (window != null) {
                aVar.m31027d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                aVar.m31028e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31023b(boolean z10) {
        a aVar = this.f84683a;
        WindowInsetsController windowInsetsController = aVar.f84684a;
        Window window = aVar.f84686c;
        if (z10) {
            if (window != null) {
                aVar.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                aVar.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    /* JADX INFO: renamed from: x2.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: a */
        public final WindowInsetsController f84684a;

        /* JADX INFO: renamed from: b */
        public final C24900v f84685b;

        /* JADX INFO: renamed from: c */
        public final Window f84686c;

        public a(WindowInsetsController windowInsetsController, C24900v c24900v) {
            new C1202b0();
            this.f84684a = windowInsetsController;
            this.f84685b = c24900v;
        }

        /* JADX INFO: renamed from: a */
        public boolean mo31024a() {
            WindowInsetsController windowInsetsController = this.f84684a;
            windowInsetsController.setSystemBarsAppearance(0, 0);
            return (windowInsetsController.getSystemBarsAppearance() & 16) != 0;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo31025b() {
            WindowInsetsController windowInsetsController = this.f84684a;
            windowInsetsController.setSystemBarsAppearance(0, 0);
            return (windowInsetsController.getSystemBarsAppearance() & 8) != 0;
        }

        /* JADX INFO: renamed from: c */
        public void mo31026c() {
            Window window = this.f84686c;
            if (window == null) {
                this.f84684a.setSystemBarsBehavior(2);
                return;
            }
            window.getDecorView().setTag(356039078, 2);
            m31028e(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
            m31027d(4096);
        }

        /* JADX INFO: renamed from: d */
        public final void m31027d(int i10) {
            View decorView = this.f84686c.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: e */
        public final void m31028e(int i10) {
            View decorView = this.f84686c.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public a(Window window, C24900v c24900v) {
            this(window.getInsetsController(), c24900v);
            this.f84686c = window;
        }
    }

    public C24878W(Window window, View view) {
        C24900v c24900v = new C24900v(view);
        if (Build.VERSION.SDK_INT >= 35) {
            this.f84683a = new c(window, c24900v);
        } else {
            this.f84683a = new a(window, c24900v);
        }
    }
}
