package p218k5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class f {
    public static final void a(String key, Bundle bundle) {
        l.g(key, "key");
        bundle.putString(key, null);
    }

    public static final void b(Bundle bundle, String key, Bundle value) {
        l.g(key, "key");
        l.g(value, "value");
        bundle.putBundle(key, value);
    }

    public static final void c(String str, List list, Bundle bundle) {
        List list2 = list;
        bundle.putStringArrayList(str, list2 instanceof ArrayList ? (ArrayList) list2 : new ArrayList<>(list2));
    }
}
