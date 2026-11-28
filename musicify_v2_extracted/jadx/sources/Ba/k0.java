package Ba;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt;
import kotlin.Unit;
import p446w0.C6442l;
import p446w0.C6492s1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1155a;

    public /* synthetic */ k0(int i10) {
        this.f1155a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f1155a) {
            case 0:
                return Integer.valueOf(com.apple.android.music.U.a().getColor(R.color.apple_material_background));
            case 1:
                int i10 = p033b9.Z.f35461c;
                return Unit.f62964a;
            case 2:
                return AddMusicSuggestionsViewModel.mReplayTracksResult_delegate$lambda$4();
            case 3:
                return WebContainerViewThemeKt.LocalOriginalAMSUIKitTheme$lambda$0();
            case 4:
                return Unit.f62964a;
            case 5:
                return ProgressAction._init_$_anonymous_();
            default:
                float f10 = C6442l.f79334a;
                return C6492s1.f79713a;
        }
    }
}
