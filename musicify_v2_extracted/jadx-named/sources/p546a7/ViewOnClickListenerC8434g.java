package p546a7;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.activities.SonosAppleFragment;

/* JADX INFO: renamed from: a7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8434g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f29244b;

    public /* synthetic */ ViewOnClickListenerC8434g(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f29243a = i10;
        this.f29244b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f29244b;
        switch (this.f29243a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                ((AmplifyRedeemCodeFragment) componentCallbacksC9028o).finish();
                break;
            default:
                SonosAppleFragment sonosAppleFragment = (SonosAppleFragment) componentCallbacksC9028o;
                sonosAppleFragment.m15630d1(0, sonosAppleFragment.m15631e1().getErrorIntent("User Cancelled"));
                break;
        }
    }
}
