package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p025B3.C0236h;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4365W extends AbstractC4373f<String[]> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "string[]";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        String[] strArr = (String[]) obj;
        return strArr != null ? (String[]) C20236f0.m26715F(strArr, new String[]{str}) : new String[]{str};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final Object mo6688g(String value) {
        C19981l.m26525g(value, "value");
        return new String[]{value};
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        String[] strArr = (String[]) obj;
        C19981l.m26525g(key, "key");
        if (strArr != null) {
            bundle.putStringArray(key, strArr);
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final String[] mo6708g() {
        return new String[0];
    }
}
