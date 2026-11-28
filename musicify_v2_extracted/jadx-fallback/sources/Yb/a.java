package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26920b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f26919a = r2
            r0.f26920b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            java.lang.Object r0 = r11.f26920b
            int r11 = r11.f26919a
            switch(r11) {
                case 0: goto L68;
                case 1: goto L4e;
                case 2: goto L32;
                case 3: goto L2b;
                case 4: goto L15;
                default: goto L7;
            }
        L7:
            l0.b1 r0 = (p233l0.b1) r0
            M.a r11 = M.c.a(r0)
            if (r11 == 0) goto L12
            java.util.Set<L.a> r11 = p233l0.U0.f63119b
            goto L14
        L12:
            java.util.Set<L.a> r11 = p233l0.U0.f63118a
        L14:
            return r11
        L15:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r8 = 0
            r9 = 0
            N8.q r0 = (N8.q) r0
            java.lang.String r3 = "Close"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2b:
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.String r11 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.b(r0)
            return r11
        L32:
            int r11 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            r11 = 2132017457(0x7f140131, float:1.9673193E38)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r0
            java.lang.String r11 = r0.getString(r11)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            java.lang.String r1 = "edit-address"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            com.google.android.gms.internal.measurement.C4609h0.h(r0, r11, r1)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4e:
            y7.H$c r11 = y7.H.c.f84926a
            com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r0
            android.view.View r1 = r0.getView()
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r0.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            r0.A1(r11, r1, r2)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L68:
            com.apple.android.music.figarometrics.events.PageRenderEvent r11 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            Yb.e r0 = (Yb.e) r0
            r11.<init>(r0)
            return r11
    }
}
