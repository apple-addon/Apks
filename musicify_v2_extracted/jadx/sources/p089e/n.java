package p089e;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;
import p212k.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    static {
        Color.argb(BR.isHidden, 255, 255, 255);
        Color.argb(128, 27, 27, 27);
    }

    public static final void a(d dVar, G g10, G g11) {
        View decorView = dVar.getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        l.f(resources, "view.resources");
        boolean zBooleanValue = g10.f56987d.invoke(resources).booleanValue();
        Resources resources2 = decorView.getResources();
        l.f(resources2, "view.resources");
        boolean zBooleanValue2 = g11.f56987d.invoke(resources2).booleanValue();
        r rVar = new r();
        Window window = dVar.getWindow();
        l.f(window, "window");
        rVar.b(g10, g11, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = dVar.getWindow();
        l.f(window2, "window");
        rVar.a(window2);
    }

    public static void b(MainActivity mainActivity, G g10) {
        D detectDarkMode = D.f56981a;
        l.g(detectDarkMode, "detectDarkMode");
        a(mainActivity, new G(0, 0, 0, detectDarkMode), g10);
    }
}
