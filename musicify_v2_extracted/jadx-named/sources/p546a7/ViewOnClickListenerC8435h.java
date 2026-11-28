package p546a7;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;
import p089E1.C0953M;

/* JADX INFO: renamed from: a7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8435h implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29245a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f29246b;

    public /* synthetic */ ViewOnClickListenerC8435h(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f29245a = i10;
        this.f29246b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f29246b;
        switch (this.f29245a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC9028o).finish();
                break;
            case 1:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) componentCallbacksC9028o;
                if (playlistFragment.isAdded()) {
                    C0953M.m1666g(playlistFragment).m6721f();
                }
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$2((CastControllerDialogFragment) componentCallbacksC9028o, view);
                break;
        }
    }
}
