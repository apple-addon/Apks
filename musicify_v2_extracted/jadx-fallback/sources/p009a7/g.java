package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f28834b;

    public /* synthetic */ g(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f28833a = r2
            r0.f28834b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            androidx.fragment.app.o r2 = r1.f28834b
            int r1 = r1.f28833a
            switch(r1) {
                case 0: goto L18;
                default: goto L7;
            }
        L7:
            com.apple.android.music.commerce.activities.SonosAppleFragment r2 = (com.apple.android.music.commerce.activities.SonosAppleFragment) r2
            com.apple.android.music.commerce.SonosViewModel r1 = r2.e1()
            java.lang.String r0 = "User Cancelled"
            android.content.Intent r1 = r1.getErrorIntent(r0)
            r0 = 0
            r2.d1(r0, r1)
            return
        L18:
            int r1 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r2 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r2
            r2.finish()
            return
    }
}
