package N0;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12652a;

    public /* synthetic */ i(int i10) {
        this.f12652a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f12652a) {
            case 0:
                E1 e10 = j.f12653a;
                return null;
            case 1:
                int i10 = AlbumFragment.f38618a0;
                return p042bi.o.v(new p160h8.a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
            case 2:
                return Payload.NotificationType._init_$_anonymous_();
            case 3:
                return SocialBadgingViewModel.mMediaApi_delegate$lambda$1();
            default:
                return "Error approving all follow requests";
        }
    }
}
