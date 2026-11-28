package p371Re;

import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import ne.C20856m;

/* JADX INFO: renamed from: Re.h2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5287h2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f18083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f18084b;

    public RunnableC5287h2(C5155I1 c5155i1, Bundle bundle) {
        this.f18083a = bundle;
        this.f18084b = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f18084b;
        c5155i1.mo7517g();
        c5155i1.m7749n();
        Bundle bundle = this.f18083a;
        String string = bundle.getString("name");
        String string2 = bundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
        C20856m.m27424e(string);
        C20856m.m27424e(string2);
        C20856m.m27427h(bundle.get("value"));
        C5198R0 c5198r0 = c5155i1.f18376a;
        if (!c5198r0.m7588i()) {
            c5155i1.mo7589j().f18220H.m7868b("Conditional property not set since app measurement is disabled");
            return;
        }
        C5295i4 c5295i4 = new C5295i4(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
        try {
            C5331o4 c5331o4M7965e = c5155i1.m7965e();
            bundle.getString("app_id");
            C5143G c5143gM7923r = c5331o4M7965e.m7923r(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
            C5331o4 c5331o4M7965e2 = c5155i1.m7965e();
            bundle.getString("app_id");
            C5143G c5143gM7923r2 = c5331o4M7965e2.m7923r(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
            C5331o4 c5331o4M7965e3 = c5155i1.m7965e();
            bundle.getString("app_id");
            c5198r0.m7598s().m7490p(new C5290i(bundle.getString("app_id"), string2, c5295i4, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), c5143gM7923r2, bundle.getLong("trigger_timeout"), c5143gM7923r, bundle.getLong("time_to_live"), c5331o4M7965e3.m7923r(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
