package p438V0;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: V0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6956B extends C7018z {

    /* JADX INFO: renamed from: b */
    public float[] f23477b;

    public C6956B(float[] fArr) {
        super(new ColorMatrixColorFilter(fArr));
        this.f23477b = fArr;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m9331a() {
        float[] fArr = this.f23477b;
        if (fArr != null) {
            return fArr;
        }
        ColorFilter colorFilter = this.f23615a;
        if (!(colorFilter instanceof ColorMatrixColorFilter)) {
            throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        ((ColorMatrixColorFilter) colorFilter).getColorMatrix(colorMatrix);
        float[] array = colorMatrix.getArray();
        this.f23477b = array;
        return array;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6956B) && Arrays.equals(m9331a(), ((C6956B) obj).m9331a());
    }

    public final int hashCode() {
        float[] fArr = this.f23477b;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.f23477b;
        if (fArr == null) {
            str = "null";
        } else {
            str = "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
