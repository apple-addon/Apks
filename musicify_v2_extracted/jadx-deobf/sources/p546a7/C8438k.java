package p546a7;

import android.view.KeyEvent;
import android.widget.TextView;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;

/* JADX INFO: renamed from: a7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8438k implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AmplifyRedeemCodeFragment f29252a;

    public C8438k(AmplifyRedeemCodeFragment amplifyRedeemCodeFragment) {
        this.f29252a = amplifyRedeemCodeFragment;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66) {
            return false;
        }
        this.f29252a.dismissKeyboard();
        return true;
    }
}
