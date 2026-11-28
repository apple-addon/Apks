package Re;

import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1924h2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f17852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17853b;

    public RunnableC1924h2(I1 i10, Bundle bundle) {
        this.f17852a = bundle;
        this.f17853b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17853b;
        i10.g();
        i10.n();
        Bundle bundle = this.f17852a;
        String string = bundle.getString("name");
        String string2 = bundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
        C5538m.e(string);
        C5538m.e(string2);
        C5538m.h(bundle.get("value"));
        R0 r10 = i10.f18141a;
        if (!r10.i()) {
            i10.j().f17987H.b("Conditional property not set since app measurement is disabled");
            return;
        }
        i4 i4Var = new i4(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
        try {
            o4 o4VarE = i10.e();
            bundle.getString("app_id");
            G gR = o4VarE.r(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
            o4 o4VarE2 = i10.e();
            bundle.getString("app_id");
            G gR2 = o4VarE2.r(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
            o4 o4VarE3 = i10.e();
            bundle.getString("app_id");
            r10.s().p(new C1926i(bundle.getString("app_id"), string2, i4Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), gR2, bundle.getLong("trigger_timeout"), gR, bundle.getLong("time_to_live"), o4VarE3.r(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
