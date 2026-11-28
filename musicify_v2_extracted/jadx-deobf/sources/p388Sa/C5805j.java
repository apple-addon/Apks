package p388Sa;

import com.apple.android.music.R;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import kotlin.Unit;
import mh.C20688g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5805j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19543a;

    public /* synthetic */ C5805j(int i10) {
        this.f19543a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19543a) {
            case 0:
                return AccountSettingsViewModel.mediaApi_delegate$lambda$0();
            case 1:
                return SDKLinkedAppsSettingsViewModel.mediaApi_delegate$lambda$0();
            case 2:
                return Unit.f64582a;
            case 3:
                return SongCreditsViewModel._songCreditsLiveData_delegate$lambda$0();
            case 4:
                return new C20688g();
            case 5:
                return Integer.valueOf(R.drawable.placeholder_artist);
            default:
                return Unit.f64582a;
        }
    }
}
