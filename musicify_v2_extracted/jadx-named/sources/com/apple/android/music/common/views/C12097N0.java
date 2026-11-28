package com.apple.android.music.common.views;

import android.content.Context;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p276N2.C3813j;
import p419U0.C6543c;
import p660gk.C18831z;
import p786o1.C21008k;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p941x0.C24818j0;

/* JADX INFO: renamed from: com.apple.android.music.common.views.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12097N0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43608a;

    public /* synthetic */ C12097N0(int i10) {
        this.f43608a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f43608a) {
            case 0:
                int i10 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                return Unit.f64582a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment.m18999u1().setUseDefaultBandwidthMeter(zBooleanValue);
                return Unit.f64582a;
            case 2:
                return AMSKit._get_externalAppIntegrityProvider_$lambda$17((Session) obj);
            case 3:
                return SendSMSViewKt.SendSMSView$lambda$4$lambda$3$lambda$2((C18831z) obj);
            case 4:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                return C0354c.m568l(C3813j.m5809a(context, "media_preferences"));
            case 5:
                C24249H.m30466f((InterfaceC24253L) obj);
                return Unit.f64582a;
            case 6:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
                C24818j0 c24818j0 = (C24818j0) interfaceC20971L0;
                c24818j0.f84466M = false;
                C21008k.m27770g(c24818j0).m27572Q();
                return Boolean.FALSE;
            case 7:
                List it = (List) obj;
                C19981l.m26525g(it, "it");
                return RelationshipMapSerializer.INSTANCE;
            default:
                if (C19981l.m26521c(obj, Boolean.FALSE)) {
                    return new C6543c(9205357640488583168L);
                }
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                C19981l.m26522d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                Float f11 = obj3 != null ? (Float) obj3 : null;
                C19981l.m26522d(f11);
                return new C6543c((((long) Float.floatToRawIntBits(f11.floatValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloatValue)) << 32));
        }
    }

    public /* synthetic */ C12097N0(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f43608a = 1;
    }
}
