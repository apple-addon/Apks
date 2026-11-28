package p365rf;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Interpolator f75095a;

    public q(Interpolator interpolator) {
        this.f75095a = interpolator;
    }

    public static TimeInterpolator a(boolean z10, Interpolator interpolator) {
        return z10 ? interpolator : new q(interpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return 1.0f - this.f75095a.getInterpolation(f10);
    }
}
