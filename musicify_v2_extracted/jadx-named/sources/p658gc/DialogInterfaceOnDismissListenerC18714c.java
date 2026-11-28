package p658gc;

import android.content.DialogInterface;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: renamed from: gc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DialogInterfaceOnDismissListenerC18714c implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AmplifyRedeemCodeFragment.C10619a f60265a;

    public DialogInterfaceOnDismissListenerC18714c(AmplifyRedeemCodeFragment.C10619a c10619a) {
        this.f60265a = c10619a;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60265a.m15224a();
    }
}
