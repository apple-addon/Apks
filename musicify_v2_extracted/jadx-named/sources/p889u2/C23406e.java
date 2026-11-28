package p889u2;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import p041Bj.C0433a;
import p118F9.C1363i;
import p196J4.C2729k0;

/* JADX INFO: renamed from: u2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23406e {

    /* JADX INFO: renamed from: a */
    public final MainActivity f78151a;

    /* JADX INFO: renamed from: b */
    public InterfaceC23407f f78152b = new C1363i();

    public C23406e(MainActivity mainActivity) {
        this.f78151a = mainActivity;
    }

    /* JADX INFO: renamed from: a */
    public void mo29695a() {
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = this.f78151a;
        Resources.Theme theme = mainActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            C0433a.m810f(mainActivity, typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        m29697c(theme, typedValue);
    }

    /* JADX INFO: renamed from: b */
    public void mo29696b(C2729k0 c2729k0) {
        this.f78152b = c2729k0;
        View viewFindViewById = this.f78151a.findViewById(android.R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC23402a(this, viewFindViewById));
    }

    /* JADX INFO: renamed from: c */
    public final void m29697c(Resources.Theme theme, TypedValue typedValue) {
        int i10;
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i10 = typedValue.resourceId) == 0) {
            return;
        }
        this.f78151a.setTheme(i10);
    }
}
