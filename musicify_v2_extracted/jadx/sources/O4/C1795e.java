package O4;

import android.os.Bundle;

/* JADX INFO: renamed from: O4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1795e extends N<Boolean> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return Boolean.valueOf(z10);
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "boolean";
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Boolean g(String value) {
        boolean z10;
        kotlin.jvm.internal.l.g(value, "value");
        if (value.equals("true")) {
            z10 = true;
        } else {
            if (!value.equals("false")) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        kotlin.jvm.internal.l.g(key, "key");
        bundle.putBoolean(key, zBooleanValue);
    }
}
