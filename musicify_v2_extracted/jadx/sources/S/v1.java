package S;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f18862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f18863b;

    public v1(w1 w1Var, View view) {
        this.f18862a = w1Var;
        this.f18863b = view;
    }

    @Override // p506z0.Q
    public final void dispose() {
        w1 w1Var = this.f18862a;
        int i10 = w1Var.f18887v - 1;
        w1Var.f18887v = i10;
        if (i10 == 0) {
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            View view = this.f18863b;
            x2.E.d.m(view, null);
            view.setWindowInsetsAnimationCallback(null);
            view.removeOnAttachStateChangeListener(w1Var.w);
        }
    }
}
