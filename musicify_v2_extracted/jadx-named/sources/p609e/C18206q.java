package p609e;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p943x2.C24875T;
import p943x2.C24878W;
import p943x2.C24900v;

/* JADX INFO: renamed from: e.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18206q extends C18205p {
    @Override // p609e.C18204o
    /* JADX INFO: renamed from: b */
    public void mo24224b(C18189G statusBarStyle, C18189G navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        int i10;
        int i11;
        C19981l.m26525g(statusBarStyle, "statusBarStyle");
        C19981l.m26525g(navigationBarStyle, "navigationBarStyle");
        C19981l.m26525g(window, "window");
        C19981l.m26525g(view, "view");
        C24875T.m30975a(window, false);
        if (statusBarStyle.f58498c == 0) {
            i10 = 0;
        } else {
            i10 = z10 ? statusBarStyle.f58497b : statusBarStyle.f58496a;
        }
        window.setStatusBarColor(i10);
        int i12 = navigationBarStyle.f58498c;
        if (i12 == 0) {
            i11 = 0;
        } else {
            i11 = z11 ? navigationBarStyle.f58497b : navigationBarStyle.f58496a;
        }
        window.setNavigationBarColor(i11);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(i12 == 0);
        C24900v c24900v = new C24900v(view);
        C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
        Window window2 = cVar.f84686c;
        WindowInsetsController windowInsetsController = cVar.f84684a;
        if (z10) {
            if (window2 != null) {
                cVar.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        } else {
            if (window2 != null) {
                cVar.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        }
        Window window3 = cVar.f84686c;
        if (z11) {
            if (window3 != null) {
                cVar.m31028e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        } else {
            if (window3 != null) {
                cVar.m31027d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        }
    }
}
