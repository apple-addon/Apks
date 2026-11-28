package p009a7;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.activities.SonosAppleFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f28834b;

    public /* synthetic */ g(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f28833a = i10;
        this.f28834b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f28834b;
        switch (this.f28833a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC2867o).finish();
                break;
            default:
                SonosAppleFragment sonosAppleFragment = (SonosAppleFragment) componentCallbacksC2867o;
                sonosAppleFragment.d1(0, sonosAppleFragment.e1().getErrorIntent("User Cancelled"));
                break;
        }
    }
}
