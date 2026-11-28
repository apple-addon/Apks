package p412u2;

import Bj.a;
import F9.i;
import J4.C1420k0;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MainActivity f76405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f76406b = new i();

    public e(MainActivity mainActivity) {
        this.f76405a = mainActivity;
    }

    public void a() {
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = this.f76405a;
        Resources.Theme theme = mainActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            a.f(mainActivity, typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        c(theme, typedValue);
    }

    public void b(C1420k0 c1420k0) {
        this.f76406b = c1420k0;
        View viewFindViewById = this.f76405a.findViewById(android.R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(this, viewFindViewById));
    }

    public final void c(Resources.Theme theme, TypedValue typedValue) {
        int i10;
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i10 = typedValue.resourceId) == 0) {
            return;
        }
        this.f76405a.setTheme(i10);
    }
}
