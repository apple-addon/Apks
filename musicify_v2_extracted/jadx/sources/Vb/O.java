package Vb;

import android.net.Uri;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.google.gson.GsonBuilder;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23819a;

    public /* synthetic */ O(int i10) {
        this.f23819a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23819a) {
            case 0:
                return C4.f.h(Boolean.TRUE);
            case 1:
                return PlaylistViewModel.mTrackSuggestionsResult_delegate$lambda$1();
            case 2:
                return Button.NotificationClicksTypes._init_$_anonymous_();
            case 3:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                int i11 = 100 / 0;
                return Unit.f62964a;
            case 4:
                return Unit.f62964a;
            case 5:
                return new GsonBuilder().registerTypeAdapter(Uri.class, new p203jb.t()).create();
            case 6:
                return "classical app bar button";
            case 7:
                return Unit.f62964a;
            default:
                return p486y0.X.f84530a;
        }
    }
}
