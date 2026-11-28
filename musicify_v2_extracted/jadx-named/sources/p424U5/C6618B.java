package p424U5;

import androidx.work.C9553b;
import com.google.android.exoplayer2.offline.DownloadService;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p602db.C18078d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6618B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22367b;

    public /* synthetic */ C6618B(String str, int i10) {
        this.f22366a = i10;
        this.f22367b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22367b;
        switch (this.f22366a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM workspec WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "state");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "worker_class_name");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "input_merger_class_name");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "input");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "output");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "initial_delay");
                    int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, "interval_duration");
                    int iM737f9 = C0414e.m737f(interfaceC21052cMo24558J0, "flex_duration");
                    int iM737f10 = C0414e.m737f(interfaceC21052cMo24558J0, "run_attempt_count");
                    int iM737f11 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_policy");
                    int iM737f12 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_delay_duration");
                    int iM737f13 = C0414e.m737f(interfaceC21052cMo24558J0, "last_enqueue_time");
                    int iM737f14 = C0414e.m737f(interfaceC21052cMo24558J0, "minimum_retention_duration");
                    int iM737f15 = C0414e.m737f(interfaceC21052cMo24558J0, "schedule_requested_at");
                    int iM737f16 = C0414e.m737f(interfaceC21052cMo24558J0, "run_in_foreground");
                    int iM737f17 = C0414e.m737f(interfaceC21052cMo24558J0, "out_of_quota_policy");
                    int iM737f18 = C0414e.m737f(interfaceC21052cMo24558J0, "period_count");
                    int iM737f19 = C0414e.m737f(interfaceC21052cMo24558J0, "generation");
                    int iM737f20 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override");
                    int iM737f21 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override_generation");
                    int iM737f22 = C0414e.m737f(interfaceC21052cMo24558J0, DownloadService.KEY_STOP_REASON);
                    int iM737f23 = C0414e.m737f(interfaceC21052cMo24558J0, "trace_tag");
                    int iM737f24 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_on_system_interruptions");
                    int iM737f25 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_type");
                    int iM737f26 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_request");
                    int iM737f27 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_charging");
                    int iM737f28 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_device_idle");
                    int iM737f29 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_battery_not_low");
                    int iM737f30 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_storage_not_low");
                    int iM737f31 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_content_update_delay");
                    int iM737f32 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_max_content_delay");
                    int iM737f33 = C0414e.m737f(interfaceC21052cMo24558J0, "content_uri_triggers");
                    Object c6665z = null;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C3615C.b bVarM9001f = C6639X.m9001f((int) interfaceC21052cMo24558J0.mo13845n0(iM737f2));
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f3);
                        String strMo13849y2 = interfaceC21052cMo24558J0.mo13849y0(iM737f4);
                        byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(iM737f5);
                        C9553b c9553b = C9553b.f34583b;
                        C9553b c9553bM13930a = C9553b.b.m13930a(bArrMo13844i0);
                        C9553b c9553bM13930a2 = C9553b.b.m13930a(interfaceC21052cMo24558J0.mo13844i0(iM737f6));
                        long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(iM737f7);
                        long jMo13845n1 = interfaceC21052cMo24558J0.mo13845n0(iM737f8);
                        long jMo13845n2 = interfaceC21052cMo24558J0.mo13845n0(iM737f9);
                        int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f10);
                        EnumC3622a enumC3622aM8998c = C6639X.m8998c((int) interfaceC21052cMo24558J0.mo13845n0(iM737f11));
                        long jMo13845n3 = interfaceC21052cMo24558J0.mo13845n0(iM737f12);
                        long jMo13845n4 = interfaceC21052cMo24558J0.mo13845n0(iM737f13);
                        long jMo13845n5 = interfaceC21052cMo24558J0.mo13845n0(iM737f14);
                        long jMo13845n6 = interfaceC21052cMo24558J0.mo13845n0(iM737f15);
                        boolean z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f16)) != 0;
                        EnumC3613A enumC3613AM9000e = C6639X.m9000e((int) interfaceC21052cMo24558J0.mo13845n0(iM737f17));
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f18);
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f19);
                        long jMo13845n7 = interfaceC21052cMo24558J0.mo13845n0(iM737f20);
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f21);
                        int iMo13845n4 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f22);
                        String strMo13849y3 = interfaceC21052cMo24558J0.mo13841N(iM737f23) ? null : interfaceC21052cMo24558J0.mo13849y0(iM737f23);
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(iM737f24) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f24));
                        if (numValueOf != null) {
                            c6665z = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        c6665z = new C6665z(strMo13849y0, bVarM9001f, strMo13849y1, strMo13849y2, c9553bM13930a, c9553bM13930a2, jMo13845n0, jMo13845n1, jMo13845n2, new C3626e(C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(iM737f26)), C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(iM737f25)), ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f27)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f28)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f29)) != 0, ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f30)) != 0, interfaceC21052cMo24558J0.mo13845n0(iM737f31), interfaceC21052cMo24558J0.mo13845n0(iM737f32), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(iM737f33))), iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, jMo13845n5, jMo13845n6, z10, enumC3613AM9000e, iMo13845n1, iMo13845n2, jMo13845n7, iMo13845n3, iMo13845n4, strMo13849y3, (Boolean) c6665z);
                    }
                    return c6665z;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                return Boolean.valueOf(C19981l.m26521c(((C18078d) obj).f58212a, str));
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(str, semantics);
                return Unit.f64582a;
        }
    }
}
