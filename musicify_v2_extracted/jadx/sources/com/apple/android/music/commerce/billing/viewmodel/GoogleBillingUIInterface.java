package com.apple.android.music.commerce.billing.viewmodel;

import F9.j;
import J3.C1358q;
import J4.C1480w1;
import Nj.C1699g;
import Nj.C1708k0;
import Nj.G;
import Nj.H;
import Nj.K;
import Nj.Y;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.d;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.billing.repository.BillingDataRepository;
import com.apple.android.music.commerce.billing.repository.GoogleBillingClient;
import com.apple.android.music.commerce.model.AMBillingResult;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.CommerceBaseResponse;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.GoogleProductDetails;
import com.apple.android.music.commerce.model.PartnerSubscriptionInfo;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p202ja.a1;
import p308oi.p;
import p377s6.C6267k;
import p377s6.C6268l;
import p377s6.InterfaceC6260d;
import p377s6.InterfaceC6270n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0004J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J5\u00108\u001a\u0002072\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020/2\b\u00105\u001a\u0004\u0018\u00010(2\n\b\u0002\u00106\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020(H\u0082@¢\u0006\u0004\b;\u0010<J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010=\u001a\u00020(H\u0082@¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J#\u0010D\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u0018\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR&\u0010P\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R+\u0010^\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00190O0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\f0]8\u0006¢\u0006\f\n\u0004\bb\u0010_\u001a\u0004\bb\u0010aR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\bc\u0010_\u001a\u0004\bd\u0010aR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bf\u0010a¨\u0006h"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "Ls6/d;", "Ls6/n;", "<init>", "()V", "", "startConnection", "onBillingServiceDisconnected", "Lcom/android/billingclient/api/d;", "billingResult", "onBillingSetupFinished", "(Lcom/android/billingclient/api/d;)V", "", "isServiceStarted", "()Z", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "LNj/G;", "viewModelScope", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "eligibilityResponse", "Landroid/os/Bundle;", "getErrorAsBundle", "(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;", "", "Ls6/k;", "purchases", "onPurchasesUpdated", "(Lcom/android/billingclient/api/d;Ljava/util/List;)V", "endConnection", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "getRepository", "()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "getCommerceApi", "()Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "", "skuId", "Landroid/content/Intent;", "getPlayStoreDeeplinkIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "initBillingService", "retryConnection", "", "code", "isServiceRecoverable", "(I)Z", "fuseSkuDetails", "prorationMode", "currentPurchaseToken", "externalOfferId", "Lcom/android/billingclient/api/c;", "getBillingParams", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;", "currentSkuId", "getCurrentPurchaseToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sku", "", "Lcom/apple/android/music/commerce/model/AMPurchase;", "getPurchasesForSku", "printPurchases", "processPurchaseHistory", "currentSku", "processDowngrade", "(Ljava/lang/String;Ljava/lang/String;)V", "processPurchases", "(Ljava/util/List;)V", "", "delay", "checkSubscription", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "billingclient", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lkotlin/Pair;", "downgradeDetailsOldVsNew", "Lkotlin/Pair;", "commerceApi", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "TAG", "Ljava/lang/String;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "Lcom/android/billingclient/api/a;", "repository", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "launchScope", "LNj/G;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "pageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPageAction", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "isReadyLiveData", "purchaseResultLiveData", "getPurchaseResultLiveData", "priceChangeResultLiveData", "getPriceChangeResultLiveData", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingUIInterface implements InterfaceC6260d, InterfaceC6270n {
    private static final int BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER = 2;
    private static int billingServiceRestartAttempts;
    private static volatile GoogleBillingUIInterface sInstance;
    private final String TAG;
    private GoogleBillingClient billingclient;
    private CommerceApi commerceApi;
    private Pair<String, String> downgradeDetailsOldVsNew;
    private com.android.billingclient.api.a googleBillingClient;
    private final SingleLiveEventObservable<Boolean> isReadyLiveData;
    private G launchScope;
    private final SingleLiveEventObservable<Pair<Integer, Bundle>> pageAction;
    private final SingleLiveEventObservable<Integer> priceChangeResultLiveData;
    private final SingleLiveEventObservable<Integer> purchaseResultLiveData;
    private BillingDataRepository repository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;", "", "<init>", "()V", "sInstance", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "getInstance", "BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER", "", "billingServiceRestartAttempts", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final GoogleBillingUIInterface getInstance() {
            GoogleBillingUIInterface googleBillingUIInterface;
            GoogleBillingUIInterface googleBillingUIInterface2 = GoogleBillingUIInterface.sInstance;
            if (googleBillingUIInterface2 != null) {
                return googleBillingUIInterface2;
            }
            synchronized (this) {
                googleBillingUIInterface = GoogleBillingUIInterface.sInstance;
                if (googleBillingUIInterface == null) {
                    googleBillingUIInterface = new GoogleBillingUIInterface(null);
                    GoogleBillingUIInterface.sInstance = googleBillingUIInterface;
                }
            }
            return googleBillingUIInterface;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {472, 473}, m = "checkSubscription")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.checkSubscription(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {BR.menuAction}, m = "getCurrentPurchaseToken")
    public static final class C33541 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C33541(Continuation<? super C33541> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.getCurrentPurchaseToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", f = "GoogleBillingUIInterface.kt", l = {BR.networkBadgeUrl}, m = "getPurchasesForSku")
    public static final class C33551 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C33551(Continuation<? super C33551> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.getPurchasesForSku(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1", f = "GoogleBillingUIInterface.kt", l = {BR.hideSeparator, BR.horizontalMarginOverride, BR.imageHeight}, m = "invokeSuspend")
    public static final class C33561 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FuseSkuDetails $newSku;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33561(FuseSkuDetails fuseSkuDetails, Activity activity, Continuation<? super C33561> continuation) {
            super(2, continuation);
            this.$newSku = fuseSkuDetails;
            this.$activity = activity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C33561(this.$newSku, this.$activity, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33561) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:56:0x0111  */
        /* JADX WARN: Code duplicated, block: B:59:0x011e  */
        /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:84:0x01de  */
        /* JADX WARN: Code duplicated, block: B:87:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:88:0x01fe A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:89:0x0200  */
        /* JADX WARN: Code duplicated, block: B:91:0x0206  */
        /* JADX WARN: Code duplicated, block: B:93:0x0233  */
        /* JADX WARN: Instruction removed from duplicated block: B:81:0x01b7, please report this as an issue */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object offers;
            String str;
            String str2;
            Object currentPurchaseToken;
            CommerceOffersResponse commerceOffersResponse;
            String str3;
            PartnerSubscriptionInfo partnerSubscriptionInfo;
            PartnerSubscriptionInfo partnerSubscriptionInfo2;
            CommerceApi commerceApi;
            Object objVerifyEligibility$default;
            String str4;
            UserInfo userInfo;
            PartnerSubscriptionInfo partnerSubscriptionInfo3;
            CommerceBaseResponse commerceBaseResponse;
            Bundle errorAsBundle;
            String str5;
            String str6;
            W6.a aVar;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(103), null));
                CommerceApi commerceApi2 = GoogleBillingUIInterface.this.commerceApi;
                if (commerceApi2 == null) {
                    l.m("commerceApi");
                    throw null;
                }
                this.label = 1;
                offers = commerceApi2.getOffers(this);
                if (offers != aVar2) {
                }
                return aVar2;
            }
            if (i10 == 1) {
                r.b(obj);
                offers = obj;
            } else {
                if (i10 == 2) {
                    str3 = (String) this.L$1;
                    CommerceOffersResponse commerceOffersResponse2 = (CommerceOffersResponse) this.L$0;
                    r.b(obj);
                    commerceOffersResponse = commerceOffersResponse2;
                    currentPurchaseToken = obj;
                    str2 = (String) currentPurchaseToken;
                    String unused = GoogleBillingUIInterface.this.TAG;
                    if (commerceOffersResponse != null && (userInfo = commerceOffersResponse.getUserInfo()) != null && (partnerSubscriptionInfo3 = userInfo.getPartnerSubscriptionInfo()) != null) {
                        partnerSubscriptionInfo3.getCurrentSkuId();
                    }
                    this.$newSku.getDeveloperDeterminedOfferTag();
                    str = str3;
                    commerceApi = GoogleBillingUIInterface.this.commerceApi;
                    if (commerceApi == null) {
                        l.m("commerceApi");
                        throw null;
                    }
                    String sku = this.$newSku.getSku();
                    int prorationMode = this.$newSku.getProrationMode();
                    String developerDeterminedOfferTag = this.$newSku.getDeveloperDeterminedOfferTag();
                    this.L$0 = str;
                    this.L$1 = str2;
                    this.label = 3;
                    objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku, prorationMode, str2, developerDeterminedOfferTag, null, null, this, 48, null);
                    if (objVerifyEligibility$default != aVar2) {
                        str4 = str;
                    }
                    return aVar2;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = (String) this.L$1;
                str4 = (String) this.L$0;
                r.b(obj);
                str2 = str7;
                objVerifyEligibility$default = obj;
            }
            commerceBaseResponse = (CommerceBaseResponse) objVerifyEligibility$default;
            String unused2 = GoogleBillingUIInterface.this.TAG;
            Objects.toString(commerceBaseResponse);
            if (commerceBaseResponse == null && commerceBaseResponse.getErrors() == null && commerceBaseResponse.getError() == null) {
                if (this.$newSku.getProrationMode() == 6) {
                    String unused3 = GoogleBillingUIInterface.this.TAG;
                    this.$newSku.getSku();
                    if (str4 != null) {
                        GoogleBillingUIInterface.this.downgradeDetailsOldVsNew = new Pair(str4, this.$newSku.getSku());
                    }
                }
                if (this.$newSku.getProrationMode() <= 0 || str2 != null) {
                    GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
                    FuseSkuDetails fuseSkuDetails = this.$newSku;
                    com.android.billingclient.api.c billingParams = googleBillingUIInterface.getBillingParams(fuseSkuDetails, fuseSkuDetails.getProrationMode(), str2, this.$newSku.getDeveloperDeterminedOfferTag());
                    String unused4 = GoogleBillingUIInterface.this.TAG;
                    Objects.toString(billingParams);
                    com.android.billingclient.api.a aVar3 = GoogleBillingUIInterface.this.googleBillingClient;
                    if (aVar3 == null) {
                        l.m("googleBillingClient");
                        throw null;
                    }
                    aVar3.c(this.$activity, billingParams);
                } else {
                    String unused5 = GoogleBillingUIInterface.this.TAG;
                    this.$newSku.getProrationMode();
                    String str8 = GoogleBillingUIInterface.this.TAG;
                    String strD = C1358q.d(this.$newSku.getProrationMode(), "launchBillingFlow: unable to get currentPurchaseToken for prorationMode: ", ". Dropping purchase");
                    W6.a aVar4 = R6.b.f16945b;
                    K.c(aVar4 != null ? aVar4.a(5, str8, strD, null, false) : 0);
                }
            } else {
                errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                String unused6 = GoogleBillingUIInterface.this.TAG;
                Objects.toString(errorAsBundle);
                str5 = GoogleBillingUIInterface.this.TAG;
                str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                aVar = R6.b.f16945b;
                if (aVar != null) {
                    aVar.a(5, str5, str6, null, false);
                }
                if (errorAsBundle != null) {
                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                } else {
                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                        Bundle bundle = new Bundle();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        bundle.putString("dialog_message", AppleMusicApplication.a.a().getString(R.string.error_general_error));
                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle));
                    }
                }
                Unit unit = Unit.f62964a;
            }
            return Unit.f62964a;
            CommerceOffersResponse commerceOffersResponse3 = (CommerceOffersResponse) offers;
            if (commerceOffersResponse3 != null && commerceOffersResponse3.getErrors() == null && commerceOffersResponse3.getError() == null) {
                UserInfo userInfo2 = commerceOffersResponse3.getUserInfo();
                String currentSkuId = (userInfo2 == null || (partnerSubscriptionInfo2 = userInfo2.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo2.getCurrentSkuId();
                if (this.$newSku.getProrationMode() <= 0 || currentSkuId == null) {
                    str = currentSkuId;
                    str2 = null;
                    commerceApi = GoogleBillingUIInterface.this.commerceApi;
                    if (commerceApi == null) {
                        l.m("commerceApi");
                        throw null;
                    }
                    String sku2 = this.$newSku.getSku();
                    int prorationMode2 = this.$newSku.getProrationMode();
                    String developerDeterminedOfferTag2 = this.$newSku.getDeveloperDeterminedOfferTag();
                    this.L$0 = str;
                    this.L$1 = str2;
                    this.label = 3;
                    objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku2, prorationMode2, str2, developerDeterminedOfferTag2, null, null, this, 48, null);
                    if (objVerifyEligibility$default != aVar2) {
                        str4 = str;
                        commerceBaseResponse = (CommerceBaseResponse) objVerifyEligibility$default;
                        String unused7 = GoogleBillingUIInterface.this.TAG;
                        Objects.toString(commerceBaseResponse);
                        if (commerceBaseResponse == null) {
                            errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                            String unused8 = GoogleBillingUIInterface.this.TAG;
                            Objects.toString(errorAsBundle);
                            str5 = GoogleBillingUIInterface.this.TAG;
                            str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                            aVar = R6.b.f16945b;
                            if (aVar != null) {
                                aVar.a(5, str5, str6, null, false);
                            }
                            if (errorAsBundle != null) {
                                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                            } else {
                                if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                    Bundle bundle2 = new Bundle();
                                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                                    bundle2.putString("dialog_message", AppleMusicApplication.a.a().getString(R.string.error_general_error));
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle2));
                                }
                            }
                            Unit unit2 = Unit.f62964a;
                        } else {
                            errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                            String unused9 = GoogleBillingUIInterface.this.TAG;
                            Objects.toString(errorAsBundle);
                            str5 = GoogleBillingUIInterface.this.TAG;
                            str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                            aVar = R6.b.f16945b;
                            if (aVar != null) {
                                aVar.a(5, str5, str6, null, false);
                            }
                            if (errorAsBundle != null) {
                                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                            } else {
                                if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                    Bundle bundle3 = new Bundle();
                                    AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                                    bundle3.putString("dialog_message", AppleMusicApplication.a.a().getString(R.string.error_general_error));
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle3));
                                }
                            }
                            Unit unit3 = Unit.f62964a;
                        }
                    }
                } else {
                    GoogleBillingUIInterface googleBillingUIInterface2 = GoogleBillingUIInterface.this;
                    UserInfo userInfo3 = commerceOffersResponse3.getUserInfo();
                    String currentSkuId2 = (userInfo3 == null || (partnerSubscriptionInfo = userInfo3.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo.getCurrentSkuId();
                    l.d(currentSkuId2);
                    this.L$0 = commerceOffersResponse3;
                    this.L$1 = currentSkuId;
                    this.label = 2;
                    currentPurchaseToken = googleBillingUIInterface2.getCurrentPurchaseToken(currentSkuId2, this);
                    if (currentPurchaseToken != aVar2) {
                        String str9 = currentSkuId;
                        commerceOffersResponse = commerceOffersResponse3;
                        str3 = str9;
                        str2 = (String) currentPurchaseToken;
                        String unused10 = GoogleBillingUIInterface.this.TAG;
                        if (commerceOffersResponse != null) {
                            partnerSubscriptionInfo3.getCurrentSkuId();
                        }
                        this.$newSku.getDeveloperDeterminedOfferTag();
                        str = str3;
                        commerceApi = GoogleBillingUIInterface.this.commerceApi;
                        if (commerceApi == null) {
                            l.m("commerceApi");
                            throw null;
                        }
                        String sku3 = this.$newSku.getSku();
                        int prorationMode3 = this.$newSku.getProrationMode();
                        String developerDeterminedOfferTag3 = this.$newSku.getDeveloperDeterminedOfferTag();
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.label = 3;
                        objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku3, prorationMode3, str2, developerDeterminedOfferTag3, null, null, this, 48, null);
                        if (objVerifyEligibility$default != aVar2) {
                            str4 = str;
                            commerceBaseResponse = (CommerceBaseResponse) objVerifyEligibility$default;
                            String unused11 = GoogleBillingUIInterface.this.TAG;
                            Objects.toString(commerceBaseResponse);
                            if (commerceBaseResponse == null) {
                                errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                                String unused12 = GoogleBillingUIInterface.this.TAG;
                                Objects.toString(errorAsBundle);
                                str5 = GoogleBillingUIInterface.this.TAG;
                                str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                                aVar = R6.b.f16945b;
                                if (aVar != null) {
                                    aVar.a(5, str5, str6, null, false);
                                }
                                if (errorAsBundle != null) {
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                                } else {
                                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                        Bundle bundle4 = new Bundle();
                                        AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f37873Q;
                                        bundle4.putString("dialog_message", AppleMusicApplication.a.a().getString(R.string.error_general_error));
                                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle4));
                                    }
                                }
                                Unit unit4 = Unit.f62964a;
                            } else {
                                errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                                String unused13 = GoogleBillingUIInterface.this.TAG;
                                Objects.toString(errorAsBundle);
                                str5 = GoogleBillingUIInterface.this.TAG;
                                str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                                aVar = R6.b.f16945b;
                                if (aVar != null) {
                                    aVar.a(5, str5, str6, null, false);
                                }
                                if (errorAsBundle != null) {
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                                } else {
                                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                        Bundle bundle5 = new Bundle();
                                        AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f37873Q;
                                        bundle5.putString("dialog_message", AppleMusicApplication.a.a().getString(R.string.error_general_error));
                                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle5));
                                    }
                                }
                                Unit unit5 = Unit.f62964a;
                            }
                        }
                    }
                }
                return aVar2;
            }
            String unused14 = GoogleBillingUIInterface.this.TAG;
            if (commerceOffersResponse3 != null) {
                commerceOffersResponse3.getErrors();
            }
            if (commerceOffersResponse3 != null) {
                commerceOffersResponse3.getError();
            }
            String str10 = GoogleBillingUIInterface.this.TAG;
            String str11 = "launchBillingFlow: commerceResp null or error " + (commerceOffersResponse3 != null ? commerceOffersResponse3.getErrors() : null) + "/" + (commerceOffersResponse3 != null ? commerceOffersResponse3.getError() : null) + ".. Dropping purchase";
            W6.a aVar5 = R6.b.f16945b;
            K.c(aVar5 != null ? aVar5.a(5, str10, str11, null, false) : 0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1", f = "GoogleBillingUIInterface.kt", l = {BR.skipTopPadding}, m = "invokeSuspend")
    public static final class C33571 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public C33571(Continuation<? super C33571> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C33571(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33571) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            List<AMPurchase> purchaseList;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                BillingDataRepository billingDataRepository = GoogleBillingUIInterface.this.repository;
                if (billingDataRepository == null) {
                    l.m("repository");
                    throw null;
                }
                this.label = 1;
                obj = BillingDataRepository.queryPurchases$default(billingDataRepository, false, this, 1, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) obj;
            if (purchaseResult != null && (purchaseList = purchaseResult.getPurchaseList()) != null) {
                GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
                for (AMPurchase aMPurchase : purchaseList) {
                    String unused = googleBillingUIInterface.TAG;
                    aMPurchase.getOriginalJson();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1", f = "GoogleBillingUIInterface.kt", l = {BR.textColor}, m = "invokeSuspend")
    public static final class C33581 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentSku;
        final /* synthetic */ String $newSku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33581(String str, String str2, Continuation<? super C33581> continuation) {
            super(2, continuation);
            this.$currentSku = str;
            this.$newSku = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C33581(this.$currentSku, this.$newSku, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33581) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                CommerceApi commerceApi = GoogleBillingUIInterface.this.commerceApi;
                if (commerceApi == null) {
                    l.m("commerceApi");
                    throw null;
                }
                String str = this.$currentSku;
                String str2 = this.$newSku;
                this.label = 1;
                if (commerceApi.changeSku(str, str2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(2), null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1", f = "GoogleBillingUIInterface.kt", l = {BR.stationTitle}, m = "invokeSuspend")
    public static final class C33591 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public C33591(Continuation<? super C33591> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C33591(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33591) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            List<C6268l> purchaseHistoryRecordList;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                BillingDataRepository billingDataRepository = GoogleBillingUIInterface.this.repository;
                if (billingDataRepository == null) {
                    l.m("repository");
                    throw null;
                }
                this.label = 1;
                obj = billingDataRepository.queryPurchases(true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) obj;
            if (purchaseResult != null && (purchaseHistoryRecordList = purchaseResult.getPurchaseHistoryRecordList()) != null) {
                GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
                for (C6268l c6268l : purchaseHistoryRecordList) {
                    String unused = googleBillingUIInterface.TAG;
                    c6268l.getClass();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1", f = "GoogleBillingUIInterface.kt", l = {BR.titleResId, 463}, m = "invokeSuspend")
    public static final class C33601 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<C6267k> $purchases;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33601(List<C6267k> list, Continuation<? super C33601> continuation) {
            super(2, continuation);
            this.$purchases = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C33601(this.$purchases, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C33601) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
        
            if (r11.checkSubscription(20000, r10) == r0) goto L46;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 222
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.C33601.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ GoogleBillingUIInterface(C5263g c5263g) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (Qb.a.d(r4, true, r0, 2) == r7) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkSubscription(long r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L36
            if (r1 == r2) goto L32
            if (r1 != r3) goto L2a
            p020ai.r.b(r4)
            goto L50
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            goto L42
        L36:
            p020ai.r.b(r4)
            r0.label = r2
            java.lang.Object r4 = Nj.S.b(r5, r0)
            if (r4 != r7) goto L42
            goto L4f
        L42:
            Qb.a r4 = Qb.a.f15781a
            r0.label = r3
            r4.getClass()
            java.lang.Object r4 = Qb.a.d(r4, r2, r0, r3)
            if (r4 != r7) goto L50
        L4f:
            return r7
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface.checkSubscription(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.android.billingclient.api.c getBillingParams(FuseSkuDetails fuseSkuDetails, int prorationMode, String currentPurchaseToken, String externalOfferId) {
        com.android.billingclient.api.c.a aVar = new com.android.billingclient.api.c.a();
        com.android.billingclient.api.c.C0457c.a aVar2 = new com.android.billingclient.api.c.C0457c.a();
        aVar2.f37671c = 0;
        aVar2.f37670b = true;
        aVar.f37662b = aVar2;
        GoogleBillingClient googleBillingClient = this.billingclient;
        if (googleBillingClient != null && googleBillingClient.isProductTypeFeatureSupported()) {
            ArrayList arrayList = new ArrayList();
            Objects.toString(fuseSkuDetails);
            GoogleProductDetails googleProductDetails = fuseSkuDetails instanceof GoogleProductDetails ? (GoogleProductDetails) fuseSkuDetails : null;
            if (googleProductDetails != null) {
                com.android.billingclient.api.e.d dVarOfferToPresentToUser = googleProductDetails.offerToPresentToUser(externalOfferId);
                if ((dVarOfferToPresentToUser != null ? dVarOfferToPresentToUser.f37705c : null) != null) {
                    com.android.billingclient.api.c.b.a aVar3 = new com.android.billingclient.api.c.b.a();
                    com.android.billingclient.api.e productDetails = googleProductDetails.getProductDetails();
                    aVar3.f37665a = productDetails;
                    if (productDetails.a() != null) {
                        productDetails.a().getClass();
                        String str = productDetails.a().f37692d;
                        if (str != null) {
                            aVar3.f37666b = str;
                        }
                    }
                    com.android.billingclient.api.e.d dVarOfferToPresentToUser2 = googleProductDetails.offerToPresentToUser(externalOfferId);
                    String str2 = dVarOfferToPresentToUser2 != null ? dVarOfferToPresentToUser2.f37705c : null;
                    l.d(str2);
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("offerToken can not be empty");
                    }
                    aVar3.f37666b = str2;
                    if (aVar3.f37665a == null) {
                        throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
                    }
                    arrayList.add(new com.android.billingclient.api.c.b(aVar3));
                } else {
                    Objects.toString(googleProductDetails.offerToPresentToUser(externalOfferId));
                }
                googleProductDetails.toString();
            }
            aVar.f37661a = new ArrayList(arrayList);
            R6.b.f(this.TAG, "getBillingParams: using prorationmode = " + prorationMode + ", currentPurchaseToken " + currentPurchaseToken + ", , devChosenOffer: " + externalOfferId, false);
            if (prorationMode > 0) {
                if (currentPurchaseToken == null) {
                    currentPurchaseToken = null;
                }
                boolean z10 = (TextUtils.isEmpty(currentPurchaseToken) && TextUtils.isEmpty(null)) ? false : true;
                boolean zIsEmpty = TextUtils.isEmpty(null);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                com.android.billingclient.api.c.C0457c c0457c = new com.android.billingclient.api.c.C0457c();
                c0457c.f37667a = currentPurchaseToken;
                c0457c.f37668b = prorationMode;
                com.android.billingclient.api.c.C0457c.a aVar4 = new com.android.billingclient.api.c.C0457c.a();
                aVar4.f37669a = c0457c.f37667a;
                aVar4.f37671c = c0457c.f37668b;
                aVar.f37662b = aVar4;
            } else {
                R6.b.f(this.TAG, "getBillingParams: 0 proration mode. not setting prorationmode/oldSku.. act as fresh purchase", false);
            }
        }
        return aVar.a();
    }

    public static /* synthetic */ com.android.billingclient.api.c getBillingParams$default(GoogleBillingUIInterface googleBillingUIInterface, FuseSkuDetails fuseSkuDetails, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        return googleBillingUIInterface.getBillingParams(fuseSkuDetails, i10, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCurrentPurchaseToken(String str, Continuation<? super String> continuation) {
        C33541 c33541;
        if (continuation instanceof C33541) {
            c33541 = (C33541) continuation;
            int i10 = c33541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33541.label = i10 - Integer.MIN_VALUE;
            } else {
                c33541 = new C33541(continuation);
            }
        } else {
            c33541 = new C33541(continuation);
        }
        Object purchasesForSku = c33541.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c33541.label;
        if (i11 == 0) {
            r.b(purchasesForSku);
            c33541.L$0 = this;
            c33541.L$1 = str;
            c33541.label = 1;
            purchasesForSku = getPurchasesForSku(str, c33541);
            if (purchasesForSku == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c33541.L$1;
            this = (GoogleBillingUIInterface) c33541.L$0;
            r.b(purchasesForSku);
        }
        List list = (List) purchasesForSku;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            String str2 = this.TAG;
            ((AMPurchase) list.get(0)).getPurchaseToken();
            R6.b.f(this.TAG, C1480w1.d("getCurrentPurchaseToken: for skuId ", str, " returning ", ((AMPurchase) list.get(0)).getPurchaseToken()), false);
            return ((AMPurchase) list.get(0)).getPurchaseToken();
        }
        String str3 = this.TAG;
        String strC = j.c("getCurrentPurchaseToken:for skuID ", str, ": currentlyHeldSubscriptions is null or empty.. nothing to return ");
        W6.a aVar2 = R6.b.f16945b;
        if (aVar2 == null) {
            return null;
        }
        aVar2.a(5, str3, strC, null, false);
        return null;
    }

    public static final GoogleBillingUIInterface getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPurchasesForSku(String str, Continuation<? super List<AMPurchase>> continuation) {
        C33551 c33551;
        Integer responseCode;
        if (continuation instanceof C33551) {
            c33551 = (C33551) continuation;
            int i10 = c33551.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33551.label = i10 - Integer.MIN_VALUE;
            } else {
                c33551 = new C33551(continuation);
            }
        } else {
            c33551 = new C33551(continuation);
        }
        Object objQueryPurchases$default = c33551.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c33551.label;
        if (i11 == 0) {
            r.b(objQueryPurchases$default);
            BillingDataRepository billingDataRepository = this.repository;
            if (billingDataRepository == null) {
                l.m("repository");
                throw null;
            }
            c33551.L$0 = this;
            c33551.L$1 = str;
            c33551.label = 1;
            objQueryPurchases$default = BillingDataRepository.queryPurchases$default(billingDataRepository, false, c33551, 1, null);
            if (objQueryPurchases$default == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c33551.L$1;
            this = (GoogleBillingUIInterface) c33551.L$0;
            r.b(objQueryPurchases$default);
        }
        AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) objQueryPurchases$default;
        AMBillingResult billingResult = purchaseResult != null ? purchaseResult.getBillingResult() : null;
        ArrayList arrayList = new ArrayList();
        if (billingResult == null || (responseCode = billingResult.getResponseCode()) == null || responseCode.intValue() != 0) {
            K.c(Log.e(this.TAG, "getPurchasesForSku: Problem getting purchases: " + (billingResult != null ? billingResult.getDebugMessage() : null)));
        } else {
            String str2 = this.TAG;
            List<AMPurchase> purchaseList = purchaseResult.getPurchaseList();
            if (purchaseList != null) {
                new Integer(purchaseList.size());
            }
            List<AMPurchase> purchaseList2 = purchaseResult.getPurchaseList();
            if (purchaseList2 != null) {
                for (AMPurchase aMPurchase : purchaseList2) {
                    List<String> skuList = aMPurchase.getSkuList();
                    if (skuList != null) {
                        skuList.isEmpty();
                    }
                    List<String> skuList2 = aMPurchase.getSkuList();
                    if (skuList2 != null) {
                        new Integer(skuList2.size());
                    }
                    String str3 = this.TAG;
                    List<String> skuList3 = aMPurchase.getSkuList();
                    boolean z10 = skuList3 == null || skuList3.isEmpty();
                    List<String> skuList4 = aMPurchase.getSkuList();
                    R6.b.f(str3, "getPurchasesForSku: foreach " + aMPurchase + " isnullorempty? " + z10 + " size = " + (skuList4 != null ? new Integer(skuList4.size()) : null), false);
                    List<String> skuList5 = aMPurchase.getSkuList();
                    if (skuList5 != null) {
                        Iterator<T> it = skuList5.iterator();
                        while (it.hasNext()) {
                            if (l.c((String) it.next(), str)) {
                                arrayList.add(aMPurchase);
                            }
                        }
                    }
                }
            }
        }
        String str4 = this.TAG;
        arrayList.toString();
        return arrayList;
    }

    private final void initBillingService() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        com.android.billingclient.api.a.C0456a c0456a = new com.android.billingclient.api.a.C0456a(AppleMusicApplication.a.a());
        c0456a.f37622a = new Bh.b(11);
        c0456a.f37624c = this;
        this.googleBillingClient = c0456a.a();
        Context contextA = AppleMusicApplication.a.a();
        J7.b.f9237c = C4153i.v(AppleMusicApplication.a.a());
        synchronized (kotlin.jvm.internal.G.f62970a.b(J7.b.class)) {
            try {
                if (J7.b.f9238d == null) {
                    J7.b.f9238d = new J7.b(contextA);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        J7.b bVar = J7.b.f9238d;
        if (bVar == null) {
            l.m("INSTANCE");
            throw null;
        }
        this.commerceApi = bVar;
        com.android.billingclient.api.a aVar = this.googleBillingClient;
        if (aVar == null) {
            l.m("googleBillingClient");
            throw null;
        }
        GoogleBillingClient googleBillingClient = new GoogleBillingClient(aVar);
        this.billingclient = googleBillingClient;
        CommerceApi commerceApi = this.commerceApi;
        if (commerceApi == null) {
            l.m("commerceApi");
            throw null;
        }
        this.repository = new BillingDataRepository(googleBillingClient, commerceApi);
        startConnection();
    }

    private final boolean isServiceRecoverable(int code) {
        return code == -1 || code == 6 || code == 12;
    }

    private final void printPurchases() {
        G g10;
        G g11 = this.launchScope;
        if ((g11 == null || H.g(g11)) && (g10 = this.launchScope) != null) {
            C1699g.c(g10, null, null, new C33571(null), 3);
        }
    }

    private final void processDowngrade(String currentSku, String newSku) {
        G g10;
        G g11 = this.launchScope;
        if ((g11 == null || H.g(g11)) && (g10 = this.launchScope) != null) {
            C1699g.c(g10, null, null, new C33581(currentSku, newSku, null), 3);
        }
    }

    private final void processPurchaseHistory() {
        G g10;
        G g11 = this.launchScope;
        if ((g11 == null || H.g(g11)) && (g10 = this.launchScope) != null) {
            C1699g.c(g10, null, null, new C33591(null), 3);
        }
    }

    private final void processPurchases(List<C6267k> purchases) {
        purchases.size();
        G g10 = this.launchScope;
        if (g10 == null || H.g(g10)) {
            C1699g.c(C1708k0.f13636a, null, null, new C33601(purchases, null), 3);
        }
    }

    private final void retryConnection() {
        int i10 = billingServiceRestartAttempts;
        if (i10 < 2) {
            billingServiceRestartAttempts = i10 + 1;
            startConnection();
        } else {
            this.isReadyLiveData.postValue(Boolean.FALSE);
            endConnection();
            sInstance = null;
        }
    }

    public final void endConnection() {
        com.android.billingclient.api.a aVar = this.googleBillingClient;
        if (aVar != null) {
            aVar.b();
        } else {
            l.m("googleBillingClient");
            throw null;
        }
    }

    public final CommerceApi getCommerceApi() {
        CommerceApi commerceApi = this.commerceApi;
        if (commerceApi != null) {
            return commerceApi;
        }
        l.m("commerceApi");
        throw null;
    }

    public final Bundle getErrorAsBundle(CommerceBaseResponse eligibilityResponse) {
        if ((eligibilityResponse != null ? eligibilityResponse.getUserPresentableErrorMessage() : null) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("dialog_message", eligibilityResponse.getUserPresentableErrorMessage());
        return bundle;
    }

    public final SingleLiveEventObservable<Pair<Integer, Bundle>> getPageAction() {
        return this.pageAction;
    }

    public final Intent getPlayStoreDeeplinkIntent(String skuId) {
        l.g(skuId, "skuId");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String packageName = AppleMusicApplication.a.a().getPackageName();
        l.f(packageName, "getPackageName(...)");
        Uri uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + packageName + "&sku=" + skuId);
        l.f(uri, "parse(...)");
        uri.toString();
        return new Intent("android.intent.action.VIEW", uri);
    }

    public final SingleLiveEventObservable<Integer> getPriceChangeResultLiveData() {
        return this.priceChangeResultLiveData;
    }

    public final SingleLiveEventObservable<Integer> getPurchaseResultLiveData() {
        return this.purchaseResultLiveData;
    }

    public final BillingDataRepository getRepository() {
        BillingDataRepository billingDataRepository = this.repository;
        if (billingDataRepository != null) {
            return billingDataRepository;
        }
        l.m("repository");
        throw null;
    }

    public final SingleLiveEventObservable<Boolean> isReadyLiveData() {
        return this.isReadyLiveData;
    }

    public final boolean isServiceStarted() {
        com.android.billingclient.api.a aVar = this.googleBillingClient;
        if (aVar != null) {
            return ((com.android.billingclient.api.b) aVar).J();
        }
        l.m("googleBillingClient");
        throw null;
    }

    public final void launchBillingFlow(Activity activity, FuseSkuDetails newSku, G viewModelScope) {
        l.g(activity, "activity");
        l.g(newSku, "newSku");
        l.g(viewModelScope, "viewModelScope");
        newSku.getSku();
        newSku.getProrationMode();
        if (H.g(viewModelScope)) {
            this.launchScope = viewModelScope;
            Xj.c cVar = Y.f13596a;
            C1699g.c(viewModelScope, Xj.b.f26480b, null, new C33561(newSku, activity, null), 2);
        }
    }

    @Override // p377s6.InterfaceC6260d
    public void onBillingServiceDisconnected() {
        retryConnection();
    }

    @Override // p377s6.InterfaceC6260d
    public void onBillingSetupFinished(d billingResult) {
        l.g(billingResult, "billingResult");
        com.android.billingclient.api.a aVar = this.googleBillingClient;
        if (aVar == null) {
            l.m("googleBillingClient");
            throw null;
        }
        ((com.android.billingclient.api.b) aVar).J();
        SingleLiveEventObservable<Boolean> singleLiveEventObservable = this.isReadyLiveData;
        Objects.toString(aVar);
        Objects.toString(singleLiveEventObservable);
        GoogleBillingClient googleBillingClient = this.billingclient;
        if (googleBillingClient != null) {
            googleBillingClient.isProductTypeFeatureSupported();
        }
        int i10 = billingResult.f37672a;
        if (i10 == 0) {
            SingleLiveEventObservable<Boolean> singleLiveEventObservable2 = this.isReadyLiveData;
            com.android.billingclient.api.a aVar2 = this.googleBillingClient;
            if (aVar2 != null) {
                singleLiveEventObservable2.postValue(Boolean.valueOf(((com.android.billingclient.api.b) aVar2).J()));
                return;
            } else {
                l.m("googleBillingClient");
                throw null;
            }
        }
        if (isServiceRecoverable(i10)) {
            retryConnection();
            return;
        }
        endConnection();
        SingleLiveEventObservable<Boolean> singleLiveEventObservable3 = this.isReadyLiveData;
        com.android.billingclient.api.a aVar3 = this.googleBillingClient;
        if (aVar3 != null) {
            singleLiveEventObservable3.postValue(Boolean.valueOf(((com.android.billingclient.api.b) aVar3).J()));
        } else {
            l.m("googleBillingClient");
            throw null;
        }
    }

    @Override // p377s6.InterfaceC6270n
    public void onPurchasesUpdated(d billingResult, List<C6267k> purchases) {
        l.g(billingResult, "billingResult");
        Thread.currentThread().getName();
        int i10 = billingResult.f37672a;
        l.f(billingResult.f37674c, "getDebugMessage(...)");
        this.purchaseResultLiveData.postValue(Integer.valueOf(billingResult.f37672a));
        if (i10 == -2 || i10 == 5) {
            printPurchases();
            processPurchaseHistory();
            this.pageAction.postValue(new Pair<>(104, null));
            return;
        }
        if (i10 == 7) {
            printPurchases();
            processPurchaseHistory();
            this.pageAction.postValue(new Pair<>(104, null));
            return;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                this.pageAction.postValue(new Pair<>(104, null));
                return;
            }
            printPurchases();
            processPurchaseHistory();
            this.pageAction.postValue(new Pair<>(104, null));
            return;
        }
        Objects.toString(purchases);
        if (purchases == null) {
            Objects.toString(this.downgradeDetailsOldVsNew);
            processPurchaseHistory();
        } else {
            C6267k c6267k = (C6267k) v.e0(0, purchases);
            String str = c6267k != null ? (String) v.e0(0, c6267k.b()) : null;
            Pair<String, String> pair = this.downgradeDetailsOldVsNew;
            boolean zC = l.c(str, pair != null ? pair.getFirst() : null);
            Objects.toString(this.downgradeDetailsOldVsNew);
            if (zC) {
                Pair<String, String> pair2 = this.downgradeDetailsOldVsNew;
                String first = pair2 != null ? pair2.getFirst() : null;
                Pair<String, String> pair3 = this.downgradeDetailsOldVsNew;
                processDowngrade(first, pair3 != null ? pair3.getSecond() : null);
                this.downgradeDetailsOldVsNew = null;
                this.pageAction.postValue(new Pair<>(104, null));
            } else {
                processPurchases(purchases);
            }
        }
        a1.f60659a.getClass();
        a1.j().h(a1.f60670m, null);
        printPurchases();
    }

    public final void startConnection() {
        com.android.billingclient.api.a aVar = this.googleBillingClient;
        if (aVar == null) {
            l.m("googleBillingClient");
            throw null;
        }
        ((com.android.billingclient.api.b) aVar).J();
        Objects.toString(aVar);
        com.android.billingclient.api.a aVar2 = this.googleBillingClient;
        if (aVar2 == null) {
            l.m("googleBillingClient");
            throw null;
        }
        if (((com.android.billingclient.api.b) aVar2).J() || isServiceStarted()) {
            return;
        }
        com.android.billingclient.api.a aVar3 = this.googleBillingClient;
        if (aVar3 != null) {
            aVar3.f(this);
        } else {
            l.m("googleBillingClient");
            throw null;
        }
    }

    private GoogleBillingUIInterface() {
        this.TAG = GoogleBillingUIInterface.class.getName();
        this.pageAction = new SingleLiveEventObservable<>();
        this.isReadyLiveData = new SingleLiveEventObservable<>();
        this.purchaseResultLiveData = new SingleLiveEventObservable<>();
        this.priceChangeResultLiveData = new SingleLiveEventObservable<>();
        initBillingService();
    }
}
