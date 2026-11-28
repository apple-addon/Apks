package p728k5;

import android.os.Build;
import android.os.Bundle;
import ci.C10360c;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import ni.InterfaceC20884b;
import p025B3.C0236h;
import p843r2.C22901b;

/* JADX INFO: renamed from: k5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C19676b {
    /* JADX INFO: renamed from: a */
    public static final int m26253a(String key, Bundle bundle) {
        C19981l.m26525g(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 != Integer.MIN_VALUE || bundle.getInt(key, Log.LOG_LEVEL_OFF) != Integer.MAX_VALUE) {
            return i10;
        }
        C0236h.m493n(key);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static final Bundle m26254b(String key, Bundle bundle) {
        C19981l.m26525g(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        C0236h.m493n(key);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static final ArrayList m26255c(String key, Bundle bundle) {
        C19981l.m26525g(key, "key");
        ArrayList arrayListM29229b = Build.VERSION.SDK_INT >= 34 ? C22901b.a.m29229b(bundle, key, C20883a.m27451h(C19965G.f64588a.mo26494b(Bundle.class))) : bundle.getParcelableArrayList(key);
        if (arrayListM29229b != null) {
            return arrayListM29229b;
        }
        C0236h.m493n(key);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m26256d(String key, Bundle bundle) {
        C19981l.m26525g(key, "key");
        return bundle.containsKey(key) && bundle.get(key) == null;
    }

    /* JADX INFO: renamed from: e */
    public static final C10360c m26257e(Bundle bundle) {
        C10360c c10360c = new C10360c(bundle.size());
        for (String str : bundle.keySet()) {
            C19981l.m26522d(str);
            c10360c.put(str, bundle.get(str));
        }
        return c10360c.m14842b();
    }
}
