package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3664w implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44298b;

    public /* synthetic */ ViewOnClickListenerC3664w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44297a = r2
            r0.f44298b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r11) {
            r10 = this;
            java.lang.Object r0 = r10.f44298b
            int r10 = r10.f44297a
            switch(r10) {
                case 0: goto L42;
                case 1: goto L14;
                default: goto L7;
            }
        L7:
            com.google.android.material.search.SearchView r0 = (com.google.android.material.search.SearchView) r0
            android.widget.EditText r10 = r0.f54972k
            java.lang.String r11 = ""
            r10.setText(r11)
            r0.i()
            return
        L14:
            int r10 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            android.content.Context r10 = r11.getContext()
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            r0.getClass()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.String r1 = "id"
            java.lang.String r2 = "FavoriteArtists"
            java.util.HashMap r1 = J3.B.b(r1, r2)
            java.lang.String r3 = "locationType"
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            r1.put(r3, r4)
            java.lang.String r3 = "name"
            r1.put(r3, r2)
            r11.add(r1)
            com.apple.android.music.metrics.b.x(r10, r11)
            r0.s1()
            return
        L42:
            int r10 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            Q7.e r0 = (Q7.e) r0
            oi.a<kotlin.Unit> r10 = r0.f15705h
            if (r10 == 0) goto L4d
            r10.invoke()
        L4d:
            android.content.Context r1 = r11.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 0
            r7 = 0
            java.lang.String r4 = "Close"
            r5 = 0
            r8 = 0
            java.lang.String r9 = r0.f15699b
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }
}
