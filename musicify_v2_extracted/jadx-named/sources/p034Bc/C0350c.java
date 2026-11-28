package p034Bc;

import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Bc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0350c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1217a;

    public /* synthetic */ C0350c(int i10) {
        this.f1217a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1217a) {
            case 0:
                return ((AMSAnyMapImpl) obj).wrap();
            case 1:
                ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f50743l0;
                return Unit.f64582a;
            default:
                return AMSKit._get_samplingProvider_$lambda$12((Session) obj);
        }
    }
}
