package p170I;

import androidx.work.C9553b;
import androidx.work.impl.utils.C9564h;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p258M5.EnumC3640s;
import p295O1.C4298l;
import p424U5.C6639X;
import p424U5.C6665z;
import p438V0.InterfaceC6967M;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2109f1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6829a;

    public /* synthetic */ C2109f1(int i10) {
        this.f6829a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6829a) {
            case 0:
                C2137p c2137p = (C2137p) obj;
                int iRound = Math.round(c2137p.f6879a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c2137p.f6880b);
                if (iRound2 < 0) {
                    iRound2 = 0;
                }
                return new C4298l((((long) iRound) << 32) | (((long) iRound2) & 4294967295L));
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, 200);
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
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        int i10 = iM737f14;
                        ArrayList arrayList2 = arrayList;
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
                        long jMo13845n5 = interfaceC21052cMo24558J0.mo13845n0(i10);
                        int i11 = iM737f15;
                        long jMo13845n6 = interfaceC21052cMo24558J0.mo13845n0(i11);
                        int i12 = iM737f;
                        int i13 = iM737f16;
                        int i14 = iM737f2;
                        boolean z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(i13)) != 0;
                        int i15 = iM737f17;
                        EnumC3613A enumC3613AM9000e = C6639X.m9000e((int) interfaceC21052cMo24558J0.mo13845n0(i15));
                        int i16 = iM737f18;
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(i16);
                        int i17 = iM737f19;
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(i17);
                        int i18 = iM737f20;
                        long jMo13845n7 = interfaceC21052cMo24558J0.mo13845n0(i18);
                        int i19 = iM737f21;
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(i19);
                        int i20 = iM737f22;
                        int iMo13845n4 = (int) interfaceC21052cMo24558J0.mo13845n0(i20);
                        int i21 = iM737f23;
                        Boolean boolValueOf = null;
                        String strMo13849y3 = interfaceC21052cMo24558J0.mo13841N(i21) ? null : interfaceC21052cMo24558J0.mo13849y0(i21);
                        int i22 = iM737f24;
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(i22) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(i22));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        iM737f24 = i22;
                        int i23 = iM737f25;
                        Boolean bool = boolValueOf;
                        EnumC3640s enumC3640sM8999d = C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(i23));
                        int i24 = iM737f26;
                        C9564h c9564hM9005j = C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(i24));
                        iM737f25 = i23;
                        int i25 = iM737f27;
                        boolean z11 = ((int) interfaceC21052cMo24558J0.mo13845n0(i25)) != 0;
                        iM737f27 = i25;
                        int i26 = iM737f28;
                        boolean z12 = ((int) interfaceC21052cMo24558J0.mo13845n0(i26)) != 0;
                        iM737f28 = i26;
                        int i27 = iM737f29;
                        boolean z13 = ((int) interfaceC21052cMo24558J0.mo13845n0(i27)) != 0;
                        iM737f29 = i27;
                        int i28 = iM737f30;
                        int i29 = iM737f31;
                        int i30 = iM737f32;
                        iM737f31 = i29;
                        int i31 = iM737f33;
                        C6665z c6665z = new C6665z(strMo13849y0, bVarM9001f, strMo13849y1, strMo13849y2, c9553bM13930a, c9553bM13930a2, jMo13845n0, jMo13845n1, jMo13845n2, new C3626e(c9564hM9005j, enumC3640sM8999d, z11, z12, z13, ((int) interfaceC21052cMo24558J0.mo13845n0(i28)) != 0, interfaceC21052cMo24558J0.mo13845n0(i29), interfaceC21052cMo24558J0.mo13845n0(i30), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(i31))), iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, jMo13845n5, jMo13845n6, z10, enumC3613AM9000e, iMo13845n1, iMo13845n2, jMo13845n7, iMo13845n3, iMo13845n4, strMo13849y3, bool);
                        iM737f33 = i31;
                        iM737f32 = i30;
                        arrayList = arrayList2;
                        arrayList.add(c6665z);
                        iM737f30 = i28;
                        iM737f14 = i10;
                        iM737f = i12;
                        iM737f15 = i11;
                        iM737f18 = i16;
                        iM737f19 = i17;
                        iM737f20 = i18;
                        iM737f21 = i19;
                        iM737f22 = i20;
                        iM737f23 = i21;
                        iM737f26 = i24;
                        iM737f2 = i14;
                        iM737f16 = i13;
                        iM737f17 = i15;
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 2:
                return Unit.f64582a;
            case 3:
                return Unit.f64582a;
            case 4:
                return Integer.valueOf(ModalDialogForBottomSheetKt.BottomSheet$lambda$7$lambda$6(((Integer) obj).intValue()));
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
        }
    }
}
