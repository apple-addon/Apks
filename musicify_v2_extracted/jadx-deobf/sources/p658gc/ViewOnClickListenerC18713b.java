package p658gc;

import android.view.View;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: renamed from: gc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC18713b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AmplifyRedeemCodeFragment.C10619a f60264a;

    public ViewOnClickListenerC18713b(AmplifyRedeemCodeFragment.C10619a c10619a) {
        this.f60264a = c10619a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AmplifyRedeemCodeFragment.C10619a c10619a = this.f60264a;
        if (c10619a != null) {
            c10619a.m15224a();
        }
    }
}
