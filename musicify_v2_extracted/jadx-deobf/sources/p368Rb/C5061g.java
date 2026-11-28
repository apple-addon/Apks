package p368Rb;

import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse;
import kotlin.Unit;
import p480X2.C7607j;
import p632f3.C18386d;
import p803oi.InterfaceC21222a;
import p822q0.C21803h1;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Rb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5061g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17215a;

    public /* synthetic */ C5061g(int i10) {
        this.f17215a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17215a) {
            case 0:
                C5068n.m7361a("LocalActiveHlsMotionManagerRegistry");
                throw null;
            case 1:
                return Unit.f64582a;
            case 2:
                C25519E1 c25519e1 = C7607j.f25861a;
                return C18386d.f59413B;
            case 3:
                return EditorialGroupingPageViewModel.epoxyBundle_delegate$lambda$0();
            case 4:
                String str = PlayerSongViewFragment.f47959t0;
                return Unit.f64582a;
            case 5:
                return DeviceOffersResponse._childSerializers$_anonymous_();
            case 6:
                return Unit.f64582a;
            default:
                return new C21803h1();
        }
    }
}
