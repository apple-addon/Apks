.class public final Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$c;,
        Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;,
        Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u0094\u00012\u00020\u0001:\u0004\u0095\u0001\u0096\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u009f\u0002\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0008\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0014\u0008\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u000e\u0008\u0002\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0008\u0002\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\"\u0010 J\r\u0010#\u001a\u00020\u0007\u00a2\u0006\u0004\u0008#\u0010$J\u001d\u0010&\u001a\u00020\u00072\u000e\u0008\u0002\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0015\u00a2\u0006\u0004\u0008)\u0010 J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002\u00a2\u0006\u0004\u0008+\u0010,J/\u00102\u001a\u0002012\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u00152\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u00082\u00103J\u000f\u00104\u001a\u000201H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u00086\u0010$J\u001d\u00107\u001a\u0002012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u00087\u00108J\u007f\u0010@\u001a\u0002012\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010>\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u001f\u0010C\u001a\u0004\u0018\u00010B2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\'\u0010G\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008G\u0010HJ\'\u0010I\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008I\u0010HJ\u001d\u0010J\u001a\u0002012\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008J\u00108JA\u0010M\u001a\u0002012\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u001f\u0010R\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008R\u0010SJ+\u0010T\u001a\u0002012\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008V\u0010$J\u0018\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020WH\u0082@\u00a2\u0006\u0004\u0008Y\u0010ZJ\u001f\u0010^\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008^\u0010_J \u0010`\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0004\u0008`\u0010aJ\"\u0010b\u001a\u0004\u0018\u00010O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0004\u0008b\u0010aJ\u0010\u0010c\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0004\u0008c\u0010dJ\u0018\u0010e\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0004\u0008e\u0010fJ>\u0010l\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010g2\u0006\u0010h\u001a\u00020O2\u001c\u0010k\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000i\u0012\u0006\u0012\u0004\u0018\u00010j0\u0014H\u0082@\u00a2\u0006\u0004\u0008l\u0010mJ\u000f\u0010n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008n\u0010$J\u000f\u0010o\u001a\u00020OH\u0002\u00a2\u0006\u0004\u0008o\u0010pR\u0017\u0010r\u001a\u00020q8\u0006\u00a2\u0006\u000c\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u001f\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0z8\u0006\u00a2\u0006\u000c\n\u0004\u0008{\u0010|\u001a\u0004\u0008}\u0010~R\u001a\u0010\u007f\u001a\u0008\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u007f\u0010yR \u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00150z8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u0080\u0001\u0010|\u001a\u0005\u0008\u0080\u0001\u0010~R\"\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0z8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u0081\u0001\u0010|\u001a\u0005\u0008\u0082\u0001\u0010~R\u001c\u0010\u0083\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0083\u0001\u0010yR \u0010\u0084\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00150z8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u0084\u0001\u0010|\u001a\u0005\u0008\u0084\u0001\u0010~R%\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0v8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0086\u0001\u0010yR)\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0z8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u0087\u0001\u0010|\u001a\u0005\u0008\u0088\u0001\u0010~R\u001c\u0010\u0089\u0001\u001a\u0008\u0012\u0004\u0012\u00020E0v8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0089\u0001\u0010yR \u0010\u008a\u0001\u001a\u0008\u0012\u0004\u0012\u00020E0z8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u008a\u0001\u0010|\u001a\u0005\u0008\u008b\u0001\u0010~R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0093\u0001\u00a8\u0006\u0097\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lkotlin/Function0;",
        "",
        "onProfileClicked",
        "onEditProfileClicked",
        "onSocialOnboardingClicked",
        "onSubscriptionOfferClicked",
        "onSubscriptionUpgradeFamilyClicked",
        "onSubscriptionManageClicked",
        "onSubscriptionFamilyClicked",
        "onSubscriptionPaymentClicked",
        "onSubscriptionCountryClicked",
        "onSubscriptionRedeemClicked",
        "onPaymentHistoryClicked",
        "onNotificationsManageClicked",
        "Lkotlin/Function1;",
        "",
        "onFriendsContactsToggled",
        "onFriendsAllowToggled",
        "onSdkAppsClicked",
        "onSignOutClicked",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;",
        "isAllowed",
        "setContactCheckAllowed",
        "(Z)V",
        "isDiscoverable",
        "setDiscoverableByContact",
        "loadInitialDataIfNeeded",
        "()V",
        "onSignOut",
        "signOut",
        "(Loi/a;)V",
        "isOpen",
        "setSignOutDialogOpen",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "getProfile",
        "()Lcom/apple/android/music/storeapi/model/UserProfile;",
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
        "profile",
        "isSocialOnboarded",
        "onClick",
        "Lcom/apple/android/music/settings2/model/b$a;",
        "getUserProfilePreference",
        "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getSignedOutAccountPreference",
        "()Lcom/apple/android/music/settings2/model/b$a;",
        "signIn",
        "getSocialCategory",
        "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "onOfferClicked",
        "onUpgradeFamilyClicked",
        "onManageClicked",
        "onFamilyClicked",
        "onPaymentClicked",
        "onCountryClicked",
        "onRedeemClicked",
        "getSubscriptionCategory",
        "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "Lcom/apple/android/music/settings2/model/b$b;",
        "familyItem",
        "(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;",
        "LSa/f0;",
        "state",
        "upgradeToFamilyItem",
        "(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;",
        "subscribeItem",
        "getNotificationsCategory",
        "onContactsToggled",
        "onAllowToggled",
        "getFriendsCategory",
        "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;",
        "",
        "attribute",
        "value",
        "updateProfile",
        "(Ljava/lang/String;Z)V",
        "getOthersCategory",
        "(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "loadSocialProfile",
        "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;",
        "inputs",
        "resolveSubscriptionOfferState",
        "(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "context",
        "isPlayBilling",
        "fallbackPurchaseTitle",
        "(Landroid/content/Context;Z)Ljava/lang/String;",
        "resolvePurchaseTitle",
        "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "resolveUpgradeSummary",
        "awaitBagConfig",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isEligibleForFreeTrial",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "T",
        "what",
        "Lkotlin/coroutines/Continuation;",
        "",
        "block",
        "catchingNonCancellation",
        "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getLinkedApps",
        "getLinkedAppsSummary",
        "()Ljava/lang/String;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "LO2/e;",
        "_preferencesStateFlow",
        "LQj/j0;",
        "LQj/x0;",
        "preferencesStateFlow",
        "LQj/x0;",
        "getPreferencesStateFlow",
        "()LQj/x0;",
        "_isSignOutDialogOpen",
        "isSignOutDialogOpen",
        "socialProfile",
        "getSocialProfile",
        "_isLoggedIn",
        "isLoggedIn",
        "LS9/e;",
        "_musicSDKAccessList",
        "musicSDKAccessList",
        "getMusicSDKAccessList",
        "_subscriptionOfferState",
        "subscriptionOfferState",
        "getSubscriptionOfferState",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "hasLoadedInitialData",
        "Z",
        "Companion",
        "c",
        "d",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field private static final ACCOUNT_CHANGE_TIMEOUT:J = 0x3a98L

