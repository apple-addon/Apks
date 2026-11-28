package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements android.widget.TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.amplify.AmplifyRedeemCodeFragment f28842a;

    public k(com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f28842a = r1
            return
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
            r0 = this;
            if (r3 == 0) goto L17
            int r1 = r3.getAction()
            if (r1 != 0) goto L17
            int r1 = r3.getKeyCode()
            r2 = 66
            if (r1 != r2) goto L17
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r0 = r0.f28842a
            r0.dismissKeyboard()
            r0 = 1
            return r0
        L17:
            r0 = 0
            return r0
    }
}
