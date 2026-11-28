package p449Vb;

import android.net.Uri;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.google.gson.GsonBuilder;
import kotlin.Unit;
import p048C4.C0558f;
import p713jb.C19495t;
import p803oi.InterfaceC21222a;
import p963y0.C25244X;

/* JADX INFO: renamed from: Vb.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7110O implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24129a;

    public /* synthetic */ C7110O(int i10) {
        this.f24129a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f24129a) {
            case 0:
                return C0558f.m1093h(Boolean.TRUE);
            case 1:
                return PlaylistViewModel.mTrackSuggestionsResult_delegate$lambda$1();
            case 2:
                return Button.NotificationClicksTypes._init_$_anonymous_();
            case 3:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                int i11 = 100 / 0;
                return Unit.f64582a;
            case 4:
                return Unit.f64582a;
            case 5:
                return new GsonBuilder().registerTypeAdapter(Uri.class, new C19495t()).create();
            case 6:
                return "classical app bar button";
            case 7:
                return Unit.f64582a;
            default:
                return C25244X.f86404a;
        }
    }
}
