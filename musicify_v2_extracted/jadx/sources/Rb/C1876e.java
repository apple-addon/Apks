package Rb;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.Q0;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.anthem.PositionType;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse;
import kotlin.Unit;
import p033b9.d0;
import p506z0.E1;

/* JADX INFO: renamed from: Rb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1876e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16997a;

    public /* synthetic */ C1876e(int i10) {
        this.f16997a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16997a) {
            case 0:
                n.a("LocalMediaEntityLockupFactory");
                throw null;
            case 1:
                E1 e10 = X2.j.f25516a;
                return null;
            case 2:
                int i10 = d0.f35500d;
                return Unit.f62964a;
            case 3:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.a();
                return new Q0();
            case 4:
                return CommerceBaseResponse._childSerializers$_anonymous_();
            default:
                return PositionType._init_$_anonymous_();
        }
    }
}
