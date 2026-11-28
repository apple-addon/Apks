package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9478b;

    public /* synthetic */ K0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9477a = r2
            r0.f9478b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r11.f9478b
            int r11 = r11.f9477a
            switch(r11) {
                case 0: goto Le3;
                case 1: goto Lcb;
                case 2: goto Lb8;
                case 3: goto Laf;
                case 4: goto L55;
                case 5: goto L40;
                case 6: goto L15;
                default: goto L9;
            }
        L9:
            la.v0 r2 = (p242la.C5382v0) r2
            oi.a<kotlin.Unit> r11 = r2.f64199h
            if (r11 == 0) goto L12
            r11.invoke()
        L12:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L15:
            N8.d r2 = (N8.d) r2
            if (r2 == 0) goto L3d
            java.lang.String r11 = p220k7.f.f61884a
            N8.c$b r11 = new N8.c$b
            r11.<init>()
            java.lang.String r0 = p220k7.f.f61884a
            r11.f13233a = r0
            r11.f13240h = r0
            java.lang.String r0 = "bubbleTip"
            r11.f13234b = r0
            r0 = -1
            r11.f13236d = r0
            long r0 = java.lang.System.currentTimeMillis()
            r11.b(r0)
            N8.c r11 = r11.a()
            java.lang.String r0 = "0"
            r2.h(r11, r0)
        L3d:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L40:
            int r11 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            com.apple.android.music.library.fragments.LibraryPinsFragment r2 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r2
            com.apple.android.music.library.LibraryPinsViewModel r11 = r2.z1()
            r11.updatePullToRefreshState(r1)
            com.apple.android.music.library.LibraryPinsViewModel r11 = r2.z1()
            r11.onRefresh()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L55:
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r3 = r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            r3.getClass()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r6)
            l8.a r11 = p240l8.a.CONCERN_TYPE_PLAYLIST_EDIT
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "concern_type"
            r6.putString(r0, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r3.A1()
            java.lang.String r11 = r11.getSessionId()
            java.lang.String r0 = "sessionID"
            r6.putString(r0, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r3.A1()
            java.lang.String r11 = r11.getRevisionId()
            java.lang.String r0 = "revisionID"
            r6.putString(r0, r11)
            O4.w r4 = E1.M.g(r3)
            r5 = 2131364164(0x7f0a0944, float:1.8348157E38)
            r9 = 12
            r7 = 0
            r8 = 0
            M9.p.p(r4, r5, r6, r7, r8, r9)
            r3.D1()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORT
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r7 = r3.getMetricPageId()
            r8 = 0
            r9 = 0
            java.lang.String r6 = "contextualAction"
            r10 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Laf:
            db.b r2 = (p079db.b) r2
            java.lang.String r11 = r2.f56690a
            z0.C0 r11 = C4.f.h(r11)
            return r11
        Lb8:
            dk.c$b r11 = dk.c.b.f56951a
            dk.e[] r0 = new p088dk.e[r0]
            Sb.F5 r1 = new Sb.F5
            bk.g r2 = (p044bk.g) r2
            r3 = 3
            r1.<init>(r2, r3)
            java.lang.String r2 = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject"
            dk.f r11 = p088dk.h.c(r2, r11, r0, r1)
            return r11
        Lcb:
            b0.J1 r2 = (p024b0.J1) r2
            z0.z0 r11 = r2.f34272a
            float r11 = r11.a()
            z0.z0 r2 = r2.f34273b
            float r2 = r2.a()
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 >= 0) goto Lde
            r0 = r1
        Lde:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        Le3:
            K.M0 r2 = (K.M0) r2
            r2.t2()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
