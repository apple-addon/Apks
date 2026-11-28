package O4;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends N<String> {
    @Override // O4.N
    public final Object a(String key, Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        kotlin.jvm.internal.l.g(key, "key");
        if (!bundle.containsKey(key) || p218k5.b.d(key, bundle)) {
            return null;
        }
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        B3.h.n(key);
        throw null;
    }

    @Override // O4.N
    public final String b() {
        return "string";
    }

    @Override // O4.N
    /* JADX INFO: renamed from: d */
    public final String g(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (value.equals("null")) {
            return null;
        }
        return value;
    }

    @Override // O4.N
    public final void e(Bundle bundle, String key, String str) {
        String str2 = str;
        kotlin.jvm.internal.l.g(key, "key");
        if (str2 != null) {
            bundle.putString(key, str2);
        } else {
            p218k5.f.a(key, bundle);
        }
    }

    @Override // O4.N
    public final String f(String str) {
        String s10 = str;
        if (s10 == null) {
            return "null";
        }
        kotlin.jvm.internal.l.g(s10, "s");
        String strEncode = Uri.encode(s10, null);
        kotlin.jvm.internal.l.f(strEncode, "encode(...)");
        return strEncode;
    }
}
