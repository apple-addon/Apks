package X9;

import I6.P;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Interpolator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f26098c = {0.0f, 5.0E-4f, 0.002f, 0.004f, 0.007f, 0.01f, 0.0138f, 0.02f, 0.026f, 0.032f, 0.039f, 0.048f, 0.058f, 0.071f, 0.086f, 0.102f, 0.119f, 0.135f, 0.153f, 0.172f, 0.194f, 0.215f, 0.234f, 0.257f, 0.279f, 0.299f, 0.32f, 0.34f, 0.358f, 0.373f, 0.389f, 0.404f, 0.418f, 0.43f, 0.44f, 0.45f, 0.458f, 0.466f, 0.473f, 0.479f, 0.483f, 0.4875f, 0.491f, 0.494f, 0.496f, 0.498f, 0.499f, 0.4995f, 0.5f, 0.5005f, 0.502f, 0.504f, 0.507f, 0.51f, 0.5138f, 0.52f, 0.526f, 0.532f, 0.539f, 0.548f, 0.558f, 0.571f, 0.586f, 0.602f, 0.619f, 0.635f, 0.653f, 0.672f, 0.694f, 0.715f, 0.734f, 0.757f, 0.779f, 0.799f, 0.82f, 0.84f, 0.858f, 0.873f, 0.889f, 0.904f, 0.918f, 0.93f, 0.94f, 0.95f, 0.958f, 0.966f, 0.973f, 0.979f, 0.983f, 0.9875f, 0.991f, 0.994f, 0.996f, 0.998f, 0.999f, 0.9995f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26100b;

    public a() {
        float[] fArr = f26098c;
        this.f26099a = fArr;
        this.f26100b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f26099a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f26100b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float f13 = fArr[iMin];
        return P.a(fArr[iMin + 1], f13, f12, f13);
    }
}
