package p788o3;

import android.view.animation.Interpolator;
import p177I6.C2282P;

/* JADX INFO: renamed from: o3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractInterpolatorC21046d implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final float[] f68507a;

    /* JADX INFO: renamed from: b */
    public final float f68508b;

    public AbstractInterpolatorC21046d(float[] fArr) {
        this.f68507a = fArr;
        this.f68508b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f68507a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f68508b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float f13 = fArr[iMin];
        return C2282P.m3637a(fArr[iMin + 1], f13, f12, f13);
    }
}
