package p017af;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.f;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p488y2.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f29074a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f29074a = swipeDismissBehavior;
    }

    @Override // p488y2.l
    public final boolean a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f29074a;
        if (!swipeDismissBehavior.x(view)) {
            return false;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i10 = swipeDismissBehavior.f54319e;
        view.offsetLeftAndRight((!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        f fVar = swipeDismissBehavior.f54316b;
        if (fVar != null) {
            fVar.a(view);
        }
        return true;
    }
}
