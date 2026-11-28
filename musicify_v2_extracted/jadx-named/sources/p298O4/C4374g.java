package p298O4;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4374g extends AbstractC4373f<float[]> {
    /* JADX INFO: renamed from: h */
    public static float[] m6711h(String value) {
        C19981l.m26525g(value, "value");
        return new float[]{((Number) AbstractC4357N.f14866i.mo6688g(value)).floatValue()};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "float[]";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        float[] fArr = (float[]) obj;
        float[] fArrM6711h = m6711h(str);
        if (fArr == null) {
            return fArrM6711h;
        }
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        System.arraycopy(fArrM6711h, 0, fArrCopyOf, length, 1);
        C19981l.m26522d(fArrCopyOf);
        return fArrCopyOf;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo6688g(String str) {
        return m6711h(str);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        float[] fArr = (float[]) obj;
        C19981l.m26525g(key, "key");
        if (fArr != null) {
            bundle.putFloatArray(key, fArr);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final float[] mo6708g() {
        return new float[0];
    }
}
