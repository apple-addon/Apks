package p144gc;

import android.content.DialogInterface;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AmplifyRedeemCodeFragment.a f58708a;

    public c(AmplifyRedeemCodeFragment.a aVar) {
        this.f58708a = aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f58708a.a();
    }
}
