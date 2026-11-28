package Rb;

import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse;
import kotlin.Unit;
import p331q0.h1;
import p506z0.E1;

/* JADX INFO: renamed from: Rb.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1878g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16999a;

    public /* synthetic */ C1878g(int i10) {
        this.f16999a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16999a) {
            case 0:
                n.a("LocalActiveHlsMotionManagerRegistry");
                throw null;
            case 1:
                return Unit.f62964a;
            case 2:
                E1 e10 = X2.j.f25516a;
                return p114f3.d.f57871B;
            case 3:
                return EditorialGroupingPageViewModel.epoxyBundle_delegate$lambda$0();
            case 4:
                String str = PlayerSongViewFragment.f46687t0;
                return Unit.f62964a;
            case 5:
                return DeviceOffersResponse._childSerializers$_anonymous_();
            case 6:
                return Unit.f62964a;
            default:
                return new h1();
        }
    }
}
