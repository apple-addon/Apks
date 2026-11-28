package p089e;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.exoplayer2.C;
import kotlin.jvm.internal.l;
import p468x2.C6777v;
import p468x2.T;
import p468x2.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q extends p {
    @Override // p089e.o
    public void b(G statusBarStyle, G navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        int i10;
        int i11;
        l.g(statusBarStyle, "statusBarStyle");
        l.g(navigationBarStyle, "navigationBarStyle");
        l.g(window, "window");
        l.g(view, "view");
        T.a(window, false);
        if (statusBarStyle.f56986c == 0) {
            i10 = 0;
        } else {
            i10 = z10 ? statusBarStyle.f56985b : statusBarStyle.f56984a;
        }
        window.setStatusBarColor(i10);
        int i12 = navigationBarStyle.f56986c;
        if (i12 == 0) {
            i11 = 0;
        } else {
            i11 = z11 ? navigationBarStyle.f56985b : navigationBarStyle.f56984a;
        }
        window.setNavigationBarColor(i11);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(i12 == 0);
        C6777v c6777v = new C6777v(view);
        W.a cVar = Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v) : new W.a(window, c6777v);
        Window window2 = cVar.f82837c;
        WindowInsetsController windowInsetsController = cVar.f82835a;
        if (z10) {
            if (window2 != null) {
                cVar.e(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        } else {
            if (window2 != null) {
                cVar.d(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        }
        Window window3 = cVar.f82837c;
        if (z11) {
            if (window3 != null) {
                cVar.e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        } else {
            if (window3 != null) {
                cVar.d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        }
    }
}
