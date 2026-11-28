package U5;

import Gj.C1149a;
import M5.C1645e;
import M5.EnumC1641a;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22086a;

    public /* synthetic */ D(int i10) {
        this.f22086a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22086a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
                try {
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
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(iF);
                        int i10 = iF14;
                        ArrayList arrayList2 = arrayList;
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
                        int i11 = iF2;
                        int i12 = iF3;
                        EnumC1641a enumC1641aC = X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(iF13);
                        long jN5 = cVarJ0.n0(i10);
                        int i13 = iF15;
                        long jN6 = cVarJ0.n0(i13);
                        int i14 = iF;
                        int i15 = iF16;
                        boolean z10 = ((int) cVarJ0.n0(i15)) != 0;
                        int i16 = iF17;
                        int i17 = iF4;
                        M5.A aE = X.e((int) cVarJ0.n0(i16));
                        int i18 = iF18;
                        int i19 = iF5;
                        int iN1 = (int) cVarJ0.n0(i18);
                        int i20 = iF19;
                        int iN2 = (int) cVarJ0.n0(i20);
                        int i21 = iF20;
                        long jN7 = cVarJ0.n0(i21);
                        int i22 = iF21;
                        int iN3 = (int) cVarJ0.n0(i22);
                        int i23 = iF22;
                        int iN4 = (int) cVarJ0.n0(i23);
                        int i24 = iF23;
                        Boolean boolValueOf = null;
                        String strY3 = cVarJ0.N(i24) ? null : cVarJ0.y0(i24);
                        int i25 = iF24;
                        Integer numValueOf = cVarJ0.N(i25) ? null : Integer.valueOf((int) cVarJ0.n0(i25));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        int i26 = iF25;
                        Boolean bool = boolValueOf;
                        M5.s sVarD = X.d((int) cVarJ0.n0(i26));
                        int i27 = iF26;
                        androidx.work.impl.utils.h hVarJ = X.j(cVarJ0.i0(i27));
                        iF25 = i26;
                        iF26 = i27;
                        int i28 = iF27;
                        boolean z11 = ((int) cVarJ0.n0(i28)) != 0;
                        iF27 = i28;
                        int i29 = iF28;
                        boolean z12 = ((int) cVarJ0.n0(i29)) != 0;
                        int i30 = iF29;
                        boolean z13 = ((int) cVarJ0.n0(i30)) != 0;
                        iF29 = i30;
                        int i31 = iF30;
                        int i32 = iF31;
                        int i33 = iF32;
                        int i34 = iF33;
                        iF33 = i34;
                        arrayList2.add(new z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(hVarJ, sVarD, z11, z12, z13, ((int) cVarJ0.n0(i31)) != 0, cVarJ0.n0(i32), cVarJ0.n0(i33), X.a(cVarJ0.i0(i34))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, bool));
                        iF30 = i31;
                        iF4 = i17;
                        iF17 = i16;
                        iF19 = i20;
                        iF22 = i23;
                        iF24 = i25;
                        iF31 = i32;
                        iF32 = i33;
                        iF2 = i11;
                        iF14 = i10;
                        iF3 = i12;
                        arrayList = arrayList2;
                        iF = i14;
                        iF15 = i13;
                        iF16 = i15;
                        iF20 = i21;
                        iF21 = i22;
                        iF23 = i24;
                        iF28 = i29;
                        iF5 = i19;
                        iF18 = i18;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                return RedeemCodeDetailsResponse.json$lambda$0((gk.g) obj);
            case 2:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i35 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            default:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65125b);
        }
    }
}
