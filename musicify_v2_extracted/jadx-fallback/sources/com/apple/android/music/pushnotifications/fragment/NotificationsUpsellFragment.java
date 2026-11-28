package com.apple.android.music.pushnotifications.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00190\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "Landroid/os/Bundle;", "arguments", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "getNotificationUpsellType", "(Landroid/os/Bundle;)Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "", "setupButtonViews", "launchPushNotificationsSystemPermissionDialog", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "getMetricPageContext", "notificationUpsellType", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "Lq8/Z;", "mBinding", "Lq8/Z;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm", "Lh/c;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lh/c;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsUpsellFragment extends com.apple.android.music.common.BaseActivityFragment {
    public static final int $stable = 0;
    public static final com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private p338q8.Z mBinding;
    private com.apple.android.music.pushnotifications.fragment.NotificationUpsellType notificationUpsellType;
    private final p152h.c<java.lang.String> requestPermissionLauncher;
    private final p020ai.k vm$delegate;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.pushnotifications.fragment.NotificationUpsellType[] r0 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$Companion r0 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.Companion = r0
            r0 = 8
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.$stable = r0
            java.lang.String r0 = "NotificationsUpsellFragment"
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.TAG = r0
            return
    }

    public NotificationsUpsellFragment() {
            r6 = this;
            r6.<init>()
            X8.t r0 = new X8.t
            r1 = 3
            r0.<init>(r6, r1)
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$1 r1 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$1
            r1.<init>(r6)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$2 r3 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$2
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.profiles.GenericProfileViewModel> r3 = com.apple.android.music.profiles.GenericProfileViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$3 r3 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$3
            r3.<init>(r1)
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$4 r4 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment$special$$inlined$viewModels$default$4
            r5 = 0
            r4.<init>(r5, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r2, r3, r4, r0)
            r6.vm$delegate = r0
            i.e r0 = new i.e
            r0.<init>()
            J4.N0 r1 = new J4.N0
            r2 = 10
            r1.<init>(r6, r2)
            h.c r0 = r6.registerForActivityResult(r0, r1)
            java.lang.String r1 = "registerForActivityResult(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r6.requestPermissionLauncher = r0
            return
    }

    private final com.apple.android.music.pushnotifications.fragment.NotificationUpsellType getNotificationUpsellType(android.os.Bundle r2) {
            r1 = this;
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 32
            if (r1 <= r0) goto L15
            if (r2 == 0) goto L12
            java.io.Serializable r1 = A1.h.b(r2)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = (com.apple.android.music.pushnotifications.fragment.NotificationUpsellType) r1
            if (r1 != 0) goto L11
            goto L12
        L11:
            return r1
        L12:
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_NONE
            return r1
        L15:
            if (r2 == 0) goto L1e
            java.lang.String r1 = "notificationUpsellDialogType"
            java.lang.Object r1 = r2.get(r1)
            goto L1f
        L1e:
            r1 = 0
        L1f:
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.pushnotifications.fragment.NotificationUpsellType"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = (com.apple.android.music.pushnotifications.fragment.NotificationUpsellType) r1
            return r1
    }

    private final androidx.lifecycle.e0.c getViewModelFactory() {
            r2 = this;
            ic.c r0 = new ic.c
            androidx.fragment.app.t r1 = r2.getActivity()
            android.os.Bundle r2 = r2.getArguments()
            r0.<init>(r1, r2)
            return r0
    }

    private final com.apple.android.music.profiles.GenericProfileViewModel getVm() {
            r0 = this;
            ai.k r0 = r0.vm$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.profiles.GenericProfileViewModel r0 = (com.apple.android.music.profiles.GenericProfileViewModel) r0
            return r0
    }

    private final void launchPushNotificationsSystemPermissionDialog() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            if (r0 <= r1) goto Le
            h.c<java.lang.String> r2 = r2.requestPermissionLauncher
            r0 = 0
            java.lang.String r1 = "android.permission.POST_NOTIFICATIONS"
            r2.a(r1, r0)
        Le:
            return
    }

    public static /* synthetic */ void r1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, android.view.View r1) {
            setupButtonViews$lambda$4(r0, r1)
            return
    }

    private static final void requestPermissionLauncher$lambda$1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, boolean r1) {
            r0.finish()
            return
    }

    public static /* synthetic */ androidx.lifecycle.e0.c s1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0) {
            androidx.lifecycle.e0$c r0 = vm_delegate$lambda$0(r0)
            return r0
    }

    private final void setupButtonViews() {
            r5 = this;
            q8.Z r0 = r5.mBinding
            r1 = 0
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto L39
            com.apple.android.music.collection.mediaapi.fragment.X r3 = new com.apple.android.music.collection.mediaapi.fragment.X
            r4 = 1
            r3.<init>(r5, r4)
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f71665Z
            r0.setOnClickListener(r3)
            q8.Z r0 = r5.mBinding
            if (r0 == 0) goto L35
            com.apple.android.music.common.activity.B r3 = new com.apple.android.music.common.activity.B
            r4 = 1
            r3.<init>(r5, r4)
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f71664Y
            r0.setOnClickListener(r3)
            q8.Z r0 = r5.mBinding
            if (r0 == 0) goto L31
            com.apple.android.music.collection.mediaapi.fragment.a r1 = new com.apple.android.music.collection.mediaapi.fragment.a
            r2 = 2
            r1.<init>(r5, r2)
            com.apple.android.music.common.views.TintableImageView r5 = r0.f71663X
            r5.setOnClickListener(r1)
            return
        L31:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L35:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L39:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    private static final void setupButtonViews$lambda$2(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r3, android.view.View r4) {
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r4 = r3.notificationUpsellType
            if (r4 != 0) goto L6
            r4 = -1
            goto Le
        L6:
            int[] r0 = com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
        Le:
            r0 = 1
            if (r4 == r0) goto L3a
            r1 = 2
            if (r4 == r1) goto L15
            return
        L15:
            com.apple.android.music.profiles.GenericProfileViewModel r4 = r3.getVm()
            boolean r4 = r4 instanceof com.apple.android.music.profiles.ArtistViewModel
            if (r4 == 0) goto L36
            com.apple.android.music.profiles.GenericProfileViewModel r4 = r3.getVm()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.profiles.ArtistViewModel"
            kotlin.jvm.internal.l.e(r4, r1)
            com.apple.android.music.profiles.ArtistViewModel r4 = (com.apple.android.music.profiles.ArtistViewModel) r4
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            java.lang.String r1 = r1.getValue()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r4.enableNewMusicNotifications(r1, r0)
        L36:
            r3.finish()
            return
        L3a:
            r3.launchPushNotificationsSystemPermissionDialog()
            r3.finish()
            return
    }

    private static final void setupButtonViews$lambda$4(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r3, android.view.View r4) {
            androidx.fragment.app.t r4 = r3.getActivity()
            if (r4 == 0) goto L1e
            java.lang.String r0 = r4.getPackageName()
            java.lang.String r1 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.settings.APP_NOTIFICATION_SETTINGS"
            r1.<init>(r2)
            java.lang.String r2 = "android.provider.extra.APP_PACKAGE"
            r1.putExtra(r2, r0)
            r4.startActivity(r1)
        L1e:
            r3.finish()
            return
    }

    private static final void setupButtonViews$lambda$5(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, android.view.View r1) {
            r0.finish()
            return
    }

    public static /* synthetic */ void t1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, android.view.View r1) {
            setupButtonViews$lambda$2(r0, r1)
            return
    }

    public static /* synthetic */ void u1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, boolean r1) {
            requestPermissionLauncher$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ void v1(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0, android.view.View r1) {
            setupButtonViews$lambda$5(r0, r1)
            return
    }

    private static final androidx.lifecycle.e0.c vm_delegate$lambda$0(com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0) {
            androidx.lifecycle.e0$c r0 = r0.getViewModelFactory()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "NotificationOnBoarding"
            return r0
    }

    public final java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = "notificationUpsell"
            return r0
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            android.os.Bundle r1 = r0.getArguments()
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r1 = r0.getNotificationUpsellType(r1)
            r0.notificationUpsellType = r1
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558466(0x7f0d0042, float:1.8742249E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.Z r3 = (p338q8.Z) r3
            r2.mBinding = r3
            r4 = 0
            if (r3 == 0) goto L2f
            android.view.View r3 = r3.f30564d
            boolean r5 = r3 instanceof android.view.ViewGroup
            if (r5 == 0) goto L22
            r4 = r3
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
        L22:
            r2.rootView = r4
            r2.setupButtonViews()
            android.view.ViewGroup r2 = r2.rootView
            java.lang.String r3 = "rootView"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L2f:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            throw r4
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }
}
