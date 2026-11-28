package p368Rb;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.anthem.PositionType;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse;
import kotlin.Unit;
import p480X2.C7607j;
import p567b9.AbstractC9881d0;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Rb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5059e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17213a;

    public /* synthetic */ C5059e(int i10) {
        this.f17213a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17213a) {
            case 0:
                C5068n.m7361a("LocalMediaEntityLockupFactory");
                throw null;
            case 1:
                C25519E1 c25519e1 = C7607j.f25861a;
                return null;
            case 2:
                int i10 = AbstractC9881d0.f36047d;
                return Unit.f64582a;
            case 3:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a();
                return new C11562Q0();
            case 4:
                return CommerceBaseResponse._childSerializers$_anonymous_();
            default:
                return PositionType._init_$_anonymous_();
        }
    }
}
