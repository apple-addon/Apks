package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;

/* JADX INFO: renamed from: O4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4376i extends AbstractC4357N<Float> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        float f10 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f10 != Float.MIN_VALUE || bundle.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return Float.valueOf(f10);
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "float";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final Float mo6688g(String value) {
        C19981l.m26525g(value, "value");
        return Float.valueOf(Float.parseFloat(value));
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Float f10) {
        float fFloatValue = f10.floatValue();
        C19981l.m26525g(key, "key");
        bundle.putFloat(key, fFloatValue);
    }
}
