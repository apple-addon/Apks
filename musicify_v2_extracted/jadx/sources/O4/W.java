package O4;

import android.os.Bundle;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC1796f<String[]> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "string[]";
    }

    @Override // O4.N
    public final Object c(Object obj, String str) {
        String[] strArr = (String[]) obj;
        return strArr != null ? (String[]) C5335f0.F(strArr, new String[]{str}) : new String[]{str};
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final Object g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        return new String[]{value};
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, Object obj) {
        String[] strArr = (String[]) obj;
        kotlin.jvm.internal.l.g(key, "key");
        if (strArr != null) {
            bundle.putStringArray(key, strArr);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.AbstractC1796f
    public final String[] g() {
        return new String[0];
    }
}
