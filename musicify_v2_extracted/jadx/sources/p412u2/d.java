package p412u2;

import J4.C1420k0;
import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f76403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f76404d;

    public d(MainActivity mainActivity) {
        super(mainActivity);
        this.f76404d = new b(this, mainActivity);
    }

    @Override // p412u2.e
    public final void a() {
        MainActivity mainActivity = this.f76405a;
        Resources.Theme theme = mainActivity.getTheme();
        l.f(theme, "getTheme(...)");
        c(theme, new TypedValue());
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            l.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f76404d);
        }
    }

    @Override // p412u2.e
    public final void b(C1420k0 c1420k0) {
        this.f76406b = c1420k0;
        View viewFindViewById = this.f76405a.findViewById(R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.f76403c != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f76403c);
        }
        c cVar = new c(this, viewFindViewById);
        this.f76403c = cVar;
        viewTreeObserver.addOnPreDrawListener(cVar);
    }
}
