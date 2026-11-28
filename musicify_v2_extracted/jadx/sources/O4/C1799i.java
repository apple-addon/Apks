package O4;

import android.os.Bundle;

/* JADX INFO: renamed from: O4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1799i extends N<Float> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        float f10 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f10 != Float.MIN_VALUE || bundle.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return Float.valueOf(f10);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "float";
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Float g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return Float.valueOf(Float.parseFloat(value));
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Float f10) {
        float fFloatValue = f10.floatValue();
        kotlin.jvm.internal.l.g(key, "key");
        bundle.putFloat(key, fFloatValue);
    }
}
