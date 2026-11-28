package p031b7;

/* JADX INFO: renamed from: b7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3063a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35242b;

    public /* synthetic */ C3063a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35241a = r2
            r0.f35242b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r9.f35242b
            int r9 = r9.f35241a
            switch(r9) {
                case 0: goto L10c;
                case 1: goto Lf9;
                case 2: goto La9;
                case 3: goto L97;
                case 4: goto L56;
                case 5: goto L1f;
                case 6: goto L17;
                default: goto L9;
            }
        L9:
            int r9 = com.apple.android.music.radio3.RadioFragment.f48273c
            com.apple.android.music.radio3.RadioFragment r2 = (com.apple.android.music.radio3.RadioFragment) r2
            com.apple.android.music.radio3.RadioViewModel r9 = r2.t1()
            r9.reload()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L17:
            l0.b1 r2 = (p233l0.b1) r2
            p291o1.C5571k.d(r2)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1f:
            int r9 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            android.content.res.Resources r9 = r2.getResources()
            r0 = 2130903042(0x7f030002, float:1.741289E38)
            java.lang.String[] r9 = r9.getStringArray(r0)
            java.lang.String r0 = "getStringArray(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            z0.C0 r0 = r2.f49388b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection) r0
            int r0 = r0.ordinal()
            int r0 = r0 - r1
            java.lang.Object r9 = p042bi.n.W(r0, r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L4a
            java.lang.String r9 = ""
        L4a:
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r0 = r2.v1()
            Sa.w r1 = Sa.EnumC2148w.ASSET_FLAVOR
            r0.showSelectionDialog(r1, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L56:
            int r9 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            androidx.fragment.app.t r9 = r2.getActivity()
            boolean r3 = r9 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L65
            r0 = r9
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
        L65:
            r3 = r0
            java.lang.String r9 = "subscribe"
            if (r3 == 0) goto L71
            boolean r0 = com.apple.android.music.utils.J0.h(r3, r9)
            if (r0 == 0) goto L71
            goto L72
        L71:
            r1 = 0
        L72:
            r2.getActivity()
            if (r3 != 0) goto L78
            goto L94
        L78:
            if (r1 == 0) goto L83
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            r0.<init>(r9)
            r3.W(r0)
            goto L94
        L83:
            java.lang.String r4 = "subscriptionoffers"
            java.lang.String r5 = "offers"
            r6 = 0
            java.lang.String r7 = "settings"
            r8 = 0
            android.content.Intent r9 = com.apple.android.music.utils.J0.e(r3, r4, r5, r6, r7, r8)
            r0 = 1001(0x3e9, float:1.403E-42)
            r3.s0(r9, r0)
        L94:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L97:
            int r9 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            ic.c r9 = new ic.c
            com.apple.android.music.profiles.CuratorLabelFragment r2 = (com.apple.android.music.profiles.CuratorLabelFragment) r2
            androidx.fragment.app.t r0 = r2.getActivity()
            android.os.Bundle r1 = r2.getArguments()
            r9.<init>(r0, r1)
            return r9
        La9:
            int r9 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            Qb.a r9 = Qb.a.f15781a
            r9.getClass()
            boolean r9 = Qb.a.k()
            if (r9 == 0) goto Lc1
            com.apple.android.music.utils.StoreListener$c r9 = new com.apple.android.music.utils.StoreListener$c
            r9.<init>(r0)
            com.apple.android.music.utils.StoreListener.c(r9)
            goto Lf6
        Lc1:
            boolean r9 = r2.canLoadContent()
            if (r9 == 0) goto Lf3
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r9 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            android.content.Context r1 = r2.getContext()
            boolean r3 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto Ld4
            r0 = r1
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
        Ld4:
            if (r0 == 0) goto Ldc
            java.lang.String r0 = r0.x0()
            if (r0 != 0) goto Lde
        Ldc:
            java.lang.String r0 = "library"
        Lde:
            java.lang.String r1 = "LibraryCTA"
            java.lang.String r3 = "subscriptionoffers"
            r9.<init>(r3, r0, r1)
            androidx.lifecycle.d0 r0 = r2.f44392f
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r1 = 15
            r0.notifyEvent(r1, r9)
            goto Lf6
        Lf3:
            r2.showNetworkErrorPage()
        Lf6:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lf9:
            int r9 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            ic.a r9 = new ic.a
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            androidx.fragment.app.t r0 = r2.requireActivity()
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            r1.<init>(r2)
            r9.<init>(r0, r1)
            return r9
        L10c:
            b7.Y r9 = new b7.Y
            b7.b r2 = (p031b7.C3064b) r2
            com.apple.android.music.player.MediaPlaybackService r0 = r2.f35245a
            b7.H r1 = r2.f35250f
            ai.t r2 = r2.f35249e
            java.lang.Object r2 = r2.getValue()
            w9.a r2 = (p455w9.InterfaceC6589a) r2
            r9.<init>(r0, r1, r2)
            return r9
    }
}
