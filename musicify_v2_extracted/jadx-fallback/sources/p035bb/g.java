package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35610b;

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35609a = r2
            r0.f35610b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f35609a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f35610b
            com.apple.android.music.search2.SearchLandingEpoxyController r2 = (com.apple.android.music.search2.SearchLandingEpoxyController) r2
            com.apple.android.music.search2.SearchLandingEpoxyController.h(r2, r3)
            return
        Ld:
            java.lang.Object r2 = r2.f35610b
            com.apple.android.music.social.lightidentity.a r2 = (com.apple.android.music.social.lightidentity.a) r2
            Sb.s1 r3 = r2.f50291d
            if (r3 == 0) goto L3f
            r0 = 2132019642(0x7f1409ba, float:1.9677625E38)
            java.lang.String r0 = r2.getString(r0)
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L35
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            if (r2 == 0) goto L35
            java.lang.String r1 = "android.hardware.camera.any"
            boolean r2 = r2.hasSystemFeature(r1)
            r1 = 1
            if (r2 != r1) goto L35
            r2 = 2130903074(0x7f030022, float:1.7412956E38)
            goto L38
        L35:
            r2 = 2130903075(0x7f030023, float:1.7412958E38)
        L38:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.b(r0, r2)
        L3f:
            return
    }
}
