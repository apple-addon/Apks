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
import p291o1.C5571k;
import p466x0.C6741j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42408a;

    public /* synthetic */ N0(int i10) {
        this.f42408a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f42408a) {
            case 0:
                int i10 = VocalAttenuationControl.f42483T;
                Objects.toString((Throwable) obj);
                return Unit.f62964a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i11 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment.u1().setUseDefaultBandwidthMeter(zBooleanValue);
                return Unit.f62964a;
            case 2:
                return AMSKit._get_externalAppIntegrityProvider_$lambda$17((Session) obj);
            case 3:
                return SendSMSViewKt.SendSMSView$lambda$4$lambda$3$lambda$2((gk.z) obj);
            case 4:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                return Bd.c.l(N2.j.a(context, "media_preferences"));
            case 5:
                p447w1.H.f((p447w1.L) obj);
                return Unit.f62964a;
            case 6:
                p291o1.L0 l10 = (p291o1.L0) obj;
                kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
                C6741j0 c6741j0 = (C6741j0) l10;
                c6741j0.f82620M = false;
                C5571k.g(c6741j0).Q();
                return Boolean.FALSE;
            case 7:
                List it = (List) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return RelationshipMapSerializer.INSTANCE;
            default:
                if (kotlin.jvm.internal.l.c(obj, Boolean.FALSE)) {
                    return new U0.c(9205357640488583168L);
                }
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                kotlin.jvm.internal.l.d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                Float f11 = obj3 != null ? (Float) obj3 : null;
                kotlin.jvm.internal.l.d(f11);
                return new U0.c((((long) Float.floatToRawIntBits(f11.floatValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloatValue)) << 32));
        }
    }

    public /* synthetic */ N0(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f42408a = 1;
    }
}
