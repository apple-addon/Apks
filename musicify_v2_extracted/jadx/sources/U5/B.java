package U5;

import M5.C1645e;
import M5.EnumC1641a;
import com.google.android.exoplayer2.offline.DownloadService;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22084b;

    public /* synthetic */ B(String str, int i10) {
        this.f22083a = i10;
        this.f22084b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22084b;
        switch (this.f22083a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "state");
                    int iF3 = Bi.e.f(cVarJ0, "worker_class_name");
                    int iF4 = Bi.e.f(cVarJ0, "input_merger_class_name");
                    int iF5 = Bi.e.f(cVarJ0, "input");
                    int iF6 = Bi.e.f(cVarJ0, "output");
                    int iF7 = Bi.e.f(cVarJ0, "initial_delay");
                    int iF8 = Bi.e.f(cVarJ0, "interval_duration");
                    int iF9 = Bi.e.f(cVarJ0, "flex_duration");
                    int iF10 = Bi.e.f(cVarJ0, "run_attempt_count");
                    int iF11 = Bi.e.f(cVarJ0, "backoff_policy");
                    int iF12 = Bi.e.f(cVarJ0, "backoff_delay_duration");
                    int iF13 = Bi.e.f(cVarJ0, "last_enqueue_time");
                    int iF14 = Bi.e.f(cVarJ0, "minimum_retention_duration");
                    int iF15 = Bi.e.f(cVarJ0, "schedule_requested_at");
                    int iF16 = Bi.e.f(cVarJ0, "run_in_foreground");
                    int iF17 = Bi.e.f(cVarJ0, "out_of_quota_policy");
                    int iF18 = Bi.e.f(cVarJ0, "period_count");
                    int iF19 = Bi.e.f(cVarJ0, "generation");
                    int iF20 = Bi.e.f(cVarJ0, "next_schedule_time_override");
                    int iF21 = Bi.e.f(cVarJ0, "next_schedule_time_override_generation");
                    int iF22 = Bi.e.f(cVarJ0, DownloadService.KEY_STOP_REASON);
                    int iF23 = Bi.e.f(cVarJ0, "trace_tag");
                    int iF24 = Bi.e.f(cVarJ0, "backoff_on_system_interruptions");
                    int iF25 = Bi.e.f(cVarJ0, "required_network_type");
                    int iF26 = Bi.e.f(cVarJ0, "required_network_request");
                    int iF27 = Bi.e.f(cVarJ0, "requires_charging");
                    int iF28 = Bi.e.f(cVarJ0, "requires_device_idle");
                    int iF29 = Bi.e.f(cVarJ0, "requires_battery_not_low");
                    int iF30 = Bi.e.f(cVarJ0, "requires_storage_not_low");
                    int iF31 = Bi.e.f(cVarJ0, "trigger_content_update_delay");
                    int iF32 = Bi.e.f(cVarJ0, "trigger_max_content_delay");
                    int iF33 = Bi.e.f(cVarJ0, "content_uri_triggers");
                    Object zVar = null;
                    if (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(iF);
                        M5.C.b bVarF = X.f((int) cVarJ0.n0(iF2));
                        String strY1 = cVarJ0.y0(iF3);
                        String strY2 = cVarJ0.y0(iF4);
                        byte[] bArrI0 = cVarJ0.i0(iF5);
                        androidx.work.b bVar = androidx.work.b.f34062b;
                        androidx.work.b bVarA = androidx.work.b.C0407b.a(bArrI0);
                        androidx.work.b bVarA2 = androidx.work.b.C0407b.a(cVarJ0.i0(iF6));
                        long jN0 = cVarJ0.n0(iF7);
                        long jN1 = cVarJ0.n0(iF8);
                        long jN2 = cVarJ0.n0(iF9);
                        int iN0 = (int) cVarJ0.n0(iF10);
                        EnumC1641a enumC1641aC = X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(iF13);
                        long jN5 = cVarJ0.n0(iF14);
                        long jN6 = cVarJ0.n0(iF15);
                        boolean z10 = ((int) cVarJ0.n0(iF16)) != 0;
                        M5.A aE = X.e((int) cVarJ0.n0(iF17));
                        int iN1 = (int) cVarJ0.n0(iF18);
                        int iN2 = (int) cVarJ0.n0(iF19);
                        long jN7 = cVarJ0.n0(iF20);
                        int iN3 = (int) cVarJ0.n0(iF21);
                        int iN4 = (int) cVarJ0.n0(iF22);
                        String strY3 = cVarJ0.N(iF23) ? null : cVarJ0.y0(iF23);
                        Integer numValueOf = cVarJ0.N(iF24) ? null : Integer.valueOf((int) cVarJ0.n0(iF24));
                        if (numValueOf != null) {
                            zVar = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        zVar = new z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(X.j(cVarJ0.i0(iF26)), X.d((int) cVarJ0.n0(iF25)), ((int) cVarJ0.n0(iF27)) != 0, ((int) cVarJ0.n0(iF28)) != 0, ((int) cVarJ0.n0(iF29)) != 0, ((int) cVarJ0.n0(iF30)) != 0, cVarJ0.n0(iF31), cVarJ0.n0(iF32), X.a(cVarJ0.i0(iF33))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, (Boolean) zVar);
                    }
                    return zVar;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(((p079db.d) obj).f56706a, str));
            default:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(str, semantics);
                return Unit.f62964a;
        }
    }
}
