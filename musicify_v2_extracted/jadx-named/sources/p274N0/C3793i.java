package p274N0;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: N0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3793i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12806a;

    public /* synthetic */ C3793i(int i10) {
        this.f12806a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f12806a) {
            case 0:
                C25519E1 c25519e1 = C3794j.f12807a;
                return null;
            case 1:
                int i10 = AlbumFragment.f39787a0;
                return C10076o.m14392v(new C18884a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
            case 2:
                return Payload.NotificationType._init_$_anonymous_();
            case 3:
                return SocialBadgingViewModel.mMediaApi_delegate$lambda$1();
            default:
                return "Error approving all follow requests";
        }
    }
}
