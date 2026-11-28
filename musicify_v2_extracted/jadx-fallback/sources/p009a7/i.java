package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f28838b;

    public /* synthetic */ i(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f28837a = r2
            r0.f28838b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f28837a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            androidx.fragment.app.o r2 = r2.f28838b
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r2 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment) r2
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.g1(r2, r3)
            return
        Ld:
            androidx.fragment.app.o r2 = r2.f28838b
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r2 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r2
            com.apple.android.music.common.views.CustomEditText r3 = r2.f38315d
            r0 = 0
            if (r3 == 0) goto L1b
            android.text.Editable r3 = r3.getText()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            java.util.Objects.toString(r3)
            r2.dismissKeyboard()
            com.apple.android.music.common.views.CustomEditText r3 = r2.f38315d
            if (r3 == 0) goto L31
            android.text.Editable r3 = r3.getText()
            if (r3 == 0) goto L31
            java.lang.String r3 = r3.toString()
            goto L32
        L31:
            r3 = r0
        L32:
            if (r3 == 0) goto L6a
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L3b
            goto L6a
        L3b:
            gc.d r3 = p144gc.d.d()
            android.content.Context r1 = r2.getContext()
            r3.getClass()
            boolean r3 = p144gc.d.f(r1)
            if (r3 != 0) goto L5b
            gc.d r3 = p144gc.d.d()
            android.content.Context r2 = r2.getContext()
            r3.getClass()
            p144gc.d.i(r2)
            goto L6a
        L5b:
            com.apple.android.music.common.views.CustomEditText r3 = r2.f38315d
            if (r3 == 0) goto L63
            android.text.Editable r0 = r3.getText()
        L63:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            r2.s1(r3)
        L6a:
            return
    }
}
