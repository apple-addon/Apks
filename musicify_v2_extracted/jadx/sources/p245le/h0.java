package p245le;

import F.C1093a;
import Ie.k;
import N5.RunnableC1672x;
import android.os.Bundle;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f64428a = Collections.synchronizedMap(new C1093a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64429b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f64430c;

    public final void a(C5413s c5413s) {
        Map map = this.f64428a;
        if (map.containsKey("ConnectionlessLifecycleHelper")) {
            StringBuilder sb2 = new StringBuilder("ConnectionlessLifecycleHelper".length() + 59);
            sb2.append("LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put("ConnectionlessLifecycleHelper", c5413s);
        if (this.f64429b > 0) {
            new k(Looper.getMainLooper()).post(new RunnableC1672x(this, c5413s));
        }
    }

    public final void b(Bundle bundle) {
        this.f64429b = 1;
        this.f64430c = bundle;
        for (Map.Entry entry : this.f64428a.entrySet()) {
            ((C5401f) entry.getValue()).c(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f64428a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((C5401f) entry.getValue()).e(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }
}
