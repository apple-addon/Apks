package p298O4;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4367Y extends AbstractC4357N<String> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "string";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final String mo6688g(String value) {
        C19981l.m26525g(value, "value");
        if (value.equals("null")) {
            return null;
        }
        return value;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, String str) {
        String str2 = str;
        C19981l.m26525g(key, "key");
        if (str2 != null) {
            bundle.putString(key, str2);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: f */
    public final String mo6685f(String str) {
        String s10 = str;
        if (s10 == null) {
            return "null";
        }
        C19981l.m26525g(s10, "s");
        String strEncode = Uri.encode(s10, null);
        C19981l.m26524f(strEncode, "encode(...)");
        return strEncode;
    }
}
