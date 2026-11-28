package O4;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: O4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1797g extends AbstractC1796f<float[]> {
    public static float[] h(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return new float[]{((Number) N.f14679i.g(value)).floatValue()};
    }

    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "float[]";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        float[] fArr = (float[]) obj;
        float[] fArrH = h(str);
        if (fArr == null) {
            return fArrH;
        }
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        System.arraycopy(fArrH, 0, fArrCopyOf, length, 1);
        kotlin.jvm.internal.l.d(fArrCopyOf);
        return fArrCopyOf;
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object g(String str) {
        return h(str);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        float[] fArr = (float[]) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (fArr != null) {
            bundle.putFloatArray(key, fArr);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final float[] g() {
        return new float[0];
    }
}
