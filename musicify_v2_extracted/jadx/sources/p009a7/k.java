package p009a7;

import android.view.KeyEvent;
import android.widget.TextView;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AmplifyRedeemCodeFragment f28842a;

    public k(AmplifyRedeemCodeFragment amplifyRedeemCodeFragment) {
        this.f28842a = amplifyRedeemCodeFragment;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66) {
            return false;
        }
        this.f28842a.dismissKeyboard();
        return true;
    }
}
