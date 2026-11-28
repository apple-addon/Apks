package com.apple.android.music.commerce.billing.viewmodel;

import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import bi.C10083v;
import com.android.billingclient.api.AbstractC10473a;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10475c;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10477e;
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
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.commerce.model.mappers.DataListMapper;
import com.apple.android.music.commerce.model.mappers.GooglePurchaseMapper;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p118F9.C1364j;
import p195J3.C2519q;
import p196J4.C2802w1;
import p199J7.C2850b;
import p199J7.C2851c;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p363R6.C5033b;
import p464W6.C7418a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p868s6.C23067k;
import p868s6.C23068l;
import p868s6.InterfaceC23060d;
import p868s6.InterfaceC23070n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0004J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J5\u00108\u001a\u0002072\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020/2\b\u00105\u001a\u0004\u0018\u00010(2\n\b\u0002\u00106\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u0004\u0018\u00010(2\u0006\u0010:\u001a\u00020(H\u0082@¢\u0006\u0004\b;\u0010<J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010=\u001a\u00020(H\u0082@¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0004J#\u0010D\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u0018\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR&\u0010P\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R+\u0010^\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00190O0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\f0]8\u0006¢\u0006\f\n\u0004\bb\u0010_\u001a\u0004\bb\u0010aR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\bc\u0010_\u001a\u0004\bd\u0010aR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020/0]8\u0006¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bf\u0010a¨\u0006h"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "Ls6/d;", "Ls6/n;", "<init>", "()V", "", "startConnection", "onBillingServiceDisconnected", "Lcom/android/billingclient/api/d;", "billingResult", "onBillingSetupFinished", "(Lcom/android/billingclient/api/d;)V", "", "isServiceStarted", "()Z", "Landroid/app/Activity;", "activity", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "newSku", "LNj/G;", "viewModelScope", "launchBillingFlow", "(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "eligibilityResponse", "Landroid/os/Bundle;", "getErrorAsBundle", "(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;", "", "Ls6/k;", "purchases", "onPurchasesUpdated", "(Lcom/android/billingclient/api/d;Ljava/util/List;)V", "endConnection", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "getRepository", "()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "getCommerceApi", "()Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "", "skuId", "Landroid/content/Intent;", "getPlayStoreDeeplinkIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "initBillingService", "retryConnection", "", "code", "isServiceRecoverable", "(I)Z", "fuseSkuDetails", "prorationMode", "currentPurchaseToken", "externalOfferId", "Lcom/android/billingclient/api/c;", "getBillingParams", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;", "currentSkuId", "getCurrentPurchaseToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sku", "", "Lcom/apple/android/music/commerce/model/AMPurchase;", "getPurchasesForSku", "printPurchases", "processPurchaseHistory", "currentSku", "processDowngrade", "(Ljava/lang/String;Ljava/lang/String;)V", "processPurchases", "(Ljava/util/List;)V", "", "delay", "checkSubscription", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "billingclient", "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lkotlin/Pair;", "downgradeDetailsOldVsNew", "Lkotlin/Pair;", "commerceApi", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "TAG", "Ljava/lang/String;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "Lcom/android/billingclient/api/a;", "repository", "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "launchScope", "LNj/G;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "pageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPageAction", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "isReadyLiveData", "purchaseResultLiveData", "getPurchaseResultLiveData", "priceChangeResultLiveData", "getPriceChangeResultLiveData", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleBillingUIInterface implements InterfaceC23060d, InterfaceC23070n {
    private static final int BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER = 2;
    private static int billingServiceRestartAttempts;
    private static volatile GoogleBillingUIInterface sInstance;
    private final String TAG;
    private GoogleBillingClient billingclient;
    private CommerceApi commerceApi;
    private Pair<String, String> downgradeDetailsOldVsNew;
    private AbstractC10473a googleBillingClient;
    private final SingleLiveEventObservable<Boolean> isReadyLiveData;
    private InterfaceC4052G launchScope;
    private final SingleLiveEventObservable<Pair<Integer, Bundle>> pageAction;
    private final SingleLiveEventObservable<Integer> priceChangeResultLiveData;
    private final SingleLiveEventObservable<Integer> purchaseResultLiveData;
    private BillingDataRepository repository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;", "", "<init>", "()V", "sInstance", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;", "getInstance", "BILLING_SERVICE_RESTART_ATTEMPTS_MAX_NUMBER", "", "billingServiceRestartAttempts", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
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

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$checkSubscription$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", m24904f = "GoogleBillingUIInterface.kt", m24905l = {472, 473}, m24906m = "checkSubscription")
    public static final class C112911 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C112911(Continuation<? super C112911> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.checkSubscription(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getCurrentPurchaseToken$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.menuAction}, m24906m = "getCurrentPurchaseToken")
    public static final class C112921 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112921(Continuation<? super C112921> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.getCurrentPurchaseToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$getPurchasesForSku$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.networkBadgeUrl}, m24906m = "getPurchasesForSku")
    public static final class C112931 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112931(Continuation<? super C112931> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleBillingUIInterface.this.getPurchasesForSku(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.hideSeparator, C13449BR.horizontalMarginOverride, C13449BR.imageHeight}, m24906m = "invokeSuspend")
    public static final class C112941 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FuseSkuDetails $newSku;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112941(FuseSkuDetails fuseSkuDetails, Activity activity, Continuation<? super C112941> continuation) {
            super(2, continuation);
            this.$newSku = fuseSkuDetails;
            this.$activity = activity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C112941(this.$newSku, this.$activity, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C112941) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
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
            C7418a c7418a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(103), null));
                CommerceApi commerceApi2 = GoogleBillingUIInterface.this.commerceApi;
                if (commerceApi2 == null) {
                    C19981l.m26531m("commerceApi");
                    throw null;
                }
                this.label = 1;
                offers = commerceApi2.getOffers(this);
                if (offers != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                offers = obj;
            } else {
                if (i10 == 2) {
                    str3 = (String) this.L$1;
                    CommerceOffersResponse commerceOffersResponse2 = (CommerceOffersResponse) this.L$0;
                    C8541r.m11034b(obj);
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
                        C19981l.m26531m("commerceApi");
                        throw null;
                    }
                    String sku = this.$newSku.getSku();
                    int prorationMode = this.$newSku.getProrationMode();
                    String developerDeterminedOfferTag = this.$newSku.getDeveloperDeterminedOfferTag();
                    this.L$0 = str;
                    this.L$1 = str2;
                    this.label = 3;
                    objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku, prorationMode, str2, developerDeterminedOfferTag, null, null, this, 48, null);
                    if (objVerifyEligibility$default != enumC18475a) {
                        str4 = str;
                    }
                    return enumC18475a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = (String) this.L$1;
                str4 = (String) this.L$0;
                C8541r.m11034b(obj);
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
                    C10475c billingParams = googleBillingUIInterface.getBillingParams(fuseSkuDetails, fuseSkuDetails.getProrationMode(), str2, this.$newSku.getDeveloperDeterminedOfferTag());
                    String unused4 = GoogleBillingUIInterface.this.TAG;
                    Objects.toString(billingParams);
                    AbstractC10473a abstractC10473a = GoogleBillingUIInterface.this.googleBillingClient;
                    if (abstractC10473a == null) {
                        C19981l.m26531m("googleBillingClient");
                        throw null;
                    }
                    abstractC10473a.mo14999c(this.$activity, billingParams);
                } else {
                    String unused5 = GoogleBillingUIInterface.this.TAG;
                    this.$newSku.getProrationMode();
                    String str8 = GoogleBillingUIInterface.this.TAG;
                    String strM4021d = C2519q.m4021d(this.$newSku.getProrationMode(), "launchBillingFlow: unable to get currentPurchaseToken for prorationMode: ", ". Dropping purchase");
                    C7418a c7418a2 = C5033b.f17161b;
                    C4060K.m6151c(c7418a2 != null ? c7418a2.m9859a(5, str8, strM4021d, null, false) : 0);
                }
            } else {
                errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                String unused6 = GoogleBillingUIInterface.this.TAG;
                Objects.toString(errorAsBundle);
                str5 = GoogleBillingUIInterface.this.TAG;
                str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                c7418a = C5033b.f17161b;
                if (c7418a != null) {
                    c7418a.m9859a(5, str5, str6, null, false);
                }
                if (errorAsBundle != null) {
                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                } else {
                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                        Bundle bundle = new Bundle();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        bundle.putString("dialog_message", AppleMusicApplication.C10541a.m15193a().getString(R.string.error_general_error));
                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle));
                    }
                }
                Unit unit = Unit.f64582a;
            }
            return Unit.f64582a;
            CommerceOffersResponse commerceOffersResponse3 = (CommerceOffersResponse) offers;
            if (commerceOffersResponse3 != null && commerceOffersResponse3.getErrors() == null && commerceOffersResponse3.getError() == null) {
                UserInfo userInfo2 = commerceOffersResponse3.getUserInfo();
                String currentSkuId = (userInfo2 == null || (partnerSubscriptionInfo2 = userInfo2.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo2.getCurrentSkuId();
                if (this.$newSku.getProrationMode() <= 0 || currentSkuId == null) {
                    str = currentSkuId;
                    str2 = null;
                    commerceApi = GoogleBillingUIInterface.this.commerceApi;
                    if (commerceApi == null) {
                        C19981l.m26531m("commerceApi");
                        throw null;
                    }
                    String sku2 = this.$newSku.getSku();
                    int prorationMode2 = this.$newSku.getProrationMode();
                    String developerDeterminedOfferTag2 = this.$newSku.getDeveloperDeterminedOfferTag();
                    this.L$0 = str;
                    this.L$1 = str2;
                    this.label = 3;
                    objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku2, prorationMode2, str2, developerDeterminedOfferTag2, null, null, this, 48, null);
                    if (objVerifyEligibility$default != enumC18475a) {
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
                            c7418a = C5033b.f17161b;
                            if (c7418a != null) {
                                c7418a.m9859a(5, str5, str6, null, false);
                            }
                            if (errorAsBundle != null) {
                                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                            } else {
                                if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                    Bundle bundle2 = new Bundle();
                                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                                    bundle2.putString("dialog_message", AppleMusicApplication.C10541a.m15193a().getString(R.string.error_general_error));
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle2));
                                }
                            }
                            Unit unit2 = Unit.f64582a;
                        } else {
                            errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                            String unused9 = GoogleBillingUIInterface.this.TAG;
                            Objects.toString(errorAsBundle);
                            str5 = GoogleBillingUIInterface.this.TAG;
                            str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                            c7418a = C5033b.f17161b;
                            if (c7418a != null) {
                                c7418a.m9859a(5, str5, str6, null, false);
                            }
                            if (errorAsBundle != null) {
                                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                            } else {
                                if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                    Bundle bundle3 = new Bundle();
                                    AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                                    bundle3.putString("dialog_message", AppleMusicApplication.C10541a.m15193a().getString(R.string.error_general_error));
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle3));
                                }
                            }
                            Unit unit3 = Unit.f64582a;
                        }
                    }
                } else {
                    GoogleBillingUIInterface googleBillingUIInterface2 = GoogleBillingUIInterface.this;
                    UserInfo userInfo3 = commerceOffersResponse3.getUserInfo();
                    String currentSkuId2 = (userInfo3 == null || (partnerSubscriptionInfo = userInfo3.getPartnerSubscriptionInfo()) == null) ? null : partnerSubscriptionInfo.getCurrentSkuId();
                    C19981l.m26522d(currentSkuId2);
                    this.L$0 = commerceOffersResponse3;
                    this.L$1 = currentSkuId;
                    this.label = 2;
                    currentPurchaseToken = googleBillingUIInterface2.getCurrentPurchaseToken(currentSkuId2, this);
                    if (currentPurchaseToken != enumC18475a) {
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
                            C19981l.m26531m("commerceApi");
                            throw null;
                        }
                        String sku3 = this.$newSku.getSku();
                        int prorationMode3 = this.$newSku.getProrationMode();
                        String developerDeterminedOfferTag3 = this.$newSku.getDeveloperDeterminedOfferTag();
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.label = 3;
                        objVerifyEligibility$default = CommerceApi.DefaultImpls.verifyEligibility$default(commerceApi, sku3, prorationMode3, str2, developerDeterminedOfferTag3, null, null, this, 48, null);
                        if (objVerifyEligibility$default != enumC18475a) {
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
                                c7418a = C5033b.f17161b;
                                if (c7418a != null) {
                                    c7418a.m9859a(5, str5, str6, null, false);
                                }
                                if (errorAsBundle != null) {
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                                } else {
                                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                        Bundle bundle4 = new Bundle();
                                        AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f38470Q;
                                        bundle4.putString("dialog_message", AppleMusicApplication.C10541a.m15193a().getString(R.string.error_general_error));
                                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle4));
                                    }
                                }
                                Unit unit4 = Unit.f64582a;
                            } else {
                                errorAsBundle = GoogleBillingUIInterface.this.getErrorAsBundle(commerceBaseResponse);
                                String unused13 = GoogleBillingUIInterface.this.TAG;
                                Objects.toString(errorAsBundle);
                                str5 = GoogleBillingUIInterface.this.TAG;
                                str6 = "launchBillingFlow:eligibilityResponse error. posting dialog with error " + errorAsBundle;
                                c7418a = C5033b.f17161b;
                                if (c7418a != null) {
                                    c7418a.m9859a(5, str5, str6, null, false);
                                }
                                if (errorAsBundle != null) {
                                    GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), errorAsBundle));
                                } else {
                                    if ((commerceBaseResponse != null ? commerceBaseResponse.getErrors() : null) != null) {
                                        Bundle bundle5 = new Bundle();
                                        AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f38470Q;
                                        bundle5.putString("dialog_message", AppleMusicApplication.C10541a.m15193a().getString(R.string.error_general_error));
                                        GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(105), bundle5));
                                    }
                                }
                                Unit unit5 = Unit.f64582a;
                            }
                        }
                    }
                }
                return enumC18475a;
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
            C7418a c7418a3 = C5033b.f17161b;
            C4060K.m6151c(c7418a3 != null ? c7418a3.m9859a(5, str10, str11, null, false) : 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$printPurchases$1", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.skipTopPadding}, m24906m = "invokeSuspend")
    public static final class C112951 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C112951(Continuation<? super C112951> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C112951(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C112951) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            List<AMPurchase> purchaseList;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BillingDataRepository billingDataRepository = GoogleBillingUIInterface.this.repository;
                if (billingDataRepository == null) {
                    C19981l.m26531m("repository");
                    throw null;
                }
                this.label = 1;
                obj = BillingDataRepository.queryPurchases$default(billingDataRepository, false, this, 1, null);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) obj;
            if (purchaseResult != null && (purchaseList = purchaseResult.getPurchaseList()) != null) {
                GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
                for (AMPurchase aMPurchase : purchaseList) {
                    String unused = googleBillingUIInterface.TAG;
                    aMPurchase.getOriginalJson();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processDowngrade$1", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.textColor}, m24906m = "invokeSuspend")
    public static final class C112961 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentSku;
        final /* synthetic */ String $newSku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112961(String str, String str2, Continuation<? super C112961> continuation) {
            super(2, continuation);
            this.$currentSku = str;
            this.$newSku = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C112961(this.$currentSku, this.$newSku, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C112961) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                CommerceApi commerceApi = GoogleBillingUIInterface.this.commerceApi;
                if (commerceApi == null) {
                    C19981l.m26531m("commerceApi");
                    throw null;
                }
                String str = this.$currentSku;
                String str2 = this.$newSku;
                this.label = 1;
                if (commerceApi.changeSku(str, str2, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(2), null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchaseHistory$1", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.stationTitle}, m24906m = "invokeSuspend")
    public static final class C112971 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C112971(Continuation<? super C112971> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C112971(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C112971) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            List<C23068l> purchaseHistoryRecordList;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BillingDataRepository billingDataRepository = GoogleBillingUIInterface.this.repository;
                if (billingDataRepository == null) {
                    C19981l.m26531m("repository");
                    throw null;
                }
                this.label = 1;
                obj = billingDataRepository.queryPurchases(true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) obj;
            if (purchaseResult != null && (purchaseHistoryRecordList = purchaseResult.getPurchaseHistoryRecordList()) != null) {
                GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
                for (C23068l c23068l : purchaseHistoryRecordList) {
                    String unused = googleBillingUIInterface.TAG;
                    c23068l.getClass();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1", m24904f = "GoogleBillingUIInterface.kt", m24905l = {C13449BR.titleResId, 463}, m24906m = "invokeSuspend")
    public static final class C112981 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<C23067k> $purchases;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112981(List<C23067k> list, Continuation<? super C112981> continuation) {
            super(2, continuation);
            this.$purchases = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleBillingUIInterface.this.new C112981(this.$purchases, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C112981) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
        
            if (r11.checkSubscription(20000, r10) == r0) goto L46;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            BillingDataRepository billingDataRepository = GoogleBillingUIInterface.this.repository;
            if (billingDataRepository == null) {
                C19981l.m26531m("repository");
                throw null;
            }
            List<AMPurchase> map = new DataListMapper(new GooglePurchaseMapper()).map((List) this.$purchases);
            this.label = 1;
            obj = billingDataRepository.updatePurchaseToken(map, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            C19960B c19960b = new C19960B();
            GoogleBillingUIInterface googleBillingUIInterface = GoogleBillingUIInterface.this;
            for (UpdateTokenResponse updateTokenResponse : (List) obj) {
                if ((updateTokenResponse != null ? updateTokenResponse.getError() : null) == null) {
                    C2851c[] errors = updateTokenResponse != null ? updateTokenResponse.getErrors() : null;
                    if (errors == null || errors.length == 0) {
                        c19960b.f64583a = true;
                    }
                }
                String unused = googleBillingUIInterface.TAG;
                if (updateTokenResponse != null) {
                    updateTokenResponse.getError();
                }
                if (updateTokenResponse != null) {
                    updateTokenResponse.getErrors();
                }
                if (updateTokenResponse != null) {
                    updateTokenResponse.getResponseCode();
                }
                if ((updateTokenResponse != null ? updateTokenResponse.getResponseCode() : null) != null) {
                    BuyConfirmedEvent.Type type = BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE;
                    Integer responseCode = updateTokenResponse.getResponseCode();
                    C19981l.m26523e(responseCode, "null cannot be cast to non-null type kotlin.Int");
                    EnumC13331b.m16920s(new BuyConfirmedEvent(type, responseCode.intValue()));
                }
            }
            String unused2 = GoogleBillingUIInterface.this.TAG;
            if (c19960b.f64583a) {
                GoogleBillingUIInterface googleBillingUIInterface2 = GoogleBillingUIInterface.this;
                this.label = 2;
            } else {
                GoogleBillingUIInterface.this.getPageAction().postValue(new Pair<>(new Integer(1), null));
            }
            return Unit.f64582a;
        }
    }

    public /* synthetic */ GoogleBillingUIInterface(C19976g c19976g) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (p347Qb.C4777a.m7050d(r4, true, r0, 2) == r7) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkSubscription(long j10, Continuation<? super Unit> continuation) {
        C112911 c112911;
        if (continuation instanceof C112911) {
            c112911 = (C112911) continuation;
            int i10 = c112911.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112911.label = i10 - Integer.MIN_VALUE;
            } else {
                c112911 = new C112911(continuation);
            }
        } else {
            c112911 = new C112911(continuation);
        }
        Object obj = c112911.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112911.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c112911.label = 1;
            if (C4075S.m6178b(j10, c112911) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        C4777a c4777a = C4777a.f15977a;
        c112911.label = 2;
        c4777a.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C10475c getBillingParams(FuseSkuDetails fuseSkuDetails, int prorationMode, String currentPurchaseToken, String externalOfferId) {
        C10475c.a aVar = new C10475c.a();
        C10475c.c.a aVar2 = new C10475c.c.a();
        aVar2.f38262c = 0;
        aVar2.f38261b = true;
        aVar.f38253b = aVar2;
        GoogleBillingClient googleBillingClient = this.billingclient;
        if (googleBillingClient != null && googleBillingClient.isProductTypeFeatureSupported()) {
            ArrayList arrayList = new ArrayList();
            Objects.toString(fuseSkuDetails);
            GoogleProductDetails googleProductDetails = fuseSkuDetails instanceof GoogleProductDetails ? (GoogleProductDetails) fuseSkuDetails : null;
            if (googleProductDetails != null) {
                C10477e.d dVarOfferToPresentToUser = googleProductDetails.offerToPresentToUser(externalOfferId);
                if ((dVarOfferToPresentToUser != null ? dVarOfferToPresentToUser.f38296c : null) != null) {
                    C10475c.b.a aVar3 = new C10475c.b.a();
                    C10477e productDetails = googleProductDetails.getProductDetails();
                    aVar3.f38256a = productDetails;
                    if (productDetails.m15039a() != null) {
                        productDetails.m15039a().getClass();
                        String str = productDetails.m15039a().f38283d;
                        if (str != null) {
                            aVar3.f38257b = str;
                        }
                    }
                    C10477e.d dVarOfferToPresentToUser2 = googleProductDetails.offerToPresentToUser(externalOfferId);
                    String str2 = dVarOfferToPresentToUser2 != null ? dVarOfferToPresentToUser2.f38296c : null;
                    C19981l.m26522d(str2);
                    if (TextUtils.isEmpty(str2)) {
                        throw new IllegalArgumentException("offerToken can not be empty");
                    }
                    aVar3.f38257b = str2;
                    if (aVar3.f38256a == null) {
                        throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
                    }
                    arrayList.add(new C10475c.b(aVar3));
                } else {
                    Objects.toString(googleProductDetails.offerToPresentToUser(externalOfferId));
                }
                googleProductDetails.toString();
            }
            aVar.f38252a = new ArrayList(arrayList);
            C5033b.m7330f(this.TAG, "getBillingParams: using prorationmode = " + prorationMode + ", currentPurchaseToken " + currentPurchaseToken + ", , devChosenOffer: " + externalOfferId, false);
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
                C10475c.c cVar = new C10475c.c();
                cVar.f38258a = currentPurchaseToken;
                cVar.f38259b = prorationMode;
                C10475c.c.a aVar4 = new C10475c.c.a();
                aVar4.f38260a = cVar.f38258a;
                aVar4.f38262c = cVar.f38259b;
                aVar.f38253b = aVar4;
            } else {
                C5033b.m7330f(this.TAG, "getBillingParams: 0 proration mode. not setting prorationmode/oldSku.. act as fresh purchase", false);
            }
        }
        return aVar.m15036a();
    }

    public static /* synthetic */ C10475c getBillingParams$default(GoogleBillingUIInterface googleBillingUIInterface, FuseSkuDetails fuseSkuDetails, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        return googleBillingUIInterface.getBillingParams(fuseSkuDetails, i10, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCurrentPurchaseToken(String str, Continuation<? super String> continuation) {
        C112921 c112921;
        if (continuation instanceof C112921) {
            c112921 = (C112921) continuation;
            int i10 = c112921.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112921.label = i10 - Integer.MIN_VALUE;
            } else {
                c112921 = new C112921(continuation);
            }
        } else {
            c112921 = new C112921(continuation);
        }
        Object purchasesForSku = c112921.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112921.label;
        if (i11 == 0) {
            C8541r.m11034b(purchasesForSku);
            c112921.L$0 = this;
            c112921.L$1 = str;
            c112921.label = 1;
            purchasesForSku = getPurchasesForSku(str, c112921);
            if (purchasesForSku == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c112921.L$1;
            this = (GoogleBillingUIInterface) c112921.L$0;
            C8541r.m11034b(purchasesForSku);
        }
        List list = (List) purchasesForSku;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            String str2 = this.TAG;
            ((AMPurchase) list.get(0)).getPurchaseToken();
            C5033b.m7330f(this.TAG, C2802w1.m4655d("getCurrentPurchaseToken: for skuId ", str, " returning ", ((AMPurchase) list.get(0)).getPurchaseToken()), false);
            return ((AMPurchase) list.get(0)).getPurchaseToken();
        }
        String str3 = this.TAG;
        String strM2297c = C1364j.m2297c("getCurrentPurchaseToken:for skuID ", str, ": currentlyHeldSubscriptions is null or empty.. nothing to return ");
        C7418a c7418a = C5033b.f17161b;
        if (c7418a == null) {
            return null;
        }
        c7418a.m9859a(5, str3, strM2297c, null, false);
        return null;
    }

    public static final GoogleBillingUIInterface getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPurchasesForSku(String str, Continuation<? super List<AMPurchase>> continuation) {
        C112931 c112931;
        Integer responseCode;
        if (continuation instanceof C112931) {
            c112931 = (C112931) continuation;
            int i10 = c112931.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112931.label = i10 - Integer.MIN_VALUE;
            } else {
                c112931 = new C112931(continuation);
            }
        } else {
            c112931 = new C112931(continuation);
        }
        Object objQueryPurchases$default = c112931.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112931.label;
        if (i11 == 0) {
            C8541r.m11034b(objQueryPurchases$default);
            BillingDataRepository billingDataRepository = this.repository;
            if (billingDataRepository == null) {
                C19981l.m26531m("repository");
                throw null;
            }
            c112931.L$0 = this;
            c112931.L$1 = str;
            c112931.label = 1;
            objQueryPurchases$default = BillingDataRepository.queryPurchases$default(billingDataRepository, false, c112931, 1, null);
            if (objQueryPurchases$default == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c112931.L$1;
            this = (GoogleBillingUIInterface) c112931.L$0;
            C8541r.m11034b(objQueryPurchases$default);
        }
        AMPurchase.PurchaseResult purchaseResult = (AMPurchase.PurchaseResult) objQueryPurchases$default;
        AMBillingResult billingResult = purchaseResult != null ? purchaseResult.getBillingResult() : null;
        ArrayList arrayList = new ArrayList();
        if (billingResult == null || (responseCode = billingResult.getResponseCode()) == null || responseCode.intValue() != 0) {
            C4060K.m6151c(Log.e(this.TAG, "getPurchasesForSku: Problem getting purchases: " + (billingResult != null ? billingResult.getDebugMessage() : null)));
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
                    C5033b.m7330f(str3, "getPurchasesForSku: foreach " + aMPurchase + " isnullorempty? " + z10 + " size = " + (skuList4 != null ? new Integer(skuList4.size()) : null), false);
                    List<String> skuList5 = aMPurchase.getSkuList();
                    if (skuList5 != null) {
                        Iterator<T> it = skuList5.iterator();
                        while (it.hasNext()) {
                            if (C19981l.m26521c((String) it.next(), str)) {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AbstractC10473a.a aVar = new AbstractC10473a.a(AppleMusicApplication.C10541a.m15193a());
        aVar.f38211a = new C0404b(11);
        aVar.f38213c = this;
        this.googleBillingClient = aVar.m15003a();
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C2850b.f9349c = C15564i.m19439v(AppleMusicApplication.C10541a.m15193a());
        synchronized (C19965G.f64588a.mo26494b(C2850b.class)) {
            try {
                if (C2850b.f9350d == null) {
                    C2850b.f9350d = new C2850b(contextM15193a);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2850b c2850b = C2850b.f9350d;
        if (c2850b == null) {
            C19981l.m26531m("INSTANCE");
            throw null;
        }
        this.commerceApi = c2850b;
        AbstractC10473a abstractC10473a = this.googleBillingClient;
        if (abstractC10473a == null) {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
        GoogleBillingClient googleBillingClient = new GoogleBillingClient(abstractC10473a);
        this.billingclient = googleBillingClient;
        CommerceApi commerceApi = this.commerceApi;
        if (commerceApi == null) {
            C19981l.m26531m("commerceApi");
            throw null;
        }
        this.repository = new BillingDataRepository(googleBillingClient, commerceApi);
        startConnection();
    }

    private final boolean isServiceRecoverable(int code) {
        return code == -1 || code == 6 || code == 12;
    }

    private final void printPurchases() {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2 = this.launchScope;
        if ((interfaceC4052G2 == null || C4054H.m6148g(interfaceC4052G2)) && (interfaceC4052G = this.launchScope) != null) {
            C4101g.m6221c(interfaceC4052G, null, null, new C112951(null), 3);
        }
    }

    private final void processDowngrade(String currentSku, String newSku) {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2 = this.launchScope;
        if ((interfaceC4052G2 == null || C4054H.m6148g(interfaceC4052G2)) && (interfaceC4052G = this.launchScope) != null) {
            C4101g.m6221c(interfaceC4052G, null, null, new C112961(currentSku, newSku, null), 3);
        }
    }

    private final void processPurchaseHistory() {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2 = this.launchScope;
        if ((interfaceC4052G2 == null || C4054H.m6148g(interfaceC4052G2)) && (interfaceC4052G = this.launchScope) != null) {
            C4101g.m6221c(interfaceC4052G, null, null, new C112971(null), 3);
        }
    }

    private final void processPurchases(List<C23067k> purchases) {
        purchases.size();
        InterfaceC4052G interfaceC4052G = this.launchScope;
        if (interfaceC4052G == null || C4054H.m6148g(interfaceC4052G)) {
            C4101g.m6221c(C4110k0.f13810a, null, null, new C112981(purchases, null), 3);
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
        AbstractC10473a abstractC10473a = this.googleBillingClient;
        if (abstractC10473a != null) {
            abstractC10473a.mo14998b();
        } else {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
    }

    public final CommerceApi getCommerceApi() {
        CommerceApi commerceApi = this.commerceApi;
        if (commerceApi != null) {
            return commerceApi;
        }
        C19981l.m26531m("commerceApi");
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
        C19981l.m26525g(skuId, "skuId");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String packageName = AppleMusicApplication.C10541a.m15193a().getPackageName();
        C19981l.m26524f(packageName, "getPackageName(...)");
        Uri uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + packageName + "&sku=" + skuId);
        C19981l.m26524f(uri, "parse(...)");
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
        C19981l.m26531m("repository");
        throw null;
    }

    public final SingleLiveEventObservable<Boolean> isReadyLiveData() {
        return this.isReadyLiveData;
    }

    public final boolean isServiceStarted() {
        AbstractC10473a abstractC10473a = this.googleBillingClient;
        if (abstractC10473a != null) {
            return ((C10474b) abstractC10473a).m15019J();
        }
        C19981l.m26531m("googleBillingClient");
        throw null;
    }

    public final void launchBillingFlow(Activity activity, FuseSkuDetails newSku, InterfaceC4052G viewModelScope) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(newSku, "newSku");
        C19981l.m26525g(viewModelScope, "viewModelScope");
        newSku.getSku();
        newSku.getProrationMode();
        if (C4054H.m6148g(viewModelScope)) {
            this.launchScope = viewModelScope;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(viewModelScope, ExecutorC7857b.f26834b, null, new C112941(newSku, activity, null), 2);
        }
    }

    @Override // p868s6.InterfaceC23060d
    public void onBillingServiceDisconnected() {
        retryConnection();
    }

    @Override // p868s6.InterfaceC23060d
    public void onBillingSetupFinished(C10476d billingResult) {
        C19981l.m26525g(billingResult, "billingResult");
        AbstractC10473a abstractC10473a = this.googleBillingClient;
        if (abstractC10473a == null) {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
        ((C10474b) abstractC10473a).m15019J();
        SingleLiveEventObservable<Boolean> singleLiveEventObservable = this.isReadyLiveData;
        Objects.toString(abstractC10473a);
        Objects.toString(singleLiveEventObservable);
        GoogleBillingClient googleBillingClient = this.billingclient;
        if (googleBillingClient != null) {
            googleBillingClient.isProductTypeFeatureSupported();
        }
        int i10 = billingResult.f38263a;
        if (i10 == 0) {
            SingleLiveEventObservable<Boolean> singleLiveEventObservable2 = this.isReadyLiveData;
            AbstractC10473a abstractC10473a2 = this.googleBillingClient;
            if (abstractC10473a2 != null) {
                singleLiveEventObservable2.postValue(Boolean.valueOf(((C10474b) abstractC10473a2).m15019J()));
                return;
            } else {
                C19981l.m26531m("googleBillingClient");
                throw null;
            }
        }
        if (isServiceRecoverable(i10)) {
            retryConnection();
            return;
        }
        endConnection();
        SingleLiveEventObservable<Boolean> singleLiveEventObservable3 = this.isReadyLiveData;
        AbstractC10473a abstractC10473a3 = this.googleBillingClient;
        if (abstractC10473a3 != null) {
            singleLiveEventObservable3.postValue(Boolean.valueOf(((C10474b) abstractC10473a3).m15019J()));
        } else {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
    }

    @Override // p868s6.InterfaceC23070n
    public void onPurchasesUpdated(C10476d billingResult, List<C23067k> purchases) {
        C19981l.m26525g(billingResult, "billingResult");
        Thread.currentThread().getName();
        int i10 = billingResult.f38263a;
        C19981l.m26524f(billingResult.f38265c, "getDebugMessage(...)");
        this.purchaseResultLiveData.postValue(Integer.valueOf(billingResult.f38263a));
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
            C23067k c23067k = (C23067k) C10083v.m14449e0(0, purchases);
            String str = c23067k != null ? (String) C10083v.m14449e0(0, c23067k.m29392b()) : null;
            Pair<String, String> pair = this.downgradeDetailsOldVsNew;
            boolean zM26521c = C19981l.m26521c(str, pair != null ? pair.getFirst() : null);
            Objects.toString(this.downgradeDetailsOldVsNew);
            if (zM26521c) {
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
        C19418a1.f62237a.getClass();
        C19418a1.m25769j().m25683h(C19418a1.f62249m, null);
        printPurchases();
    }

    public final void startConnection() {
        AbstractC10473a abstractC10473a = this.googleBillingClient;
        if (abstractC10473a == null) {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
        ((C10474b) abstractC10473a).m15019J();
        Objects.toString(abstractC10473a);
        AbstractC10473a abstractC10473a2 = this.googleBillingClient;
        if (abstractC10473a2 == null) {
            C19981l.m26531m("googleBillingClient");
            throw null;
        }
        if (((C10474b) abstractC10473a2).m15019J() || isServiceStarted()) {
            return;
        }
        AbstractC10473a abstractC10473a3 = this.googleBillingClient;
        if (abstractC10473a3 != null) {
            abstractC10473a3.mo15002f(this);
        } else {
            C19981l.m26531m("googleBillingClient");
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
