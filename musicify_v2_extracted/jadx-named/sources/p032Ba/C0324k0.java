package p032Ba;

import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt;
import kotlin.Unit;
import p567b9.AbstractC9873Z;
import p803oi.InterfaceC21222a;
import p920w0.C24133l;
import p920w0.C24188s1;

/* JADX INFO: renamed from: Ba.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0324k0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1137a;

    public /* synthetic */ C0324k0(int i10) {
        this.f1137a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f1137a) {
            case 0:
                return Integer.valueOf(C10595U.m15213a().getColor(R.color.apple_material_background));
            case 1:
                int i10 = AbstractC9873Z.f36008c;
                return Unit.f64582a;
            case 2:
                return AddMusicSuggestionsViewModel.mReplayTracksResult_delegate$lambda$4();
            case 3:
                return WebContainerViewThemeKt.LocalOriginalAMSUIKitTheme$lambda$0();
            case 4:
                return Unit.f64582a;
            case 5:
                return ProgressAction._init_$_anonymous_();
            default:
                float f10 = C24133l.f81137a;
                return C24188s1.f81525a;
        }
    }
}
