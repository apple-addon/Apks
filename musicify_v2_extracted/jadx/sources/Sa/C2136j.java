package Sa;

import com.apple.android.music.R;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import kotlin.Unit;
import p268mh.C5510g;

/* JADX INFO: renamed from: Sa.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2136j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19296a;

    public /* synthetic */ C2136j(int i10) {
        this.f19296a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19296a) {
            case 0:
                return AccountSettingsViewModel.mediaApi_delegate$lambda$0();
            case 1:
                return SDKLinkedAppsSettingsViewModel.mediaApi_delegate$lambda$0();
            case 2:
                return Unit.f62964a;
            case 3:
                return SongCreditsViewModel._songCreditsLiveData_delegate$lambda$0();
            case 4:
                return new C5510g();
            case 5:
                return Integer.valueOf(R.drawable.placeholder_artist);
            default:
                return Unit.f62964a;
        }
    }
}
