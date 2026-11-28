package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0094\u00012\u00020\u0001:\u0004\u0095\u0001\u0096\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u009f\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010 J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00072\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0015¢\u0006\u0004\b)\u0010 J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010$J\u001d\u00107\u001a\u0002012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b7\u00108J\u007f\u0010@\u001a\u0002012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u0004\u0018\u00010B2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bI\u0010HJ\u001d\u0010J\u001a\u0002012\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bJ\u00108JA\u0010M\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010R\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u0015H\u0002¢\u0006\u0004\bR\u0010SJ+\u0010T\u001a\u0002012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010$J\u0018\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020WH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0002¢\u0006\u0004\b^\u0010_J \u0010`\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b`\u0010aJ\"\u0010b\u001a\u0004\u0018\u00010O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bb\u0010aJ\u0010\u0010c\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bc\u0010dJ\u0018\u0010e\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\be\u0010fJ>\u0010l\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010g2\u0006\u0010h\u001a\u00020O2\u001c\u0010k\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000i\u0012\u0006\u0012\u0004\u0018\u00010j0\u0014H\u0082@¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u0007H\u0002¢\u0006\u0004\bn\u0010$J\u000f\u0010o\u001a\u00020OH\u0002¢\u0006\u0004\bo\u0010pR\u0017\u0010r\u001a\u00020q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001f\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010yR \u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010|\u001a\u0005\b\u0080\u0001\u0010~R\"\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0z8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~R\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010yR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0084\u0001\u0010~R%\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010yR)\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0z8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010|\u001a\u0005\b\u0088\u0001\u0010~R\u001c\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020E0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010yR \u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020E0z8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010|\u001a\u0005\b\u008b\u0001\u0010~R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function0;", "", "onProfileClicked", "onEditProfileClicked", "onSocialOnboardingClicked", "onSubscriptionOfferClicked", "onSubscriptionUpgradeFamilyClicked", "onSubscriptionManageClicked", "onSubscriptionFamilyClicked", "onSubscriptionPaymentClicked", "onSubscriptionCountryClicked", "onSubscriptionRedeemClicked", "onPaymentHistoryClicked", "onNotificationsManageClicked", "Lkotlin/Function1;", "", "onFriendsContactsToggled", "onFriendsAllowToggled", "onSdkAppsClicked", "onSignOutClicked", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;", "isAllowed", "setContactCheckAllowed", "(Z)V", "isDiscoverable", "setDiscoverableByContact", "loadInitialDataIfNeeded", "()V", "onSignOut", "signOut", "(Loi/a;)V", "isOpen", "setSignOutDialogOpen", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "profile", "isSocialOnboarded", "onClick", "Lcom/apple/android/music/settings2/model/b$a;", "getUserProfilePreference", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getSignedOutAccountPreference", "()Lcom/apple/android/music/settings2/model/b$a;", "signIn", "getSocialCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "onOfferClicked", "onUpgradeFamilyClicked", "onManageClicked", "onFamilyClicked", "onPaymentClicked", "onCountryClicked", "onRedeemClicked", "getSubscriptionCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/settings2/model/b$b;", "familyItem", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "LSa/f0;", "state", "upgradeToFamilyItem", "(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "subscribeItem", "getNotificationsCategory", "onContactsToggled", "onAllowToggled", "getFriendsCategory", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "", "attribute", "value", "updateProfile", "(Ljava/lang/String;Z)V", "getOthersCategory", "(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "loadSocialProfile", "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;", "inputs", "resolveSubscriptionOfferState", "(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "isPlayBilling", "fallbackPurchaseTitle", "(Landroid/content/Context;Z)Ljava/lang/String;", "resolvePurchaseTitle", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUpgradeSummary", "awaitBagConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEligibleForFreeTrial", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "what", "Lkotlin/coroutines/Continuation;", "", "block", "catchingNonCancellation", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedApps", "getLinkedAppsSummary", "()Ljava/lang/String;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "_isSignOutDialogOpen", "isSignOutDialogOpen", "socialProfile", "getSocialProfile", "_isLoggedIn", "isLoggedIn", "LS9/e;", "_musicSDKAccessList", "musicSDKAccessList", "getMusicSDKAccessList", "_subscriptionOfferState", "subscriptionOfferState", "getSubscriptionOfferState", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "hasLoadedInitialData", "Z", "Companion", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private static final long ACCOUNT_CHANGE_TIMEOUT = 15000;
    private static final long BAG_CONFIG_TIMEOUT = 5000;
    public static final com.apple.android.music.settings2.model.AccountSettingsViewModel.C4079c Companion = null;
    private static final java.lang.String PRICE_DIFF_TOKEN = "@@priceDiff@@";
    private static final java.lang.String TAG = "AccountSettingsViewModel";
    private static final java.lang.String UPGRADE_FAMILY_LOC_KEY = "FUSE.Settings.Upsell.Subscribed.UpgradeFamily.explanation";
    private final Qj.j0<java.lang.Boolean> _isLoggedIn;
    private final Qj.j0<java.lang.Boolean> _isSignOutDialogOpen;
    private final Qj.j0<java.util.List<S9.e>> _musicSDKAccessList;
    private final Qj.j0<O2.e> _preferencesStateFlow;
    private final Qj.j0<Sa.f0> _subscriptionOfferState;
    private volatile boolean hasLoadedInitialData;
    private final Qj.x0<java.lang.Boolean> isLoggedIn;
    private final Qj.x0<java.lang.Boolean> isSignOutDialogOpen;
    private final p020ai.k mediaApi$delegate;
    private final Qj.x0<java.util.List<S9.e>> musicSDKAccessList;
    private final Qj.x0<O2.e> preferencesStateFlow;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.mediaapi.models.PersonalSocialProfile> socialProfile;
    private final Qj.x0<Sa.f0> subscriptionOfferState;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2", f = "AccountSettingsViewModel.kt", l = {936, 944}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f49596b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1", f = "AccountSettingsViewModel.kt", l = {947}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super P9.a>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49597a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0579a implements Qj.InterfaceC1832g<P9.a> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.n0 f49598a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static final class C0580a<T> implements Qj.InterfaceC1833h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ Qj.InterfaceC1833h f49599a;

                    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsViewModel.kt", l = {50}, m = "emit")
                    public static final class C0581a extends p150gi.c {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public /* synthetic */ java.lang.Object f49600a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public int f49601b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel.A.a.C0579a.C0580a f49602c;

                        public C0581a(com.apple.android.music.settings2.model.AccountSettingsViewModel.A.a.C0579a.C0580a r1, kotlin.coroutines.Continuation r2) {
                                r0 = this;
                                r0.f49602c = r1
                                r0.<init>(r2)
                                return
                        }

                        @Override // p150gi.a
                        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                                r1 = this;
                                r1.f49600a = r2
                                int r2 = r1.f49601b
                                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                                r2 = r2 | r0
                                r1.f49601b = r2
                                com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a r2 = r1.f49602c
                                r0 = 0
                                java.lang.Object r1 = r2.emit(r0, r1)
                                return r1
                        }
                    }

                    public C0580a(Qj.InterfaceC1833h r1) {
                            r0 = this;
                            r0.<init>()
                            r0.f49599a = r1
                            return
                    }

                    @Override // Qj.InterfaceC1833h
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            r4 = this;
                            boolean r0 = r6 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.A.a.C0579a.C0580a.C0581a
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.A.a.C0579a.C0580a.C0581a) r0
                            int r1 = r0.f49601b
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f49601b = r1
                            goto L18
                        L13:
                            com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a
                            r0.<init>(r4, r6)
                        L18:
                            java.lang.Object r6 = r0.f49600a
                            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                            int r2 = r0.f49601b
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p020ai.r.b(r6)
                            goto L46
                        L27:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L2f:
                            p020ai.r.b(r6)
                            r6 = r5
                            P9.a r6 = (P9.a) r6
                            com.apple.android.music.viewmodel.e r6 = r6.f15327a
                            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
                            if (r6 != r2) goto L46
                            r0.f49601b = r3
                            Qj.h r4 = r4.f49599a
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L46
                            return r1
                        L46:
                            kotlin.Unit r4 = kotlin.Unit.f62964a
                            return r4
                    }
                }

                public C0579a(Qj.n0 r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f49598a = r1
                        return
                }

                @Override // Qj.InterfaceC1832g
                public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                        r1 = this;
                        com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a
                        r0.<init>(r2)
                        Qj.n0 r1 = r1.f49598a
                        java.lang.Object r1 = r1.collect(r0, r3)
                        fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                        if (r1 != r2) goto L10
                        return r1
                    L10:
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        return r1
                }
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super P9.a> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.A.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f49597a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    P9.f r4 = P9.f.f15333a
                    r4.getClass()
                    Qj.k0 r4 = P9.f.f15342j
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a
                    r1.<init>(r4)
                    r3.f49597a = r2
                    java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r1, r3)
                    if (r3 != r0) goto L2d
                    return r0
                L2d:
                    return r3
            }
        }

        public A(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.A> r2) {
                r0 = this;
                r0.f49596b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$A r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A
                oi.a<kotlin.Unit> r0 = r0.f49596b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$A r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.A) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49595a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r6)
                goto L47
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                X6.e r6 = X6.e.f25863a
                r5.f49595a = r2
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L2a
                goto L46
            L2a:
                int r6 = Hj.a.f6551d
                r1 = 15000(0x3a98, double:7.411E-320)
                Hj.c r6 = Hj.c.MILLISECONDS
                long r1 = Gj.C1149a.v(r1, r6)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a r6 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a
                r4 = 0
                r6.<init>(r3, r4)
                r5.f49595a = r3
                long r1 = Nj.S.e(r1)
                java.lang.Object r6 = Nj.S0.d(r1, r6, r5)
                if (r6 != r0) goto L47
            L46:
                return r0
            L47:
                oi.a<kotlin.Unit> r5 = r5.f49596b
                r5.invoke()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49604b;

        public B(com.apple.android.music.settings2.model.AccountSettingsViewModel r2, java.lang.String r3) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49603a = r2
                r1.f49604b = r3
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$D r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$D
                java.lang.String r2 = r0.f49604b
                r1.<init>(r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49603a
                C3.C0984b.i(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$updateProfile$1", f = "AccountSettingsViewModel.kt", l = {661}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49607c;

        public C(java.lang.String r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C> r3) {
                r0 = this;
                r0.f49606b = r1
                r0.f49607c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$C r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$C
                java.lang.String r0 = r1.f49606b
                boolean r1 = r1.f49607c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$C r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49605a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L37
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Xa.q r6 = Xa.q.f26161a
                boolean r1 = r5.f49607c
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r4 = r5.f49606b
                r3.<init>(r4, r1)
                java.util.Map r1 = p042bi.G.o(r3)
                r5.f49605a = r2
                r6.getClass()
                java.lang.Object r5 = Xa.q.d(r1, r5)
                if (r5 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49608a;

        public D(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f49608a = r1
                return
        }

        @Override // p308oi.a
        public final java.lang.String invoke() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "updateProfile: failed to update "
                r0.<init>(r1)
                java.lang.String r2 = r2.f49608a
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$1", f = "AccountSettingsViewModel.kt", l = {127}, m = "invokeSuspend")
    public static final class C4077a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49610b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0582a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49611a;

            public C0582a(com.apple.android.music.settings2.model.AccountSettingsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49611a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    O2.e r1 = (O2.e) r1
                    com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49611a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_preferencesStateFlow$p(r0)
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L11
                    return r0
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public C4077a(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C4077a> r2) {
                r0 = this;
                r0.f49610b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$a
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49610b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4077a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49609a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L32
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.AccountSettingsViewModel r5 = r4.f49610b
                ja.E0 r1 = r5.getSettingsManager()
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.AccountSettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$a$a
                r3.<init>(r5)
                r4.f49609a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2", f = "AccountSettingsViewModel.kt", l = {148}, m = "invokeSuspend")
    public static final class C4078b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49613b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$1", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.r<com.apple.android.music.model.subscription.MusicStatus, java.lang.String, java.lang.String, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ com.apple.android.music.model.subscription.MusicStatus f49614a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.String f49615b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.String f49616c;

            @Override // p308oi.r
            public final java.lang.Object invoke(com.apple.android.music.model.subscription.MusicStatus r2, java.lang.String r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d> r5) {
                    r1 = this;
                    com.apple.android.music.model.subscription.MusicStatus r2 = (com.apple.android.music.model.subscription.MusicStatus) r2
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.String r4 = (java.lang.String) r4
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a
                    r0 = 4
                    r1.<init>(r0, r5)
                    r1.f49614a = r2
                    r1.f49615b = r3
                    r1.f49616c = r4
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    com.apple.android.music.model.subscription.MusicStatus r3 = r2.f49614a
                    java.lang.String r0 = r2.f49615b
                    java.lang.String r2 = r2.f49616c
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$d r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$d
                    r1.<init>(r3, r0, r2)
                    return r1
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$2", f = "AccountSettingsViewModel.kt", l = {148}, m = "invokeSuspend")
        public static final class C0583b extends p150gi.i implements p308oi.p<com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49617a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f49618b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49619c;

            public C0583b(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C4078b.C0583b> r2) {
                    r0 = this;
                    r0.f49619c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b
                    com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r1.f49619c
                    r0.<init>(r1, r3)
                    r0.f49618b = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$d r1 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4078b.C0583b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f49617a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.lang.Object r4 = r3.f49618b
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$d r4 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d) r4
                    r3.f49617a = r2
                    com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r3.f49619c
                    java.lang.Object r3 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$resolveSubscriptionOfferState(r1, r4, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public C4078b(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.C4078b> r2) {
                r0 = this;
                r0.f49613b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$b r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49613b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$b r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4078b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r8.f49612a
                if (r2 == 0) goto L15
                if (r2 != r0) goto Ld
                p020ai.r.b(r9)
                goto L69
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                ja.a1 r9 = p202ja.a1.f60659a
                r9.getClass()
                ja.E0 r9 = p202ja.a1.j()
                O2.e$a<java.lang.String> r2 = p202ja.a1.f60653D
                java.lang.String r3 = p202ja.a1.f60654E
                Qj.g r9 = r9.c(r2, r3)
                ja.e1 r2 = new ja.e1
                r2.<init>(r9)
                Qj.g r9 = p202ja.a1.a()
                ja.E0 r3 = p202ja.a1.j()
                O2.e$a<java.lang.String> r4 = p202ja.a1.f60682z
                java.lang.String r5 = ""
                Qj.g r3 = r3.c(r4, r5)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a r4 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a
                r5 = 4
                r6 = 0
                r4.<init>(r5, r6)
                r5 = 3
                Qj.g[] r5 = new Qj.InterfaceC1832g[r5]
                r7 = 0
                r5[r7] = r2
                r5[r0] = r9
                r9 = 2
                r5[r9] = r3
                Qj.d0 r9 = new Qj.d0
                r9.<init>(r5, r4)
                Qj.g r9 = com.apple.android.music.library3.Q0.o(r9)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b
                com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = r8.f49613b
                r2.<init>(r3, r6)
                r8.f49612a = r0
                java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r9, r2, r8)
                if (r8 != r1) goto L69
                return r1
            L69:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4079c {
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4080d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.model.subscription.MusicStatus f49620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f49621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f49622c;

        public C4080d(com.apple.android.music.model.subscription.MusicStatus r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "status"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "cipOfferProductCode"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "subscriptionPartner"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f49620a = r2
                r1.f49621b = r3
                r1.f49622c = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.AccountSettingsViewModel$d r5 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d) r5
                com.apple.android.music.model.subscription.MusicStatus r1 = r5.f49620a
                com.apple.android.music.model.subscription.MusicStatus r3 = r4.f49620a
                if (r3 == r1) goto L13
                return r2
            L13:
                java.lang.String r1 = r4.f49621b
                java.lang.String r3 = r5.f49621b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                java.lang.String r4 = r4.f49622c
                java.lang.String r5 = r5.f49622c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                com.apple.android.music.model.subscription.MusicStatus r0 = r3.f49620a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f49621b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.f49622c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "OfferInputs(status="
                r0.<init>(r1)
                com.apple.android.music.model.subscription.MusicStatus r1 = r2.f49620a
                r0.append(r1)
                java.lang.String r1 = ", cipOfferProductCode="
                r0.append(r1)
                java.lang.String r1 = r2.f49621b
                r0.append(r1)
                java.lang.String r1 = ", subscriptionPartner="
                r0.append(r1)
                java.lang.String r2 = r2.f49622c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49623a = null;

        static {
                com.apple.android.music.model.subscription.MusicReason[] r0 = com.apple.android.music.model.subscription.MusicReason.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.FAMILY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.MEMBER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.STUDENT_INDIVIDUAL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.INDIVIDUAL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.settings2.model.AccountSettingsViewModel.e.f49623a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {862}, m = "awaitBagConfig")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49626c;

        public f(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.f> r2) {
                r0 = this;
                r0.f49625b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49624a = r2
                int r2 = r1.f49626c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49626c = r2
                com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r1.f49625b
                java.lang.Object r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$awaitBagConfig(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2", f = "AccountSettingsViewModel.kt", l = {863}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.BagConfig>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.stores.ConfigurationStore f49628b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2$1", f = "AccountSettingsViewModel.kt", l = {864, 864}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.BagConfig>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.storeapi.stores.ConfigurationStore f49630b;

            public a(com.apple.android.music.storeapi.stores.ConfigurationStore r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.g.a> r2) {
                    r0 = this;
                    r0.f49630b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a
                    com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.f49630b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.BagConfig> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.g.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f49629a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r6)
                    return r6
                L10:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L18:
                    p020ai.r.b(r6)
                    goto L2c
                L1c:
                    p020ai.r.b(r6)
                    r5.f49629a = r3
                    com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r5.f49630b
                    r1 = 0
                    r4 = 0
                    java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
                    if (r6 != r0) goto L2c
                    goto L36
                L2c:
                    Qj.g r6 = (Qj.InterfaceC1832g) r6
                    r5.f49629a = r2
                    java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r6, r5)
                    if (r5 != r0) goto L37
                L36:
                    return r0
                L37:
                    return r5
            }
        }

        public g(com.apple.android.music.storeapi.stores.ConfigurationStore r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.g> r2) {
                r0 = this;
                r0.f49628b = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$g r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$g
                com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.f49628b
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.BagConfig> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$g r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49627a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                return r7
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                int r7 = Hj.a.f6551d
                r3 = 5000(0x1388, double:2.4703E-320)
                Hj.c r7 = Hj.c.MILLISECONDS
                long r3 = Gj.C1149a.v(r3, r7)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a r7 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a
                com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r6.f49628b
                r5 = 0
                r7.<init>(r1, r5)
                r6.f49627a = r2
                long r1 = Nj.S.e(r3)
                java.lang.Object r6 = Nj.S0.d(r1, r7, r6)
                if (r6 != r0) goto L37
                return r0
            L37:
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {885}, m = "catchingNonCancellation")
    public static final class h<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49633c;

        public h(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.h> r2) {
                r0 = this;
                r0.f49632b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49631a = r2
                int r2 = r1.f49633c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49633c = r2
                com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r1.f49632b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$catchingNonCancellation(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$getLinkedApps$1", f = "AccountSettingsViewModel.kt", l = {902}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.j0 f49634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49636c;

        public j(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.j> r2) {
                r0 = this;
                r0.f49636c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$j r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$j
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49636c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$j r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49635b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                Qj.j0 r3 = r3.f49634a
                p020ai.r.b(r4)
                goto L30
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.android.music.settings2.model.AccountSettingsViewModel r4 = r3.f49636c
                Qj.j0 r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_musicSDKAccessList$p(r4)
                w9.a r4 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$getMediaApi(r4)
                r3.f49634a = r1
                r3.f49635b = r2
                java.lang.Object r4 = r4.E(r3)
                if (r4 != r0) goto L2f
                return r0
            L2f:
                r3 = r1
            L30:
                S9.d r4 = (S9.d) r4
                if (r4 == 0) goto L37
                java.util.List<S9.e> r4 = r4.f19198c
                goto L38
            L37:
                r4 = 0
            L38:
                if (r4 != 0) goto L3c
                bi.x r4 = p042bi.x.f36258a
            L3c:
                r3.setValue(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {870}, m = "isEligibleForFreeTrial")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49639c;

        public k(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.k> r2) {
                r0 = this;
                r0.f49638b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49637a = r2
                int r2 = r1.f49639c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49639c = r2
                com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r1.f49638b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$isEligibleForFreeTrial(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$isEligibleForFreeTrial$response$1", f = "AccountSettingsViewModel.kt", l = {872}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceOffersResponse>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49642c;

        public l(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.l> r3) {
                r0 = this;
                r0.f49641b = r1
                r0.f49642c = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$l r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$l
                com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r2.f49641b
                boolean r2 = r2.f49642c
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceOffersResponse> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$l r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49640a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                return r5
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.AccountSettingsViewModel r5 = r4.f49641b
                android.app.Application r5 = r5.getApplication()
                android.content.Context r5 = r5.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r5, r1)
                boolean r1 = r4.f49642c
                J7.b.f9237c = r1
                java.lang.Class<J7.b> r1 = J7.b.class
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r3.b(r1)
                monitor-enter(r1)
                J7.b r3 = J7.b.f9238d     // Catch: java.lang.Throwable -> L40
                if (r3 != 0) goto L42
                J7.b r3 = new J7.b     // Catch: java.lang.Throwable -> L40
                r3.<init>(r5)     // Catch: java.lang.Throwable -> L40
                J7.b.f9238d = r3     // Catch: java.lang.Throwable -> L40
                goto L42
            L40:
                r4 = move-exception
                goto L5a
            L42:
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L40
                monitor-exit(r1)
                J7.b r5 = J7.b.f9238d
                if (r5 == 0) goto L53
                r4.f49640a = r2
                java.lang.Object r4 = r5.getOffers(r4)
                if (r4 != r0) goto L52
                return r0
            L52:
                return r4
            L53:
                java.lang.String r4 = "INSTANCE"
                kotlin.jvm.internal.l.m(r4)
                r4 = 0
                throw r4
            L5a:
                monitor-exit(r1)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49643a;

        public m(com.apple.android.music.settings2.model.AccountSettingsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49643a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$o r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.o.f49645a
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49643a
                C3.C0984b.i(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$loadSocialProfile$1", f = "AccountSettingsViewModel.kt", l = {722}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49644a;

        public n() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$n r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$n
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$n r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49644a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L24
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Xa.q r4 = Xa.q.f26161a
                r3.f49644a = r2
                r1 = 0
                java.io.Serializable r3 = r4.b(r1, r3)
                if (r3 != r0) goto L24
                return r0
            L24:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.model.AccountSettingsViewModel.o f49645a = null;

        static {
                com.apple.android.music.settings2.model.AccountSettingsViewModel$o r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$o
                r0.<init>()
                com.apple.android.music.settings2.model.AccountSettingsViewModel.o.f49645a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "loadSocialProfile: Error when fetching user social profile"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {815, 822, 826}, m = "resolvePurchaseTitle")
    public static final class p extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f49646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.content.Context f49647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f49648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49651f;

        public p(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.p> r2) {
                r0 = this;
                r0.f49650e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f49649d = r3
                int r3 = r2.f49651f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f49651f = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r2.f49650e
                java.lang.Object r2 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$resolvePurchaseTitle(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolvePurchaseTitle$offerString$1", f = "AccountSettingsViewModel.kt", l = {816}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49652a;

        public q() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$q r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$q
                r0 = 1
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$q r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49652a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                return r5
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qb.a r5 = Qb.a.f15781a
                r4.f49652a = r2
                r5.getClass()
                Xj.c r5 = Nj.Y.f13596a
                Xj.b r5 = Xj.b.f26480b
                Qb.c r1 = new Qb.c
                r2 = 0
                java.lang.String r3 = "FUSE.UpsellBanner.Subscribe.Short"
                r1.<init>(r3, r2)
                java.lang.Object r4 = Nj.C1699g.f(r5, r1, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveSubscriptionOfferState$2", f = "AccountSettingsViewModel.kt", l = {780, 783}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d f49655c;

        public r(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.r> r3) {
                r0 = this;
                r0.f49654b = r1
                r0.f49655c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$r r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$r
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r1.f49654b
                com.apple.android.music.settings2.model.AccountSettingsViewModel$d r1 = r1.f49655c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$r r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.r) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f49653a
                com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r13.f49654b
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r14)
                goto Lcb
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1c:
                p020ai.r.b(r14)
                goto La4
            L21:
                p020ai.r.b(r14)
                android.app.Application r14 = r2.getApplication()
                android.content.Context r14 = r14.getApplicationContext()
                kotlin.jvm.internal.l.d(r14)
                boolean r1 = com.apple.android.music.utils.C4153i.v(r14)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$d r6 = r13.f49655c
                java.lang.String r7 = r6.f49621b
                int r7 = r7.length()
                r8 = 0
                if (r7 <= 0) goto L40
                r7 = r5
                goto L41
            L40:
                r7 = r8
            L41:
                java.lang.String r9 = r6.f49622c
                int r10 = r9.length()
                if (r10 <= 0) goto L53
                java.lang.String r10 = "google-play"
                boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
                if (r9 != 0) goto L53
                r9 = r5
                goto L54
            L53:
                r9 = r8
            L54:
                if (r7 != 0) goto L5b
                if (r9 == 0) goto L59
                goto L5b
            L59:
                r7 = r8
                goto L5c
            L5b:
                r7 = r5
            L5c:
                com.apple.android.music.model.subscription.MusicStatus r9 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                com.apple.android.music.model.subscription.MusicStatus r6 = r6.f49620a
                if (r6 == r9) goto L68
                com.apple.android.music.model.subscription.MusicStatus r10 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
                if (r6 == r10) goto L68
                r10 = r5
                goto L69
            L68:
                r10 = r8
            L69:
                if (r6 != r9) goto L78
                Qb.a r9 = Qb.a.f15781a
                r9.getClass()
                boolean r9 = Qb.a.i()
                if (r9 != 0) goto L78
                r9 = r5
                goto L79
            L78:
                r9 = r8
            L79:
                com.apple.android.music.settings2.model.AccountSettingsViewModel.access$getTAG$cp()
                java.util.Objects.toString(r6)
                if (r10 == 0) goto L84
                if (r7 != 0) goto L84
                r8 = r5
            L84:
                Qj.j0 r6 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_subscriptionOfferState$p(r2)
                Sa.f0 r10 = new Sa.f0
                if (r8 == 0) goto L91
                java.lang.String r11 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$fallbackPurchaseTitle(r2, r14, r1)
                goto L92
            L91:
                r11 = r3
            L92:
                r12 = 4
                r10.<init>(r12, r11, r7)
                r6.setValue(r10)
                if (r8 == 0) goto Lbe
                r13.f49653a = r5
                java.lang.Object r14 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$resolvePurchaseTitle(r2, r14, r1, r13)
                if (r14 != r0) goto La4
                goto Lca
            La4:
                r5 = r14
                java.lang.String r5 = (java.lang.String) r5
                Qj.j0 r6 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_subscriptionOfferState$p(r2)
            Lab:
                java.lang.Object r13 = r6.getValue()
                r14 = r13
                Sa.f0 r14 = (Sa.f0) r14
                r0 = 5
                Sa.f0 r14 = Sa.f0.a(r14, r5, r3, r0)
                boolean r13 = r6.compareAndSet(r13, r14)
                if (r13 == 0) goto Lab
                goto Le3
            Lbe:
                if (r9 == 0) goto Le3
                if (r7 != 0) goto Le3
                r13.f49653a = r4
                java.lang.Object r14 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$resolveUpgradeSummary(r2, r14, r1, r13)
                if (r14 != r0) goto Lcb
            Lca:
                return r0
            Lcb:
                java.lang.String r14 = (java.lang.String) r14
                Qj.j0 r13 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_subscriptionOfferState$p(r2)
            Ld1:
                java.lang.Object r0 = r13.getValue()
                r1 = r0
                Sa.f0 r1 = (Sa.f0) r1
                r2 = 3
                Sa.f0 r1 = Sa.f0.a(r1, r3, r14, r2)
                boolean r0 = r13.compareAndSet(r0, r1)
                if (r0 == 0) goto Ld1
            Le3:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {841, 845, 849}, m = "resolveUpgradeSummary")
    public static final class s extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f49656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.content.Context f49657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49660e;

        public s(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.s> r2) {
                r0 = this;
                r0.f49659d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f49658c = r3
                int r3 = r2.f49660e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f49660e = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r2.f49659d
                java.lang.Object r2 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$resolveUpgradeSummary(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$2", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class t extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        public t() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$t r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$t
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$t r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.t) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                ja.a1 r1 = p202ja.a1.f60659a
                r1.getClass()
                ja.E0 r1 = p202ja.a1.j()
                O2.e$a<java.lang.String> r2 = p202ja.a1.f60656G
                java.lang.String r0 = ""
                java.lang.Object r1 = r1.d(r2, r0)
                java.lang.String r1 = (java.lang.String) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$locString$1", f = "AccountSettingsViewModel.kt", l = {850}, m = "invokeSuspend")
    public static final class u extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f49662b;

        public u(android.content.Context r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.u> r2) {
                r0 = this;
                r0.f49662b = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$u r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$u
                android.content.Context r1 = r1.f49662b
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$u r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.u) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49661a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.utils.I0 r4 = com.apple.android.music.utils.I0.f51136a
                r3.f49661a = r2
                r4.getClass()
                android.content.Context r4 = r3.f49662b
                android.content.Context r4 = r4.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r4, r1)
                java.lang.String r4 = "FUSE.Settings.Upsell.Subscribed.UpgradeFamily.explanation"
                java.lang.Object r3 = com.apple.android.music.utils.I0.k(r4, r2, r3)
                if (r3 != r0) goto L33
                return r0
            L33:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$priceDiff$1", f = "AccountSettingsViewModel.kt", l = {846}, m = "invokeSuspend")
    public static final class v extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49663a;

        public v() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$v r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$v
                r0 = 1
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$v r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.v) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49663a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L26
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f49663a = r2
                r4.getClass()
                java.lang.Object r4 = Qb.a.g(r2, r3)
                if (r4 != r0) goto L26
                return r0
            L26:
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r4 = (com.apple.android.music.mediaapi.models.internals.SubscriptionOffers) r4
                java.lang.String r3 = r4.getFormattedPriceDiff()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49664a;

        public w(com.apple.android.music.settings2.model.AccountSettingsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49664a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$y r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.y.f49667a
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49664a
                C3.C0984b.i(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signIn$1", f = "AccountSettingsViewModel.kt", l = {333}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AccountSettingsViewModel f49666b;

        public x(com.apple.android.music.settings2.model.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AccountSettingsViewModel.x> r2) {
                r0 = this;
                r0.f49666b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel$x r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$x
                com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.f49666b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AccountSettingsViewModel$x r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.x) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49665a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                X6.e r4 = X6.e.f25863a
                r3.f49665a = r2
                r1 = 0
                r2 = 3
                java.lang.Object r4 = X6.e.c(r4, r1, r3, r2)
                if (r4 != r0) goto L25
                return r0
            L25:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                r4.booleanValue()
                com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = r3.f49666b
                Qj.j0 r3 = com.apple.android.music.settings2.model.AccountSettingsViewModel.access$get_isLoggedIn$p(r3)
                r3.setValue(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.model.AccountSettingsViewModel.y f49667a = null;

        static {
                com.apple.android.music.settings2.model.AccountSettingsViewModel$y r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$y
                r0.<init>()
                com.apple.android.music.settings2.model.AccountSettingsViewModel.y.f49667a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "signIn: failed"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f49668a;

        public z(p308oi.a r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49668a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AccountSettingsViewModel.access$getTAG$cp()
                oi.a r0 = r0.f49668a
                r0.invoke()
                return
        }
    }

    static {
            com.apple.android.music.settings2.model.AccountSettingsViewModel$c r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$c
            r0.<init>()
            com.apple.android.music.settings2.model.AccountSettingsViewModel.Companion = r0
            return
    }

    public AccountSettingsViewModel(android.app.Application r4) {
            r3 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            com.apple.android.music.AppleMusicApplication r4 = (com.apple.android.music.AppleMusicApplication) r4
            ja.E0 r4 = r4.e()
            r3.settingsManager = r4
            r4 = 0
            Qj.y0 r0 = Qj.z0.a(r4)
            r3._preferencesStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.preferencesStateFlow = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._isSignOutDialogOpen = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.isSignOutDialogOpen = r0
            Xa.q r0 = Xa.q.f26161a
            r0.getClass()
            Qj.l0 r0 = Xa.q.f26164d
            r3.socialProfile = r0
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._isLoggedIn = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.isLoggedIn = r0
            Qj.y0 r0 = Qj.z0.a(r4)
            r3._musicSDKAccessList = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.musicSDKAccessList = r0
            Sa.f0 r0 = new Sa.f0
            r1 = 7
            r2 = 0
            r0.<init>(r1, r4, r2)
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._subscriptionOfferState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.subscriptionOfferState = r0
            Sa.j r0 = new Sa.j
            r1 = 0
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r3.mediaApi$delegate = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$a
            r1.<init>(r3, r4)
            r2 = 3
            Nj.C1699g.c(r0, r4, r4, r1, r2)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$b r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$b
            r1.<init>(r3, r4)
            Nj.C1699g.c(r0, r4, r4, r1, r2)
            return
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = signOut$lambda$26()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$awaitBagConfig(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitBagConfig(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$catchingNonCancellation(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, java.lang.String r1, p308oi.l r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.catchingNonCancellation(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$fallbackPurchaseTitle(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, android.content.Context r1, boolean r2) {
            java.lang.String r0 = r0.fallbackPurchaseTitle(r1, r2)
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_isLoggedIn$p(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0._isLoggedIn
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_musicSDKAccessList$p(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            Qj.j0<java.util.List<S9.e>> r0 = r0._musicSDKAccessList
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_preferencesStateFlow$p(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            Qj.j0<O2.e> r0 = r0._preferencesStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_subscriptionOfferState$p(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            Qj.j0<Sa.f0> r0 = r0._subscriptionOfferState
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$isEligibleForFreeTrial(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, boolean r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.isEligibleForFreeTrial(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$resolvePurchaseTitle(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, android.content.Context r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.resolvePurchaseTitle(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$resolveSubscriptionOfferState(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.resolveSubscriptionOfferState(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$resolveUpgradeSummary(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, android.content.Context r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.resolveUpgradeSummary(r1, r2, r3)
            return r0
    }

    private final java.lang.Object awaitBagConfig(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.f
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.settings2.model.AccountSettingsViewModel$f r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.f) r0
            int r1 = r0.f49626c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49626c = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$f r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$f
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f49624a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49626c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L54
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            com.apple.android.music.storeapi.model.BagConfig r2 = r6.lastBagConfig()
            if (r2 == 0) goto L43
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L43:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$g r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$g
            r4 = 0
            r2.<init>(r6, r4)
            r0.f49626c = r3
            java.lang.String r6 = "awaitBagConfig"
            java.lang.Object r6 = r5.catchingNonCancellation(r6, r2, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            if (r6 == 0) goto L57
            goto L58
        L57:
            r3 = 0
        L58:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            kotlin.Unit r0 = getSignedOutAccountPreference$lambda$19(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c() {
            kotlin.Unit r0 = getPreferenceItems$lambda$7()
            return r0
    }

    private final <T> java.lang.Object catchingNonCancellation(java.lang.String r4, p308oi.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) {
            r3 = this;
            boolean r4 = r6 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.h
            if (r4 == 0) goto L13
            r4 = r6
            com.apple.android.music.settings2.model.AccountSettingsViewModel$h r4 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.h) r4
            int r0 = r4.f49633c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.f49633c = r0
            goto L18
        L13:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$h r4 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$h
            r4.<init>(r3, r6)
        L18:
            java.lang.Object r3 = r4.f49631a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f49633c
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            p020ai.r.b(r3)     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            return r3
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L2f:
            p020ai.r.b(r3)
            r4.f49633c = r1     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            java.lang.Object r3 = r5.invoke(r4)     // Catch: java.lang.Exception -> L3c java.util.concurrent.CancellationException -> L3e
            if (r3 != r6) goto L3b
            return r6
        L3b:
            return r3
        L3c:
            r3 = 0
            return r3
        L3e:
            r3 = move-exception
            throw r3
    }

    public static /* synthetic */ kotlin.Unit d() {
            kotlin.Unit r0 = getPreferenceItems$lambda$3()
            return r0
    }

    public static /* synthetic */ kotlin.Unit e() {
            kotlin.Unit r0 = getPreferenceItems$lambda$4()
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a f() {
            w9.a r0 = mediaApi_delegate$lambda$0()
            return r0
    }

    private final java.lang.String fallbackPurchaseTitle(android.content.Context r1, boolean r2) {
            r0 = this;
            if (r2 != 0) goto Lf
            r0 = 2132018189(0x7f14040d, float:1.9674678E38)
            java.lang.String r0 = r1.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
        Lf:
            boolean r0 = p202ja.a1.d()
            if (r0 == 0) goto L20
            r0 = 2132020131(0x7f140ba3, float:1.9678616E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L20:
            r0 = 2132020132(0x7f140ba4, float:1.9678618E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.l.d(r0)
            return r0
    }

    private final com.apple.android.music.settings2.model.b.AbstractC0601b familyItem(p308oi.a<kotlin.Unit> r10) {
            r9 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = p202ja.a1.e()
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.getHasFamily()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 != 0) goto L2e
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto L2a
            O2.e$a<java.lang.Boolean> r3 = p202ja.a1.f60669k
            java.lang.Object r0 = r0.c(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L2a
            boolean r1 = r0.booleanValue()
        L2a:
            if (r1 != 0) goto L2e
            r9 = 0
            return r9
        L2e:
            if (r2 == 0) goto L34
            r0 = 2132017483(0x7f14014b, float:1.9673246E38)
            goto L37
        L34:
            r0 = 2132017482(0x7f14014a, float:1.9673244E38)
        L37:
            android.app.Application r9 = r9.getApplication()
            android.content.Context r9 = r9.getApplicationContext()
            java.lang.String r2 = r9.getString(r0)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r9)
            com.apple.android.music.settings2.model.b$b$b r1 = new com.apple.android.music.settings2.model.b$b$b
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r8 = 382(0x17e, float:5.35E-43)
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    public static /* synthetic */ kotlin.Unit g(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$13(r0)
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getFriendsCategory(com.apple.android.music.mediaapi.models.PersonalSocialProfile r13, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r14, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r15) {
            r12 = this;
            r0 = 0
            r1 = 1
            if (r13 == 0) goto Lc
            boolean r2 = r13.isContactCheckAllowed()
            if (r2 != r1) goto Lc
            r4 = r1
            goto Ld
        Lc:
            r4 = r0
        Ld:
            if (r13 == 0) goto L16
            boolean r13 = r13.isDiscoverableByContact()
            if (r13 != r1) goto L16
            r0 = r1
        L16:
            com.apple.android.music.settings2.model.b$a r13 = new com.apple.android.music.settings2.model.b$a
            android.app.Application r1 = r12.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            r2 = 2132017475(0x7f140143, float:1.967323E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.app.Application r3 = r12.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r5 = 2132017479(0x7f140147, float:1.9673238E38)
            java.lang.String r5 = r3.getString(r5)
            kotlin.jvm.internal.l.f(r5, r2)
            android.app.Application r3 = r12.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r6 = 2132017478(0x7f140146, float:1.9673236E38)
            java.lang.String r6 = r3.getString(r6)
            com.apple.android.music.settings2.model.b$b$e r3 = new com.apple.android.music.settings2.model.b$b$e
            r9 = 8
            r7 = 0
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)
            android.app.Application r14 = r12.getApplication()
            android.content.Context r14 = r14.getApplicationContext()
            r4 = 2132017477(0x7f140145, float:1.9673234E38)
            java.lang.String r7 = r14.getString(r4)
            kotlin.jvm.internal.l.f(r7, r2)
            android.app.Application r12 = r12.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            r14 = 2132017476(0x7f140144, float:1.9673231E38)
            java.lang.String r8 = r12.getString(r14)
            com.apple.android.music.settings2.model.b$b$e r5 = new com.apple.android.music.settings2.model.b$b$e
            r11 = 8
            r9 = 0
            r10 = r15
            r6 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.apple.android.music.settings2.model.b$b$e[] r12 = new com.apple.android.music.settings2.model.b.AbstractC0601b.e[]{r3, r5}
            java.util.List r12 = p042bi.o.t(r12)
            r14 = 58
            r15 = 0
            r13.<init>(r1, r12, r15, r14)
            return r13
    }

    private final void getLinkedApps() {
            r4 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.settings2.model.AccountSettingsViewModel$i r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$i
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r1 = r2.plus(r1)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$j r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$j
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    private final java.lang.String getLinkedAppsSummary() {
            r3 = this;
            Qj.j0<java.util.List<S9.e>> r0 = r3._musicSDKAccessList
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lf
            int r0 = r0.size()
            goto L10
        Lf:
            r0 = 0
        L10:
            r1 = 1
            if (r0 == r1) goto L42
            r1 = 2
            if (r0 == r1) goto L32
            android.app.Application r3 = r3.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            android.content.res.Resources r3 = r3.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131886083(0x7f120003, float:1.9406735E38)
            java.lang.String r3 = r3.getQuantityString(r2, r0, r1)
            return r3
        L32:
            android.app.Application r3 = r3.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r0 = 2132017473(0x7f140141, float:1.9673225E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L42:
            android.app.Application r3 = r3.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r0 = 2132017472(0x7f140140, float:1.9673223E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getNotificationsCategory(p308oi.a<kotlin.Unit> r13) {
            r12 = this;
            android.app.Application r0 = r12.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 2132017464(0x7f140138, float:1.9673207E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.app.Application r2 = r12.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            r3 = 2132017465(0x7f140139, float:1.967321E38)
            java.lang.String r2 = r2.getString(r3)
            android.app.Application r12 = r12.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            r3 = 2132017470(0x7f14013e, float:1.967322E38)
            java.lang.String r5 = r12.getString(r3)
            kotlin.jvm.internal.l.f(r5, r1)
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 382(0x17e, float:5.35E-43)
            r10 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            java.util.List r12 = Bd.c.l(r4)
            com.apple.android.music.settings2.model.b$a r13 = new com.apple.android.music.settings2.model.b$a
            r1 = 50
            r13.<init>(r0, r12, r2, r1)
            return r13
    }

    private final com.apple.android.music.settings2.model.b.a getOthersCategory(p308oi.a<kotlin.Unit> r13, p308oi.a<kotlin.Unit> r14) {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Qj.j0<java.util.List<S9.e>> r1 = r12._musicSDKAccessList
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r2 = "getString(...)"
            if (r1 == 0) goto L3e
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1a
            goto L3e
        L1a:
            android.app.Application r1 = r12.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            r3 = 2132017474(0x7f140142, float:1.9673227E38)
            java.lang.String r5 = r1.getString(r3)
            kotlin.jvm.internal.l.f(r5, r2)
            java.lang.String r6 = r12.getLinkedAppsSummary()
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r7 = 0
            r11 = 378(0x17a, float:5.3E-43)
            r10 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.add(r4)
        L3e:
            Qj.j0<java.lang.Boolean> r13 = r12._isLoggedIn
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L78
            com.apple.android.music.settings2.model.b$b$b r3 = new com.apple.android.music.settings2.model.b$b$b
            android.app.Application r12 = r12.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            r13 = 2132017488(0x7f140150, float:1.9673256E38)
            java.lang.String r4 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r4, r2)
            lb.b r12 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r12 = r12.a()
            java.lang.String r5 = r12.userEmail()
            r7 = 0
            r8 = 0
            r6 = 0
            r10 = 506(0x1fa, float:7.09E-43)
            r9 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r0.add(r3)
        L78:
            com.apple.android.music.settings2.model.b$a r12 = new com.apple.android.music.settings2.model.b$a
            r13 = 59
            r14 = 0
            r12.<init>(r14, r0, r14, r13)
            return r12
    }

    public static /* synthetic */ java.util.List getPreferenceItems$default(com.apple.android.music.settings2.model.AccountSettingsViewModel r16, p308oi.a r17, p308oi.a r18, p308oi.a r19, p308oi.a r20, p308oi.a r21, p308oi.a r22, p308oi.a r23, p308oi.a r24, p308oi.a r25, p308oi.a r26, p308oi.a r27, p308oi.a r28, p308oi.l r29, p308oi.l r30, p308oi.a r31, p308oi.a r32, int r33, java.lang.Object r34) {
            r0 = r33
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            R4.b r1 = new R4.b
            r2 = 1
            r1.<init>(r2)
            goto Lf
        Ld:
            r1 = r17
        Lf:
            r2 = r0 & 2
            if (r2 == 0) goto L1a
            Sa.l r2 = new Sa.l
            r3 = 0
            r2.<init>(r3)
            goto L1c
        L1a:
            r2 = r18
        L1c:
            r3 = r0 & 4
            if (r3 == 0) goto L27
            Sa.m r3 = new Sa.m
            r4 = 0
            r3.<init>(r4)
            goto L29
        L27:
            r3 = r19
        L29:
            r4 = r0 & 8
            if (r4 == 0) goto L34
            Sa.n r4 = new Sa.n
            r5 = 0
            r4.<init>(r5)
            goto L36
        L34:
            r4 = r20
        L36:
            r5 = r0 & 16
            if (r5 == 0) goto L41
            Sa.d r5 = new Sa.d
            r6 = 0
            r5.<init>(r6)
            goto L43
        L41:
            r5 = r21
        L43:
            r6 = r0 & 32
            if (r6 == 0) goto L4e
            Sa.e r6 = new Sa.e
            r7 = 0
            r6.<init>(r7)
            goto L50
        L4e:
            r6 = r22
        L50:
            r7 = r0 & 64
            if (r7 == 0) goto L5b
            Sa.f r7 = new Sa.f
            r8 = 0
            r7.<init>(r8)
            goto L5d
        L5b:
            r7 = r23
        L5d:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L68
            Ck.p r8 = new Ck.p
            r9 = 1
            r8.<init>(r9)
            goto L6a
        L68:
            r8 = r24
        L6a:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L75
            Sa.g r9 = new Sa.g
            r10 = 0
            r9.<init>(r10)
            goto L77
        L75:
            r9 = r25
        L77:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L82
            Sa.h r10 = new Sa.h
            r11 = 0
            r10.<init>(r11)
            goto L84
        L82:
            r10 = r26
        L84:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L8f
            G5.h r11 = new G5.h
            r12 = 1
            r11.<init>(r12)
            goto L91
        L8f:
            r11 = r27
        L91:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L9c
            M.b r12 = new M.b
            r13 = 1
            r12.<init>(r13)
            goto L9e
        L9c:
            r12 = r28
        L9e:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto La9
            I.g1 r13 = new I.g1
            r14 = 2
            r13.<init>(r14)
            goto Lab
        La9:
            r13 = r29
        Lab:
            r14 = r0 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto Lb6
            I.h1 r14 = new I.h1
            r15 = 1
            r14.<init>(r15)
            goto Lb8
        Lb6:
            r14 = r30
        Lb8:
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Lc3
            L0.p r15 = new L0.p
            r0 = 1
            r15.<init>(r0)
            goto Lc5
        Lc3:
            r15 = r31
        Lc5:
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r33 & r0
            if (r0 == 0) goto Lf7
            Sa.k r0 = new Sa.k
            r17 = r1
            r1 = 0
            r0.<init>(r1)
            r18 = r17
            r33 = r0
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r17 = r16
            goto L119
        Lf7:
            r33 = r32
            r18 = r1
            r17 = r16
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
        L119:
            java.util.List r0 = r17.getPreferenceItems(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$1() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$10() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$11() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$12() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$13(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$14(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$15() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$16() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$2() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$3() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$4() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$5() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$6() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$7() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$8() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$9() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final com.apple.android.music.storeapi.model.UserProfile getProfile() {
            r2 = this;
            long r0 = J3.F.b()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r2 = r2.i()
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.userProfile(r0)
            return r2
    }

    private final com.apple.android.music.settings2.model.b.a getSignedOutAccountPreference() {
            r11 = this;
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            android.app.Application r1 = r11.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            r2 = 2132019733(0x7f140a15, float:1.967781E38)
            java.lang.String r4 = r1.getString(r2)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            com.apple.android.music.settings2.model.b$b$b r3 = new com.apple.android.music.settings2.model.b$b$b
            G5.f r9 = new G5.f
            r1 = 1
            r9.<init>(r11, r1)
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            r10 = 382(0x17e, float:5.35E-43)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.util.List r11 = Bd.c.l(r3)
            r1 = 59
            r2 = 0
            r0.<init>(r2, r11, r2, r1)
            return r0
    }

    private static final kotlin.Unit getSignedOutAccountPreference$lambda$19(com.apple.android.music.settings2.model.AccountSettingsViewModel r0) {
            r0.signIn()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getSocialCategory(p308oi.a<kotlin.Unit> r11) {
            r10 = this;
            android.app.Application r0 = r10.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 2132017480(0x7f140148, float:1.967324E38)
            java.lang.String r3 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.app.Application r10 = r10.getApplication()
            android.content.Context r10 = r10.getApplicationContext()
            r0 = 2132017481(0x7f140149, float:1.9673242E38)
            java.lang.String r4 = r10.getString(r0)
            com.apple.android.music.settings2.model.b$b$b r2 = new com.apple.android.music.settings2.model.b$b$b
            r6 = 0
            r7 = 0
            r5 = 0
            r9 = 378(0x17a, float:5.3E-43)
            r8 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.util.List r10 = Bd.c.l(r2)
            com.apple.android.music.settings2.model.b$a r11 = new com.apple.android.music.settings2.model.b$a
            r0 = 59
            r1 = 0
            r11.<init>(r1, r10, r1, r0)
            return r11
    }

    private final com.apple.android.music.settings2.model.b.a getSubscriptionCategory(p308oi.a<kotlin.Unit> r17, p308oi.a<kotlin.Unit> r18, p308oi.a<kotlin.Unit> r19, p308oi.a<kotlin.Unit> r20, p308oi.a<kotlin.Unit> r21, p308oi.a<kotlin.Unit> r22, p308oi.a<kotlin.Unit> r23, p308oi.a<kotlin.Unit> r24) {
            r16 = this;
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = 3
            r5 = 2
            android.app.Application r6 = r0.getApplication()
            android.content.Context r6 = r6.getApplicationContext()
            com.apple.android.music.storeapi.model.BagConfig r7 = H.C1151a.b()
            r8 = 0
            r9 = 1
            if (r7 == 0) goto L22
            boolean r7 = r7.getConsumptionOnlyMode()
            if (r7 != r9) goto L22
            r7 = r9
            goto L23
        L22:
            r7 = r8
        L23:
            Qj.j0<Sa.f0> r10 = r0._subscriptionOfferState
            java.lang.Object r10 = r10.getValue()
            Sa.f0 r10 = (Sa.f0) r10
            kotlin.jvm.internal.l.d(r6)
            boolean r11 = com.apple.android.music.utils.C4153i.v(r6)
            Qj.y0 r12 = p202ja.a1.f60657H
            java.lang.Object r13 = r12.getValue()
            O2.e r13 = (O2.e) r13
            if (r13 == 0) goto L4b
            O2.e$a<java.lang.Boolean> r14 = p202ja.a1.f60669k
            java.lang.Object r13 = r13.c(r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            if (r13 == 0) goto L4b
            boolean r13 = r13.booleanValue()
            goto L4c
        L4b:
            r13 = r8
        L4c:
            Qb.a r14 = Qb.a.f15781a
            r14.getClass()
            boolean r14 = Qb.a.i()
            if (r14 != 0) goto L75
            if (r13 == 0) goto L73
            java.lang.Object r12 = r12.getValue()
            O2.e r12 = (O2.e) r12
            if (r12 == 0) goto L70
            O2.e$a<java.lang.Boolean> r13 = p202ja.a1.f60680x
            java.lang.Object r12 = r12.c(r13)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            if (r12 == 0) goto L70
            boolean r12 = r12.booleanValue()
            goto L71
        L70:
            r12 = r8
        L71:
            if (r12 == 0) goto L75
        L73:
            r12 = r9
            goto L76
        L75:
            r12 = r8
        L76:
            boolean r13 = Qb.a.h()
            r14 = 2132017483(0x7f14014b, float:1.9673246E38)
            if (r13 == 0) goto Le0
            boolean r13 = Qb.a.i()
            if (r13 != 0) goto Le0
            com.apple.android.music.model.subscription.MusicReason r13 = p202ja.a1.h()
            int[] r15 = com.apple.android.music.settings2.model.AccountSettingsViewModel.e.f49623a
            int r13 = r13.ordinal()
            r13 = r15[r13]
            r15 = 2132017485(0x7f14014d, float:1.967325E38)
            if (r13 == r9) goto Lc7
            if (r13 == r5) goto Lbe
            bi.x r2 = p042bi.x.f36258a
            if (r13 == r4) goto La1
            r14 = 4
            if (r13 == r14) goto La1
            goto L110
        La1:
            if (r7 != 0) goto L110
            r13 = r18
            com.apple.android.music.settings2.model.b$b r0 = r0.upgradeToFamilyItem(r10, r13)
            com.apple.android.music.settings2.model.b$b$b r1 = getSubscriptionCategory$item(r6, r15, r1)
            com.apple.android.music.settings2.model.b$b r2 = getSubscriptionCategory$paymentInfoItem(r12, r3, r6)
            com.apple.android.music.settings2.model.b$b[] r3 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r4]
            r3[r8] = r0
            r3[r9] = r1
            r3[r5] = r2
            java.util.List r2 = p042bi.n.P(r3)
            goto L110
        Lbe:
            com.apple.android.music.settings2.model.b$b$b r0 = getSubscriptionCategory$item(r6, r14, r2)
            java.util.List r2 = Bd.c.l(r0)
            goto L110
        Lc7:
            com.apple.android.music.settings2.model.b$b$b r0 = getSubscriptionCategory$item(r6, r15, r1)
            com.apple.android.music.settings2.model.b$b$b r1 = getSubscriptionCategory$item(r6, r14, r2)
            com.apple.android.music.settings2.model.b$b r2 = getSubscriptionCategory$paymentInfoItem(r12, r3, r6)
            com.apple.android.music.settings2.model.b$b[] r3 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r4]
            r3[r8] = r0
            r3[r9] = r1
            r3[r5] = r2
            java.util.List r2 = p042bi.n.P(r3)
            goto L110
        Le0:
            boolean r1 = Qb.a.j()
            if (r1 != 0) goto Lf9
            r1 = r17
            com.apple.android.music.settings2.model.b$b r1 = r0.subscribeItem(r10, r1)
            com.apple.android.music.settings2.model.b$b r0 = r0.familyItem(r2)
            com.apple.android.music.settings2.model.b$b[] r0 = new com.apple.android.music.settings2.model.b.AbstractC0601b[]{r1, r0}
            java.util.List r2 = p042bi.n.P(r0)
            goto L110
        Lf9:
            boolean r1 = Qb.a.i()
            if (r1 == 0) goto L108
            com.apple.android.music.settings2.model.b$b$b r0 = getSubscriptionCategory$item(r6, r14, r2)
            java.util.List r2 = Bd.c.l(r0)
            goto L110
        L108:
            com.apple.android.music.settings2.model.b$b r0 = r0.familyItem(r2)
            java.util.List r2 = p042bi.o.u(r0)
        L110:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r12 == 0) goto L123
            r1 = 2132017435(0x7f14011b, float:1.9673148E38)
            r3 = r22
            com.apple.android.music.settings2.model.b$b$b r1 = getSubscriptionCategory$item(r6, r1, r3)
            r0.add(r1)
        L123:
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            if (r1 == 0) goto L131
            boolean r1 = r1.isReceiptsEnabled()
            if (r1 != r9) goto L131
            r1 = r9
            goto L132
        L131:
            r1 = r8
        L132:
            if (r1 == 0) goto L140
            r1 = 2132017456(0x7f140130, float:1.967319E38)
            r3 = r24
            com.apple.android.music.settings2.model.b$b$b r1 = getSubscriptionCategory$item(r6, r1, r3)
            r0.add(r1)
        L140:
            if (r11 == 0) goto L148
            boolean r1 = com.apple.android.music.utils.C4153i.u()
            if (r1 == 0) goto L149
        L148:
            r8 = r9
        L149:
            if (r7 != 0) goto L159
            if (r8 == 0) goto L159
            r1 = 2132017487(0x7f14014f, float:1.9673254E38)
            r3 = r23
            com.apple.android.music.settings2.model.b$b$b r1 = getSubscriptionCategory$item(r6, r1, r3)
            r0.add(r1)
        L159:
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r3 = 2132017466(0x7f14013a, float:1.9673211E38)
            java.lang.String r3 = r6.getString(r3)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r0 = p042bi.v.u0(r0, r2)
            r2 = 58
            r4 = 0
            r1.<init>(r3, r0, r4, r2)
            return r1
    }

    private static final com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b getSubscriptionCategory$item(android.content.Context r8, int r9, p308oi.a<kotlin.Unit> r10) {
            java.lang.String r1 = r8.getString(r9)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r8)
            com.apple.android.music.settings2.model.b$b$b r0 = new com.apple.android.music.settings2.model.b$b$b
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r7 = 382(0x17e, float:5.35E-43)
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private static final com.apple.android.music.settings2.model.b.AbstractC0601b getSubscriptionCategory$paymentInfoItem(boolean r2, p308oi.a<kotlin.Unit> r3, android.content.Context r4) {
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto L14
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
            java.lang.Object r0 = r0.c(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L16
        L14:
            java.lang.String r0 = ""
        L16:
            boolean r0 = Gj.A.Q(r0)
            if (r2 == 0) goto L27
            if (r0 != 0) goto L1f
            goto L27
        L1f:
            r2 = 2132017457(0x7f140131, float:1.9673193E38)
            com.apple.android.music.settings2.model.b$b$b r2 = getSubscriptionCategory$item(r4, r2, r3)
            return r2
        L27:
            r2 = 0
            return r2
    }

    private final com.apple.android.music.settings2.model.b.a getUserProfilePreference(com.apple.android.music.mediaapi.models.PersonalSocialProfile r15, boolean r16, p308oi.a<kotlin.Unit> r17) {
            r14 = this;
            r0 = 0
            if (r15 == 0) goto L8
            java.lang.String r1 = r15.getTitle()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.String r2 = ""
            if (r1 != 0) goto Le
            r1 = r2
        Le:
            int r3 = r1.length()
            if (r3 != 0) goto L26
            com.apple.android.music.storeapi.model.UserProfile r1 = r14.getProfile()
            if (r1 == 0) goto L1f
            java.lang.String r1 = r1.getName()
            goto L20
        L1f:
            r1 = r0
        L20:
            if (r1 != 0) goto L23
            goto L24
        L23:
            r2 = r1
        L24:
            r4 = r2
            goto L27
        L26:
            r4 = r1
        L27:
            if (r15 == 0) goto L2f
            java.lang.String r1 = r15.getImageUrl()
            r7 = r1
            goto L30
        L2f:
            r7 = r0
        L30:
            r1 = 1
            char[] r1 = new char[r1]
            r2 = 32
            r3 = 0
            r1[r3] = r2
            java.util.List r1 = Gj.A.b0(r4, r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L47:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L71
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Character r3 = Gj.B.o0(r3)
            if (r3 == 0) goto L6a
            char r3 = r3.charValue()
            char r3 = java.lang.Character.toUpperCase(r3)
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.lang.String r3 = r3.toString()
            goto L6b
        L6a:
            r3 = r0
        L6b:
            if (r3 == 0) goto L47
            r2.add(r3)
            goto L47
        L71:
            r1 = 2
            java.util.List r1 = p042bi.v.G0(r2, r1)
            r8 = r1
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r11 = 0
            r12 = 0
            java.lang.String r9 = ""
            r10 = 0
            r13 = 62
            java.lang.String r6 = p042bi.v.j0(r8, r9, r10, r11, r12, r13)
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            if (r15 == 0) goto L8e
            java.lang.String r15 = r15.getSubtitle()
            r5 = r15
            goto L8f
        L8e:
            r5 = r0
        L8f:
            if (r16 == 0) goto L93
            r8 = r0
            goto La3
        L93:
            android.app.Application r14 = r14.getApplication()
            android.content.Context r14 = r14.getApplicationContext()
            r15 = 2132018590(0x7f14059e, float:1.967549E38)
            java.lang.String r14 = r14.getString(r15)
            r8 = r14
        La3:
            com.apple.android.music.settings2.model.b$b$a r3 = new com.apple.android.music.settings2.model.b$b$a
            r10 = 650(0x28a, float:9.11E-43)
            r9 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.util.List r14 = Bd.c.l(r3)
            r15 = 59
            r1.<init>(r0, r14, r0, r15)
            return r1
    }

    public static /* synthetic */ kotlin.Unit h() {
            kotlin.Unit r0 = getPreferenceItems$lambda$10()
            return r0
    }

    public static /* synthetic */ kotlin.Unit i() {
            kotlin.Unit r0 = getPreferenceItems$lambda$2()
            return r0
    }

    private final java.lang.Object isEligibleForFreeTrial(boolean r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.k
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.settings2.model.AccountSettingsViewModel$k r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.k) r0
            int r1 = r0.f49639c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49639c = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$k r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$k
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f49637a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49639c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$l r6 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$l
            r2 = 0
            r6.<init>(r4, r5, r2)
            r0.f49639c = r3
            java.lang.String r5 = "isEligibleForFreeTrial"
            java.lang.Object r6 = r4.catchingNonCancellation(r5, r6, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.apple.android.music.commerce.model.CommerceOffersResponse r6 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r6
            r4 = 0
            if (r6 == 0) goto L55
            com.apple.android.music.commerce.model.UserInfo r5 = r6.getUserInfo()
            if (r5 == 0) goto L55
            boolean r5 = r5.isEligibleForFreeTrial()
            if (r5 != r3) goto L55
            goto L56
        L55:
            r3 = r4
        L56:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
    }

    public static /* synthetic */ kotlin.Unit j() {
            kotlin.Unit r0 = getPreferenceItems$lambda$16()
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$14(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit l() {
            kotlin.Unit r0 = getPreferenceItems$lambda$6()
            return r0
    }

    private final void loadSocialProfile() {
            r4 = this;
            com.apple.android.music.settings2.model.AccountSettingsViewModel$m r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$m
            r0.<init>(r4)
            u3.a r4 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = r1.plus(r0)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$n r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$n
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            Nj.C1699g.c(r4, r0, r3, r1, r2)
            return
    }

    public static /* synthetic */ kotlin.Unit m() {
            kotlin.Unit r0 = getPreferenceItems$lambda$1()
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    public static /* synthetic */ kotlin.Unit n() {
            kotlin.Unit r0 = getPreferenceItems$lambda$8()
            return r0
    }

    public static /* synthetic */ kotlin.Unit o() {
            kotlin.Unit r0 = getPreferenceItems$lambda$12()
            return r0
    }

    public static /* synthetic */ kotlin.Unit p() {
            kotlin.Unit r0 = getPreferenceItems$lambda$9()
            return r0
    }

    public static /* synthetic */ kotlin.Unit q() {
            kotlin.Unit r0 = getPreferenceItems$lambda$11()
            return r0
    }

    public static /* synthetic */ kotlin.Unit r() {
            kotlin.Unit r0 = getPreferenceItems$lambda$5()
            return r0
    }

    private final java.lang.Object resolvePurchaseTitle(android.content.Context r10, boolean r11, kotlin.coroutines.Continuation<? super java.lang.String> r12) {
            r9 = this;
            boolean r0 = r12 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.p
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.settings2.model.AccountSettingsViewModel$p r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.p) r0
            int r1 = r0.f49651f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49651f = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$p r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$p
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f49649d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49651f
            r3 = 0
            java.lang.String r4 = "getString(...)"
            r5 = 2132018189(0x7f14040d, float:1.9674678E38)
            r6 = 3
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L55
            if (r2 == r8) goto L4c
            if (r2 == r7) goto L40
            if (r2 != r6) goto L38
            java.lang.Object r9 = r0.f49646a
            android.content.Context r9 = (android.content.Context) r9
            p020ai.r.b(r12)
            goto Lb9
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            boolean r11 = r0.f49648c
            android.content.Context r10 = r0.f49647b
            java.lang.Object r9 = r0.f49646a
            com.apple.android.music.settings2.model.AccountSettingsViewModel r9 = (com.apple.android.music.settings2.model.AccountSettingsViewModel) r9
            p020ai.r.b(r12)
            goto L9e
        L4c:
            java.lang.Object r9 = r0.f49646a
            r10 = r9
            android.content.Context r10 = (android.content.Context) r10
            p020ai.r.b(r12)
            goto L7a
        L55:
            p020ai.r.b(r12)
            if (r11 != 0) goto L8f
            boolean r11 = p202ja.a1.d()
            if (r11 != 0) goto L68
            java.lang.String r9 = r10.getString(r5)
            kotlin.jvm.internal.l.f(r9, r4)
            return r9
        L68:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$q r11 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$q
            r11.<init>(r8, r3)
            r0.f49646a = r10
            r0.f49651f = r8
            java.lang.String r12 = "resolvePurchaseTitle: offer string lookup"
            java.lang.Object r12 = r9.catchingNonCancellation(r12, r11, r0)
            if (r12 != r1) goto L7a
            goto Lb7
        L7a:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L80
            java.lang.String r12 = ""
        L80:
            int r9 = r12.length()
            if (r9 != 0) goto L8e
            java.lang.String r9 = r10.getString(r5)
            kotlin.jvm.internal.l.f(r9, r4)
            return r9
        L8e:
            return r12
        L8f:
            r0.f49646a = r9
            r0.f49647b = r10
            r0.f49648c = r11
            r0.f49651f = r7
            java.lang.Object r12 = r9.awaitBagConfig(r0)
            if (r12 != r1) goto L9e
            goto Lb7
        L9e:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto Lab
            java.lang.String r9 = r9.fallbackPurchaseTitle(r10, r11)
            return r9
        Lab:
            r0.f49646a = r10
            r0.f49647b = r3
            r0.f49651f = r6
            java.lang.Object r12 = r9.isEligibleForFreeTrial(r11, r0)
            if (r12 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            r9 = r10
        Lb9:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r10 = r12.booleanValue()
            if (r10 == 0) goto Lcc
            r10 = 2132020131(0x7f140ba3, float:1.9678616E38)
            java.lang.String r9 = r9.getString(r10)
            kotlin.jvm.internal.l.d(r9)
            return r9
        Lcc:
            r10 = 2132020132(0x7f140ba4, float:1.9678618E38)
            java.lang.String r9 = r9.getString(r10)
            kotlin.jvm.internal.l.d(r9)
            return r9
    }

    private final java.lang.Object resolveSubscriptionOfferState(com.apple.android.music.settings2.model.AccountSettingsViewModel.C4080d r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.settings2.model.AccountSettingsViewModel$r r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$r
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final java.lang.Object resolveUpgradeSummary(android.content.Context r8, boolean r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
            r7 = this;
            boolean r0 = r10 instanceof com.apple.android.music.settings2.model.AccountSettingsViewModel.s
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.settings2.model.AccountSettingsViewModel$s r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel.s) r0
            int r1 = r0.f49660e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49660e = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$s r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$s
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f49658c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49660e
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.f49656a
            java.lang.String r7 = (java.lang.String) r7
            p020ai.r.b(r10)
            goto L98
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            android.content.Context r8 = r0.f49657b
            java.lang.Object r7 = r0.f49656a
            com.apple.android.music.settings2.model.AccountSettingsViewModel r7 = (com.apple.android.music.settings2.model.AccountSettingsViewModel) r7
            p020ai.r.b(r10)
            goto L7d
        L44:
            p020ai.r.b(r10)
            goto L5f
        L48:
            p020ai.r.b(r10)
            if (r9 == 0) goto L69
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            com.apple.android.music.settings2.model.AccountSettingsViewModel$t r8 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$t
            r8.<init>(r4, r6)
            r0.f49660e = r5
            java.lang.Object r10 = Nj.C1699g.f(r7, r8, r0)
            if (r10 != r1) goto L5f
            goto L96
        L5f:
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            int r7 = r10.length()
            if (r7 != 0) goto L68
            goto La4
        L68:
            return r10
        L69:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$v r9 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$v
            r9.<init>(r5, r6)
            r0.f49656a = r7
            r0.f49657b = r8
            r0.f49660e = r4
            java.lang.String r10 = "resolveUpgradeSummary: subscription offers lookup"
            java.lang.Object r10 = r7.catchingNonCancellation(r10, r9, r0)
            if (r10 != r1) goto L7d
            goto L96
        L7d:
            r9 = r10
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L83
            goto La4
        L83:
            com.apple.android.music.settings2.model.AccountSettingsViewModel$u r10 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$u
            r10.<init>(r8, r6)
            r0.f49656a = r9
            r0.f49657b = r6
            r0.f49660e = r3
            java.lang.String r8 = "resolveUpgradeSummary: loc lookup"
            java.lang.Object r10 = r7.catchingNonCancellation(r8, r10, r0)
            if (r10 != r1) goto L97
        L96:
            return r1
        L97:
            r7 = r9
        L98:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L9e
            java.lang.String r10 = ""
        L9e:
            int r8 = r10.length()
            if (r8 != 0) goto La5
        La4:
            return r6
        La5:
            java.lang.String r8 = "@@priceDiff@@"
            java.lang.String r7 = Gj.w.B(r10, r8, r7)
            return r7
    }

    public static /* synthetic */ kotlin.Unit s() {
            kotlin.Unit r0 = getPreferenceItems$lambda$15()
            return r0
    }

    private final void signIn() {
            r4 = this;
            com.apple.android.music.settings2.model.AccountSettingsViewModel$w r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$w
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$x r2 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$x
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public static /* synthetic */ void signOut$default(com.apple.android.music.settings2.model.AccountSettingsViewModel r0, p308oi.a r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            Sa.i r1 = new Sa.i
            r2 = 0
            r1.<init>(r2)
        La:
            r0.signOut(r1)
            return
    }

    private static final kotlin.Unit signOut$lambda$26() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final com.apple.android.music.settings2.model.b.AbstractC0601b subscribeItem(Sa.f0 r9, p308oi.a<kotlin.Unit> r10) {
            r8 = this;
            boolean r8 = r9.f19287a
            if (r8 == 0) goto L5
            goto L9
        L5:
            java.lang.String r1 = r9.f19288b
            if (r1 != 0) goto Lb
        L9:
            r8 = 0
            return r8
        Lb:
            com.apple.android.music.settings2.model.b$b$b r0 = new com.apple.android.music.settings2.model.b$b$b
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r7 = 382(0x17e, float:5.35E-43)
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private final void updateProfile(java.lang.String r4, boolean r5) {
            r3 = this;
            com.apple.android.music.settings2.model.AccountSettingsViewModel$B r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$B
            r0.<init>(r3, r4)
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = r1.plus(r0)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$C r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$C
            r2 = 0
            r1.<init>(r4, r5, r2)
            r4 = 2
            Nj.C1699g.c(r3, r0, r2, r1, r4)
            return
    }

    private final com.apple.android.music.settings2.model.b.AbstractC0601b upgradeToFamilyItem(Sa.f0 r10, p308oi.a<kotlin.Unit> r11) {
            r9 = this;
            boolean r0 = r10.f19287a
            if (r0 == 0) goto L6
            r9 = 0
            return r9
        L6:
            android.app.Application r9 = r9.getApplication()
            android.content.Context r9 = r9.getApplicationContext()
            r0 = 2132017484(0x7f14014c, float:1.9673248E38)
            java.lang.String r2 = r9.getString(r0)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r9)
            com.apple.android.music.settings2.model.b$b$b r1 = new com.apple.android.music.settings2.model.b$b$b
            r5 = 0
            r6 = 0
            java.lang.String r3 = r10.f19289c
            r4 = 0
            r8 = 378(0x17a, float:5.3E-43)
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    public final Qj.x0<java.util.List<S9.e>> getMusicSDKAccessList() {
            r0 = this;
            Qj.x0<java.util.List<S9.e>> r0 = r0.musicSDKAccessList
            return r0
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<kotlin.Unit> r19, p308oi.a<kotlin.Unit> r20, p308oi.a<kotlin.Unit> r21, p308oi.a<kotlin.Unit> r22, p308oi.a<kotlin.Unit> r23, p308oi.a<kotlin.Unit> r24, p308oi.a<kotlin.Unit> r25, p308oi.a<kotlin.Unit> r26, p308oi.a<kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28, p308oi.a<kotlin.Unit> r29, p308oi.a<kotlin.Unit> r30, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r31, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r32, p308oi.a<kotlin.Unit> r33, p308oi.a<kotlin.Unit> r34) {
            r18 = this;
            r0 = r18
            r1 = r21
            r9 = r30
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            java.lang.String r2 = "onProfileClicked"
            r3 = r19
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onEditProfileClicked"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "onSocialOnboardingClicked"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "onSubscriptionOfferClicked"
            r5 = r22
            kotlin.jvm.internal.l.g(r5, r2)
            java.lang.String r2 = "onSubscriptionUpgradeFamilyClicked"
            r6 = r23
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "onSubscriptionManageClicked"
            r7 = r24
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "onSubscriptionFamilyClicked"
            r8 = r25
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "onSubscriptionPaymentClicked"
            r14 = r26
            kotlin.jvm.internal.l.g(r14, r2)
            java.lang.String r2 = "onSubscriptionCountryClicked"
            r15 = r27
            kotlin.jvm.internal.l.g(r15, r2)
            java.lang.String r2 = "onSubscriptionRedeemClicked"
            r3 = r28
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onPaymentHistoryClicked"
            r3 = r29
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onNotificationsManageClicked"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "onFriendsContactsToggled"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "onFriendsAllowToggled"
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = "onSdkAppsClicked"
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "onSignOutClicked"
            kotlin.jvm.internal.l.g(r13, r2)
            android.app.Application r2 = r0.getApplication()
            r2.getApplicationContext()
            boolean r16 = Xa.c.e()
            Qj.x0<com.apple.android.music.mediaapi.models.PersonalSocialProfile> r2 = r0.socialProfile
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r2 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r2
            r17 = 0
            if (r2 == 0) goto L92
            boolean r3 = r2.isOnboarded()
            r4 = 1
            if (r3 != r4) goto L92
            r3 = r4
            goto L94
        L92:
            r3 = r17
        L94:
            Qj.j0<java.lang.Boolean> r4 = r0._isLoggedIn
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            if (r4 != 0) goto Laf
            com.apple.android.music.settings2.model.b$a r0 = r0.getSignedOutAccountPreference()
            r14.add(r0)
            return r14
        Laf:
            if (r3 == 0) goto Lb4
            r4 = r19
            goto Lb6
        Lb4:
            r4 = r20
        Lb6:
            com.apple.android.music.settings2.model.b$a r4 = r0.getUserProfilePreference(r2, r3, r4)
            r14.add(r4)
            if (r16 == 0) goto Lc8
            if (r3 != 0) goto Lc8
            com.apple.android.music.settings2.model.b$a r1 = r0.getSocialCategory(r1)
            r14.add(r1)
        Lc8:
            r1 = r15
            r15 = r2
            r2 = r6
            r6 = r1
            r17 = r3
            r1 = r5
            r3 = r7
            r4 = r8
            r5 = r26
            r7 = r28
            r8 = r29
            com.apple.android.music.settings2.model.b$a r1 = r0.getSubscriptionCategory(r1, r2, r3, r4, r5, r6, r7, r8)
            r14.add(r1)
            com.apple.android.music.settings2.model.b$a r1 = r0.getNotificationsCategory(r9)
            r14.add(r1)
            if (r16 == 0) goto Lf0
            if (r17 == 0) goto Lf0
            com.apple.android.music.settings2.model.b$a r1 = r0.getFriendsCategory(r15, r10, r11)
            r14.add(r1)
        Lf0:
            com.apple.android.music.settings2.model.b$a r0 = r0.getOthersCategory(r12, r13)
            r14.add(r0)
            return r14
    }

    public final Qj.x0<O2.e> getPreferencesStateFlow() {
            r0 = this;
            Qj.x0<O2.e> r0 = r0.preferencesStateFlow
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.mediaapi.models.PersonalSocialProfile> getSocialProfile() {
            r0 = this;
            Qj.x0<com.apple.android.music.mediaapi.models.PersonalSocialProfile> r0 = r0.socialProfile
            return r0
    }

    public final Qj.x0<Sa.f0> getSubscriptionOfferState() {
            r0 = this;
            Qj.x0<Sa.f0> r0 = r0.subscriptionOfferState
            return r0
    }

    public final Qj.x0<java.lang.Boolean> isLoggedIn() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isLoggedIn
            return r0
    }

    public final Qj.x0<java.lang.Boolean> isSignOutDialogOpen() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isSignOutDialogOpen
            return r0
    }

    public final void loadInitialDataIfNeeded() {
            r1 = this;
            boolean r0 = r1.hasLoadedInitialData
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.hasLoadedInitialData = r0
            r1.loadSocialProfile()
            r1.getLinkedApps()
            return
    }

    public final void setContactCheckAllowed(boolean r2) {
            r1 = this;
            java.lang.String r0 = "isContactCheckAllowed"
            r1.updateProfile(r0, r2)
            return
    }

    public final void setDiscoverableByContact(boolean r2) {
            r1 = this;
            java.lang.String r0 = "isDiscoverableByContact"
            r1.updateProfile(r0, r2)
            return
    }

    public final void setSignOutDialogOpen(boolean r3) {
            r2 = this;
            Qj.j0<java.lang.Boolean> r2 = r2._isSignOutDialogOpen
        L2:
            java.lang.Object r0 = r2.getValue()
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void signOut(p308oi.a<kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "onSignOut"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$z r0 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$z
            r0.<init>(r4)
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.AccountSettingsViewModel$A r1 = new com.apple.android.music.settings2.model.AccountSettingsViewModel$A
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 2
            Nj.C1699g.c(r3, r0, r2, r1, r4)
            return
    }
}
