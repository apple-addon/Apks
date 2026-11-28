package p855rf;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: rf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22977q implements TimeInterpolator {

    /* JADX INFO: renamed from: a */
    public final Interpolator f76820a;

    public C22977q(Interpolator interpolator) {
        this.f76820a = interpolator;
    }

    /* JADX INFO: renamed from: a */
    public static TimeInterpolator m29310a(boolean z10, Interpolator interpolator) {
        return z10 ? interpolator : new C22977q(interpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return 1.0f - this.f76820a.getInterpolation(f10);
    }
}
