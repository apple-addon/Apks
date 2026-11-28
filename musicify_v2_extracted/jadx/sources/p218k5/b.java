package p218k5;

import B3.h;
import android.os.Build;
import android.os.Bundle;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p064ci.c;
import p287ni.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {
    public static final int a(String key, Bundle bundle) {
        l.g(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 != Integer.MIN_VALUE || bundle.getInt(key, Log.LOG_LEVEL_OFF) != Integer.MAX_VALUE) {
            return i10;
        }
        h.n(key);
        throw null;
    }

    public static final Bundle b(String key, Bundle bundle) {
        l.g(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        h.n(key);
        throw null;
    }

    public static final ArrayList c(String key, Bundle bundle) {
        l.g(key, "key");
        ArrayList arrayListB = Build.VERSION.SDK_INT >= 34 ? r2.b.a.b(bundle, key, a.h(G.f62970a.b(Bundle.class))) : bundle.getParcelableArrayList(key);
        if (arrayListB != null) {
            return arrayListB;
        }
        h.n(key);
        throw null;
    }

    public static final boolean d(String key, Bundle bundle) {
        l.g(key, "key");
        return bundle.containsKey(key) && bundle.get(key) == null;
    }

    public static final c e(Bundle bundle) {
        c cVar = new c(bundle.size());
        for (String str : bundle.keySet()) {
            l.d(str);
            cVar.put(str, bundle.get(str));
        }
        return cVar.b();
    }
}