.field private static final BAG_CONFIG_TIMEOUT:J = 0x1388L

.field public static final Companion:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$c;

.field private static final PRICE_DIFF_TOKEN:Ljava/lang/String; = "@@priceDiff@@"

.field private static final TAG:Ljava/lang/String; = "AccountSettingsViewModel"

.field private static final UPGRADE_FAMILY_LOC_KEY:Ljava/lang/String; = "FUSE.Settings.Upsell.Subscribed.UpgradeFamily.explanation"


# instance fields
.field private final _isLoggedIn:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isSignOutDialogOpen:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _musicSDKAccessList:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/List<",
            "LS9/e;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _preferencesStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final _subscriptionOfferState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LSa/f0;",
            ">;"
        }
    .end annotation
.end field

.field private volatile hasLoadedInitialData:Z

.field private final isLoggedIn:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isSignOutDialogOpen:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final mediaApi$delegate:Lai/k;

.field private final musicSDKAccessList:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/List<",
            "LS9/e;",
            ">;>;"
        }
    .end annotation
.end field

.field private final preferencesStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final socialProfile:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            ">;"
        }
    .end annotation
.end field

.field private final subscriptionOfferState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LSa/f0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 3

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 29
    .line 30
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isSignOutDialogOpen:LQj/j0;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isSignOutDialogOpen:LQj/x0;

    .line 43
    .line 44
    sget-object v0, LXa/q;->a:LXa/q;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget-object v0, LXa/q;->d:LQj/l0;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->socialProfile:LQj/x0;

    .line 52
    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isLoggedIn:LQj/j0;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isLoggedIn:LQj/x0;

    .line 80
    .line 81
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_musicSDKAccessList:LQj/j0;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->musicSDKAccessList:LQj/x0;

    .line 92
    .line 93
    new-instance v0, LSa/f0;

    .line 94
    .line 95
    const/4 v1, 0x7

    .line 96
    const/4 v2, 0x0

    .line 97
    invoke-direct {v0, v1, p1, v2}, LSa/f0;-><init>(ILjava/lang/String;Z)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_subscriptionOfferState:LQj/j0;

    .line 105
    .line 106
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->subscriptionOfferState:LQj/x0;

    .line 111
    .line 112
    new-instance v0, LSa/j;

    .line 113
    .line 114
    const/4 v1, 0x0

    .line 115
    invoke-direct {v0, v1}, LSa/j;-><init>(I)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 123
    .line 124
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$a;

    .line 129
    .line 130
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 131
    .line 132
    .line 133
    const/4 v2, 0x3

    .line 134
    invoke-static {v0, p1, p1, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 135
    .line 136
    .line 137
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b;

    .line 142
    .line 143
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v0, p1, p1, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 147
    .line 148
    .line 149
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->signOut$lambda$26()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$awaitBagConfig(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->awaitBagConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$catchingNonCancellation(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$fallbackPurchaseTitle(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->fallbackPurchaseTitle(Landroid/content/Context;Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_isLoggedIn$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isLoggedIn:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_musicSDKAccessList$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_musicSDKAccessList:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_preferencesStateFlow$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_subscriptionOfferState$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_subscriptionOfferState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isEligibleForFreeTrial(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isEligibleForFreeTrial(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$resolvePurchaseTitle(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->resolvePurchaseTitle(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$resolveSubscriptionOfferState(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->resolveSubscriptionOfferState(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$resolveUpgradeSummary(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->resolveUpgradeSummary(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final awaitBagConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_3
    new-instance v2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$g;

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    invoke-direct {v2, p1, v4}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$g;-><init>(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    iput v3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$f;->c:I

    .line 75
    .line 76
    const-string p1, "awaitBagConfig"

    .line 77
    .line 78
    invoke-direct {p0, p1, v2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v1, :cond_4

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_4
    :goto_1
    if-eqz p1, :cond_5

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    const/4 v3, 0x0

    .line 89
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSignedOutAccountPreference$lambda$19(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$7()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p3, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;

    .line 7
    .line 8
    iget v0, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;->c:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;

    .line 21
    .line 22
    invoke-direct {p1, p0, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;->c:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    iput v1, p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$h;->c:I

    .line 52
    .line 53
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 57
    if-ne p0, p3, :cond_3

    .line 58
    .line 59
    return-object p3

    .line 60
    :cond_3
    return-object p0

    .line 61
    :catch_0
    const/4 p0, 0x0

    .line 62
    return-object p0

    .line 63
    :catch_1
    move-exception p0

    .line 64
    throw p0
.end method

.method public static synthetic d()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$3()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$4()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final fallbackPurchaseTitle(Landroid/content/Context;Z)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const p0, 0x7f14040d

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "getString(...)"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-static {}, Lja/a1;->d()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    const p0, 0x7f140ba3

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    const p0, 0x7f140ba4

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method private final familyItem(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$b;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lja/a1;->e()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamily()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, v1

    .line 17
    :goto_0
    if-nez v2, :cond_2

    .line 18
    .line 19
    sget-object v0, Lja/a1;->H:LQj/y0;

    .line 20
    .line 21
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LO2/e;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget-object v3, Lja/a1;->k:LO2/e$a;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Boolean;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    :cond_1
    if-nez v1, :cond_2

    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_2
    if-eqz v2, :cond_3

    .line 48
    .line 49
    const v0, 0x7f14014b

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    const v0, 0x7f14014a

    .line 54
    .line 55
    .line 56
    :goto_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const-string p0, "getString(...)"

    .line 69
    .line 70
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 74
    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v3, 0x0

    .line 78
    const/4 v4, 0x0

    .line 79
    const/16 v8, 0x17e

    .line 80
    .line 81
    move-object v7, p1

    .line 82
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 83
    .line 84
    .line 85
    return-object v1
.end method

.method public static synthetic g(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$13(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getFriendsCategory(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->isContactCheckAllowed()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ne v2, v1, :cond_0

    .line 10
    .line 11
    move v4, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v4, v0

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->isDiscoverableByContact()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-ne p1, v1, :cond_1

    .line 21
    .line 22
    move v0, v1

    .line 23
    :cond_1
    new-instance p1, Lcom/apple/android/music/settings2/model/b$a;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const v2, 0x7f140143

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "getString(...)"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const v5, 0x7f140147

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const v6, 0x7f140146

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 79
    .line 80
    const/16 v9, 0x8

    .line 81
    .line 82
    const/4 v7, 0x0

    .line 83
    move-object v8, p2

    .line 84
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    const v4, 0x7f140145

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    const p2, 0x7f140144

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 121
    .line 122
    const/16 v11, 0x8

    .line 123
    .line 124
    const/4 v9, 0x0

    .line 125
    move-object v10, p3

    .line 126
    move v6, v0

    .line 127
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 128
    .line 129
    .line 130
    filled-new-array {v3, v5}, [Lcom/apple/android/music/settings2/model/b$b$e;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const/16 p2, 0x3a

    .line 139
    .line 140
    const/4 p3, 0x0

    .line 141
    invoke-direct {p1, v1, p0, p3, p2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 142
    .line 143
    .line 144
    return-object p1
.end method

.method private final getLinkedApps()V
    .locals 4

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$i;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v2, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$j;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$j;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private final getLinkedAppsSummary()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_musicSDKAccessList:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v2, 0x7f120003

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v2, v0, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const v0, 0x7f140141

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_2
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const v0, 0x7f140140

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getNotificationsCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f140138

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getString(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const v3, 0x7f140139

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const v3, 0x7f14013e

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 55
    .line 56
    const/4 v8, 0x0

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    const/4 v7, 0x0

    .line 60
    const/16 v11, 0x17e

    .line 61
    .line 62
    move-object v10, p1

    .line 63
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 64
    .line 65
    .line 66
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance p1, Lcom/apple/android/music/settings2/model/b$a;

    .line 71
    .line 72
    const/16 v1, 0x32

    .line 73
    .line 74
    invoke-direct {p1, v0, p0, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 75
    .line 76
    .line 77
    return-object p1
.end method

.method private final getOthersCategory(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_musicSDKAccessList:LQj/j0;

    .line 7
    .line 8
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    check-cast v1, Ljava/util/Collection;

    .line 15
    .line 16
    const-string v2, "getString(...)"

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v3, 0x7f140142

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getLinkedAppsSummary()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    const/16 v11, 0x17a

    .line 55
    .line 56
    move-object v10, p1

    .line 57
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isLoggedIn:LQj/j0;

    .line 64
    .line 65
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const p1, 0x7f140150

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userEmail()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const/4 v7, 0x0

    .line 110
    const/4 v8, 0x0

    .line 111
    const/4 v6, 0x0

    .line 112
    const/16 v10, 0x1fa

    .line 113
    .line 114
    move-object v9, p2

    .line 115
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    :cond_2
    new-instance p0, Lcom/apple/android/music/settings2/model/b$a;

    .line 122
    .line 123
    const/16 p1, 0x3b

    .line 124
    .line 125
    const/4 p2, 0x0

    .line 126
    invoke-direct {p0, p2, v0, p2, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 127
    .line 128
    .line 129
    return-object p0
.end method

.method public static synthetic getPreferenceItems$default(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;ILjava/lang/Object;)Ljava/util/List;
    .locals 16

    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 1
    new-instance v1, LR4/b;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LR4/b;-><init>(I)V

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v2, v0, 0x2

    if-eqz v2, :cond_1

    .line 2
    new-instance v2, LSa/l;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, LSa/l;-><init>(I)V

    goto :goto_1

    :cond_1
    move-object/from16 v2, p2

    :goto_1
    and-int/lit8 v3, v0, 0x4

    if-eqz v3, :cond_2

    .line 3
    new-instance v3, LSa/m;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, LSa/m;-><init>(I)V

    goto :goto_2

    :cond_2
    move-object/from16 v3, p3

    :goto_2
    and-int/lit8 v4, v0, 0x8

    if-eqz v4, :cond_3

    .line 4
    new-instance v4, LSa/n;

    const/4 v5, 0x0

    invoke-direct {v4, v5}, LSa/n;-><init>(I)V

    goto :goto_3

    :cond_3
    move-object/from16 v4, p4

    :goto_3
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_4

    .line 5
    new-instance v5, LSa/d;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, LSa/d;-><init>(I)V

    goto :goto_4

    :cond_4
    move-object/from16 v5, p5

    :goto_4
    and-int/lit8 v6, v0, 0x20

    if-eqz v6, :cond_5

    .line 6
    new-instance v6, LSa/e;

    const/4 v7, 0x0

    invoke-direct {v6, v7}, LSa/e;-><init>(I)V

    goto :goto_5

    :cond_5
    move-object/from16 v6, p6

    :goto_5
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_6

    .line 7
    new-instance v7, LSa/f;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, LSa/f;-><init>(I)V

    goto :goto_6

    :cond_6
    move-object/from16 v7, p7

    :goto_6
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_7

    .line 8
    new-instance v8, LCk/p;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, LCk/p;-><init>(I)V

    goto :goto_7

    :cond_7
    move-object/from16 v8, p8

    :goto_7
    and-int/lit16 v9, v0, 0x100

    if-eqz v9, :cond_8

    .line 9
    new-instance v9, LSa/g;

    const/4 v10, 0x0

    invoke-direct {v9, v10}, LSa/g;-><init>(I)V

    goto :goto_8

    :cond_8
    move-object/from16 v9, p9

    :goto_8
    and-int/lit16 v10, v0, 0x200

    if-eqz v10, :cond_9

    .line 10
    new-instance v10, LSa/h;

    const/4 v11, 0x0

    invoke-direct {v10, v11}, LSa/h;-><init>(I)V

    goto :goto_9

    :cond_9
    move-object/from16 v10, p10

    :goto_9
    and-int/lit16 v11, v0, 0x400

    if-eqz v11, :cond_a

    .line 11
    new-instance v11, LG5/h;

    const/4 v12, 0x1

    invoke-direct {v11, v12}, LG5/h;-><init>(I)V

    goto :goto_a

    :cond_a
    move-object/from16 v11, p11

    :goto_a
    and-int/lit16 v12, v0, 0x800

    if-eqz v12, :cond_b

    .line 12
    new-instance v12, LM/b;

    const/4 v13, 0x1

    invoke-direct {v12, v13}, LM/b;-><init>(I)V

    goto :goto_b

    :cond_b
    move-object/from16 v12, p12

    :goto_b
    and-int/lit16 v13, v0, 0x1000

    if-eqz v13, :cond_c

    .line 13
    new-instance v13, LI/g1;

    const/4 v14, 0x2

    invoke-direct {v13, v14}, LI/g1;-><init>(I)V

    goto :goto_c

    :cond_c
    move-object/from16 v13, p13

    :goto_c
    and-int/lit16 v14, v0, 0x2000

    if-eqz v14, :cond_d

    .line 14
    new-instance v14, LI/h1;

    const/4 v15, 0x1

    invoke-direct {v14, v15}, LI/h1;-><init>(I)V

    goto :goto_d

    :cond_d
    move-object/from16 v14, p14

    :goto_d
    and-int/lit16 v15, v0, 0x4000

    if-eqz v15, :cond_e

    .line 15
    new-instance v15, LL0/p;

    const/4 v0, 0x1

    invoke-direct {v15, v0}, LL0/p;-><init>(I)V

    goto :goto_e

    :cond_e
    move-object/from16 v15, p15

    :goto_e
    const v0, 0x8000

    and-int v0, p17, v0

    if-eqz v0, :cond_f

    .line 16
    new-instance v0, LSa/k;

    move-object/from16 p1, v1

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LSa/k;-><init>(I)V

    move-object/from16 p2, p1

    move-object/from16 p17, v0

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    move-object/from16 p5, v4

    move-object/from16 p6, v5

    move-object/from16 p7, v6

    move-object/from16 p8, v7

    move-object/from16 p9, v8

    move-object/from16 p10, v9

    move-object/from16 p11, v10

    move-object/from16 p12, v11

    move-object/from16 p13, v12

    move-object/from16 p14, v13

    move-object/from16 p15, v14

    move-object/from16 p16, v15

    move-object/from16 p1, p0

    goto :goto_f

    :cond_f
    move-object/from16 p17, p16

    move-object/from16 p2, v1

    move-object/from16 p1, p0

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    move-object/from16 p5, v4

    move-object/from16 p6, v5

    move-object/from16 p7, v6

    move-object/from16 p8, v7

    move-object/from16 p9, v8

    move-object/from16 p10, v9

    move-object/from16 p11, v10

    move-object/from16 p12, v11

    move-object/from16 p13, v12

    move-object/from16 p14, v13

    move-object/from16 p15, v14

    move-object/from16 p16, v15

    .line 17
    :goto_f
    invoke-virtual/range {p1 .. p17}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private static final getPreferenceItems$lambda$1()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$10()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$11()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$12()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$13(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$14(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$15()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$16()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$2()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$3()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$4()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$5()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$6()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$7()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$8()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$9()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getProfile()Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 2

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private final getSignedOutAccountPreference()Lcom/apple/android/music/settings2/model/b$a;
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const v2, 0x7f140a15

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const-string v1, "getString(...)"

    .line 19
    .line 20
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 24
    .line 25
    new-instance v9, LG5/f;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v9, p0, v1}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/16 v10, 0x17e

    .line 36
    .line 37
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const/16 v1, 0x3b

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-direct {v0, v2, p0, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method private static final getSignedOutAccountPreference$lambda$19(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->signIn()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final getSocialCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f140148

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v0, "getString(...)"

    .line 17
    .line 18
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const v0, 0x7f140149

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    new-instance v2, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    const/16 v9, 0x17a

    .line 42
    .line 43
    move-object v8, p1

    .line 44
    invoke-direct/range {v2 .. v9}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance p1, Lcom/apple/android/music/settings2/model/b$a;

    .line 52
    .line 53
    const/16 v0, 0x3b

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {p1, v1, p0, v1, v0}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method private final getSubscriptionCategory(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x2

    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x1

    .line 25
    if-eqz v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/BagConfig;->getConsumptionOnlyMode()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-ne v7, v9, :cond_0

    .line 32
    .line 33
    move v7, v9

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v7, v8

    .line 36
    :goto_0
    iget-object v10, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_subscriptionOfferState:LQj/j0;

    .line 37
    .line 38
    invoke-interface {v10}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v10

    .line 42
    check-cast v10, LSa/f0;

    .line 43
    .line 44
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v6}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    sget-object v12, Lja/a1;->H:LQj/y0;

    .line 52
    .line 53
    invoke-virtual {v12}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v13

    .line 57
    check-cast v13, LO2/e;

    .line 58
    .line 59
    if-eqz v13, :cond_1

    .line 60
    .line 61
    sget-object v14, Lja/a1;->k:LO2/e$a;

    .line 62
    .line 63
    invoke-virtual {v13, v14}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    check-cast v13, Ljava/lang/Boolean;

    .line 68
    .line 69
    if-eqz v13, :cond_1

    .line 70
    .line 71
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    move v13, v8

    .line 77
    :goto_1
    sget-object v14, LQb/a;->a:LQb/a;

    .line 78
    .line 79
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {}, LQb/a;->i()Z

    .line 83
    .line 84
    .line 85
    move-result v14

    .line 86
    if-nez v14, :cond_4

    .line 87
    .line 88
    if-eqz v13, :cond_3

    .line 89
    .line 90
    invoke-virtual {v12}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    check-cast v12, LO2/e;

    .line 95
    .line 96
    if-eqz v12, :cond_2

    .line 97
    .line 98
    sget-object v13, Lja/a1;->x:LO2/e$a;

    .line 99
    .line 100
    invoke-virtual {v12, v13}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    check-cast v12, Ljava/lang/Boolean;

    .line 105
    .line 106
    if-eqz v12, :cond_2

    .line 107
    .line 108
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result v12

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    move v12, v8

    .line 114
    :goto_2
    if-eqz v12, :cond_4

    .line 115
    .line 116
    :cond_3
    move v12, v9

    .line 117
    goto :goto_3

    .line 118
    :cond_4
    move v12, v8

    .line 119
    :goto_3
    invoke-static {}, LQb/a;->h()Z

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    const v14, 0x7f14014b

    .line 124
    .line 125
    .line 126
    if-eqz v13, :cond_8

    .line 127
    .line 128
    invoke-static {}, LQb/a;->i()Z

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    if-nez v13, :cond_8

    .line 133
    .line 134
    invoke-static {}, Lja/a1;->h()Lcom/apple/android/music/model/subscription/MusicReason;

    .line 135
    .line 136
    .line 137
    move-result-object v13

    .line 138
    sget-object v15, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$e;->a:[I

    .line 139
    .line 140
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 141
    .line 142
    .line 143
    move-result v13

    .line 144
    aget v13, v15, v13

    .line 145
    .line 146
    const v15, 0x7f14014d

    .line 147
    .line 148
    .line 149
    if-eq v13, v9, :cond_7

    .line 150
    .line 151
    if-eq v13, v5, :cond_6

    .line 152
    .line 153
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 154
    .line 155
    if-eq v13, v4, :cond_5

    .line 156
    .line 157
    const/4 v14, 0x4

    .line 158
    if-eq v13, v14, :cond_5

    .line 159
    .line 160
    goto/16 :goto_4

    .line 161
    .line 162
    :cond_5
    if-nez v7, :cond_b

    .line 163
    .line 164
    move-object/from16 v13, p2

    .line 165
    .line 166
    invoke-direct {v0, v10, v13}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->upgradeToFamilyItem(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-static {v6, v15, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-static {v12, v3, v6}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$paymentInfoItem(ZLoi/a;Landroid/content/Context;)Lcom/apple/android/music/settings2/model/b$b;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    new-array v3, v4, [Lcom/apple/android/music/settings2/model/b$b;

    .line 179
    .line 180
    aput-object v0, v3, v8

    .line 181
    .line 182
    aput-object v1, v3, v9

    .line 183
    .line 184
    aput-object v2, v3, v5

    .line 185
    .line 186
    invoke-static {v3}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    goto :goto_4

    .line 191
    :cond_6
    invoke-static {v6, v14, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    goto :goto_4

    .line 200
    :cond_7
    invoke-static {v6, v15, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-static {v6, v14, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v12, v3, v6}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$paymentInfoItem(ZLoi/a;Landroid/content/Context;)Lcom/apple/android/music/settings2/model/b$b;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    new-array v3, v4, [Lcom/apple/android/music/settings2/model/b$b;

    .line 213
    .line 214
    aput-object v0, v3, v8

    .line 215
    .line 216
    aput-object v1, v3, v9

    .line 217
    .line 218
    aput-object v2, v3, v5

    .line 219
    .line 220
    invoke-static {v3}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    goto :goto_4

    .line 225
    :cond_8
    invoke-static {}, LQb/a;->j()Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-nez v1, :cond_9

    .line 230
    .line 231
    move-object/from16 v1, p1

    .line 232
    .line 233
    invoke-direct {v0, v10, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->subscribeItem(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-direct {v0, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->familyItem(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    filled-new-array {v1, v0}, [Lcom/apple/android/music/settings2/model/b$b;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-static {v0}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    goto :goto_4

    .line 250
    :cond_9
    invoke-static {}, LQb/a;->i()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_a

    .line 255
    .line 256
    invoke-static {v6, v14, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    goto :goto_4

    .line 265
    :cond_a
    invoke-direct {v0, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->familyItem(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-static {v0}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    :cond_b
    :goto_4
    new-instance v0, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 276
    .line 277
    .line 278
    if-eqz v12, :cond_c

    .line 279
    .line 280
    const v1, 0x7f14011b

    .line 281
    .line 282
    .line 283
    move-object/from16 v3, p6

    .line 284
    .line 285
    invoke-static {v6, v1, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    :cond_c
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    if-eqz v1, :cond_d

    .line 297
    .line 298
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isReceiptsEnabled()Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-ne v1, v9, :cond_d

    .line 303
    .line 304
    move v1, v9

    .line 305
    goto :goto_5

    .line 306
    :cond_d
    move v1, v8

    .line 307
    :goto_5
    if-eqz v1, :cond_e

    .line 308
    .line 309
    const v1, 0x7f140130

    .line 310
    .line 311
    .line 312
    move-object/from16 v3, p8

    .line 313
    .line 314
    invoke-static {v6, v1, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    :cond_e
    if-eqz v11, :cond_f

    .line 322
    .line 323
    invoke-static {}, Lcom/apple/android/music/utils/i;->u()Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-eqz v1, :cond_10

    .line 328
    .line 329
    :cond_f
    move v8, v9

    .line 330
    :cond_10
    if-nez v7, :cond_11

    .line 331
    .line 332
    if-eqz v8, :cond_11

    .line 333
    .line 334
    const v1, 0x7f14014f

    .line 335
    .line 336
    .line 337
    move-object/from16 v3, p7

    .line 338
    .line 339
    invoke-static {v6, v1, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    :cond_11
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 347
    .line 348
    const v3, 0x7f14013a

    .line 349
    .line 350
    .line 351
    invoke-virtual {v6, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    const-string v4, "getString(...)"

    .line 356
    .line 357
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    check-cast v2, Ljava/util/Collection;

    .line 361
    .line 362
    invoke-static {v0, v2}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    const/16 v2, 0x3a

    .line 367
    .line 368
    const/4 v4, 0x0

    .line 369
    invoke-direct {v1, v3, v0, v4, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 370
    .line 371
    .line 372
    return-object v1
.end method

.method private static final getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$b$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const-string p0, "getString(...)"

    .line 6
    .line 7
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/16 v7, 0x17e

    .line 17
    .line 18
    move-object v6, p2

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method private static final getSubscriptionCategory$paymentInfoItem(ZLoi/a;Landroid/content/Context;)Lcom/apple/android/music/settings2/model/b$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Lcom/apple/android/music/settings2/model/b$b;"
        }
    .end annotation

    .line 1
    sget-object v0, Lja/a1;->H:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LO2/e;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lja/a1;->z:LO2/e$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const-string v0, ""

    .line 22
    .line 23
    :cond_1
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz p0, :cond_3

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const p0, 0x7f140131

    .line 33
    .line 34
    .line 35
    invoke-static {p2, p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory$item(Landroid/content/Context;ILoi/a;)Lcom/apple/android/music/settings2/model/b$b$b;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method private final getUserProfilePreference(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    const-string v2, ""

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    move-object v1, v2

    .line 15
    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_4

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getProfile()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move-object v1, v0

    .line 33
    :goto_1
    if-nez v1, :cond_3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    move-object v2, v1

    .line 37
    :goto_2
    move-object v4, v2

    .line 38
    goto :goto_3

    .line 39
    :cond_4
    move-object v4, v1

    .line 40
    :goto_3
    if-eqz p1, :cond_5

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    move-object v7, v1

    .line 47
    goto :goto_4

    .line 48
    :cond_5
    move-object v7, v0

    .line 49
    :goto_4
    const/4 v1, 0x1

    .line 50
    new-array v1, v1, [C

    .line 51
    .line 52
    const/16 v2, 0x20

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    aput-char v2, v1, v3

    .line 56
    .line 57
    invoke-static {v4, v1}, LGj/A;->b0(Ljava/lang/String;[C)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ljava/lang/Iterable;

    .line 62
    .line 63
    new-instance v2, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_6
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_8

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v3}, LGj/B;->o0(Ljava/lang/String;)Ljava/lang/Character;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_7

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/Character;->charValue()C

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-static {v3}, Ljava/lang/Character;->toUpperCase(C)C

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v3}, Ljava/lang/Character;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    goto :goto_6

    .line 107
    :cond_7
    move-object v3, v0

    .line 108
    :goto_6
    if-eqz v3, :cond_6

    .line 109
    .line 110
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_8
    const/4 v1, 0x2

    .line 115
    invoke-static {v2, v1}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    move-object v8, v1

    .line 120
    check-cast v8, Ljava/lang/Iterable;

    .line 121
    .line 122
    const/4 v11, 0x0

    .line 123
    const/4 v12, 0x0

    .line 124
    const-string v9, ""

    .line 125
    .line 126
    const/4 v10, 0x0

    .line 127
    const/16 v13, 0x3e

    .line 128
    .line 129
    invoke-static/range {v8 .. v13}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 134
    .line 135
    if-eqz p1, :cond_9

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    move-object v5, p1

    .line 142
    goto :goto_7

    .line 143
    :cond_9
    move-object v5, v0

    .line 144
    :goto_7
    if-eqz p2, :cond_a

    .line 145
    .line 146
    move-object v8, v0

    .line 147
    goto :goto_8

    .line 148
    :cond_a
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    const p1, 0x7f14059e

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    move-object v8, p0

    .line 164
    :goto_8
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 165
    .line 166
    const/16 v10, 0x28a

    .line 167
    .line 168
    move-object/from16 v9, p3

    .line 169
    .line 170
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/settings2/model/b$b$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    const/16 p1, 0x3b

    .line 178
    .line 179
    invoke-direct {v1, v0, p0, v0, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 180
    .line 181
    .line 182
    return-object v1
.end method

.method public static synthetic h()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$10()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic i()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$2()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final isEligibleForFreeTrial(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$l;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-direct {p2, p0, p1, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$l;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    iput v3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$k;->c:I

    .line 58
    .line 59
    const-string p1, "isEligibleForFreeTrial"

    .line 60
    .line 61
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/UserInfo;->isEligibleForFreeTrial()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ne p1, v3, :cond_4

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move v3, p0

    .line 87
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method public static synthetic j()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$16()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic k(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$14(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$6()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final loadSocialProfile()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$m;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v1, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$n;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v0, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static synthetic m()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$1()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static synthetic n()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$8()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic o()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$12()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic p()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$9()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic q()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$11()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic r()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$5()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final resolvePurchaseTitle(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const-string v4, "getString(...)"

    .line 33
    .line 34
    const v5, 0x7f14040d

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    const/4 v7, 0x2

    .line 39
    const/4 v8, 0x1

    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    if-eq v2, v8, :cond_3

    .line 43
    .line 44
    if-eq v2, v7, :cond_2

    .line 45
    .line 46
    if-ne v2, v6, :cond_1

    .line 47
    .line 48
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Landroid/content/Context;

    .line 51
    .line 52
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-boolean p2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->c:Z

    .line 66
    .line 67
    iget-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->b:Landroid/content/Context;

    .line 68
    .line 69
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 72
    .line 73
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 78
    .line 79
    move-object p1, p0

    .line 80
    check-cast p1, Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    if-nez p2, :cond_9

    .line 90
    .line 91
    invoke-static {}, Lja/a1;->d()Z

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    if-nez p2, :cond_5

    .line 96
    .line 97
    invoke-virtual {p1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_5
    new-instance p2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$q;

    .line 106
    .line 107
    invoke-direct {p2, v8, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 108
    .line 109
    .line 110
    iput-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 111
    .line 112
    iput v8, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 113
    .line 114
    const-string p3, "resolvePurchaseTitle: offer string lookup"

    .line 115
    .line 116
    invoke-direct {p0, p3, p2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    if-ne p3, v1, :cond_6

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    :goto_1
    check-cast p3, Ljava/lang/String;

    .line 124
    .line 125
    if-nez p3, :cond_7

    .line 126
    .line 127
    const-string p3, ""

    .line 128
    .line 129
    :cond_7
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-nez p0, :cond_8

    .line 134
    .line 135
    invoke-virtual {p1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_8
    return-object p3

    .line 144
    :cond_9
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 145
    .line 146
    iput-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->b:Landroid/content/Context;

    .line 147
    .line 148
    iput-boolean p2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->c:Z

    .line 149
    .line 150
    iput v7, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 151
    .line 152
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->awaitBagConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    if-ne p3, v1, :cond_a

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_a
    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    .line 160
    .line 161
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 162
    .line 163
    .line 164
    move-result p3

    .line 165
    if-nez p3, :cond_b

    .line 166
    .line 167
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->fallbackPurchaseTitle(Landroid/content/Context;Z)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :cond_b
    iput-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->a:Ljava/lang/Object;

    .line 173
    .line 174
    iput-object v3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->b:Landroid/content/Context;

    .line 175
    .line 176
    iput v6, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$p;->f:I

    .line 177
    .line 178
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isEligibleForFreeTrial(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    if-ne p3, v1, :cond_c

    .line 183
    .line 184
    :goto_3
    return-object v1

    .line 185
    :cond_c
    move-object p0, p1

    .line 186
    :goto_4
    check-cast p3, Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_d

    .line 193
    .line 194
    const p1, 0x7f140ba3

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    return-object p0

    .line 205
    :cond_d
    const p1, 0x7f140ba4

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    return-object p0
.end method

.method private final resolveSubscriptionOfferState(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method private final resolveUpgradeSummary(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->b:Landroid/content/Context;

    .line 60
    .line 61
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 64
    .line 65
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    if-eqz p2, :cond_7

    .line 77
    .line 78
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 79
    .line 80
    sget-object p0, LXj/b;->b:LXj/b;

    .line 81
    .line 82
    new-instance p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$t;

    .line 83
    .line 84
    invoke-direct {p1, v4, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    iput v5, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 88
    .line 89
    invoke-static {p0, p1, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    if-ne p3, v1, :cond_5

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    :goto_1
    check-cast p3, Ljava/lang/CharSequence;

    .line 97
    .line 98
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-nez p0, :cond_6

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    return-object p3

    .line 106
    :cond_7
    new-instance p2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$v;

    .line 107
    .line 108
    invoke-direct {p2, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object p1, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->b:Landroid/content/Context;

    .line 114
    .line 115
    iput v4, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 116
    .line 117
    const-string p3, "resolveUpgradeSummary: subscription offers lookup"

    .line 118
    .line 119
    invoke-direct {p0, p3, p2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    if-ne p3, v1, :cond_8

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_8
    :goto_2
    move-object p2, p3

    .line 127
    check-cast p2, Ljava/lang/String;

    .line 128
    .line 129
    if-nez p2, :cond_9

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_9
    new-instance p3, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$u;

    .line 133
    .line 134
    invoke-direct {p3, p1, v6}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$u;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    iput-object p2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->a:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object v6, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->b:Landroid/content/Context;

    .line 140
    .line 141
    iput v3, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$s;->e:I

    .line 142
    .line 143
    const-string p1, "resolveUpgradeSummary: loc lookup"

    .line 144
    .line 145
    invoke-direct {p0, p1, p3, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->catchingNonCancellation(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    if-ne p3, v1, :cond_a

    .line 150
    .line 151
    :goto_3
    return-object v1

    .line 152
    :cond_a
    move-object p0, p2

    .line 153
    :goto_4
    check-cast p3, Ljava/lang/String;

    .line 154
    .line 155
    if-nez p3, :cond_b

    .line 156
    .line 157
    const-string p3, ""

    .line 158
    .line 159
    :cond_b
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-nez p1, :cond_c

    .line 164
    .line 165
    :goto_5
    return-object v6

    .line 166
    :cond_c
    const-string p1, "@@priceDiff@@"

    .line 167
    .line 168
    invoke-static {p3, p1, p0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    return-object p0
.end method

.method public static synthetic s()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems$lambda$15()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final signIn()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$w;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$x;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$x;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x2

    .line 17
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic signOut$default(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Loi/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    new-instance p1, LSa/i;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-direct {p1, p2}, LSa/i;-><init>(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->signOut(Loi/a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static final signOut$lambda$26()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private final subscribeItem(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSa/f0;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$b;"
        }
    .end annotation

    .line 1
    iget-boolean p0, p1, LSa/f0;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p1, LSa/f0;->b:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :goto_0
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/16 v7, 0x17e

    .line 19
    .line 20
    move-object v6, p2

    .line 21
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method private final updateProfile(Ljava/lang/String;Z)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v1, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$C;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, p2, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$C;-><init>(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final upgradeToFamilyItem(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSa/f0;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$b;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p1, LSa/f0;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const v0, 0x7f14014c

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string p0, "getString(...)"

    .line 23
    .line 24
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    iget-object v3, p1, LSa/f0;->c:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/16 v8, 0x17a

    .line 35
    .line 36
    move-object v7, p2

    .line 37
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 38
    .line 39
    .line 40
    return-object v1
.end method


# virtual methods
.method public final getMusicSDKAccessList()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "LS9/e;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->musicSDKAccessList:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreferenceItems(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v9, p12

    move-object/from16 v10, p13

    move-object/from16 v11, p14

    move-object/from16 v12, p15

    move-object/from16 v13, p16

    const-string v2, "onProfileClicked"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onEditProfileClicked"

    move-object/from16 v4, p2

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSocialOnboardingClicked"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionOfferClicked"

    move-object/from16 v5, p4

    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionUpgradeFamilyClicked"

    move-object/from16 v6, p5

    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionManageClicked"

    move-object/from16 v7, p6

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionFamilyClicked"

    move-object/from16 v8, p7

    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionPaymentClicked"

    move-object/from16 v14, p8

    invoke-static {v14, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionCountryClicked"

    move-object/from16 v15, p9

    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSubscriptionRedeemClicked"

    move-object/from16 v3, p10

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onPaymentHistoryClicked"

    move-object/from16 v3, p11

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onNotificationsManageClicked"

    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onFriendsContactsToggled"

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onFriendsAllowToggled"

    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSdkAppsClicked"

    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSignOutClicked"

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v2

    .line 2
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    invoke-static {}, LXa/c;->e()Z

    move-result v16

    .line 3
    iget-object v2, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->socialProfile:LQj/x0;

    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    const/16 v17, 0x0

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->isOnboarded()Z

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_0

    move v3, v4

    goto :goto_0

    :cond_0
    move/from16 v3, v17

    .line 5
    :goto_0
    iget-object v4, v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isLoggedIn:LQj/j0;

    invoke-interface {v4}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 6
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    if-nez v4, :cond_1

    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSignedOutAccountPreference()Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v0

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v14

    :cond_1
    if-eqz v3, :cond_2

    move-object/from16 v4, p1

    goto :goto_1

    :cond_2
    move-object/from16 v4, p2

    .line 8
    :goto_1
    invoke-direct {v0, v2, v3, v4}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getUserProfilePreference(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v4

    .line 9
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v16, :cond_3

    if-nez v3, :cond_3

    .line 10
    invoke-direct {v0, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSocialCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    move-object v1, v15

    move-object v15, v2

    move-object v2, v6

    move-object v6, v1

    move/from16 v17, v3

    move-object v1, v5

    move-object v3, v7

    move-object v4, v8

    move-object/from16 v5, p8

    move-object/from16 v7, p10

    move-object/from16 v8, p11

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionCategory(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 12
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-direct {v0, v9}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getNotificationsCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v16, :cond_4

    if-eqz v17, :cond_4

    .line 14
    invoke-direct {v0, v15, v10, v11}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getFriendsCategory(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 15
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    :cond_4
    invoke-direct {v0, v12, v13}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getOthersCategory(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v0

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v14
.end method

.method public final getPreferencesStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSocialProfile()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->socialProfile:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionOfferState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LSa/f0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->subscriptionOfferState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isLoggedIn()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isLoggedIn:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSignOutDialogOpen()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isSignOutDialogOpen:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadInitialDataIfNeeded()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->hasLoadedInitialData:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->hasLoadedInitialData:Z

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->loadSocialProfile()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getLinkedApps()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setContactCheckAllowed(Z)V
    .locals 1

    .line 1
    const-string v0, "isContactCheckAllowed"

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->updateProfile(Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDiscoverableByContact(Z)V
    .locals 1

    .line 1
    const-string v0, "isDiscoverableByContact"

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->updateProfile(Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSignOutDialogOpen(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->_isSignOutDialogOpen:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-void
.end method

.method public final signOut(Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSignOut"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$z;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$z;-><init>(Loi/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$A;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$A;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    return-void
.end method
