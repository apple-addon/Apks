package af;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.C17666f;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.InterfaceC25283l;

/* JADX INFO: renamed from: af.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8513b implements InterfaceC25283l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SwipeDismissBehavior f29488a;

    public C8513b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f29488a = swipeDismissBehavior;
    }

    @Override // p965y2.InterfaceC25283l
    /* JADX INFO: renamed from: a */
    public final boolean mo1208a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f29488a;
        if (!swipeDismissBehavior.mo22211x(view)) {
            return false;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i10 = swipeDismissBehavior.f55767e;
        view.offsetLeftAndRight((!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        C17666f c17666f = swipeDismissBehavior.f55764b;
        if (c17666f != null) {
            c17666f.m22497a(view);
        }
        return true;
    }
}
