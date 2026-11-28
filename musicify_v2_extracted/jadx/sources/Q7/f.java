package Q7;

import Nj.Y;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p200j8.B;
import p200j8.K;
import p202ja.r;
import p383sc.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15709a;

    public /* synthetic */ f(int i10) {
        this.f15709a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f15709a) {
            case 0:
                return ActionBannerViewModel.actionBannerResult_delegate$lambda$0();
            case 1:
                return Unit.f62964a;
            case 2:
                return "updateSharedPlaylists(): PUT rejected";
            case 3:
                return AddMusicSuggestionsViewModel.mEditSessionForPlaylistLiveData_delegate$lambda$0();
            case 4:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                B b10 = new B(51.5072d, -0.12776d, true, K.LOCALITY);
                r.h(b10, "London");
                r.j(b10, "London");
                return Unit.f62964a;
            case 5:
                Xj.c cVar = Y.f13596a;
                return Xj.b.f26480b;
            default:
                return q.f75641f;
        }
    }
}
