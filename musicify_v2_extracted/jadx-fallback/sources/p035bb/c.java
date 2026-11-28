package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35598b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35597a = r2
            r0.f35598b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r6) {
            r5 = this;
            java.lang.Object r0 = r5.f35598b
            int r5 = r5.f35597a
            switch(r5) {
                case 0: goto L56;
                case 1: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.y(r0, r6)
            return
        Ld:
            int r5 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            android.content.Context r5 = r6.getContext()
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = p220k7.f.f61884a
            java.lang.String r3 = "id"
            r1.put(r3, r2)
            java.lang.String r3 = "locationType"
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            r1.put(r3, r4)
            java.lang.String r3 = "name"
            r1.put(r3, r2)
            r6.add(r1)
            com.apple.android.music.metrics.b.x(r5, r6)
            android.view.View r5 = r0.f47612d
            if (r5 == 0) goto L4f
            r6 = 8
            r5.setVisibility(r6)
            p202ja.C5107c.i()
            N8.d r5 = r0.impressionLogger
            r5.j(r2)
            N8.d r5 = r0.impressionLogger
            r5.l(r2)
            return
        L4f:
            java.lang.String r5 = "classicalPrestoTooltipViewLayout"
            kotlin.jvm.internal.l.m(r5)
            r5 = 0
            throw r5
        L56:
            com.apple.android.music.social.lightidentity.a r0 = (com.apple.android.music.social.lightidentity.a) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
    }
}
