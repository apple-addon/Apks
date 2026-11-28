package p343Q7;

import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p292Nj.C4087Y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19328B;
import p710j8.EnumC19337K;
import p712ja.C19458r;
import p803oi.InterfaceC21222a;
import sc.C23176q;

/* JADX INFO: renamed from: Q7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4747f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15905a;

    public /* synthetic */ C4747f(int i10) {
        this.f15905a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f15905a) {
            case 0:
                return ActionBannerViewModel.actionBannerResult_delegate$lambda$0();
            case 1:
                return Unit.f64582a;
            case 2:
                return "updateSharedPlaylists(): PUT rejected";
            case 3:
                return AddMusicSuggestionsViewModel.mEditSessionForPlaylistLiveData_delegate$lambda$0();
            case 4:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                C19328B c19328b = new C19328B(51.5072d, -0.12776d, true, EnumC19337K.LOCALITY);
                C19458r.m25812h(c19328b, "London");
                C19458r.m25814j(c19328b, "London");
                return Unit.f64582a;
            case 5:
                C7858c c7858c = C4087Y.f13770a;
                return ExecutorC7857b.f26834b;
            default:
                return C23176q.f77375f;
        }
    }
}
