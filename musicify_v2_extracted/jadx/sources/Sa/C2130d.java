package Sa;

import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorViewModel;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.radio2.RadioViewModel;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2130d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19272a;

    public /* synthetic */ C2130d(int i10) {
        this.f19272a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19272a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return AppleCuratorViewModel._groupingsLiveResult_delegate$lambda$1();
            case 2:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                return p042bi.o.v(new p160h8.a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
            case 3:
                return new ArrayList();
            case 4:
                return RadioViewModel.mCompDisposableDelegate$lambda$10();
            case 5:
                return "reload(): MediaApi returned no profile data";
            case 6:
                return Integer.valueOf(R.drawable.placeholder_smartplaylist);
            default:
                p506z0.T t9 = p393t3.a.f75870a;
                return null;
        }
    }
}
