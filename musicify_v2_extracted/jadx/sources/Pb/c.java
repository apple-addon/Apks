package Pb;

import Gj.A;
import Gj.C1149a;
import O1.r;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import p020ai.v;
import p024b0.C3056x1;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15365a;

    public /* synthetic */ c(int i10) {
        this.f15365a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f15365a) {
            case 0:
                int i10 = ((v) obj).f29122a & 255;
                C1149a.h(16);
                String string = Integer.toString(i10, 16);
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return A.T(string, 2, '0');
            case 1:
                int i11 = VocalAttenuationControl.f42483T;
                Objects.toString((Throwable) obj);
                return Unit.f62964a;
            case 2:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment.u1().setBitStreamSwitching(zBooleanValue);
                return Unit.f62964a;
            case 4:
                return AMSKit._get_fairPlayDeviceIdentityProvider_$lambda$16((Session) obj);
            case 5:
                Y5.b.AbstractC0289b.C0290b it = (Y5.b.AbstractC0289b.C0290b) obj;
                kotlin.jvm.internal.l.g(it, "it");
                p178i6.e eVar = it.f26729b;
                Objects.toString(eVar.f59581b.f59591b);
                Objects.toString(eVar.f59582c);
                return Unit.f62964a;
            case 6:
                Map.Entry it2 = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return it2.getKey() + "=" + it2.getValue();
            case 7:
                return Unit.f62964a;
            case 8:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.d(new C3056x1(4));
            default:
                if (kotlin.jvm.internal.l.c(obj, 0)) {
                    return new r(8589934592L);
                }
                return kotlin.jvm.internal.l.c(obj, 1) ? new r(4294967296L) : new r(0L);
        }
    }

    public /* synthetic */ c(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f15365a = 3;
    }
}
