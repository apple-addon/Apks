package p009a7;

import E1.M;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f28836b;

    public /* synthetic */ h(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f28835a = i10;
        this.f28836b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f28836b;
        switch (this.f28835a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC2867o).finish();
                break;
            case 1:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) componentCallbacksC2867o;
                if (playlistFragment.isAdded()) {
                    M.g(playlistFragment).f();
                }
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$2((CastControllerDialogFragment) componentCallbacksC2867o, view);
                break;
        }
    }
}
