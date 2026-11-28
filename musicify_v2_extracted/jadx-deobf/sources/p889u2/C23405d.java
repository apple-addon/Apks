package p889u2;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.C19981l;
import p196J4.C2729k0;

/* JADX INFO: renamed from: u2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23405d extends C23406e {

    /* JADX INFO: renamed from: c */
    public ViewTreeObserverOnPreDrawListenerC23404c f78149c;

    /* JADX INFO: renamed from: d */
    public final ViewGroupOnHierarchyChangeListenerC23403b f78150d;

    public C23405d(MainActivity mainActivity) {
        super(mainActivity);
        this.f78150d = new ViewGroupOnHierarchyChangeListenerC23403b(this, mainActivity);
    }

    @Override // p889u2.C23406e
    /* JADX INFO: renamed from: a */
    public final void mo29695a() {
        MainActivity mainActivity = this.f78151a;
        Resources.Theme theme = mainActivity.getTheme();
        C19981l.m26524f(theme, "getTheme(...)");
        m29697c(theme, new TypedValue());
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            C19981l.m26523e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f78150d);
        }
    }

    @Override // p889u2.C23406e
    /* JADX INFO: renamed from: b */
    public final void mo29696b(C2729k0 c2729k0) {
        this.f78152b = c2729k0;
        View viewFindViewById = this.f78151a.findViewById(R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.f78149c != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f78149c);
        }
        ViewTreeObserverOnPreDrawListenerC23404c viewTreeObserverOnPreDrawListenerC23404c = new ViewTreeObserverOnPreDrawListenerC23404c(this, viewFindViewById);
        this.f78149c = viewTreeObserverOnPreDrawListenerC23404c;
        viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC23404c);
    }
}
