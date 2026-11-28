package com.apple.android.music.settings2.model;

import C3.C0984b;
import Ck.C1031p;
import Gj.C1149a;
import H.C1151a;
import I.g1;
import I.h1;
import J3.F;
import Nj.C1699g;
import Nj.G;
import Nj.S;
import Nj.S0;
import Nj.Y;
import Qj.C1828d0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.n0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import S9.d;
import Sa.C2130d;
import Sa.C2131e;
import Sa.C2132f;
import Sa.C2133g;
import Sa.C2134h;
import Sa.C2135i;
import Sa.C2136j;
import Sa.C2137k;
import Sa.C2138l;
import Sa.C2139m;
import Sa.C2140n;
import Sa.f0;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.I0;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.E0;
import p202ja.a1;
import p202ja.e1;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0094\u00012\u00020\u0001:\u0004\u0095\u0001\u0096\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u009f\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010 J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00072\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0015¢\u0006\u0004\b)\u0010 J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010$J\u001d\u00107\u001a\u0002012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b7\u00108J\u007f\u0010@\u001a\u0002012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u0004\u0018\u00010B2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bI\u0010HJ\u001d\u0010J\u001a\u0002012\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bJ\u00108JA\u0010M\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010R\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u0015H\u0002¢\u0006\u0004\bR\u0010SJ+\u0010T\u001a\u0002012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010$J\u0018\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020WH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0002¢\u0006\u0004\b^\u0010_J \u0010`\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b`\u0010aJ\"\u0010b\u001a\u0004\u0018\u00010O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bb\u0010aJ\u0010\u0010c\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bc\u0010dJ\u0018\u0010e\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\be\u0010fJ>\u0010l\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010g2\u0006\u0010h\u001a\u00020O2\u001c\u0010k\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000i\u0012\u0006\u0012\u0004\u0018\u00010j0\u0014H\u0082@¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u0007H\u0002¢\u0006\u0004\bn\u0010$J\u000f\u0010o\u001a\u00020OH\u0002¢\u0006\u0004\bo\u0010pR\u0017\u0010r\u001a\u00020q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001f\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010yR \u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010|\u001a\u0005\b\u0080\u0001\u0010~R\"\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0z8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~R\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010yR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0084\u0001\u0010~R%\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010yR)\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0z8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010|\u001a\u0005\b\u0088\u0001\u0010~R\u001c\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020E0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010yR \u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020E0z8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010|\u001a\u0005\b\u008b\u0001\u0010~R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function0;", "", "onProfileClicked", "onEditProfileClicked", "onSocialOnboardingClicked", "onSubscriptionOfferClicked", "onSubscriptionUpgradeFamilyClicked", "onSubscriptionManageClicked", "onSubscriptionFamilyClicked", "onSubscriptionPaymentClicked", "onSubscriptionCountryClicked", "onSubscriptionRedeemClicked", "onPaymentHistoryClicked", "onNotificationsManageClicked", "Lkotlin/Function1;", "", "onFriendsContactsToggled", "onFriendsAllowToggled", "onSdkAppsClicked", "onSignOutClicked", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;", "isAllowed", "setContactCheckAllowed", "(Z)V", "isDiscoverable", "setDiscoverableByContact", "loadInitialDataIfNeeded", "()V", "onSignOut", "signOut", "(Loi/a;)V", "isOpen", "setSignOutDialogOpen", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "profile", "isSocialOnboarded", "onClick", "Lcom/apple/android/music/settings2/model/b$a;", "getUserProfilePreference", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getSignedOutAccountPreference", "()Lcom/apple/android/music/settings2/model/b$a;", "signIn", "getSocialCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "onOfferClicked", "onUpgradeFamilyClicked", "onManageClicked", "onFamilyClicked", "onPaymentClicked", "onCountryClicked", "onRedeemClicked", "getSubscriptionCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/settings2/model/b$b;", "familyItem", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "LSa/f0;", "state", "upgradeToFamilyItem", "(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "subscribeItem", "getNotificationsCategory", "onContactsToggled", "onAllowToggled", "getFriendsCategory", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "", "attribute", "value", "updateProfile", "(Ljava/lang/String;Z)V", "getOthersCategory", "(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "loadSocialProfile", "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;", "inputs", "resolveSubscriptionOfferState", "(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "isPlayBilling", "fallbackPurchaseTitle", "(Landroid/content/Context;Z)Ljava/lang/String;", "resolvePurchaseTitle", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUpgradeSummary", "awaitBagConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEligibleForFreeTrial", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "what", "Lkotlin/coroutines/Continuation;", "", "block", "catchingNonCancellation", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedApps", "getLinkedAppsSummary", "()Ljava/lang/String;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "_isSignOutDialogOpen", "isSignOutDialogOpen", "socialProfile", "getSocialProfile", "_isLoggedIn", "isLoggedIn", "LS9/e;", "_musicSDKAccessList", "musicSDKAccessList", "getMusicSDKAccessList", "_subscriptionOfferState", "subscriptionOfferState", "getSubscriptionOfferState", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "hasLoadedInitialData", "Z", "Companion", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long ACCOUNT_CHANGE_TIMEOUT = 15000;
    private static final long BAG_CONFIG_TIMEOUT = 5000;
    private static final String PRICE_DIFF_TOKEN = "@@priceDiff@@";
    private static final String TAG = "AccountSettingsViewModel";
    private static final String UPGRADE_FAMILY_LOC_KEY = "FUSE.Settings.Upsell.Subscribed.UpgradeFamily.explanation";
    private final j0<Boolean> _isLoggedIn;
    private final j0<Boolean> _isSignOutDialogOpen;
    private final j0<List<S9.e>> _musicSDKAccessList;
    private final j0<O2.e> _preferencesStateFlow;
    private final j0<f0> _subscriptionOfferState;
    private volatile boolean hasLoadedInitialData;
    private final x0<Boolean> isLoggedIn;
    private final x0<Boolean> isSignOutDialogOpen;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final p020ai.k mediaApi;
    private final x0<List<S9.e>> musicSDKAccessList;
    private final x0<O2.e> preferencesStateFlow;
    private final E0 settingsManager;
    private final x0<PersonalSocialProfile> socialProfile;
    private final x0<f0> subscriptionOfferState;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2", f = "AccountSettingsViewModel.kt", l = {936, 944}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f49596b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1", f = "AccountSettingsViewModel.kt", l = {947}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super P9.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49597a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0579a implements InterfaceC1832g<P9.a> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ n0 f49598a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static final class C0580a<T> implements InterfaceC1833h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ InterfaceC1833h f49599a;

                    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsViewModel.kt", l = {50}, m = "emit")
                    public static final class C0581a extends p150gi.c {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public /* synthetic */ Object f49600a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public int f49601b;

                        public C0581a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // p150gi.a
                        public final Object invokeSuspend(Object obj) {
                            this.f49600a = obj;
                            this.f49601b |= Integer.MIN_VALUE;
                            return C0580a.this.emit(null, this);
                        }
                    }

                    public C0580a(InterfaceC1833h interfaceC1833h) {
                        this.f49599a = interfaceC1833h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // Qj.InterfaceC1833h
                    public final Object emit(Object obj, Continuation continuation) {
                        C0581a c0581a;
                        if (continuation instanceof C0581a) {
                            c0581a = (C0581a) continuation;
                            int i10 = c0581a.f49601b;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c0581a.f49601b = i10 - Integer.MIN_VALUE;
                            } else {
                                c0581a = new C0581a(continuation);
                            }
                        } else {
                            c0581a = new C0581a(continuation);
                        }
                        Object obj2 = c0581a.f49600a;
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i11 = c0581a.f49601b;
                        if (i11 == 0) {
                            p020ai.r.b(obj2);
                            if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE) {
                                c0581a.f49601b = 1;
                                if (this.f49599a.emit(obj, c0581a) == aVar) {
                                    return aVar;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj2);
                        }
                        return Unit.f62964a;
                    }
                }

                public C0579a(n0 n0Var) {
                    this.f49598a = n0Var;
                }

                @Override // Qj.InterfaceC1832g
                public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                    Object objCollect = this.f49598a.collect(new C0580a(interfaceC1833h), continuation);
                    return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
                }
            }

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super P9.a> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49597a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                C0579a c0579a = new C0579a(P9.f.f15342j);
                this.f49597a = 1;
                Object objV = Q0.v(c0579a, this);
                return objV == aVar ? aVar : objV;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(p308oi.a<Unit> aVar, Continuation<? super A> continuation) {
            super(2, continuation);
            this.f49596b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new A(this.f49596b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (Nj.S0.d(Nj.S.e(r1), r6, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.AccountSettingsViewModel.A.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccountSettingsViewModel f49603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f49604b;

        /* JADX WARN: Illegal instructions before constructor call */
        public B(AccountSettingsViewModel accountSettingsViewModel, String str) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f49603a = accountSettingsViewModel;
            this.f49604b = str;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            C0984b.i(this.f49603a, new D(this.f49604b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$updateProfile$1", f = "AccountSettingsViewModel.kt", l = {661}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f49606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49607c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(String str, boolean z10, Continuation<? super C> continuation) {
            super(2, continuation);
            this.f49606b = str;
            this.f49607c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C(this.f49606b, this.f49607c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49605a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Xa.q qVar = Xa.q.f26161a;
                Map mapO = p042bi.G.o(new Pair(this.f49606b, Boolean.valueOf(this.f49607c)));
                this.f49605a = 1;
                qVar.getClass();
                if (Xa.q.d(mapO, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f49608a;

        public D(String str) {
            this.f49608a = str;
        }

        @Override // p308oi.a
        public final String invoke() {
            return "updateProfile: failed to update " + this.f49608a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$1", f = "AccountSettingsViewModel.kt", l = {127}, m = "invokeSuspend")
    public static final class C4077a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49609a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0582a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsViewModel f49611a;

            public C0582a(AccountSettingsViewModel accountSettingsViewModel) {
                this.f49611a = accountSettingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49611a._preferencesStateFlow.emit((O2.e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public C4077a(Continuation<? super C4077a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C4077a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C4077a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49609a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
                InterfaceC1832g<O2.e> data = accountSettingsViewModel.getSettingsManager().f60418a.getData();
                C0582a c0582a = new C0582a(accountSettingsViewModel);
                this.f49609a = 1;
                if (data.collect(c0582a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2", f = "AccountSettingsViewModel.kt", l = {BR.foregroundDrawable}, m = "invokeSuspend")
    public static final class C4078b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49612a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$1", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.r<MusicStatus, String, String, Continuation<? super C4080d>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ MusicStatus f49614a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ String f49615b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ String f49616c;

            @Override // p308oi.r
            public final Object invoke(MusicStatus musicStatus, String str, String str2, Continuation<? super C4080d> continuation) {
                a aVar = new a(4, continuation);
                aVar.f49614a = musicStatus;
                aVar.f49615b = str;
                aVar.f49616c = str2;
                return aVar.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return new C4080d(this.f49614a, this.f49615b, this.f49616c);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$2", f = "AccountSettingsViewModel.kt", l = {BR.foregroundDrawable}, m = "invokeSuspend")
        public static final class C0583b extends p150gi.i implements p308oi.p<C4080d, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49617a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f49618b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsViewModel f49619c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0583b(AccountSettingsViewModel accountSettingsViewModel, Continuation<? super C0583b> continuation) {
                super(2, continuation);
                this.f49619c = accountSettingsViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0583b c0583b = new C0583b(this.f49619c, continuation);
                c0583b.f49618b = obj;
                return c0583b;
            }

            @Override // p308oi.p
            public final Object invoke(C4080d c4080d, Continuation<? super Unit> continuation) {
                return ((C0583b) create(c4080d, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49617a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    C4080d c4080d = (C4080d) this.f49618b;
                    this.f49617a = 1;
                    if (this.f49619c.resolveSubscriptionOfferState(c4080d, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public C4078b(Continuation<? super C4078b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C4078b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C4078b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49612a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                a1.f60659a.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(new C1828d0(new InterfaceC1832g[]{new e1(a1.j().c(a1.f60653D, a1.f60654E)), a1.a(), a1.j().c(a1.f60682z, "")}, new a(4, null)));
                C0583b c0583b = new C0583b(AccountSettingsViewModel.this, null);
                this.f49612a = 1;
                if (Q0.k(interfaceC1832gO, c0583b, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4080d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MusicStatus f49620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f49621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f49622c;

        public C4080d(MusicStatus status, String cipOfferProductCode, String subscriptionPartner) {
            kotlin.jvm.internal.l.g(status, "status");
            kotlin.jvm.internal.l.g(cipOfferProductCode, "cipOfferProductCode");
            kotlin.jvm.internal.l.g(subscriptionPartner, "subscriptionPartner");
            this.f49620a = status;
            this.f49621b = cipOfferProductCode;
            this.f49622c = subscriptionPartner;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4080d)) {
                return false;
            }
            C4080d c4080d = (C4080d) obj;
            return this.f49620a == c4080d.f49620a && kotlin.jvm.internal.l.c(this.f49621b, c4080d.f49621b) && kotlin.jvm.internal.l.c(this.f49622c, c4080d.f49622c);
        }

        public final int hashCode() {
            return this.f49622c.hashCode() + J3.C.a(this.f49620a.hashCode() * 31, 31, this.f49621b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("OfferInputs(status=");
            sb2.append(this.f49620a);
            sb2.append(", cipOfferProductCode=");
            sb2.append(this.f49621b);
            sb2.append(", subscriptionPartner=");
            return J3.B.a(sb2, this.f49622c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49623a;

        static {
            int[] iArr = new int[MusicReason.values().length];
            try {
                iArr[MusicReason.FAMILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MusicReason.MEMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MusicReason.STUDENT_INDIVIDUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MusicReason.INDIVIDUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f49623a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {862}, m = "awaitBagConfig")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49624a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49626c;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49624a = obj;
            this.f49626c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.awaitBagConfig(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2", f = "AccountSettingsViewModel.kt", l = {863}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.l<Continuation<? super BagConfig>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ConfigurationStore f49628b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2$1", f = "AccountSettingsViewModel.kt", l = {864, 864}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super BagConfig>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ConfigurationStore f49630b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConfigurationStore configurationStore, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49630b = configurationStore;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49630b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super BagConfig> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49629a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f49629a = 1;
                    obj = ConfigurationStore.bagConfigFlow$default(this.f49630b, false, this, 1, null);
                    if (obj != aVar) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                this.f49629a = 2;
                Object objV = Q0.v((InterfaceC1832g) obj, this);
                return objV == aVar ? aVar : objV;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConfigurationStore configurationStore, Continuation<? super g> continuation) {
            super(1, continuation);
            this.f49628b = configurationStore;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new g(this.f49628b, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super BagConfig> continuation) {
            return ((g) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49627a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            int i11 = Hj.a.f6551d;
            long jV = C1149a.v(5000L, Hj.c.MILLISECONDS);
            a aVar2 = new a(this.f49628b, null);
            this.f49627a = 1;
            Object objD = S0.d(S.e(jV), aVar2, this);
            return objD == aVar ? aVar : objD;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {885}, m = "catchingNonCancellation")
    public static final class h<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49631a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49633c;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49631a = obj;
            this.f49633c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.catchingNonCancellation(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$getLinkedApps$1", f = "AccountSettingsViewModel.kt", l = {902}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f49634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49635b;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            j0 j0Var;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49635b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
                j0 j0Var2 = accountSettingsViewModel._musicSDKAccessList;
                InterfaceC6589a mediaApi = accountSettingsViewModel.getMediaApi();
                this.f49634a = j0Var2;
                this.f49635b = 1;
                obj = mediaApi.E(this);
                if (obj == aVar) {
                    return aVar;
                }
                j0Var = j0Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j0Var = this.f49634a;
                p020ai.r.b(obj);
            }
            d dVar = (d) obj;
            List<S9.e> list = dVar != null ? dVar.f19198c : null;
            if (list == null) {
                list = p042bi.x.f36258a;
            }
            j0Var.setValue(list);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {870}, m = "isEligibleForFreeTrial")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49637a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49639c;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49637a = obj;
            this.f49639c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.isEligibleForFreeTrial(false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$isEligibleForFreeTrial$response$1", f = "AccountSettingsViewModel.kt", l = {872}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.l<Continuation<? super CommerceOffersResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49640a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z10, Continuation<? super l> continuation) {
            super(1, continuation);
            this.f49642c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new l(this.f49642c, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super CommerceOffersResponse> continuation) {
            return ((l) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49640a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            Context applicationContext = AccountSettingsViewModel.this.getApplication().getApplicationContext();
            kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
            J7.b.f9237c = this.f49642c;
            synchronized (kotlin.jvm.internal.G.f62970a.b(J7.b.class)) {
                try {
                    if (J7.b.f9238d == null) {
                        J7.b.f9238d = new J7.b(applicationContext);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            J7.b bVar = J7.b.f9238d;
            if (bVar == null) {
                kotlin.jvm.internal.l.m("INSTANCE");
                throw null;
            }
            this.f49640a = 1;
            Object offers = bVar.getOffers(this);
            return offers == aVar ? aVar : offers;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccountSettingsViewModel f49643a;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(AccountSettingsViewModel accountSettingsViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f49643a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            C0984b.i(this.f49643a, o.f49645a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$loadSocialProfile$1", f = "AccountSettingsViewModel.kt", l = {722}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49644a;

        public n() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49644a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Xa.q qVar = Xa.q.f26161a;
                this.f49644a = 1;
                if (qVar.b(false, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f49645a = new o();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "loadSocialProfile: Error when fetching user social profile";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {815, 822, 826}, m = "resolvePurchaseTitle")
    public static final class p extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Context f49647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f49648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f49649d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49651f;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49649d = obj;
            this.f49651f |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.resolvePurchaseTitle(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolvePurchaseTitle$offerString$1", f = "AccountSettingsViewModel.kt", l = {816}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49652a;

        public q() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new q(1, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((q) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49652a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            Qb.a aVar2 = Qb.a.f15781a;
            this.f49652a = 1;
            aVar2.getClass();
            Xj.c cVar = Y.f13596a;
            Object objF = C1699g.f(Xj.b.f26480b, new Qb.c("FUSE.UpsellBanner.Subscribe.Short", null), this);
            return objF == aVar ? aVar : objF;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveSubscriptionOfferState$2", f = "AccountSettingsViewModel.kt", l = {780, 783}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49653a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C4080d f49655c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C4080d c4080d, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f49655c = c4080d;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new r(this.f49655c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
        
            if (r14 == r0) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00c8, code lost:
        
            if (r14 == r0) goto L57;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.AccountSettingsViewModel.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {841, 845, 849}, m = "resolveUpgradeSummary")
    public static final class s extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Context f49657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49658c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49660e;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49658c = obj;
            this.f49660e |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.resolveUpgradeSummary(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$2", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class t extends p150gi.i implements p308oi.p<G, Continuation<? super String>, Object> {
        public t() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String> continuation) {
            return ((t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            a1.f60659a.getClass();
            return (String) a1.j().d(a1.f60656G, "");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$locString$1", f = "AccountSettingsViewModel.kt", l = {850}, m = "invokeSuspend")
    public static final class u extends p150gi.i implements p308oi.l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f49662b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(Context context, Continuation<? super u> continuation) {
            super(1, continuation);
            this.f49662b = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new u(this.f49662b, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((u) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49661a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            I0 i11 = I0.f51136a;
            this.f49661a = 1;
            i11.getClass();
            kotlin.jvm.internal.l.f(this.f49662b.getApplicationContext(), "getApplicationContext(...)");
            Object objK = I0.k(AccountSettingsViewModel.UPGRADE_FAMILY_LOC_KEY, true, this);
            return objK == aVar ? aVar : objK;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$priceDiff$1", f = "AccountSettingsViewModel.kt", l = {846}, m = "invokeSuspend")
    public static final class v extends p150gi.i implements p308oi.l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49663a;

        public v() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new v(1, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((v) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49663a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f49663a = 1;
                aVar2.getClass();
                obj = Qb.a.g(true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return ((SubscriptionOffers) obj).getFormattedPriceDiff();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccountSettingsViewModel f49664a;

        /* JADX WARN: Illegal instructions before constructor call */
        public w(AccountSettingsViewModel accountSettingsViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f49664a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            C0984b.i(this.f49664a, y.f49667a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signIn$1", f = "AccountSettingsViewModel.kt", l = {BR.pointerCenterX}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49665a;

        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new x(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49665a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                X6.e eVar = X6.e.f25863a;
                this.f49665a = 1;
                obj = X6.e.c(eVar, null, this, 3);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AccountSettingsViewModel.this._isLoggedIn.setValue(bool);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f49667a = new y();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "signIn: failed";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f49668a;

        /* JADX WARN: Illegal instructions before constructor call */
        public z(p308oi.a aVar) {
            Nj.D.a aVar2 = Nj.D.a.f13561a;
            this.f49668a = aVar;
            super(aVar2);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
            this.f49668a.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(Boolean.FALSE);
        this._isSignOutDialogOpen = y0VarA2;
        this.isSignOutDialogOpen = Q0.f(y0VarA2);
        Xa.q.f26161a.getClass();
        this.socialProfile = Xa.q.f26164d;
        y0 y0VarA3 = z0.a(Boolean.valueOf(D1.v.e().a().isLoggedIn()));
        this._isLoggedIn = y0VarA3;
        this.isLoggedIn = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a(null);
        this._musicSDKAccessList = y0VarA4;
        this.musicSDKAccessList = Q0.f(y0VarA4);
        y0 y0VarA5 = z0.a(new f0(7, (String) null, false));
        this._subscriptionOfferState = y0VarA5;
        this.subscriptionOfferState = Q0.f(y0VarA5);
        this.mediaApi = p020ai.l.b(new C2136j(0));
        C1699g.c(c0.a(this), null, null, new C4077a(null), 3);
        C1699g.c(c0.a(this), null, null, new C4078b(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitBagConfig(Continuation<? super Boolean> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f49626c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f49626c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objCatchingNonCancellation = fVar.f49624a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f49626c;
        if (i11 == 0) {
            p020ai.r.b(objCatchingNonCancellation);
            ConfigurationStore configurationStoreD = D1.v.e().d();
            if (configurationStoreD.lastBagConfig() != null) {
                return Boolean.TRUE;
            }
            g gVar = new g(configurationStoreD, null);
            fVar.f49626c = 1;
            objCatchingNonCancellation = catchingNonCancellation("awaitBagConfig", gVar, fVar);
            if (objCatchingNonCancellation == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objCatchingNonCancellation);
        }
        return Boolean.valueOf(objCatchingNonCancellation != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object catchingNonCancellation(String str, p308oi.l<? super Continuation<? super T>, ? extends Object> lVar, Continuation<? super T> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f49633c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f49633c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.f49631a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f49633c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            hVar.f49633c = 1;
            Object objInvoke = lVar.invoke(hVar);
            return objInvoke == aVar ? aVar : objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fallbackPurchaseTitle(Context context, boolean isPlayBilling) {
        if (!isPlayBilling) {
            String string = context.getString(R.string.default_welcome_button);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }
        if (a1.d()) {
            String string2 = context.getString(R.string.upsell_button_freetrial);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.upsell_button_no_freetrial);
        kotlin.jvm.internal.l.d(string3);
        return string3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private final b.AbstractC0601b familyItem(p308oi.a<Unit> onClick) {
        boolean z10;
        Boolean bool;
        SubscriptionStatusFamily subscriptionStatusFamilyE = a1.e();
        boolean zBooleanValue = false;
        if (subscriptionStatusFamilyE != null) {
            z10 = subscriptionStatusFamilyE.getHasFamily();
        }
        if (!z10) {
            O2.e eVar = (O2.e) a1.f60657H.getValue();
            if (eVar != null && (bool = (Boolean) eVar.c(a1.f60669k)) != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (!zBooleanValue) {
                return null;
            }
        }
        String string = getApplication().getApplicationContext().getString(z10 ? R.string.account_settings_subscription_active_family_setup : R.string.account_settings_subscription_active_family_not_setup);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.AbstractC0601b.C0602b(string, null, false, null, null, onClick, 382);
    }

    private final b.a getFriendsCategory(PersonalSocialProfile profile, p308oi.l<? super Boolean, Unit> onContactsToggled, p308oi.l<? super Boolean, Unit> onAllowToggled) {
        boolean z10 = false;
        boolean z11 = profile != null && profile.isContactCheckAllowed();
        if (profile != null && profile.isDiscoverableByContact()) {
            z10 = true;
        }
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_contacts_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        b.AbstractC0601b.e eVar = new b.AbstractC0601b.e(z11, string2, getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_contacts_summary), false, onContactsToggled, 8);
        String string3 = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_allow_find_title);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        return new b.a(string, p042bi.o.t(eVar, new b.AbstractC0601b.e(z10, string3, getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_allow_find_summary), false, onAllowToggled, 8)), null, 58);
    }

    private final void getLinkedApps() {
        i iVar = new i(Nj.D.a.f13561a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(iVar), null, new j(null), 2);
    }

    private final String getLinkedAppsSummary() {
        List<S9.e> value = this._musicSDKAccessList.getValue();
        int size = value != null ? value.size() : 0;
        if (size != 1) {
            return size != 2 ? getApplication().getApplicationContext().getResources().getQuantityString(R.plurals.account_settings_sdk_apps_summary, size, Integer.valueOf(size)) : getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_summary_two);
        }
        return getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_summary_one);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    private final b.a getNotificationsCategory(p308oi.a<Unit> onManageClicked) {
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_category_notifications);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.account_settings_category_notifications_summary);
        String string3 = getApplication().getApplicationContext().getString(R.string.account_settings_notifications_manage);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        return new b.a(string, Bd.c.l(new b.AbstractC0601b.C0602b(string3, null, false, null, null, onManageClicked, 382)), string2, 50);
    }

    private final b.a getOthersCategory(p308oi.a<Unit> onSdkAppsClicked, p308oi.a<Unit> onSignOutClicked) {
        ArrayList arrayList = new ArrayList();
        List<S9.e> value = this._musicSDKAccessList.getValue();
        if (value != null && !value.isEmpty()) {
            String string = getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            arrayList.add(new b.AbstractC0601b.C0602b(string, getLinkedAppsSummary(), false, null, null, onSdkAppsClicked, BR.sharedPlaylist));
        }
        if (this._isLoggedIn.getValue().booleanValue()) {
            String string2 = getApplication().getApplicationContext().getString(R.string.account_sign_out);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            arrayList.add(new b.AbstractC0601b.C0602b(string2, D1.v.e().a().userEmail(), false, null, null, onSignOutClicked, 506));
        }
        return new b.a(null, arrayList, null, 59);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getPreferenceItems$default(AccountSettingsViewModel accountSettingsViewModel, p308oi.a aVar, p308oi.a aVar2, p308oi.a aVar3, p308oi.a aVar4, p308oi.a aVar5, p308oi.a aVar6, p308oi.a aVar7, p308oi.a aVar8, p308oi.a aVar9, p308oi.a aVar10, p308oi.a aVar11, p308oi.a aVar12, p308oi.l lVar, p308oi.l lVar2, p308oi.a aVar13, p308oi.a aVar14, int i10, Object obj) {
        p308oi.a c2137k;
        p308oi.a aVar15;
        p308oi.a bVar = (i10 & 1) != 0 ? new R4.b(1) : aVar;
        p308oi.a c2138l = (i10 & 2) != 0 ? new C2138l(0) : aVar2;
        p308oi.a c2139m = (i10 & 4) != 0 ? new C2139m(0) : aVar3;
        p308oi.a c2140n = (i10 & 8) != 0 ? new C2140n(0) : aVar4;
        p308oi.a c2130d = (i10 & 16) != 0 ? new C2130d(0) : aVar5;
        p308oi.a c2131e = (i10 & 32) != 0 ? new C2131e(0) : aVar6;
        p308oi.a c2132f = (i10 & 64) != 0 ? new C2132f(0) : aVar7;
        p308oi.a c1031p = (i10 & 128) != 0 ? new C1031p(1) : aVar8;
        p308oi.a c2133g = (i10 & 256) != 0 ? new C2133g(0) : aVar9;
        p308oi.a c2134h = (i10 & 512) != 0 ? new C2134h(0) : aVar10;
        p308oi.a hVar = (i10 & 1024) != 0 ? new G5.h(1) : aVar11;
        p308oi.a bVar2 = (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? new M.b(1) : aVar12;
        p308oi.l g1Var = (i10 & 4096) != 0 ? new g1(2) : lVar;
        p308oi.l h1Var = (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? new h1(1) : lVar2;
        p308oi.a pVar = (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? new L0.p(1) : aVar13;
        if ((i10 & 32768) != 0) {
            aVar15 = bVar;
            c2137k = new C2137k(0);
        } else {
            c2137k = aVar14;
            aVar15 = bVar;
        }
        return accountSettingsViewModel.getPreferenceItems(aVar15, c2138l, c2139m, c2140n, c2130d, c2131e, c2132f, c1031p, c2133g, c2134h, hVar, bVar2, g1Var, h1Var, pVar, c2137k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$13(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$14(boolean z10) {
        return Unit.f62964a;
    }

    private final UserProfile getProfile() {
        return D1.v.e().i().userProfile(F.b());
    }

    private final b.a getSignedOutAccountPreference() {
        String string = getApplication().getApplicationContext().getString(R.string.sign_in);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.a(null, Bd.c.l(new b.AbstractC0601b.C0602b(string, null, false, null, null, new G5.f(this, 1), 382)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$19(AccountSettingsViewModel accountSettingsViewModel) {
        accountSettingsViewModel.signIn();
        return Unit.f62964a;
    }

    private final b.a getSocialCategory(p308oi.a<Unit> onSocialOnboardingClicked) {
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_social_onboarding);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.a(null, Bd.c.l(new b.AbstractC0601b.C0602b(string, getApplication().getApplicationContext().getString(R.string.account_settings_social_onboarding_summary), false, null, null, onSocialOnboardingClicked, BR.sharedPlaylist)), null, 59);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    private final b.a getSubscriptionCategory(p308oi.a<Unit> onOfferClicked, p308oi.a<Unit> onUpgradeFamilyClicked, p308oi.a<Unit> onManageClicked, p308oi.a<Unit> onFamilyClicked, p308oi.a<Unit> onPaymentClicked, p308oi.a<Unit> onCountryClicked, p308oi.a<Unit> onRedeemClicked, p308oi.a<Unit> onPaymentHistoryClicked) {
        boolean z10;
        Collection collectionL;
        Boolean bool;
        Boolean bool2;
        Context applicationContext = getApplication().getApplicationContext();
        BagConfig bagConfigB = C1151a.b();
        boolean z11 = bagConfigB != null && bagConfigB.getConsumptionOnlyMode();
        f0 value = this._subscriptionOfferState.getValue();
        kotlin.jvm.internal.l.d(applicationContext);
        boolean zV = C4153i.v(applicationContext);
        y0 y0Var = a1.f60657H;
        O2.e eVar = (O2.e) y0Var.getValue();
        boolean zBooleanValue = (eVar == null || (bool2 = (Boolean) eVar.c(a1.f60669k)) == null) ? false : bool2.booleanValue();
        Qb.a.f15781a.getClass();
        if (Qb.a.i()) {
            z10 = false;
        } else {
            if (zBooleanValue) {
                O2.e eVar2 = (O2.e) y0Var.getValue();
                if (!((eVar2 == null || (bool = (Boolean) eVar2.c(a1.f60680x)) == null) ? false : bool.booleanValue())) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        if (Qb.a.h() && !Qb.a.i()) {
            int i10 = e.f49623a[a1.h().ordinal()];
            if (i10 == 1) {
                collectionL = p042bi.n.P(new b.AbstractC0601b[]{getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_manage, onManageClicked), getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked), getSubscriptionCategory$paymentInfoItem(z10, onPaymentClicked, applicationContext)});
            } else if (i10 != 2) {
                collectionL = p042bi.x.f36258a;
                if ((i10 == 3 || i10 == 4) && !z11) {
                    collectionL = p042bi.n.P(new b.AbstractC0601b[]{upgradeToFamilyItem(value, onUpgradeFamilyClicked), getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_manage, onManageClicked), getSubscriptionCategory$paymentInfoItem(z10, onPaymentClicked, applicationContext)});
                }
            } else {
                collectionL = Bd.c.l(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked));
            }
        } else if (Qb.a.j()) {
            collectionL = Qb.a.i() ? Bd.c.l(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked)) : p042bi.o.u(familyItem(onFamilyClicked));
        } else {
            collectionL = p042bi.n.P(new b.AbstractC0601b[]{subscribeItem(value, onOfferClicked), familyItem(onFamilyClicked)});
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_country_region, onCountryClicked));
        }
        BagConfig bagConfigB2 = C1151a.b();
        if (bagConfigB2 != null && bagConfigB2.isReceiptsEnabled()) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_payment_history, onPaymentHistoryClicked));
        }
        boolean z12 = !zV || C4153i.u();
        if (!z11 && z12) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_redeem_code, onRedeemClicked));
        }
        String string = applicationContext.getString(R.string.account_settings_category_subscription);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.a(string, p042bi.v.u0(arrayList, collectionL), null, 58);
    }

    private static final b.AbstractC0601b.C0602b getSubscriptionCategory$item(Context context, int i10, p308oi.a<Unit> aVar) {
        String string = context.getString(i10);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.AbstractC0601b.C0602b(string, null, false, null, null, aVar, 382);
    }

    private static final b.AbstractC0601b getSubscriptionCategory$paymentInfoItem(boolean z10, p308oi.a<Unit> aVar, Context context) {
        String str;
        O2.e eVar = (O2.e) a1.f60657H.getValue();
        if (eVar == null || (str = (String) eVar.c(a1.f60682z)) == null) {
            str = "";
        }
        boolean zQ = Gj.A.Q(str);
        if (z10 && zQ) {
            return getSubscriptionCategory$item(context, R.string.account_payment_information, aVar);
        }
        return null;
    }

    private final b.a getUserProfilePreference(PersonalSocialProfile profile, boolean isSocialOnboarded, p308oi.a<Unit> onClick) {
        String str;
        String title = profile != null ? profile.getTitle() : null;
        if (title == null) {
            title = "";
        }
        if (title.length() == 0) {
            UserProfile profile2 = getProfile();
            String name = profile2 != null ? profile2.getName() : null;
            str = name != null ? name : "";
        } else {
            str = title;
        }
        String imageUrl = profile != null ? profile.getImageUrl() : null;
        List listB0 = Gj.A.b0(str, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            Character chO0 = Gj.B.o0((String) it.next());
            String string = chO0 != null ? Character.valueOf(Character.toUpperCase(chO0.charValue())).toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        return new b.a(null, Bd.c.l(new b.AbstractC0601b.a(str, profile != null ? profile.getSubtitle() : null, p042bi.v.j0(p042bi.v.G0(arrayList, 2), "", null, null, null, 62), imageUrl, isSocialOnboarded ? null : getApplication().getApplicationContext().getString(R.string.headers_edit), onClick, 650)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isEligibleForFreeTrial(boolean z10, Continuation<? super Boolean> continuation) {
        k kVar;
        UserInfo userInfo;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i10 = kVar.f49639c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f49639c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objCatchingNonCancellation = kVar.f49637a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f49639c;
        if (i11 == 0) {
            p020ai.r.b(objCatchingNonCancellation);
            l lVar = new l(z10, null);
            kVar.f49639c = 1;
            objCatchingNonCancellation = catchingNonCancellation("isEligibleForFreeTrial", lVar, kVar);
            if (objCatchingNonCancellation == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objCatchingNonCancellation);
        }
        CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) objCatchingNonCancellation;
        return Boolean.valueOf((commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null || !userInfo.isEligibleForFreeTrial()) ? false : true);
    }

    private final void loadSocialProfile() {
        m mVar = new m(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(mVar), null, new n(2, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r12 == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolvePurchaseTitle(android.content.Context r10, boolean r11, kotlin.coroutines.Continuation<? super java.lang.String> r12) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.AccountSettingsViewModel.resolvePurchaseTitle(android.content.Context, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveSubscriptionOfferState(C4080d c4080d, Continuation<? super Unit> continuation) throws Throwable {
        Xj.c cVar = Y.f13596a;
        Object objF = C1699g.f(Xj.b.f26480b, new r(c4080d, null), continuation);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r10 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveUpgradeSummary(android.content.Context r8, boolean r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) throws java.lang.Throwable {
        /*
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
            r0.<init>(r10)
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
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.AccountSettingsViewModel.resolveUpgradeSummary(android.content.Context, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void signIn() {
        C1699g.c(c0.a(this), new w(this), null, new x(null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void signOut$default(AccountSettingsViewModel accountSettingsViewModel, p308oi.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = new C2135i(0);
        }
        accountSettingsViewModel.signOut(aVar);
    }

    private final b.AbstractC0601b subscribeItem(f0 state, p308oi.a<Unit> onClick) {
        String str;
        if (state.f19287a || (str = state.f19288b) == null) {
            return null;
        }
        return new b.AbstractC0601b.C0602b(str, null, false, null, null, onClick, 382);
    }

    private final void updateProfile(String attribute, boolean value) {
        B b10 = new B(this, attribute);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(b10), null, new C(attribute, value, null), 2);
    }

    private final b.AbstractC0601b upgradeToFamilyItem(f0 state, p308oi.a<Unit> onClick) {
        if (state.f19287a) {
            return null;
        }
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_subscription_active_individual_upgrade);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return new b.AbstractC0601b.C0602b(string, state.f19289c, false, null, null, onClick, BR.sharedPlaylist);
    }

    public final x0<List<S9.e>> getMusicSDKAccessList() {
        return this.musicSDKAccessList;
    }

    public final List<b> getPreferenceItems(p308oi.a<Unit> onProfileClicked, p308oi.a<Unit> onEditProfileClicked, p308oi.a<Unit> onSocialOnboardingClicked, p308oi.a<Unit> onSubscriptionOfferClicked, p308oi.a<Unit> onSubscriptionUpgradeFamilyClicked, p308oi.a<Unit> onSubscriptionManageClicked, p308oi.a<Unit> onSubscriptionFamilyClicked, p308oi.a<Unit> onSubscriptionPaymentClicked, p308oi.a<Unit> onSubscriptionCountryClicked, p308oi.a<Unit> onSubscriptionRedeemClicked, p308oi.a<Unit> onPaymentHistoryClicked, p308oi.a<Unit> onNotificationsManageClicked, p308oi.l<? super Boolean, Unit> onFriendsContactsToggled, p308oi.l<? super Boolean, Unit> onFriendsAllowToggled, p308oi.a<Unit> onSdkAppsClicked, p308oi.a<Unit> onSignOutClicked) {
        kotlin.jvm.internal.l.g(onProfileClicked, "onProfileClicked");
        kotlin.jvm.internal.l.g(onEditProfileClicked, "onEditProfileClicked");
        kotlin.jvm.internal.l.g(onSocialOnboardingClicked, "onSocialOnboardingClicked");
        kotlin.jvm.internal.l.g(onSubscriptionOfferClicked, "onSubscriptionOfferClicked");
        kotlin.jvm.internal.l.g(onSubscriptionUpgradeFamilyClicked, "onSubscriptionUpgradeFamilyClicked");
        kotlin.jvm.internal.l.g(onSubscriptionManageClicked, "onSubscriptionManageClicked");
        kotlin.jvm.internal.l.g(onSubscriptionFamilyClicked, "onSubscriptionFamilyClicked");
        kotlin.jvm.internal.l.g(onSubscriptionPaymentClicked, "onSubscriptionPaymentClicked");
        kotlin.jvm.internal.l.g(onSubscriptionCountryClicked, "onSubscriptionCountryClicked");
        kotlin.jvm.internal.l.g(onSubscriptionRedeemClicked, "onSubscriptionRedeemClicked");
        kotlin.jvm.internal.l.g(onPaymentHistoryClicked, "onPaymentHistoryClicked");
        kotlin.jvm.internal.l.g(onNotificationsManageClicked, "onNotificationsManageClicked");
        kotlin.jvm.internal.l.g(onFriendsContactsToggled, "onFriendsContactsToggled");
        kotlin.jvm.internal.l.g(onFriendsAllowToggled, "onFriendsAllowToggled");
        kotlin.jvm.internal.l.g(onSdkAppsClicked, "onSdkAppsClicked");
        kotlin.jvm.internal.l.g(onSignOutClicked, "onSignOutClicked");
        getApplication().getApplicationContext();
        boolean zE = Xa.c.e();
        PersonalSocialProfile value = this.socialProfile.getValue();
        boolean z10 = value != null && value.isOnboarded();
        boolean zBooleanValue = this._isLoggedIn.getValue().booleanValue();
        ArrayList arrayList = new ArrayList();
        if (!zBooleanValue) {
            arrayList.add(getSignedOutAccountPreference());
            return arrayList;
        }
        arrayList.add(getUserProfilePreference(value, z10, z10 ? onProfileClicked : onEditProfileClicked));
        if (zE && !z10) {
            arrayList.add(getSocialCategory(onSocialOnboardingClicked));
        }
        boolean z11 = z10;
        arrayList.add(getSubscriptionCategory(onSubscriptionOfferClicked, onSubscriptionUpgradeFamilyClicked, onSubscriptionManageClicked, onSubscriptionFamilyClicked, onSubscriptionPaymentClicked, onSubscriptionCountryClicked, onSubscriptionRedeemClicked, onPaymentHistoryClicked));
        arrayList.add(getNotificationsCategory(onNotificationsManageClicked));
        if (zE && z11) {
            arrayList.add(getFriendsCategory(value, onFriendsContactsToggled, onFriendsAllowToggled));
        }
        arrayList.add(getOthersCategory(onSdkAppsClicked, onSignOutClicked));
        return arrayList;
    }

    public final x0<O2.e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<PersonalSocialProfile> getSocialProfile() {
        return this.socialProfile;
    }

    public final x0<f0> getSubscriptionOfferState() {
        return this.subscriptionOfferState;
    }

    public final x0<Boolean> isLoggedIn() {
        return this.isLoggedIn;
    }

    public final x0<Boolean> isSignOutDialogOpen() {
        return this.isSignOutDialogOpen;
    }

    public final void loadInitialDataIfNeeded() {
        if (this.hasLoadedInitialData) {
            return;
        }
        this.hasLoadedInitialData = true;
        loadSocialProfile();
        getLinkedApps();
    }

    public final void setContactCheckAllowed(boolean isAllowed) {
        updateProfile(PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, isAllowed);
    }

    public final void setDiscoverableByContact(boolean isDiscoverable) {
        updateProfile(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, isDiscoverable);
    }

    public final void setSignOutDialogOpen(boolean isOpen) {
        Boolean value;
        j0<Boolean> j0Var = this._isSignOutDialogOpen;
        do {
            value = j0Var.getValue();
            value.getClass();
        } while (!j0Var.compareAndSet(value, Boolean.valueOf(isOpen)));
    }

    public final void signOut(p308oi.a<Unit> onSignOut) {
        kotlin.jvm.internal.l.g(onSignOut, "onSignOut");
        C1699g.c(c0.a(this), new z(onSignOut), null, new A(onSignOut, null), 2);
    }
}
