package p056Cc;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.work.C9553b;
import androidx.work.impl.utils.C9564h;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p149Gj.C1710a;
import p214K1.C3072d;
import p214K1.C3073e;
import p214K1.C3074f;
import p214K1.C3076h;
import p214K1.C3078j;
import p214K1.C3081m;
import p214K1.C3082n;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p258M5.EnumC3640s;
import p293O.EnumC4150D0;
import p295O1.C4302p;
import p295O1.C4304r;
import p424U5.C6639X;
import p424U5.C6665z;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p558b0.C9610J1;
import p683i1.C19047I;
import p763m7.C20585d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p985z1.C25644B;
import p985z1.C25650H;
import p985z1.C25651I;
import p985z1.C25653K;
import p985z1.C25694y;

/* JADX INFO: renamed from: Cc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0620a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2118a;

    public /* synthetic */ C0620a(int i10) {
        this.f2118a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        InterfaceC21052c interfaceC21052c;
        Boolean boolValueOf;
        switch (this.f2118a) {
            case 0:
                return DialogResult.Companion.make$lambda$1((com.apple.mediaservices.amskit.bindings.DialogResult) obj);
            case 1:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 2:
                C19047I c19047i = (C19047I) obj;
                return Boolean.valueOf(!(c19047i != null && c19047i.f60998a == 2));
            case 3:
                Context it = (Context) obj;
                C19981l.m26525g(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 4:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$13(((Boolean) obj).booleanValue());
            case 5:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM workspec WHERE state=1");
                try {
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
                        int i13 = iM737f13;
                        int i14 = iM737f16;
                        int i15 = iM737f2;
                        boolean z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(i14)) != 0;
                        int i16 = iM737f17;
                        EnumC3613A enumC3613AM9000e = C6639X.m9000e((int) interfaceC21052cMo24558J0.mo13845n0(i16));
                        int i17 = iM737f18;
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(i17);
                        int i18 = iM737f19;
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(i18);
                        int i19 = iM737f20;
                        long jMo13845n7 = interfaceC21052cMo24558J0.mo13845n0(i19);
                        int i20 = iM737f21;
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(i20);
                        int i21 = iM737f22;
                        int iMo13845n4 = (int) interfaceC21052cMo24558J0.mo13845n0(i21);
                        int i22 = iM737f23;
                        String strMo13849y3 = interfaceC21052cMo24558J0.mo13841N(i22) ? null : interfaceC21052cMo24558J0.mo13849y0(i22);
                        int i23 = iM737f24;
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(i23) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(i23));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        int i24 = iM737f25;
                        EnumC3640s enumC3640sM8999d = C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(i24));
                        int i25 = iM737f26;
                        C9564h c9564hM9005j = C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(i25));
                        iM737f25 = i24;
                        iM737f26 = i25;
                        int i26 = iM737f27;
                        boolean z11 = ((int) interfaceC21052cMo24558J0.mo13845n0(i26)) != 0;
                        iM737f27 = i26;
                        int i27 = iM737f28;
                        boolean z12 = ((int) interfaceC21052cMo24558J0.mo13845n0(i27)) != 0;
                        int i28 = iM737f29;
                        boolean z13 = ((int) interfaceC21052cMo24558J0.mo13845n0(i28)) != 0;
                        iM737f29 = i28;
                        int i29 = iM737f30;
                        int i30 = iM737f31;
                        int i31 = iM737f32;
                        int i32 = iM737f33;
                        iM737f33 = i32;
                        interfaceC21052c = interfaceC21052cMo24558J0;
                        try {
                            arrayList2.add(new C6665z(strMo13849y0, bVarM9001f, strMo13849y1, strMo13849y2, c9553bM13930a, c9553bM13930a2, jMo13845n0, jMo13845n1, jMo13845n2, new C3626e(c9564hM9005j, enumC3640sM8999d, z11, z12, z13, ((int) interfaceC21052cMo24558J0.mo13845n0(i29)) != 0, interfaceC21052cMo24558J0.mo13845n0(i30), interfaceC21052cMo24558J0.mo13845n0(i31), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(i32))), iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, jMo13845n5, jMo13845n6, z10, enumC3613AM9000e, iMo13845n1, iMo13845n2, jMo13845n7, iMo13845n3, iMo13845n4, strMo13849y3, boolValueOf));
                            iM737f2 = i15;
                            iM737f16 = i14;
                            iM737f20 = i19;
                            iM737f21 = i20;
                            iM737f23 = i22;
                            iM737f28 = i27;
                            arrayList = arrayList2;
                            interfaceC21052cMo24558J0 = interfaceC21052c;
                            iM737f31 = i30;
                            iM737f30 = i29;
                            iM737f14 = i10;
                            iM737f17 = i16;
                            iM737f19 = i18;
                            iM737f22 = i21;
                            iM737f24 = i23;
                            iM737f = i12;
                            iM737f32 = i31;
                            iM737f15 = i11;
                            iM737f13 = i13;
                            iM737f18 = i17;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC21052c.close();
                            throw th;
                        }
                        break;
                    }
                    InterfaceC21052c interfaceC21052c2 = interfaceC21052cMo24558J0;
                    ArrayList arrayList3 = arrayList;
                    interfaceC21052c2.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC21052c = interfaceC21052cMo24558J0;
                }
                break;
            case 6:
                List list = (List) obj;
                Object obj2 = list.get(1);
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                EnumC4150D0 enumC4150D0 = ((Boolean) obj2).booleanValue() ? EnumC4150D0.Vertical : EnumC4150D0.Horizontal;
                Object obj3 = list.get(0);
                C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C9610J1(enumC4150D0, ((Float) obj3).floatValue());
            case 7:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i33 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 8:
                return Boolean.valueOf(PurchaseAssetUtils.createRequestBody$lambda$0((Map.Entry) obj));
            case 9:
                return Boolean.valueOf(CookieStore.clearExpiredCookies$lambda$26((Cookie) obj));
            case 10:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf(fFloatValue > 0.008856f ? (float) Math.pow(fFloatValue, 3.0f) : (fFloatValue - 0.13793103f) / 7.787f);
            case 11:
                return Integer.valueOf(UIKitNavigationBarKt.SmallTitle$lambda$16$lambda$15(((Integer) obj).intValue()));
            case 12:
                C20585d it2 = (C20585d) obj;
                C19981l.m26525g(it2, "it");
                return Integer.valueOf(it2.f66776a);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                C25651I c25651i = C25650H.f88180s;
                Boolean bool = Boolean.FALSE;
                C19981l.m26521c(obj4, bool);
                C3076h c3076h = obj4 != null ? (C3076h) c25651i.f88192b.invoke(obj4) : null;
                C19981l.m26522d(c3076h);
                Object obj5 = list2.get(1);
                C25651I c25651i2 = C25650H.f88181t;
                C19981l.m26521c(obj5, bool);
                C3078j c3078j = obj5 != null ? (C3078j) c25651i2.f88192b.invoke(obj5) : null;
                C19981l.m26522d(c3078j);
                Object obj6 = list2.get(2);
                C4304r[] c4304rArr = C4302p.f14591b;
                C25651I c25651i3 = C25650H.f88185x;
                C19981l.m26521c(obj6, bool);
                C4302p c4302p = obj6 != null ? (C4302p) c25651i3.f88192b.invoke(obj6) : null;
                C19981l.m26522d(c4302p);
                Object obj7 = list2.get(3);
                C3081m c3081m = C3081m.f9996c;
                C3081m c3081m2 = (C19981l.m26521c(obj7, bool) || obj7 == null) ? null : (C3081m) ((InterfaceC21233l) C25650H.f88174m.f11483b).invoke(obj7);
                Object obj8 = list2.get(4);
                C25644B c25644b = C25644B.f88150c;
                C25644B c25644b2 = (C19981l.m26521c(obj8, bool) || obj8 == null) ? null : (C25644B) ((InterfaceC21233l) C25653K.f88193a.f11483b).invoke(obj8);
                Object obj9 = list2.get(5);
                C3074f c3074f = C3074f.f9976d;
                C3074f c3074f2 = (C19981l.m26521c(obj9, bool) || obj9 == null) ? null : (C3074f) ((InterfaceC21233l) C25650H.f88158C.f11483b).invoke(obj9);
                Object obj10 = list2.get(6);
                C3073e c3073e = (C19981l.m26521c(obj10, bool) || obj10 == null) ? null : (C3073e) ((InterfaceC21233l) C25653K.f88195c.f11483b).invoke(obj10);
                C19981l.m26522d(c3073e);
                Object obj11 = list2.get(7);
                C25651I c25651i4 = C25650H.f88182u;
                C19981l.m26521c(obj11, bool);
                C3072d c3072d = obj11 != null ? (C3072d) c25651i4.f88192b.invoke(obj11) : null;
                C19981l.m26522d(c3072d);
                Object obj12 = list2.get(8);
                return new C25694y(c3076h.f9986a, c3078j.f9991a, c4302p.f14593a, c3081m2, c25644b2, c3074f2, c3073e.f9975a, c3072d.f9972a, (C19981l.m26521c(obj12, bool) || obj12 == null) ? null : (C3082n) ((InterfaceC21233l) C25653K.f88196d.f11483b).invoke(obj12));
        }
    }
}
