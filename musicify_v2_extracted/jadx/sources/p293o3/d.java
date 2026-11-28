package p293o3;

import I6.P;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f66833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f66834b;

    public d(float[] fArr) {
        this.f66833a = fArr;
        this.f66834b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f66833a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f66834b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float f13 = fArr[iMin];
        return P.a(fArr[iMin + 1], f13, f12, f13);
    }
}
