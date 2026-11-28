package p371Re;

import android.os.Bundle;
import ne.C20856m;

/* JADX INFO: renamed from: Re.k2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5305k2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f18155a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f18156b;

    public RunnableC5305k2(C5155I1 c5155i1, Bundle bundle) {
        this.f18155a = bundle;
        this.f18156b = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f18156b;
        c5155i1.mo7517g();
        c5155i1.m7749n();
        Bundle bundle = this.f18155a;
        String string = bundle.getString("name");
        C20856m.m27424e(string);
        C5198R0 c5198r0 = c5155i1.f18376a;
        if (!c5198r0.m7588i()) {
            c5155i1.mo7589j().f18220H.m7868b("Conditional property not cleared since app measurement is disabled");
            return;
        }
        C5295i4 c5295i4 = new C5295i4(0L, null, string, "");
        try {
            C5331o4 c5331o4M7965e = c5155i1.m7965e();
            bundle.getString("app_id");
            c5198r0.m7598s().m7490p(new C5290i(bundle.getString("app_id"), "", c5295i4, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), c5331o4M7965e.m7923r(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
