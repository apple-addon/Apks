package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28828b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f28827a = r2
            r0.f28828b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            java.lang.Object r1 = r0.f28828b
            int r0 = r0.f28827a
            switch(r0) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            ei.g r1 = (p108ei.g) r1
            r1.resumeWith(r0)
            return
        Lf:
            int r0 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r1
            java.lang.String r0 = r1.f38320j
            if (r0 == 0) goto L21
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L1e
            goto L21
        L1e:
            r1.finish()
        L21:
            return
    }
}
