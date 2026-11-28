package p395t5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f76102c;

    public g(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f76102c = swipeRefreshLayout;
        this.f76100a = i10;
        this.f76101b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        d dVar = this.f76102c.f33865d0;
        int i10 = this.f76100a;
        dVar.setAlpha((int) (((this.f76101b - i10) * f10) + i10));
    }
}
