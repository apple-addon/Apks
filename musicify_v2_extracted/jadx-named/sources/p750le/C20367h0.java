package p750le;

import android.os.Bundle;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;
import p108F.C1199a;
import p185Ie.HandlerC2392k;
import p279N5.RunnableC3910x;

/* JADX INFO: renamed from: le.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20367h0 {

    /* JADX INFO: renamed from: a */
    public final Map f66072a = Collections.synchronizedMap(new C1199a());

    /* JADX INFO: renamed from: b */
    public int f66073b = 0;

    /* JADX INFO: renamed from: c */
    public Bundle f66074c;

    /* JADX INFO: renamed from: a */
    public final void m26837a(C20379s c20379s) {
        Map map = this.f66072a;
        if (map.containsKey("ConnectionlessLifecycleHelper")) {
            StringBuilder sb2 = new StringBuilder("ConnectionlessLifecycleHelper".length() + 59);
            sb2.append("LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put("ConnectionlessLifecycleHelper", c20379s);
        if (this.f66073b > 0) {
            new HandlerC2392k(Looper.getMainLooper()).post(new RunnableC3910x(this, c20379s));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26838b(Bundle bundle) {
        this.f66073b = 1;
        this.f66074c = bundle;
        for (Map.Entry entry : this.f66072a.entrySet()) {
            ((C20362f) entry.getValue()).mo26819c(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m26839c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f66072a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((C20362f) entry.getValue()).mo26820e(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }
}
