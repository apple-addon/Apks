package I;

import M5.C1645e;
import M5.EnumC1641a;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6703a;

    public /* synthetic */ a1(int i10) {
        this.f6703a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Boolean boolValueOf;
        switch (this.f6703a) {
            case 0:
                C1257p c1257p = (C1257p) obj;
                return new U0.f((((long) Float.floatToRawIntBits(c1257p.f6814a)) << 32) | (((long) Float.floatToRawIntBits(c1257p.f6815b)) & 4294967295L));
            case 1:
                O4.G it = (O4.G) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (!(it instanceof O4.H)) {
                    return null;
                }
                O4.H h3 = (O4.H) it;
                return h3.y(h3.f14644g.f16926c);
            case 2:
                O4.G destination = (O4.G) obj;
                kotlin.jvm.internal.l.g(destination, "destination");
                O4.H h10 = destination.f14634c;
                if (h10 == null || h10.f14644g.f16926c != destination.f14633b.f16919e) {
                    return null;
                }
                return h10;
            case 3:
                return RestrictionsSettingsViewModel.getPreferenceItems$lambda$2(((Boolean) obj).booleanValue());
            case 4:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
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
                        M5.C.b bVarF = U5.X.f((int) cVarJ0.n0(iF2));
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
                        EnumC1641a enumC1641aC = U5.X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(iF13);
                        long jN5 = cVarJ0.n0(i10);
                        int i11 = iF15;
                        long jN6 = cVarJ0.n0(i11);
                        int i12 = iF;
                        int i13 = iF16;
                        int i14 = iF13;
                        boolean z10 = ((int) cVarJ0.n0(i13)) != 0;
                        int i15 = iF17;
                        M5.A aE = U5.X.e((int) cVarJ0.n0(i15));
                        int i16 = iF18;
                        int iN1 = (int) cVarJ0.n0(i16);
                        int i17 = iF19;
                        int iN2 = (int) cVarJ0.n0(i17);
                        int i18 = iF20;
                        long jN7 = cVarJ0.n0(i18);
                        int i19 = iF21;
                        int iN3 = (int) cVarJ0.n0(i19);
                        iF21 = i19;
                        iF22 = iF22;
                        int iN4 = (int) cVarJ0.n0(iF22);
                        iF23 = iF23;
                        String strY3 = cVarJ0.N(iF23) ? null : cVarJ0.y0(iF23);
                        int i20 = iF24;
                        Integer numValueOf = cVarJ0.N(i20) ? null : Integer.valueOf((int) cVarJ0.n0(i20));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        int i21 = iF25;
                        M5.s sVarD = U5.X.d((int) cVarJ0.n0(i21));
                        int i22 = iF26;
                        androidx.work.impl.utils.h hVarJ = U5.X.j(cVarJ0.i0(i22));
                        int i23 = iF27;
                        boolean z11 = ((int) cVarJ0.n0(i23)) != 0;
                        int i24 = iF28;
                        boolean z12 = ((int) cVarJ0.n0(i24)) != 0;
                        int i25 = iF29;
                        boolean z13 = ((int) cVarJ0.n0(i25)) != 0;
                        iF29 = i25;
                        int i26 = iF30;
                        int i27 = iF31;
                        int i28 = iF32;
                        iF31 = i27;
                        int i29 = iF33;
                        iF33 = i29;
                        iF32 = i28;
                        arrayList2.add(new U5.z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(hVarJ, sVarD, z11, z12, z13, ((int) cVarJ0.n0(i26)) != 0, cVarJ0.n0(i27), cVarJ0.n0(i28), U5.X.a(cVarJ0.i0(i29))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, boolValueOf));
                        iF = i12;
                        iF30 = i26;
                        iF15 = i11;
                        iF17 = i15;
                        iF18 = i16;
                        iF19 = i17;
                        iF20 = i18;
                        iF24 = i20;
                        iF25 = i21;
                        iF26 = i22;
                        iF27 = i23;
                        iF14 = i10;
                        iF28 = i24;
                        arrayList = arrayList2;
                        iF13 = i14;
                        iF16 = i13;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            case 5:
                return Unit.f62964a;
            case 6:
                return LoadURLMetricsEvent._init_$lambda$0((LoadURLMetricsEvent) obj);
            case 7:
                return ModalBottomSheetState.createModal$lambda$3(obj);
            case 8:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.r(semantics);
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list = (List) obj;
                return new K1.l(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
    }
}
