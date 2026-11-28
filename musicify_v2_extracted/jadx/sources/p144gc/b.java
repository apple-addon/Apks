package p144gc;

import android.view.View;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AmplifyRedeemCodeFragment.a f58707a;

    public b(AmplifyRedeemCodeFragment.a aVar) {
        this.f58707a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AmplifyRedeemCodeFragment.a aVar = this.f58707a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
