package p878t5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: t5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23288g extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f77846b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SwipeRefreshLayout f77847c;

    public C23288g(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f77847c = swipeRefreshLayout;
        this.f77845a = i10;
        this.f77846b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        C23285d c23285d = this.f77847c.f34381d0;
        int i10 = this.f77845a;
        c23285d.setAlpha((int) (((this.f77846b - i10) * f10) + i10));
    }
}
