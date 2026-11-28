package p326Pb;

import ai.C8545v;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p295O1.C4304r;
import p378S0.C5656f;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p503Y5.C7919b;
import p558b0.C9733x1;
import p688i6.C19100e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Pb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4601c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15555a;

    public /* synthetic */ C4601c(int i10) {
        this.f15555a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f15555a) {
            case 0:
                int i10 = ((C8545v) obj).f29536a & 255;
                C1710a.m2894h(16);
                String string = Integer.toString(i10, 16);
                C19981l.m26524f(string, "toString(...)");
                return C1708A.m2863T(string, 2, '0');
            case 1:
                int i11 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                return Unit.f64582a;
            case 2:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment.m18999u1().setBitStreamSwitching(zBooleanValue);
                return Unit.f64582a;
            case 4:
                return AMSKit._get_fairPlayDeviceIdentityProvider_$lambda$16((Session) obj);
            case 5:
                C7919b.b.C26068b it = (C7919b.b.C26068b) obj;
                C19981l.m26525g(it, "it");
                C19100e c19100e = it.f27092b;
                Objects.toString(c19100e.f61144b.f61154b);
                Objects.toString(c19100e.f61145c);
                return Unit.f64582a;
            case 6:
                Map.Entry it2 = (Map.Entry) obj;
                C19981l.m26525g(it2, "it");
                return it2.getKey() + "=" + it2.getValue();
            case 7:
                return Unit.f64582a;
            case 8:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.m8254d(new C9733x1(4));
            default:
                if (C19981l.m26521c(obj, 0)) {
                    return new C4304r(8589934592L);
                }
                return C19981l.m26521c(obj, 1) ? new C4304r(4294967296L) : new C4304r(0L);
        }
    }

    public /* synthetic */ C4601c(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f15555a = 3;
    }
}
