package Bc;

import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1235a;

    public /* synthetic */ c(int i10) {
        this.f1235a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1235a) {
            case 0:
                return ((AMSAnyMapImpl) obj).wrap();
            case 1:
                ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f49374l0;
                return Unit.f62964a;
            default:
                return AMSKit._get_samplingProvider_$lambda$12((Session) obj);
        }
    }
}
