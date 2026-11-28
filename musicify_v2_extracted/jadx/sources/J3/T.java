package J3;

import android.graphics.RadialGradient;
import android.graphics.Shader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T {
    public static /* synthetic */ RadialGradient a(float f10, float f11, float f12, float f13, float f14, float f15, long[] jArr, float[] fArr) {
        return new RadialGradient(f10, f11, f12, f13, f14, f15, jArr, fArr, Shader.TileMode.CLAMP);
    }
}
