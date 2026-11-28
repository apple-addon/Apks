package Cc;

import Bi.e;
import Gj.C1149a;
import K1.f;
import K1.j;
import K1.m;
import K1.n;
import M5.A;
import M5.C;
import M5.C1645e;
import M5.EnumC1641a;
import M5.s;
import O.D0;
import O1.p;
import O1.r;
import U5.X;
import U5.z;
import V.C2512c;
import V.InterfaceC2532x;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.work.b;
import androidx.work.impl.utils.h;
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
import p024b0.J1;
import p173i1.I;
import p258m7.d;
import p295o5.c;
import p308oi.l;
import p507z1.B;
import p507z1.C7036y;
import p507z1.H;
import p507z1.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2121a;

    public /* synthetic */ a(int i10) {
        this.f2121a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        c cVar;
        Boolean boolValueOf;
        switch (this.f2121a) {
            case 0:
                return DialogResult.Companion.make$lambda$1((com.apple.mediaservices.amskit.bindings.DialogResult) obj);
            case 1:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 2:
                I i10 = (I) obj;
                return Boolean.valueOf(!(i10 != null && i10.f59436a == 2));
            case 3:
                Context it = (Context) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 4:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$13(((Boolean) obj).booleanValue());
            case 5:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE state=1");
                try {
                    int iF = e.f(cVarJ0, "id");
                    int iF2 = e.f(cVarJ0, "state");
                    int iF3 = e.f(cVarJ0, "worker_class_name");
                    int iF4 = e.f(cVarJ0, "input_merger_class_name");
                    int iF5 = e.f(cVarJ0, "input");
                    int iF6 = e.f(cVarJ0, "output");
                    int iF7 = e.f(cVarJ0, "initial_delay");
                    int iF8 = e.f(cVarJ0, "interval_duration");
                    int iF9 = e.f(cVarJ0, "flex_duration");
                    int iF10 = e.f(cVarJ0, "run_attempt_count");
                    int iF11 = e.f(cVarJ0, "backoff_policy");
                    int iF12 = e.f(cVarJ0, "backoff_delay_duration");
                    int iF13 = e.f(cVarJ0, "last_enqueue_time");
                    int iF14 = e.f(cVarJ0, "minimum_retention_duration");
                    int iF15 = e.f(cVarJ0, "schedule_requested_at");
                    int iF16 = e.f(cVarJ0, "run_in_foreground");
                    int iF17 = e.f(cVarJ0, "out_of_quota_policy");
                    int iF18 = e.f(cVarJ0, "period_count");
                    int iF19 = e.f(cVarJ0, "generation");
                    int iF20 = e.f(cVarJ0, "next_schedule_time_override");
                    int iF21 = e.f(cVarJ0, "next_schedule_time_override_generation");
                    int iF22 = e.f(cVarJ0, DownloadService.KEY_STOP_REASON);
                    int iF23 = e.f(cVarJ0, "trace_tag");
                    int iF24 = e.f(cVarJ0, "backoff_on_system_interruptions");
                    int iF25 = e.f(cVarJ0, "required_network_type");
                    int iF26 = e.f(cVarJ0, "required_network_request");
                    int iF27 = e.f(cVarJ0, "requires_charging");
                    int iF28 = e.f(cVarJ0, "requires_device_idle");
                    int iF29 = e.f(cVarJ0, "requires_battery_not_low");
                    int iF30 = e.f(cVarJ0, "requires_storage_not_low");
                    int iF31 = e.f(cVarJ0, "trigger_content_update_delay");
                    int iF32 = e.f(cVarJ0, "trigger_max_content_delay");
                    int iF33 = e.f(cVarJ0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(iF);
                        int i11 = iF14;
                        ArrayList arrayList2 = arrayList;
                        C.b bVarF = X.f((int) cVarJ0.n0(iF2));
                        String strY1 = cVarJ0.y0(iF3);
                        String strY2 = cVarJ0.y0(iF4);
                        byte[] bArrI0 = cVarJ0.i0(iF5);
                        b bVar = b.f34062b;
                        b bVarA = b.C0407b.a(bArrI0);
                        b bVarA2 = b.C0407b.a(cVarJ0.i0(iF6));
                        long jN0 = cVarJ0.n0(iF7);
                        long jN1 = cVarJ0.n0(iF8);
                        long jN2 = cVarJ0.n0(iF9);
                        int iN0 = (int) cVarJ0.n0(iF10);
                        EnumC1641a enumC1641aC = X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(iF13);
                        long jN5 = cVarJ0.n0(i11);
                        int i12 = iF15;
                        long jN6 = cVarJ0.n0(i12);
                        int i13 = iF;
                        int i14 = iF13;
                        int i15 = iF16;
                        int i16 = iF2;
                        boolean z10 = ((int) cVarJ0.n0(i15)) != 0;
                        int i17 = iF17;
                        A aE = X.e((int) cVarJ0.n0(i17));
                        int i18 = iF18;
                        int iN1 = (int) cVarJ0.n0(i18);
                        int i19 = iF19;
                        int iN2 = (int) cVarJ0.n0(i19);
                        int i20 = iF20;
                        long jN7 = cVarJ0.n0(i20);
                        int i21 = iF21;
                        int iN3 = (int) cVarJ0.n0(i21);
                        int i22 = iF22;
                        int iN4 = (int) cVarJ0.n0(i22);
                        int i23 = iF23;
                        String strY3 = cVarJ0.N(i23) ? null : cVarJ0.y0(i23);
                        int i24 = iF24;
                        Integer numValueOf = cVarJ0.N(i24) ? null : Integer.valueOf((int) cVarJ0.n0(i24));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        int i25 = iF25;
                        s sVarD = X.d((int) cVarJ0.n0(i25));
                        int i26 = iF26;
                        h hVarJ = X.j(cVarJ0.i0(i26));
                        iF25 = i25;
                        iF26 = i26;
                        int i27 = iF27;
                        boolean z11 = ((int) cVarJ0.n0(i27)) != 0;
                        iF27 = i27;
                        int i28 = iF28;
                        boolean z12 = ((int) cVarJ0.n0(i28)) != 0;
                        int i29 = iF29;
                        boolean z13 = ((int) cVarJ0.n0(i29)) != 0;
                        iF29 = i29;
                        int i30 = iF30;
                        int i31 = iF31;
                        int i32 = iF32;
                        int i33 = iF33;
                        iF33 = i33;
                        cVar = cVarJ0;
                        try {
                            arrayList2.add(new z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(hVarJ, sVarD, z11, z12, z13, ((int) cVarJ0.n0(i30)) != 0, cVarJ0.n0(i31), cVarJ0.n0(i32), X.a(cVarJ0.i0(i33))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, boolValueOf));
                            iF2 = i16;
                            iF16 = i15;
                            iF20 = i20;
                            iF21 = i21;
                            iF23 = i23;
                            iF28 = i28;
                            arrayList = arrayList2;
                            cVarJ0 = cVar;
                            iF31 = i31;
                            iF30 = i30;
                            iF14 = i11;
                            iF17 = i17;
                            iF19 = i19;
                            iF22 = i22;
                            iF24 = i24;
                            iF = i13;
                            iF32 = i32;
                            iF15 = i12;
                            iF13 = i14;
                            iF18 = i18;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar.close();
                            throw th;
                        }
                        break;
                    }
                    c cVar2 = cVarJ0;
                    ArrayList arrayList3 = arrayList;
                    cVar2.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    th = th3;
                    cVar = cVarJ0;
                }
                break;
            case 6:
                List list = (List) obj;
                Object obj2 = list.get(1);
                kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                D0 d10 = ((Boolean) obj2).booleanValue() ? D0.Vertical : D0.Horizontal;
                Object obj3 = list.get(0);
                kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new J1(d10, ((Float) obj3).floatValue());
            case 7:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i34 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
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
                d it2 = (d) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return Integer.valueOf(it2.f65124a);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                p507z1.I i35 = H.f86264s;
                Boolean bool = Boolean.FALSE;
                kotlin.jvm.internal.l.c(obj4, bool);
                K1.h hVar = obj4 != null ? (K1.h) i35.f86275b.invoke(obj4) : null;
                kotlin.jvm.internal.l.d(hVar);
                Object obj5 = list2.get(1);
                p507z1.I i36 = H.f86265t;
                kotlin.jvm.internal.l.c(obj5, bool);
                j jVar = obj5 != null ? (j) i36.f86275b.invoke(obj5) : null;
                kotlin.jvm.internal.l.d(jVar);
                Object obj6 = list2.get(2);
                r[] rVarArr = p.f14408b;
                p507z1.I i37 = H.f86268x;
                kotlin.jvm.internal.l.c(obj6, bool);
                p pVar = obj6 != null ? (p) i37.f86275b.invoke(obj6) : null;
                kotlin.jvm.internal.l.d(pVar);
                Object obj7 = list2.get(3);
                m mVar = m.f9884c;
                m mVar2 = (kotlin.jvm.internal.l.c(obj7, bool) || obj7 == null) ? null : (m) ((l) H.f86258m.f11357b).invoke(obj7);
                Object obj8 = list2.get(4);
                B b10 = B.f86235c;
                B b11 = (kotlin.jvm.internal.l.c(obj8, bool) || obj8 == null) ? null : (B) ((l) K.f86276a.f11357b).invoke(obj8);
                Object obj9 = list2.get(5);
                f fVar = f.f9864d;
                f fVar2 = (kotlin.jvm.internal.l.c(obj9, bool) || obj9 == null) ? null : (f) ((l) H.f86243C.f11357b).invoke(obj9);
                Object obj10 = list2.get(6);
                K1.e eVar = (kotlin.jvm.internal.l.c(obj10, bool) || obj10 == null) ? null : (K1.e) ((l) K.f86278c.f11357b).invoke(obj10);
                kotlin.jvm.internal.l.d(eVar);
                Object obj11 = list2.get(7);
                p507z1.I i38 = H.f86266u;
                kotlin.jvm.internal.l.c(obj11, bool);
                K1.d dVar = obj11 != null ? (K1.d) i38.f86275b.invoke(obj11) : null;
                kotlin.jvm.internal.l.d(dVar);
                Object obj12 = list2.get(8);
                return new C7036y(hVar.f9874a, jVar.f9879a, pVar.f14410a, mVar2, b11, fVar2, eVar.f9863a, dVar.f9860a, (kotlin.jvm.internal.l.c(obj12, bool) || obj12 == null) ? null : (n) ((l) K.f86279d.f11357b).invoke(obj12));
        }
    }
}
