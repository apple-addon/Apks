package p609e;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p722k.ActivityC19609d;

/* JADX INFO: renamed from: e.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18203n {
    static {
        Color.argb(C13449BR.isHidden, 255, 255, 255);
        Color.argb(128, 27, 27, 27);
    }

    /* JADX INFO: renamed from: a */
    public static final void m24221a(ActivityC19609d activityC19609d, C18189G c18189g, C18189G c18189g2) {
        View decorView = activityC19609d.getWindow().getDecorView();
        C19981l.m26524f(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        C19981l.m26524f(resources, "view.resources");
        boolean zBooleanValue = c18189g.f58499d.invoke(resources).booleanValue();
        Resources resources2 = decorView.getResources();
        C19981l.m26524f(resources2, "view.resources");
        boolean zBooleanValue2 = c18189g2.f58499d.invoke(resources2).booleanValue();
        C18207r c18207r = new C18207r();
        Window window = activityC19609d.getWindow();
        C19981l.m26524f(window, "window");
        c18207r.mo24224b(c18189g, c18189g2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = activityC19609d.getWindow();
        C19981l.m26524f(window2, "window");
        c18207r.mo24223a(window2);
    }

    /* JADX INFO: renamed from: b */
    public static void m24222b(MainActivity mainActivity, C18189G c18189g) {
        C18186D detectDarkMode = C18186D.f58493a;
        C19981l.m26525g(detectDarkMode, "detectDarkMode");
        m24221a(mainActivity, new C18189G(0, 0, 0, detectDarkMode), c18189g);
    }
}
