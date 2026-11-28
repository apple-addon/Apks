package Re;

import android.os.Bundle;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1939k2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f17923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17924b;

    public RunnableC1939k2(I1 i10, Bundle bundle) {
        this.f17923a = bundle;
        this.f17924b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17924b;
        i10.g();
        i10.n();
        Bundle bundle = this.f17923a;
        String string = bundle.getString("name");
        C5538m.e(string);
        R0 r10 = i10.f18141a;
        if (!r10.i()) {
            i10.j().f17987H.b("Conditional property not cleared since app measurement is disabled");
            return;
        }
        i4 i4Var = new i4(0L, null, string, "");
        try {
            o4 o4VarE = i10.e();
            bundle.getString("app_id");
            r10.s().p(new C1926i(bundle.getString("app_id"), "", i4Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), o4VarE.r(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
