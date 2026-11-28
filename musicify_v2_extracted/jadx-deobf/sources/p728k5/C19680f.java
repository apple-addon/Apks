package p728k5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: k5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C19680f {
    /* JADX INFO: renamed from: a */
    public static final void m26264a(String key, Bundle bundle) {
        C19981l.m26525g(key, "key");
        bundle.putString(key, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m26265b(Bundle bundle, String key, Bundle value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        bundle.putBundle(key, value);
    }

    /* JADX INFO: renamed from: c */
    public static final void m26266c(String str, List list, Bundle bundle) {
        List list2 = list;
        bundle.putStringArrayList(str, list2 instanceof ArrayList ? (ArrayList) list2 : new ArrayList<>(list2));
    }
}
