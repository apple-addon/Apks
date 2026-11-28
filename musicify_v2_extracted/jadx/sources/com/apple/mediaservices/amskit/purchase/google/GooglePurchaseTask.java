package com.apple.mediaservices.amskit.purchase.google;

import Gj.C1149a;
import J4.P0;
import N5.b0;
import Nj.C1699g;
import Nj.C1709l;
import Nj.H;
import Nj.Y;
import O4.C1791a;
import Pj.h;
import Pj.k;
import Re.RunnableC1960o3;
import Uj.q;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.android.billingclient.api.f;
import com.android.billingclient.api.g;
import com.android.billingclient.api.i;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptorKt;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4743a2;
import com.google.android.gms.internal.play_billing.C4751c2;
import com.google.android.gms.internal.play_billing.C4803p2;
import com.google.android.gms.internal.play_billing.C4807q2;
import com.google.android.gms.internal.play_billing.E0;
import com.google.android.gms.internal.play_billing.InterfaceC4760f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p377s6.C6258b;
import p377s6.C6261e;
import p377s6.C6263g;
import p377s6.C6265i;
import p377s6.C6267k;
import p377s6.C6271o;
import p377s6.C6272p;
import p377s6.InterfaceC6259c;
import p377s6.InterfaceC6260d;
import p377s6.InterfaceC6262f;
import p377s6.InterfaceC6266j;
import p377s6.InterfaceC6269m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001OB!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ^\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\f0\u001bH\u0083@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u001e2\u0006\u0010$\u001a\u00020\u0015H\u0087@¢\u0006\u0004\b&\u0010'Jb\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0087@¢\u0006\u0004\b-\u0010.J`\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u0002002\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0081@¢\u0006\u0004\b1\u00102J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000204030\u001eH\u0087@¢\u0006\u0004\b5\u0010\u000eJ4\u00109\u001a\b\u0012\u0004\u0012\u0002080\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u001bH\u0087@¢\u0006\u0004\b9\u0010:J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010/\u001a\u000204H\u0087@¢\u0006\u0004\b;\u0010<J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010>\u001a\u00020=H\u0087@¢\u0006\u0004\b?\u0010'J\u0010\u0010A\u001a\u00020@H\u0086@¢\u0006\u0004\bA\u0010\u000eJ0\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)H\u0087@¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010FR.\u0010J\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020I\u0012\f\u0012\n\u0012\u0004\u0012\u000204\u0018\u0001030H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Landroid/content/Context;", "appContext", "Lcom/android/billingclient/api/a$a;", "billingClientBuilder", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V", "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V", "", "requireBillingIsConnected", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "externalStoreSKU", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "externalOfferTag", "", "prorationMode", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;", "configureHandler", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "runPurchase-nV0Vn4s", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runPurchase", "close", "()V", "sku", "Lcom/android/billingclient/api/e;", "getProductDetails-7I980sI", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductDetails", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "handler", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContext", "purchase-DFOHRDs", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "purchase-DFOHRDs$AMSKit_fullRelease", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ls6/k;", "queryPurchases", "Ls6/g$a;", "builder", "Ls6/i;", "showInAppMessages", "(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledgePendingPurchases", "(Ls6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "purchaseToken", "acknowledgePendingPurchases-V6noIYI", "Ls6/e;", "getUserConfig", "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;", "recoverPurchaseTokenAndAcknowledgePurchase", "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Landroid/content/Context;", "LPj/h;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/d;", "purchaseResults", "LPj/h;", "Lcom/android/billingclient/api/a;", "billingClient", "Lcom/android/billingclient/api/a;", "RecoverPurchaseTokenResult", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseTask implements AutoCloseable {
    private final AMSKit amsKit;
    private final Context appContext;
    private final com.android.billingclient.api.a billingClient;
    private final h<Pair<d, List<C6267k>>> purchaseResults;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;", "", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "didUpdateToken", "", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Z)V", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getDidUpdateToken", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecoverPurchaseTokenResult {
        private final MediaAccount account;
        private final boolean didUpdateToken;

        public RecoverPurchaseTokenResult(MediaAccount account, boolean z10) {
            l.g(account, "account");
            this.account = account;
            this.didUpdateToken = z10;
        }

        public static /* synthetic */ RecoverPurchaseTokenResult copy$default(RecoverPurchaseTokenResult recoverPurchaseTokenResult, MediaAccount mediaAccount, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mediaAccount = recoverPurchaseTokenResult.account;
            }
            if ((i10 & 2) != 0) {
                z10 = recoverPurchaseTokenResult.didUpdateToken;
            }
            return recoverPurchaseTokenResult.copy(mediaAccount, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MediaAccount getAccount() {
            return this.account;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDidUpdateToken() {
            return this.didUpdateToken;
        }

        public final RecoverPurchaseTokenResult copy(MediaAccount account, boolean didUpdateToken) {
            l.g(account, "account");
            return new RecoverPurchaseTokenResult(account, didUpdateToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecoverPurchaseTokenResult)) {
                return false;
            }
            RecoverPurchaseTokenResult recoverPurchaseTokenResult = (RecoverPurchaseTokenResult) other;
            return l.c(this.account, recoverPurchaseTokenResult.account) && this.didUpdateToken == recoverPurchaseTokenResult.didUpdateToken;
        }

        public final MediaAccount getAccount() {
            return this.account;
        }

        public final boolean getDidUpdateToken() {
            return this.didUpdateToken;
        }

        public int hashCode() {
            return Boolean.hashCode(this.didUpdateToken) + (this.account.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("RecoverPurchaseTokenResult(account=");
            sb2.append(this.account);
            sb2.append(", didUpdateToken=");
            return I8.a.a(sb2, this.didUpdateToken, ')');
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {BR.sourceData, 584}, m = "acknowledgePendingPurchases-V6noIYI")
    public static final class AnonymousClass2 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePurchaseTask.this.m316acknowledgePendingPurchasesV6noIYI(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {353, 584}, m = "queryPurchases")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePurchaseTask.this.queryPurchases(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {BR.topTitle, BR.totalTime, BR.warningMessage, 469, 493}, m = "recoverPurchaseTokenAndAcknowledgePurchase")
    public static final class C42501 extends p150gi.c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C42501(Continuation<? super C42501> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePurchaseTask.this.recoverPurchaseTokenAndAcknowledgePurchase(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {582}, m = "requireBillingIsConnected")
    public static final class C42511 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C42511(Continuation<? super C42511> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePurchaseTask.this.requireBillingIsConnected(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {383, 387}, m = "showInAppMessages")
    public static final class C42521 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C42521(Continuation<? super C42521> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePurchaseTask.this.showInAppMessages(null, null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask(AMSKit amsKit, Context appContext) {
        this(amsKit, appContext, new com.android.billingclient.api.a.C0456a(appContext));
        l.g(amsKit, "amsKit");
        l.g(appContext, "appContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void billingClient$lambda$0(GooglePurchaseTask googlePurchaseTask, d billingResult, List list) {
        l.g(billingResult, "billingResult");
        googlePurchaseTask.purchaseResults.e(new Pair<>(billingResult, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit purchase_DFOHRDs$lambda$11(AuthContext authContext, FinanceRequestHandlerAdaptor financeRequestHandlerAdaptor, GooglePurchaseTask googlePurchaseTask, ExecuteHTTPRequestTask.OptionsBuilder runPurchase) throws Exception {
        l.g(runPurchase, "$this$runPurchase");
        if (authContext == null) {
            runPurchase.withHandler$AMSKit_fullRelease(financeRequestHandlerAdaptor);
        } else {
            FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext = AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(googlePurchaseTask.amsKit.getSessionOrThrow(), financeRequestHandlerAdaptor, authContext.getInternal());
            try {
                l.d(financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
                runPurchase.withHandler$AMSKit_fullRelease(financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
                Unit unit = Unit.f62964a;
                financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext, th2);
                    throw th3;
                }
            }
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit purchase_DFOHRDs$lambda$9(FinanceRequestHandler financeRequestHandler, GooglePurchaseTask googlePurchaseTask, AuthContext authContext, ExecuteHTTPRequestTask.OptionsBuilder runPurchase) {
        l.g(runPurchase, "$this$runPurchase");
        if (financeRequestHandler == null) {
            return Unit.f62964a;
        }
        FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrap = IHandlerAdaptorKt.wrap(financeRequestHandler, googlePurchaseTask.amsKit, runPurchase.getHandlerCoroutineScope());
        try {
            if (authContext == null) {
                runPurchase.withHandler$AMSKit_fullRelease(financeRequestHandlerAdaptorWrap);
            } else {
                IHandlerAdaptor iHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext = AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(googlePurchaseTask.amsKit.getSessionOrThrow(), financeRequestHandlerAdaptorWrap, authContext.getInternal());
                try {
                    l.d(iHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
                    runPurchase.withHandler$AMSKit_fullRelease(iHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
                    Unit unit = Unit.f62964a;
                    iHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        b0.b(iHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext, th2);
                        throw th3;
                    }
                }
            }
            Unit unit2 = Unit.f62964a;
            b0.b(financeRequestHandlerAdaptorWrap, null);
            return unit2;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                b0.b(financeRequestHandlerAdaptorWrap, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recoverPurchaseTokenAndAcknowledgePurchase$lambda$30$lambda$26(FinanceRequestHandler financeRequestHandler, GooglePurchaseTask googlePurchaseTask, ExecuteHTTPRequestTask.OptionsBuilder perform) {
        l.g(perform, "$this$perform");
        if (financeRequestHandler != null) {
            perform.withHandler(googlePurchaseTask.amsKit, financeRequestHandler);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requireBillingIsConnected(Continuation<? super Unit> continuation) throws Throwable {
        C42511 c42511;
        if (continuation instanceof C42511) {
            c42511 = (C42511) continuation;
            int i10 = c42511.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42511.label = i10 - Integer.MIN_VALUE;
            } else {
                c42511 = new C42511(continuation);
            }
        } else {
            c42511 = new C42511(continuation);
        }
        Object objR = c42511.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42511.label;
        if (i11 == 0) {
            r.b(objR);
            if (((com.android.billingclient.api.b) this.billingClient).J()) {
                return Unit.f62964a;
            }
            c42511.label = 1;
            final C1709l c1709l = new C1709l(1, W.c(c42511));
            c1709l.s();
            this.billingClient.f(new InterfaceC6260d() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$requireBillingIsConnected$responseCode$1$1
                @Override // p377s6.InterfaceC6260d
                public void onBillingServiceDisconnected() {
                    if (c1709l.isActive()) {
                        c1709l.resumeWith(-1);
                    }
                }

                @Override // p377s6.InterfaceC6260d
                public void onBillingSetupFinished(d result) {
                    l.g(result, "result");
                    if (c1709l.isActive()) {
                        c1709l.resumeWith(Integer.valueOf(result.f37672a));
                    }
                }
            });
            objR = c1709l.r();
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objR);
        }
        int iIntValue = ((Number) objR).intValue();
        if (iIntValue == 0) {
            return Unit.f62964a;
        }
        throw new GooglePurchaseError(("Failed to connect to billing service, status = " + iIntValue).toString(), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0368 A[Catch: all -> 0x003e, AMSException -> 0x0041, TryCatch #10 {AMSException -> 0x0041, all -> 0x003e, blocks: (B:13:0x0039, B:97:0x0350, B:99:0x0363, B:101:0x0368, B:102:0x0381, B:79:0x02c7, B:73:0x0282, B:75:0x0290, B:105:0x0388, B:106:0x03a1), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0382 A[Catch: all -> 0x0331, AMSException -> 0x0334, TRY_ENTER, TryCatch #12 {AMSException -> 0x0334, all -> 0x0331, blocks: (B:20:0x0054, B:84:0x0324, B:86:0x032a, B:91:0x0337, B:93:0x033b, B:103:0x0382, B:104:0x0387, B:37:0x00f3), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0388 A[Catch: all -> 0x003e, AMSException -> 0x0041, TRY_ENTER, TryCatch #10 {AMSException -> 0x0041, all -> 0x003e, blocks: (B:13:0x0039, B:97:0x0350, B:99:0x0363, B:101:0x0368, B:102:0x0381, B:79:0x02c7, B:73:0x0282, B:75:0x0290, B:105:0x0388, B:106:0x03a1), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x027b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0290 A[Catch: all -> 0x003e, AMSException -> 0x0041, TryCatch #10 {AMSException -> 0x0041, all -> 0x003e, blocks: (B:13:0x0039, B:97:0x0350, B:99:0x0363, B:101:0x0368, B:102:0x0381, B:79:0x02c7, B:73:0x0282, B:75:0x0290, B:105:0x0388, B:106:0x03a1), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0320  */
    /* JADX WARN: Code duplicated, block: B:86:0x032a A[Catch: all -> 0x0331, AMSException -> 0x0334, TryCatch #12 {AMSException -> 0x0334, all -> 0x0331, blocks: (B:20:0x0054, B:84:0x0324, B:86:0x032a, B:91:0x0337, B:93:0x033b, B:103:0x0382, B:104:0x0387, B:37:0x00f3), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0337 A[Catch: all -> 0x0331, AMSException -> 0x0334, TryCatch #12 {AMSException -> 0x0334, all -> 0x0331, blocks: (B:20:0x0054, B:84:0x0324, B:86:0x032a, B:91:0x0337, B:93:0x033b, B:103:0x0382, B:104:0x0387, B:37:0x00f3), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x033b A[Catch: all -> 0x0331, AMSException -> 0x0334, TRY_LEAVE, TryCatch #12 {AMSException -> 0x0334, all -> 0x0331, blocks: (B:20:0x0054, B:84:0x0324, B:86:0x032a, B:91:0x0337, B:93:0x033b, B:103:0x0382, B:104:0x0387, B:37:0x00f3), top: B:112:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x034e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0363 A[Catch: all -> 0x003e, AMSException -> 0x0041, TryCatch #10 {AMSException -> 0x0041, all -> 0x003e, blocks: (B:13:0x0039, B:97:0x0350, B:99:0x0363, B:101:0x0368, B:102:0x0381, B:79:0x02c7, B:73:0x0282, B:75:0x0290, B:105:0x0388, B:106:0x03a1), top: B:112:0x0022 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00fd: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:254), block:B:39:0x00fd */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0100: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:257), block:B:40:0x0100 */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask] */
    /* JADX WARN: Type inference failed for: r28v3, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r28v4, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28, types: [com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: runPurchase-nV0Vn4s, reason: not valid java name */
    public final Object m315runPurchasenV0Vn4s(Activity activity, Bag bag, MediaAccount mediaAccount, String str, String str2, int i10, p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar, Continuation<? super Expected<MediaAccount>> continuation) {
        ?? googlePurchaseTask$runPurchase$1;
        Object obj;
        ?? r10;
        Object obj2;
        ?? r11;
        Expected.Companion companion;
        String str3;
        String str4;
        p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar2;
        Activity activity2;
        Bag bag2;
        int i11;
        MediaAccount mediaAccount2;
        Expected.Companion companion2;
        String str5;
        Expected.Companion companion3;
        p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar3;
        String str6;
        Bag bag3;
        MediaAccount mediaAccount3;
        String strM322constructorimpl;
        Object objM317getProductDetails7I980sI;
        String str7;
        Activity activity3;
        Bag bag4;
        com.android.billingclient.api.e eVar;
        com.android.billingclient.api.e.d dVarComponent1;
        com.android.billingclient.api.e.b bVarComponent2;
        String str8;
        p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar4;
        Bag bag5;
        Object objPerform;
        ?? r12;
        Bag bag6;
        p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar5;
        String str9;
        com.android.billingclient.api.e eVar2;
        Expected.Companion companion4;
        com.android.billingclient.api.e.d dVar;
        MediaAccount account;
        ?? r13;
        Object objE;
        com.android.billingclient.api.e.b bVar;
        ?? r14;
        String strM341unboximpl;
        Object objPerform2;
        MediaAccount account2;
        ?? r15;
        Expected.Companion companion5;
        Object obj3;
        Expected.Companion companion6;
        String str10;
        ?? r16;
        Expected expected;
        Expected expected2;
        if (continuation instanceof GooglePurchaseTask$runPurchase$1) {
            GooglePurchaseTask$runPurchase$1 googlePurchaseTask$runPurchase$2 = (GooglePurchaseTask$runPurchase$1) continuation;
            int i12 = googlePurchaseTask$runPurchase$2.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                googlePurchaseTask$runPurchase$2.label = i12 - Integer.MIN_VALUE;
                googlePurchaseTask$runPurchase$1 = googlePurchaseTask$runPurchase$2;
            } else {
                googlePurchaseTask$runPurchase$1 = new GooglePurchaseTask$runPurchase$1(this, continuation);
            }
        } else {
            googlePurchaseTask$runPurchase$1 = new GooglePurchaseTask$runPurchase$1(this, continuation);
        }
        Object userConfig = googlePurchaseTask$runPurchase$1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                    switch (googlePurchaseTask$runPurchase$1.label) {
                        case 0:
                            r.b(userConfig);
                            companion = Expected.INSTANCE;
                            googlePurchaseTask$runPurchase$1.L$0 = activity;
                            googlePurchaseTask$runPurchase$1.L$1 = bag;
                            googlePurchaseTask$runPurchase$1.L$2 = mediaAccount;
                            str3 = str;
                            googlePurchaseTask$runPurchase$1.L$3 = str3;
                            str4 = str2;
                            googlePurchaseTask$runPurchase$1.L$4 = str4;
                            lVar2 = lVar;
                            googlePurchaseTask$runPurchase$1.L$5 = lVar2;
                            googlePurchaseTask$runPurchase$1.L$6 = companion;
                            googlePurchaseTask$runPurchase$1.L$7 = companion;
                            googlePurchaseTask$runPurchase$1.I$0 = i10;
                            googlePurchaseTask$runPurchase$1.label = 1;
                            if (requireBillingIsConnected(googlePurchaseTask$runPurchase$1) != aVar) {
                                activity2 = activity;
                                bag2 = bag;
                                i11 = i10;
                                mediaAccount2 = mediaAccount;
                                companion2 = companion;
                                googlePurchaseTask$runPurchase$1.L$0 = activity2;
                                googlePurchaseTask$runPurchase$1.L$1 = bag2;
                                googlePurchaseTask$runPurchase$1.L$2 = mediaAccount2;
                                googlePurchaseTask$runPurchase$1.L$3 = str3;
                                googlePurchaseTask$runPurchase$1.L$4 = str4;
                                googlePurchaseTask$runPurchase$1.L$5 = lVar2;
                                googlePurchaseTask$runPurchase$1.L$6 = companion;
                                googlePurchaseTask$runPurchase$1.L$7 = companion2;
                                googlePurchaseTask$runPurchase$1.I$0 = i11;
                                googlePurchaseTask$runPurchase$1.label = 2;
                                userConfig = getUserConfig(googlePurchaseTask$runPurchase$1);
                                if (userConfig != aVar) {
                                    MediaAccount mediaAccount4 = mediaAccount2;
                                    str5 = str3;
                                    companion3 = companion;
                                    lVar3 = lVar2;
                                    str6 = str4;
                                    bag3 = bag2;
                                    mediaAccount3 = mediaAccount4;
                                    String str11 = ((C6261e) userConfig).f75284a;
                                    l.f(str11, "getCountryCode(...)");
                                    strM322constructorimpl = Marketplace.m322constructorimpl(str11);
                                    googlePurchaseTask$runPurchase$1.L$0 = activity2;
                                    googlePurchaseTask$runPurchase$1.L$1 = bag3;
                                    googlePurchaseTask$runPurchase$1.L$2 = mediaAccount3;
                                    googlePurchaseTask$runPurchase$1.L$3 = str5;
                                    googlePurchaseTask$runPurchase$1.L$4 = str6;
                                    googlePurchaseTask$runPurchase$1.L$5 = lVar3;
                                    googlePurchaseTask$runPurchase$1.L$6 = companion3;
                                    googlePurchaseTask$runPurchase$1.L$7 = strM322constructorimpl;
                                    googlePurchaseTask$runPurchase$1.L$8 = companion2;
                                    googlePurchaseTask$runPurchase$1.I$0 = i11;
                                    googlePurchaseTask$runPurchase$1.label = 3;
                                    objM317getProductDetails7I980sI = m317getProductDetails7I980sI(str5, googlePurchaseTask$runPurchase$1);
                                    if (objM317getProductDetails7I980sI != aVar) {
                                        Bag bag7 = bag3;
                                        str7 = strM322constructorimpl;
                                        userConfig = objM317getProductDetails7I980sI;
                                        activity3 = activity2;
                                        bag4 = bag7;
                                        eVar = (com.android.billingclient.api.e) ((Expected) userConfig).getOrThrow();
                                        Pair<com.android.billingclient.api.e.d, com.android.billingclient.api.e.b> orThrow = GooglePurchaseTaskKt.m320getOfferByTagRCouACE(eVar, str6).getOrThrow();
                                        dVarComponent1 = orThrow.component1();
                                        bVarComponent2 = orThrow.component2();
                                        ?? r17 = VerifyEligibilityTask.INSTANCE;
                                        int i13 = i11;
                                        AMSKit aMSKit = this.amsKit;
                                        Context context = this.appContext;
                                        String str12 = bVarComponent2.f37696a;
                                        l.f(str12, "getFormattedPrice(...)");
                                        str8 = str7;
                                        String str13 = str5;
                                        VerifyEligibilityTask.Options options = new VerifyEligibilityTask.Options(str13, i13, str6, str12, str8, null);
                                        googlePurchaseTask$runPurchase$1.L$0 = activity3;
                                        googlePurchaseTask$runPurchase$1.L$1 = bag4;
                                        googlePurchaseTask$runPurchase$1.L$2 = str5;
                                        googlePurchaseTask$runPurchase$1.L$3 = lVar3;
                                        googlePurchaseTask$runPurchase$1.L$4 = companion3;
                                        googlePurchaseTask$runPurchase$1.L$5 = eVar;
                                        googlePurchaseTask$runPurchase$1.L$6 = str8;
                                        googlePurchaseTask$runPurchase$1.L$7 = dVarComponent1;
                                        googlePurchaseTask$runPurchase$1.L$8 = bVarComponent2;
                                        googlePurchaseTask$runPurchase$1.L$9 = companion2;
                                        googlePurchaseTask$runPurchase$1.label = 4;
                                        ?? r28 = googlePurchaseTask$runPurchase$1;
                                        lVar4 = lVar3;
                                        bag5 = bag4;
                                        objPerform = r17.perform(aMSKit, bag5, mediaAccount3, context, options, lVar4, r28);
                                        r12 = r28;
                                        if (objPerform != aVar) {
                                            bag6 = bag5;
                                            lVar5 = lVar4;
                                            str9 = str8;
                                            eVar2 = eVar;
                                            userConfig = objPerform;
                                            companion4 = companion3;
                                            dVar = dVarComponent1;
                                            account = ((ExecuteHTTPRequestTask.Result) ((Expected) userConfig).getOrThrow()).getAccount();
                                            if (account == null) {
                                                throw new GooglePurchaseError("VerifyEligibilityTask result missing account", null, null, 6, null);
                                            }
                                            GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$1 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(eVar2, dVar, this, activity3, null);
                                            r13 = this;
                                            r12.L$0 = bag6;
                                            r12.L$1 = str5;
                                            r12.L$2 = lVar5;
                                            r12.L$3 = companion4;
                                            r12.L$4 = str9;
                                            r12.L$5 = bVarComponent2;
                                            r12.L$6 = account;
                                            r12.L$7 = companion2;
                                            r12.L$8 = null;
                                            r12.L$9 = null;
                                            r12.label = 5;
                                            objE = H.e(googlePurchaseTask$runPurchase$2$purchaseToken$1, r12);
                                            if (objE != aVar) {
                                                bVar = bVarComponent2;
                                                r14 = r12;
                                                strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                                                PurchaseToken.m340toStringimpl(strM341unboximpl);
                                                ?? r18 = UpdateTokenTask.INSTANCE;
                                                Context context2 = r13.appContext;
                                                AMSKit aMSKit2 = r13.amsKit;
                                                String str14 = str5;
                                                UpdateTokenTask.Options options2 = new UpdateTokenTask.Options(str14, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                                                r14.L$0 = companion4;
                                                r14.L$1 = account;
                                                r14.L$2 = strM341unboximpl;
                                                r14.L$3 = companion2;
                                                r14.L$4 = null;
                                                r14.L$5 = null;
                                                r14.L$6 = null;
                                                r14.L$7 = null;
                                                r14.label = 6;
                                                MediaAccount mediaAccount5 = account;
                                                ?? r29 = r14;
                                                objPerform2 = r18.perform(context2, aMSKit2, bag6, mediaAccount5, options2, lVar5, r29);
                                                account2 = mediaAccount5;
                                                r15 = r29;
                                                if (objPerform2 != aVar) {
                                                    companion5 = companion4;
                                                    obj3 = objPerform2;
                                                    companion6 = companion2;
                                                    str10 = strM341unboximpl;
                                                    r16 = r13;
                                                    expected = (Expected) obj3;
                                                    if (!(expected instanceof Expected.Failure)) {
                                                        ((Expected.Failure) expected).getException();
                                                    } else {
                                                        if (!(expected instanceof Expected.Success)) {
                                                            throw new n();
                                                        }
                                                        r15.L$0 = companion5;
                                                        r15.L$1 = expected;
                                                        r15.L$2 = companion6;
                                                        r15.L$3 = null;
                                                        r15.label = 7;
                                                        userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                                        if (userConfig != aVar) {
                                                            expected2 = expected;
                                                            ((Expected) userConfig).getOrThrow();
                                                            account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                                        }
                                                    }
                                                    if (account2 != null) {
                                                        return companion6.success(account2);
                                                    }
                                                    throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return aVar;
                        case 1:
                            i11 = googlePurchaseTask$runPurchase$1.I$0;
                            companion2 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$7;
                            companion3 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$6;
                            p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar6 = (p308oi.l) googlePurchaseTask$runPurchase$1.L$5;
                            String str15 = (String) googlePurchaseTask$runPurchase$1.L$4;
                            String str16 = (String) googlePurchaseTask$runPurchase$1.L$3;
                            mediaAccount2 = (MediaAccount) googlePurchaseTask$runPurchase$1.L$2;
                            bag2 = (Bag) googlePurchaseTask$runPurchase$1.L$1;
                            activity2 = (Activity) googlePurchaseTask$runPurchase$1.L$0;
                            try {
                                r.b(userConfig);
                                companion = companion3;
                                str3 = str16;
                                lVar2 = lVar6;
                                str4 = str15;
                                googlePurchaseTask$runPurchase$1.L$0 = activity2;
                                googlePurchaseTask$runPurchase$1.L$1 = bag2;
                                googlePurchaseTask$runPurchase$1.L$2 = mediaAccount2;
                                googlePurchaseTask$runPurchase$1.L$3 = str3;
                                googlePurchaseTask$runPurchase$1.L$4 = str4;
                                googlePurchaseTask$runPurchase$1.L$5 = lVar2;
                                googlePurchaseTask$runPurchase$1.L$6 = companion;
                                googlePurchaseTask$runPurchase$1.L$7 = companion2;
                                googlePurchaseTask$runPurchase$1.I$0 = i11;
                                googlePurchaseTask$runPurchase$1.label = 2;
                                userConfig = getUserConfig(googlePurchaseTask$runPurchase$1);
                                if (userConfig != aVar) {
                                    MediaAccount mediaAccount6 = mediaAccount2;
                                    str5 = str3;
                                    companion3 = companion;
                                    lVar3 = lVar2;
                                    str6 = str4;
                                    bag3 = bag2;
                                    mediaAccount3 = mediaAccount6;
                                    String str17 = ((C6261e) userConfig).f75284a;
                                    l.f(str17, "getCountryCode(...)");
                                    strM322constructorimpl = Marketplace.m322constructorimpl(str17);
                                    googlePurchaseTask$runPurchase$1.L$0 = activity2;
                                    googlePurchaseTask$runPurchase$1.L$1 = bag3;
                                    googlePurchaseTask$runPurchase$1.L$2 = mediaAccount3;
                                    googlePurchaseTask$runPurchase$1.L$3 = str5;
                                    googlePurchaseTask$runPurchase$1.L$4 = str6;
                                    googlePurchaseTask$runPurchase$1.L$5 = lVar3;
                                    googlePurchaseTask$runPurchase$1.L$6 = companion3;
                                    googlePurchaseTask$runPurchase$1.L$7 = strM322constructorimpl;
                                    googlePurchaseTask$runPurchase$1.L$8 = companion2;
                                    googlePurchaseTask$runPurchase$1.I$0 = i11;
                                    googlePurchaseTask$runPurchase$1.label = 3;
                                    objM317getProductDetails7I980sI = m317getProductDetails7I980sI(str5, googlePurchaseTask$runPurchase$1);
                                    if (objM317getProductDetails7I980sI != aVar) {
                                        Bag bag8 = bag3;
                                        str7 = strM322constructorimpl;
                                        userConfig = objM317getProductDetails7I980sI;
                                        activity3 = activity2;
                                        bag4 = bag8;
                                        eVar = (com.android.billingclient.api.e) ((Expected) userConfig).getOrThrow();
                                        Pair<com.android.billingclient.api.e.d, com.android.billingclient.api.e.b> orThrow2 = GooglePurchaseTaskKt.m320getOfferByTagRCouACE(eVar, str6).getOrThrow();
                                        dVarComponent1 = orThrow2.component1();
                                        bVarComponent2 = orThrow2.component2();
                                        ?? r19 = VerifyEligibilityTask.INSTANCE;
                                        int i14 = i11;
                                        AMSKit aMSKit3 = this.amsKit;
                                        Context context3 = this.appContext;
                                        String str18 = bVarComponent2.f37696a;
                                        l.f(str18, "getFormattedPrice(...)");
                                        str8 = str7;
                                        String str19 = str5;
                                        VerifyEligibilityTask.Options options3 = new VerifyEligibilityTask.Options(str19, i14, str6, str18, str8, null);
                                        googlePurchaseTask$runPurchase$1.L$0 = activity3;
                                        googlePurchaseTask$runPurchase$1.L$1 = bag4;
                                        googlePurchaseTask$runPurchase$1.L$2 = str5;
                                        googlePurchaseTask$runPurchase$1.L$3 = lVar3;
                                        googlePurchaseTask$runPurchase$1.L$4 = companion3;
                                        googlePurchaseTask$runPurchase$1.L$5 = eVar;
                                        googlePurchaseTask$runPurchase$1.L$6 = str8;
                                        googlePurchaseTask$runPurchase$1.L$7 = dVarComponent1;
                                        googlePurchaseTask$runPurchase$1.L$8 = bVarComponent2;
                                        googlePurchaseTask$runPurchase$1.L$9 = companion2;
                                        googlePurchaseTask$runPurchase$1.label = 4;
                                        ?? r210 = googlePurchaseTask$runPurchase$1;
                                        lVar4 = lVar3;
                                        bag5 = bag4;
                                        objPerform = r19.perform(aMSKit3, bag5, mediaAccount3, context3, options3, lVar4, r210);
                                        r12 = r210;
                                        if (objPerform != aVar) {
                                            bag6 = bag5;
                                            lVar5 = lVar4;
                                            str9 = str8;
                                            eVar2 = eVar;
                                            userConfig = objPerform;
                                            companion4 = companion3;
                                            dVar = dVarComponent1;
                                            account = ((ExecuteHTTPRequestTask.Result) ((Expected) userConfig).getOrThrow()).getAccount();
                                            if (account == null) {
                                                throw new GooglePurchaseError("VerifyEligibilityTask result missing account", null, null, 6, null);
                                            }
                                            GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$2 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(eVar2, dVar, this, activity3, null);
                                            r13 = this;
                                            r12.L$0 = bag6;
                                            r12.L$1 = str5;
                                            r12.L$2 = lVar5;
                                            r12.L$3 = companion4;
                                            r12.L$4 = str9;
                                            r12.L$5 = bVarComponent2;
                                            r12.L$6 = account;
                                            r12.L$7 = companion2;
                                            r12.L$8 = null;
                                            r12.L$9 = null;
                                            r12.label = 5;
                                            objE = H.e(googlePurchaseTask$runPurchase$2$purchaseToken$2, r12);
                                            if (objE != aVar) {
                                                bVar = bVarComponent2;
                                                r14 = r12;
                                                strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                                                PurchaseToken.m340toStringimpl(strM341unboximpl);
                                                ?? r110 = UpdateTokenTask.INSTANCE;
                                                Context context4 = r13.appContext;
                                                AMSKit aMSKit4 = r13.amsKit;
                                                String str110 = str5;
                                                UpdateTokenTask.Options options4 = new UpdateTokenTask.Options(str110, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                                                r14.L$0 = companion4;
                                                r14.L$1 = account;
                                                r14.L$2 = strM341unboximpl;
                                                r14.L$3 = companion2;
                                                r14.L$4 = null;
                                                r14.L$5 = null;
                                                r14.L$6 = null;
                                                r14.L$7 = null;
                                                r14.label = 6;
                                                MediaAccount mediaAccount7 = account;
                                                ?? r211 = r14;
                                                objPerform2 = r110.perform(context4, aMSKit4, bag6, mediaAccount7, options4, lVar5, r211);
                                                account2 = mediaAccount7;
                                                r15 = r211;
                                                if (objPerform2 != aVar) {
                                                    companion5 = companion4;
                                                    obj3 = objPerform2;
                                                    companion6 = companion2;
                                                    str10 = strM341unboximpl;
                                                    r16 = r13;
                                                    expected = (Expected) obj3;
                                                    if (!(expected instanceof Expected.Failure)) {
                                                        ((Expected.Failure) expected).getException();
                                                    } else {
                                                        if (!(expected instanceof Expected.Success)) {
                                                            throw new n();
                                                        }
                                                        r15.L$0 = companion5;
                                                        r15.L$1 = expected;
                                                        r15.L$2 = companion6;
                                                        r15.L$3 = null;
                                                        r15.label = 7;
                                                        userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                                        if (userConfig != aVar) {
                                                            expected2 = expected;
                                                            ((Expected) userConfig).getOrThrow();
                                                            account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                                        }
                                                    }
                                                    if (account2 != null) {
                                                        return companion6.success(account2);
                                                    }
                                                    throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                                                }
                                            }
                                        }
                                    }
                                }
                                return aVar;
                            } catch (AMSException e10) {
                                e = e10;
                                googlePurchaseTask$runPurchase$1 = companion3;
                                r11 = googlePurchaseTask$runPurchase$1;
                                return r11.failure(e);
                            } catch (Throwable th2) {
                                th = th2;
                                googlePurchaseTask$runPurchase$1 = companion3;
                                r10 = googlePurchaseTask$runPurchase$1;
                                return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                            }
                        case 2:
                            i11 = googlePurchaseTask$runPurchase$1.I$0;
                            companion2 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$7;
                            companion3 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$6;
                            p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar7 = (p308oi.l) googlePurchaseTask$runPurchase$1.L$5;
                            String str20 = (String) googlePurchaseTask$runPurchase$1.L$4;
                            String str21 = (String) googlePurchaseTask$runPurchase$1.L$3;
                            MediaAccount mediaAccount8 = (MediaAccount) googlePurchaseTask$runPurchase$1.L$2;
                            Bag bag9 = (Bag) googlePurchaseTask$runPurchase$1.L$1;
                            activity2 = (Activity) googlePurchaseTask$runPurchase$1.L$0;
                            try {
                                r.b(userConfig);
                                lVar3 = lVar7;
                                bag3 = bag9;
                                mediaAccount3 = mediaAccount8;
                                str5 = str21;
                                str6 = str20;
                                String str111 = ((C6261e) userConfig).f75284a;
                                l.f(str111, "getCountryCode(...)");
                                strM322constructorimpl = Marketplace.m322constructorimpl(str111);
                                googlePurchaseTask$runPurchase$1.L$0 = activity2;
                                googlePurchaseTask$runPurchase$1.L$1 = bag3;
                                googlePurchaseTask$runPurchase$1.L$2 = mediaAccount3;
                                googlePurchaseTask$runPurchase$1.L$3 = str5;
                                googlePurchaseTask$runPurchase$1.L$4 = str6;
                                googlePurchaseTask$runPurchase$1.L$5 = lVar3;
                                googlePurchaseTask$runPurchase$1.L$6 = companion3;
                                googlePurchaseTask$runPurchase$1.L$7 = strM322constructorimpl;
                                googlePurchaseTask$runPurchase$1.L$8 = companion2;
                                googlePurchaseTask$runPurchase$1.I$0 = i11;
                                googlePurchaseTask$runPurchase$1.label = 3;
                                objM317getProductDetails7I980sI = m317getProductDetails7I980sI(str5, googlePurchaseTask$runPurchase$1);
                                if (objM317getProductDetails7I980sI != aVar) {
                                    Bag bag10 = bag3;
                                    str7 = strM322constructorimpl;
                                    userConfig = objM317getProductDetails7I980sI;
                                    activity3 = activity2;
                                    bag4 = bag10;
                                    eVar = (com.android.billingclient.api.e) ((Expected) userConfig).getOrThrow();
                                    Pair<com.android.billingclient.api.e.d, com.android.billingclient.api.e.b> orThrow3 = GooglePurchaseTaskKt.m320getOfferByTagRCouACE(eVar, str6).getOrThrow();
                                    dVarComponent1 = orThrow3.component1();
                                    bVarComponent2 = orThrow3.component2();
                                    ?? r111 = VerifyEligibilityTask.INSTANCE;
                                    int i15 = i11;
                                    AMSKit aMSKit5 = this.amsKit;
                                    Context context5 = this.appContext;
                                    String str112 = bVarComponent2.f37696a;
                                    l.f(str112, "getFormattedPrice(...)");
                                    str8 = str7;
                                    String str113 = str5;
                                    VerifyEligibilityTask.Options options5 = new VerifyEligibilityTask.Options(str113, i15, str6, str112, str8, null);
                                    googlePurchaseTask$runPurchase$1.L$0 = activity3;
                                    googlePurchaseTask$runPurchase$1.L$1 = bag4;
                                    googlePurchaseTask$runPurchase$1.L$2 = str5;
                                    googlePurchaseTask$runPurchase$1.L$3 = lVar3;
                                    googlePurchaseTask$runPurchase$1.L$4 = companion3;
                                    googlePurchaseTask$runPurchase$1.L$5 = eVar;
                                    googlePurchaseTask$runPurchase$1.L$6 = str8;
                                    googlePurchaseTask$runPurchase$1.L$7 = dVarComponent1;
                                    googlePurchaseTask$runPurchase$1.L$8 = bVarComponent2;
                                    googlePurchaseTask$runPurchase$1.L$9 = companion2;
                                    googlePurchaseTask$runPurchase$1.label = 4;
                                    ?? r212 = googlePurchaseTask$runPurchase$1;
                                    lVar4 = lVar3;
                                    bag5 = bag4;
                                    objPerform = r111.perform(aMSKit5, bag5, mediaAccount3, context5, options5, lVar4, r212);
                                    r12 = r212;
                                    if (objPerform != aVar) {
                                        bag6 = bag5;
                                        lVar5 = lVar4;
                                        str9 = str8;
                                        eVar2 = eVar;
                                        userConfig = objPerform;
                                        companion4 = companion3;
                                        dVar = dVarComponent1;
                                        account = ((ExecuteHTTPRequestTask.Result) ((Expected) userConfig).getOrThrow()).getAccount();
                                        if (account == null) {
                                            throw new GooglePurchaseError("VerifyEligibilityTask result missing account", null, null, 6, null);
                                        }
                                        GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$3 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(eVar2, dVar, this, activity3, null);
                                        r13 = this;
                                        r12.L$0 = bag6;
                                        r12.L$1 = str5;
                                        r12.L$2 = lVar5;
                                        r12.L$3 = companion4;
                                        r12.L$4 = str9;
                                        r12.L$5 = bVarComponent2;
                                        r12.L$6 = account;
                                        r12.L$7 = companion2;
                                        r12.L$8 = null;
                                        r12.L$9 = null;
                                        r12.label = 5;
                                        objE = H.e(googlePurchaseTask$runPurchase$2$purchaseToken$3, r12);
                                        if (objE != aVar) {
                                            bVar = bVarComponent2;
                                            r14 = r12;
                                            strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                                            PurchaseToken.m340toStringimpl(strM341unboximpl);
                                            ?? r112 = UpdateTokenTask.INSTANCE;
                                            Context context6 = r13.appContext;
                                            AMSKit aMSKit6 = r13.amsKit;
                                            String str114 = str5;
                                            UpdateTokenTask.Options options6 = new UpdateTokenTask.Options(str114, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                                            r14.L$0 = companion4;
                                            r14.L$1 = account;
                                            r14.L$2 = strM341unboximpl;
                                            r14.L$3 = companion2;
                                            r14.L$4 = null;
                                            r14.L$5 = null;
                                            r14.L$6 = null;
                                            r14.L$7 = null;
                                            r14.label = 6;
                                            MediaAccount mediaAccount9 = account;
                                            ?? r213 = r14;
                                            objPerform2 = r112.perform(context6, aMSKit6, bag6, mediaAccount9, options6, lVar5, r213);
                                            account2 = mediaAccount9;
                                            r15 = r213;
                                            if (objPerform2 != aVar) {
                                                companion5 = companion4;
                                                obj3 = objPerform2;
                                                companion6 = companion2;
                                                str10 = strM341unboximpl;
                                                r16 = r13;
                                                expected = (Expected) obj3;
                                                if (!(expected instanceof Expected.Failure)) {
                                                    ((Expected.Failure) expected).getException();
                                                } else {
                                                    if (!(expected instanceof Expected.Success)) {
                                                        throw new n();
                                                    }
                                                    r15.L$0 = companion5;
                                                    r15.L$1 = expected;
                                                    r15.L$2 = companion6;
                                                    r15.L$3 = null;
                                                    r15.label = 7;
                                                    userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                                    if (userConfig != aVar) {
                                                        expected2 = expected;
                                                        ((Expected) userConfig).getOrThrow();
                                                        account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                                    }
                                                }
                                                if (account2 != null) {
                                                    return companion6.success(account2);
                                                }
                                                throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                                            }
                                        }
                                    }
                                }
                                return aVar;
                            } catch (AMSException e11) {
                                e = e11;
                                r11 = companion3;
                                return r11.failure(e);
                            } catch (Throwable th3) {
                                th = th3;
                                r10 = companion3;
                                return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                            }
                        case 3:
                            i11 = googlePurchaseTask$runPurchase$1.I$0;
                            companion2 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$8;
                            String str22 = (String) googlePurchaseTask$runPurchase$1.L$7;
                            Expected.Companion companion7 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$6;
                            lVar3 = (p308oi.l) googlePurchaseTask$runPurchase$1.L$5;
                            str6 = (String) googlePurchaseTask$runPurchase$1.L$4;
                            str5 = (String) googlePurchaseTask$runPurchase$1.L$3;
                            mediaAccount3 = (MediaAccount) googlePurchaseTask$runPurchase$1.L$2;
                            bag4 = (Bag) googlePurchaseTask$runPurchase$1.L$1;
                            activity3 = (Activity) googlePurchaseTask$runPurchase$1.L$0;
                            r.b(userConfig);
                            str7 = str22;
                            companion3 = companion7;
                            eVar = (com.android.billingclient.api.e) ((Expected) userConfig).getOrThrow();
                            Pair<com.android.billingclient.api.e.d, com.android.billingclient.api.e.b> orThrow4 = GooglePurchaseTaskKt.m320getOfferByTagRCouACE(eVar, str6).getOrThrow();
                            dVarComponent1 = orThrow4.component1();
                            bVarComponent2 = orThrow4.component2();
                            ?? r113 = VerifyEligibilityTask.INSTANCE;
                            int i16 = i11;
                            AMSKit aMSKit7 = this.amsKit;
                            Context context7 = this.appContext;
                            String str115 = bVarComponent2.f37696a;
                            l.f(str115, "getFormattedPrice(...)");
                            str8 = str7;
                            String str116 = str5;
                            VerifyEligibilityTask.Options options7 = new VerifyEligibilityTask.Options(str116, i16, str6, str115, str8, null);
                            googlePurchaseTask$runPurchase$1.L$0 = activity3;
                            googlePurchaseTask$runPurchase$1.L$1 = bag4;
                            googlePurchaseTask$runPurchase$1.L$2 = str5;
                            googlePurchaseTask$runPurchase$1.L$3 = lVar3;
                            googlePurchaseTask$runPurchase$1.L$4 = companion3;
                            googlePurchaseTask$runPurchase$1.L$5 = eVar;
                            googlePurchaseTask$runPurchase$1.L$6 = str8;
                            googlePurchaseTask$runPurchase$1.L$7 = dVarComponent1;
                            googlePurchaseTask$runPurchase$1.L$8 = bVarComponent2;
                            googlePurchaseTask$runPurchase$1.L$9 = companion2;
                            googlePurchaseTask$runPurchase$1.label = 4;
                            ?? r214 = googlePurchaseTask$runPurchase$1;
                            lVar4 = lVar3;
                            bag5 = bag4;
                            objPerform = r113.perform(aMSKit7, bag5, mediaAccount3, context7, options7, lVar4, r214);
                            r12 = r214;
                            if (objPerform != aVar) {
                                bag6 = bag5;
                                lVar5 = lVar4;
                                str9 = str8;
                                eVar2 = eVar;
                                userConfig = objPerform;
                                companion4 = companion3;
                                dVar = dVarComponent1;
                                account = ((ExecuteHTTPRequestTask.Result) ((Expected) userConfig).getOrThrow()).getAccount();
                                if (account == null) {
                                    throw new GooglePurchaseError("VerifyEligibilityTask result missing account", null, null, 6, null);
                                }
                                GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$4 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(eVar2, dVar, this, activity3, null);
                                r13 = this;
                                r12.L$0 = bag6;
                                r12.L$1 = str5;
                                r12.L$2 = lVar5;
                                r12.L$3 = companion4;
                                r12.L$4 = str9;
                                r12.L$5 = bVarComponent2;
                                r12.L$6 = account;
                                r12.L$7 = companion2;
                                r12.L$8 = null;
                                r12.L$9 = null;
                                r12.label = 5;
                                objE = H.e(googlePurchaseTask$runPurchase$2$purchaseToken$4, r12);
                                if (objE != aVar) {
                                    bVar = bVarComponent2;
                                    r14 = r12;
                                    strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                                    PurchaseToken.m340toStringimpl(strM341unboximpl);
                                    ?? r114 = UpdateTokenTask.INSTANCE;
                                    Context context8 = r13.appContext;
                                    AMSKit aMSKit8 = r13.amsKit;
                                    String str117 = str5;
                                    UpdateTokenTask.Options options8 = new UpdateTokenTask.Options(str117, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                                    r14.L$0 = companion4;
                                    r14.L$1 = account;
                                    r14.L$2 = strM341unboximpl;
                                    r14.L$3 = companion2;
                                    r14.L$4 = null;
                                    r14.L$5 = null;
                                    r14.L$6 = null;
                                    r14.L$7 = null;
                                    r14.label = 6;
                                    MediaAccount mediaAccount10 = account;
                                    ?? r215 = r14;
                                    objPerform2 = r114.perform(context8, aMSKit8, bag6, mediaAccount10, options8, lVar5, r215);
                                    account2 = mediaAccount10;
                                    r15 = r215;
                                    if (objPerform2 != aVar) {
                                        companion5 = companion4;
                                        obj3 = objPerform2;
                                        companion6 = companion2;
                                        str10 = strM341unboximpl;
                                        r16 = r13;
                                        expected = (Expected) obj3;
                                        if (!(expected instanceof Expected.Failure)) {
                                            ((Expected.Failure) expected).getException();
                                        } else {
                                            if (!(expected instanceof Expected.Success)) {
                                                throw new n();
                                            }
                                            r15.L$0 = companion5;
                                            r15.L$1 = expected;
                                            r15.L$2 = companion6;
                                            r15.L$3 = null;
                                            r15.label = 7;
                                            userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                            if (userConfig != aVar) {
                                                expected2 = expected;
                                                ((Expected) userConfig).getOrThrow();
                                                account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                            }
                                        }
                                        if (account2 != null) {
                                            return companion6.success(account2);
                                        }
                                        throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                                    }
                                }
                            }
                            return aVar;
                        case 4:
                            Expected.Companion companion8 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$9;
                            com.android.billingclient.api.e.b bVar2 = (com.android.billingclient.api.e.b) googlePurchaseTask$runPurchase$1.L$8;
                            dVar = (com.android.billingclient.api.e.d) googlePurchaseTask$runPurchase$1.L$7;
                            str9 = (String) googlePurchaseTask$runPurchase$1.L$6;
                            eVar2 = (com.android.billingclient.api.e) googlePurchaseTask$runPurchase$1.L$5;
                            Expected.Companion companion9 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$4;
                            p308oi.l<? super ExecuteHTTPRequestTask.OptionsBuilder, Unit> lVar8 = (p308oi.l) googlePurchaseTask$runPurchase$1.L$3;
                            String str23 = (String) googlePurchaseTask$runPurchase$1.L$2;
                            Bag bag11 = (Bag) googlePurchaseTask$runPurchase$1.L$1;
                            activity3 = (Activity) googlePurchaseTask$runPurchase$1.L$0;
                            try {
                                r.b(userConfig);
                                bVarComponent2 = bVar2;
                                companion2 = companion8;
                                r12 = googlePurchaseTask$runPurchase$1;
                                companion4 = companion9;
                                lVar5 = lVar8;
                                str5 = str23;
                                bag6 = bag11;
                                account = ((ExecuteHTTPRequestTask.Result) ((Expected) userConfig).getOrThrow()).getAccount();
                                if (account == null) {
                                    throw new GooglePurchaseError("VerifyEligibilityTask result missing account", null, null, 6, null);
                                }
                                GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$5 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(eVar2, dVar, this, activity3, null);
                                r13 = this;
                                r12.L$0 = bag6;
                                r12.L$1 = str5;
                                r12.L$2 = lVar5;
                                r12.L$3 = companion4;
                                r12.L$4 = str9;
                                r12.L$5 = bVarComponent2;
                                r12.L$6 = account;
                                r12.L$7 = companion2;
                                r12.L$8 = null;
                                r12.L$9 = null;
                                r12.label = 5;
                                objE = H.e(googlePurchaseTask$runPurchase$2$purchaseToken$5, r12);
                                if (objE != aVar) {
                                    bVar = bVarComponent2;
                                    r14 = r12;
                                    strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                                    PurchaseToken.m340toStringimpl(strM341unboximpl);
                                    ?? r115 = UpdateTokenTask.INSTANCE;
                                    Context context9 = r13.appContext;
                                    AMSKit aMSKit9 = r13.amsKit;
                                    String str118 = str5;
                                    UpdateTokenTask.Options options9 = new UpdateTokenTask.Options(str118, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                                    r14.L$0 = companion4;
                                    r14.L$1 = account;
                                    r14.L$2 = strM341unboximpl;
                                    r14.L$3 = companion2;
                                    r14.L$4 = null;
                                    r14.L$5 = null;
                                    r14.L$6 = null;
                                    r14.L$7 = null;
                                    r14.label = 6;
                                    MediaAccount mediaAccount11 = account;
                                    ?? r216 = r14;
                                    objPerform2 = r115.perform(context9, aMSKit9, bag6, mediaAccount11, options9, lVar5, r216);
                                    account2 = mediaAccount11;
                                    r15 = r216;
                                    if (objPerform2 != aVar) {
                                        companion5 = companion4;
                                        obj3 = objPerform2;
                                        companion6 = companion2;
                                        str10 = strM341unboximpl;
                                        r16 = r13;
                                        expected = (Expected) obj3;
                                        if (!(expected instanceof Expected.Failure)) {
                                            ((Expected.Failure) expected).getException();
                                        } else {
                                            if (!(expected instanceof Expected.Success)) {
                                                throw new n();
                                            }
                                            r15.L$0 = companion5;
                                            r15.L$1 = expected;
                                            r15.L$2 = companion6;
                                            r15.L$3 = null;
                                            r15.label = 7;
                                            userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                            if (userConfig != aVar) {
                                                expected2 = expected;
                                                ((Expected) userConfig).getOrThrow();
                                                account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                            }
                                        }
                                        if (account2 != null) {
                                            return companion6.success(account2);
                                        }
                                        throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                                    }
                                }
                                return aVar;
                            } catch (AMSException e12) {
                                e = e12;
                                r11 = companion9;
                                return r11.failure(e);
                            } catch (Throwable th4) {
                                th = th4;
                                r10 = companion9;
                                return r10.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th, (AMSAnyMap) null, 40, (C5263g) null));
                            }
                        case 5:
                            Expected.Companion companion10 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$7;
                            MediaAccount mediaAccount12 = (MediaAccount) googlePurchaseTask$runPurchase$1.L$6;
                            bVar = (com.android.billingclient.api.e.b) googlePurchaseTask$runPurchase$1.L$5;
                            str9 = (String) googlePurchaseTask$runPurchase$1.L$4;
                            Expected.Companion companion11 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$3;
                            lVar5 = (p308oi.l) googlePurchaseTask$runPurchase$1.L$2;
                            str5 = (String) googlePurchaseTask$runPurchase$1.L$1;
                            bag6 = (Bag) googlePurchaseTask$runPurchase$1.L$0;
                            r.b(userConfig);
                            objE = userConfig;
                            r13 = this;
                            account = mediaAccount12;
                            companion2 = companion10;
                            r14 = googlePurchaseTask$runPurchase$1;
                            companion4 = companion11;
                            strM341unboximpl = ((PurchaseToken) objE).m341unboximpl();
                            PurchaseToken.m340toStringimpl(strM341unboximpl);
                            ?? r116 = UpdateTokenTask.INSTANCE;
                            Context context10 = r13.appContext;
                            AMSKit aMSKit10 = r13.amsKit;
                            String str119 = str5;
                            UpdateTokenTask.Options options10 = new UpdateTokenTask.Options(str119, strM341unboximpl, new UpdateTokenTask.PriceInfo(bVar), str9, null);
                            r14.L$0 = companion4;
                            r14.L$1 = account;
                            r14.L$2 = strM341unboximpl;
                            r14.L$3 = companion2;
                            r14.L$4 = null;
                            r14.L$5 = null;
                            r14.L$6 = null;
                            r14.L$7 = null;
                            r14.label = 6;
                            MediaAccount mediaAccount13 = account;
                            ?? r217 = r14;
                            objPerform2 = r116.perform(context10, aMSKit10, bag6, mediaAccount13, options10, lVar5, r217);
                            account2 = mediaAccount13;
                            r15 = r217;
                            if (objPerform2 != aVar) {
                                companion5 = companion4;
                                obj3 = objPerform2;
                                companion6 = companion2;
                                str10 = strM341unboximpl;
                                r16 = r13;
                                expected = (Expected) obj3;
                                if (!(expected instanceof Expected.Failure)) {
                                    ((Expected.Failure) expected).getException();
                                } else {
                                    if (!(expected instanceof Expected.Success)) {
                                        throw new n();
                                    }
                                    r15.L$0 = companion5;
                                    r15.L$1 = expected;
                                    r15.L$2 = companion6;
                                    r15.L$3 = null;
                                    r15.label = 7;
                                    userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                    if (userConfig != aVar) {
                                        expected2 = expected;
                                        ((Expected) userConfig).getOrThrow();
                                        account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                    }
                                }
                                if (account2 != null) {
                                    return companion6.success(account2);
                                }
                                throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                            }
                            return aVar;
                        case 6:
                            Expected.Companion companion12 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$3;
                            str10 = (String) googlePurchaseTask$runPurchase$1.L$2;
                            account2 = (MediaAccount) googlePurchaseTask$runPurchase$1.L$1;
                            companion5 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$0;
                            r.b(userConfig);
                            r16 = this;
                            companion6 = companion12;
                            r15 = googlePurchaseTask$runPurchase$1;
                            obj3 = userConfig;
                            expected = (Expected) obj3;
                            if (!(expected instanceof Expected.Failure)) {
                                if (!(expected instanceof Expected.Success)) {
                                    throw new n();
                                }
                                r15.L$0 = companion5;
                                r15.L$1 = expected;
                                r15.L$2 = companion6;
                                r15.L$3 = null;
                                r15.label = 7;
                                userConfig = r16.m316acknowledgePendingPurchasesV6noIYI(str10, r15);
                                if (userConfig != aVar) {
                                    expected2 = expected;
                                    ((Expected) userConfig).getOrThrow();
                                    account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                                }
                                return aVar;
                            }
                            ((Expected.Failure) expected).getException();
                            if (account2 != null) {
                                return companion6.success(account2);
                            }
                            throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                        case 7:
                            companion6 = (Expected.Companion) googlePurchaseTask$runPurchase$1.L$2;
                            expected2 = (Expected) googlePurchaseTask$runPurchase$1.L$1;
                            r.b(userConfig);
                            ((Expected) userConfig).getOrThrow();
                            account2 = ((ExecuteHTTPRequestTask.Result) ((Expected.Success) expected2).getValue()).getAccount();
                            if (account2 != null) {
                                return companion6.success(account2);
                            }
                            throw new GooglePurchaseError("UpdateTokenTask result missing account", null, null, 6, null);
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (AMSException e13) {
                    e = e13;
                    r11 = obj2;
                } catch (Throwable th5) {
                    th = th5;
                    r10 = obj;
                }
            } catch (AMSException e14) {
                e = e14;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (AMSException e15) {
            e = e15;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object showInAppMessages$default(GooglePurchaseTask googlePurchaseTask, Activity activity, p308oi.l lVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new C1791a(5);
        }
        return googlePurchaseTask.showInAppMessages(activity, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInAppMessages$lambda$17(C6263g.a aVar) {
        l.g(aVar, "<this>");
        aVar.f75286a.add(2);
        return Unit.f62964a;
    }

    public final Object acknowledgePendingPurchases(C6267k c6267k, Continuation<? super Expected<Unit>> continuation) {
        String strA = c6267k.a();
        l.f(strA, "getPurchaseToken(...)");
        return m316acknowledgePendingPurchasesV6noIYI(PurchaseToken.m336constructorimpl(strA), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: acknowledgePendingPurchases-V6noIYI, reason: not valid java name */
    public final Object m316acknowledgePendingPurchasesV6noIYI(String str, Continuation<? super Expected<Unit>> continuation) {
        AnonymousClass2 anonymousClass2;
        Throwable th2;
        AMSException aMSException;
        Expected.Companion companion;
        Expected.Companion companion2;
        Expected.Companion companion3;
        String str2;
        Expected.Companion companion4;
        Expected.Companion companion5;
        Expected.Companion companion6;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i10 = anonymousClass2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object objR = anonymousClass2.result;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass2.label;
        try {
            if (i11 == 0) {
                r.b(objR);
                companion3 = Expected.INSTANCE;
                anonymousClass2.L$0 = str;
                anonymousClass2.L$1 = companion3;
                anonymousClass2.L$2 = companion3;
                anonymousClass2.label = 1;
                if (requireBillingIsConnected(anonymousClass2) != obj) {
                    str2 = str;
                    companion4 = companion3;
                }
                return obj;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion5 = (Expected.Companion) anonymousClass2.L$3;
                companion6 = (Expected.Companion) anonymousClass2.L$0;
                try {
                    r.b(objR);
                    l.f(objR, "suspendCancellableCoroutine(...)");
                    GooglePurchaseTaskKt.requireSuccessfulBillingResult((d) objR, "acknowledgePurchase");
                    return companion5.success(Unit.f62964a);
                } catch (AMSException e10) {
                    aMSException = e10;
                    companion2 = companion6;
                    return companion2.failure(aMSException);
                } catch (Throwable th3) {
                    th2 = th3;
                    companion = companion6;
                    return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
                }
            }
            companion4 = (Expected.Companion) anonymousClass2.L$2;
            companion3 = (Expected.Companion) anonymousClass2.L$1;
            str2 = (String) anonymousClass2.L$0;
            r.b(objR);
            if (str2 == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C6258b c6258b = new C6258b();
            c6258b.f75283a = str2;
            anonymousClass2.L$0 = companion3;
            anonymousClass2.L$1 = c6258b;
            anonymousClass2.L$2 = anonymousClass2;
            anonymousClass2.L$3 = companion4;
            anonymousClass2.label = 2;
            final C1709l c1709l = new C1709l(1, W.c(anonymousClass2));
            c1709l.s();
            this.billingClient.a(c6258b, new InterfaceC6259c() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1
                @Override // p377s6.InterfaceC6259c
                public final void onAcknowledgePurchaseResponse(d billingResult) {
                    l.g(billingResult, "billingResult");
                    c1709l.resumeWith(billingResult);
                }
            });
            objR = c1709l.r();
            if (objR != obj) {
                companion5 = companion4;
                companion6 = companion3;
                l.f(objR, "suspendCancellableCoroutine(...)");
                GooglePurchaseTaskKt.requireSuccessfulBillingResult((d) objR, "acknowledgePurchase");
                return companion5.success(Unit.f62964a);
            }
            return obj;
        } catch (AMSException e11) {
            aMSException = e11;
            companion2 = i11;
        } catch (Throwable th4) {
            th2 = th4;
            companion = i11;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.billingClient.b();
        this.purchaseResults.H(null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[Catch: all -> 0x003b, AMSException -> 0x00dc, TryCatch #3 {AMSException -> 0x00dc, all -> 0x003b, blocks: (B:13:0x0036, B:35:0x00c0, B:36:0x00c6, B:38:0x00cc, B:44:0x00e0, B:46:0x00e4, B:48:0x00e9, B:49:0x00f4), top: B:58:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4 A[Catch: all -> 0x003b, AMSException -> 0x00dc, TryCatch #3 {AMSException -> 0x00dc, all -> 0x003b, blocks: (B:13:0x0036, B:35:0x00c0, B:36:0x00c6, B:38:0x00cc, B:44:0x00e0, B:46:0x00e4, B:48:0x00e9, B:49:0x00f4), top: B:58:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9 A[Catch: all -> 0x003b, AMSException -> 0x00dc, TryCatch #3 {AMSException -> 0x00dc, all -> 0x003b, blocks: (B:13:0x0036, B:35:0x00c0, B:36:0x00c6, B:38:0x00cc, B:44:0x00e0, B:46:0x00e4, B:48:0x00e9, B:49:0x00f4), top: B:58:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r13v4, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX INFO: renamed from: getProductDetails-7I980sI, reason: not valid java name */
    public final Object m317getProductDetails7I980sI(String str, Continuation<? super Expected<com.android.billingclient.api.e>> continuation) {
        GooglePurchaseTask$getProductDetails$1 googlePurchaseTask$getProductDetails$1;
        Throwable th2;
        ?? r13;
        AMSException aMSException;
        ?? r14;
        String str2;
        Expected.Companion companion;
        Expected.Companion companion2;
        String str3;
        Iterator it;
        Object next;
        com.android.billingclient.api.e eVar;
        if (continuation instanceof GooglePurchaseTask$getProductDetails$1) {
            googlePurchaseTask$getProductDetails$1 = (GooglePurchaseTask$getProductDetails$1) continuation;
            int i10 = googlePurchaseTask$getProductDetails$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                googlePurchaseTask$getProductDetails$1.label = i10 - Integer.MIN_VALUE;
            } else {
                googlePurchaseTask$getProductDetails$1 = new GooglePurchaseTask$getProductDetails$1(this, continuation);
            }
        } else {
            googlePurchaseTask$getProductDetails$1 = new GooglePurchaseTask$getProductDetails$1(this, continuation);
        }
        Object objR = googlePurchaseTask$getProductDetails$1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        ?? r10 = googlePurchaseTask$getProductDetails$1.label;
        try {
            if (r10 == 0) {
                r.b(objR);
                Expected.Companion companion3 = Expected.INSTANCE;
                googlePurchaseTask$getProductDetails$1.L$0 = str;
                googlePurchaseTask$getProductDetails$1.L$1 = companion3;
                googlePurchaseTask$getProductDetails$1.L$2 = companion3;
                googlePurchaseTask$getProductDetails$1.label = 1;
                if (requireBillingIsConnected(googlePurchaseTask$getProductDetails$1) != aVar) {
                    str2 = str;
                    companion = companion3;
                    r10 = companion3;
                }
                return aVar;
            }
            if (r10 == 1) {
                Expected.Companion companion4 = (Expected.Companion) googlePurchaseTask$getProductDetails$1.L$2;
                Expected.Companion companion5 = (Expected.Companion) googlePurchaseTask$getProductDetails$1.L$1;
                str2 = (String) googlePurchaseTask$getProductDetails$1.L$0;
                r.b(objR);
                r10 = companion5;
                companion = companion4;
            } else {
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Expected.Companion companion6 = (Expected.Companion) googlePurchaseTask$getProductDetails$1.L$3;
                Expected.Companion companion7 = (Expected.Companion) googlePurchaseTask$getProductDetails$1.L$1;
                str3 = (String) googlePurchaseTask$getProductDetails$1.L$0;
                try {
                    r.b(objR);
                    companion2 = companion6;
                } catch (AMSException e10) {
                    aMSException = e10;
                    r14 = companion7;
                    return r14.failure(aMSException);
                } catch (Throwable th3) {
                    th2 = th3;
                    r13 = companion7;
                    return r13.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
                }
            }
            it = ((List) objR).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!l.c(((com.android.billingclient.api.e) next).f37680c, str3));
            eVar = (com.android.billingclient.api.e) next;
            if (eVar != null) {
                return companion2.success(eVar);
            }
            throw new GooglePurchaseError("productDetailsList was null or empty", null, null, 6, null);
            googlePurchaseTask$getProductDetails$1.L$0 = str2;
            googlePurchaseTask$getProductDetails$1.L$1 = r10;
            googlePurchaseTask$getProductDetails$1.L$2 = googlePurchaseTask$getProductDetails$1;
            googlePurchaseTask$getProductDetails$1.L$3 = companion;
            googlePurchaseTask$getProductDetails$1.label = 2;
            final C1709l c1709l = new C1709l(1, W.c(googlePurchaseTask$getProductDetails$1));
            c1709l.s();
            f.a aVar2 = new f.a();
            f.b.a aVar3 = new f.b.a();
            aVar3.f37712a = str2;
            aVar3.f37713b = "subs";
            aVar2.b(Bd.c.l(aVar3.a()));
            this.billingClient.d(aVar2.a(), new InterfaceC6266j() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1
                @Override // p377s6.InterfaceC6266j
                public final void onProductDetailsResponse(d result, C6271o queryProductDetailsResult) {
                    l.g(result, "result");
                    l.g(queryProductDetailsResult, "queryProductDetailsResult");
                    GooglePurchaseTaskKt.resumeWithBillingErrorCheck(c1709l, result, "queryProductDetailsAsync", queryProductDetailsResult.f75290a);
                }
            });
            objR = c1709l.r();
            if (objR != aVar) {
                companion2 = companion;
                str3 = str2;
                it = ((List) objR).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!l.c(((com.android.billingclient.api.e) next).f37680c, str3));
                eVar = (com.android.billingclient.api.e) next;
                if (eVar != null) {
                    return companion2.success(eVar);
                }
                throw new GooglePurchaseError("productDetailsList was null or empty", null, null, 6, null);
            }
            return aVar;
        } catch (AMSException e11) {
            aMSException = e11;
            r14 = r10;
        } catch (Throwable th4) {
            th2 = th4;
            r13 = r10;
        }
    }

    public final Object getUserConfig(Continuation<? super C6261e> continuation) throws Throwable {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        com.android.billingclient.api.a aVar = this.billingClient;
        final InterfaceC6262f interfaceC6262f = new InterfaceC6262f() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$getUserConfig$2$1
            @Override // p377s6.InterfaceC6262f
            public final void onBillingConfigResponse(d result, C6261e c6261e) {
                l.g(result, "result");
                GooglePurchaseTaskKt.resumeWithBillingErrorCheck(c1709l, result, "getBillingConfigAsync", c6261e);
            }
        };
        final com.android.billingclient.api.b bVar = (com.android.billingclient.api.b) aVar;
        bVar.getClass();
        if (com.android.billingclient.api.b.h(new Callable() { // from class: s6.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC4760f interfaceC4760f;
                b bVar2 = bVar;
                InterfaceC6262f interfaceC6262f2 = interfaceC6262f;
                try {
                    if (!bVar2.I(C1149a.f5512c)) {
                        int i10 = C.f53942a;
                        Log.isLoggable("BillingClient", 5);
                        A2 a10 = A2.SERVICE_CONNECTION_NOT_READY;
                        d dVar = i.f37737j;
                        bVar2.u(13, dVar, a10);
                        interfaceC6262f2.onBillingConfigResponse(dVar, null);
                        return null;
                    }
                    if (!bVar2.f37653v) {
                        int i11 = C.f53942a;
                        Log.isLoggable("BillingClient", 5);
                        A2 a11 = A2.GET_BILLING_CONFIG_NOT_SUPPORTED;
                        d dVar2 = i.f37751z;
                        bVar2.u(13, dVar2, a11);
                        interfaceC6262f2.onBillingConfigResponse(dVar2, null);
                        return null;
                    }
                    synchronized (bVar2.f37633a) {
                        interfaceC4760f = bVar2.f37641i;
                    }
                    if (interfaceC4760f == null) {
                        bVar2.z(interfaceC6262f2, i.f37737j, A2.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    if (!C1149a.f5511b || !bVar2.f37625A) {
                        String packageName = bVar2.f37639g.getPackageName();
                        String str = bVar2.f37636d;
                        long jLongValue = bVar2.f37631G.longValue();
                        int i12 = C.f53942a;
                        Bundle bundle = new Bundle();
                        C.b(bundle, str, jLongValue);
                        if (!TextUtils.isEmpty(null)) {
                            bundle.putString("accountName", null);
                        }
                        interfaceC4760f.T1(packageName, bundle, new g(interfaceC6262f2, bVar2.f37640h, bVar2.f37644m));
                        return null;
                    }
                    String str2 = bVar2.f37635c;
                    E0 e0B = S.b(bVar2.f37639g, Q.zza.a());
                    C4743a2 c4743a2T = C4751c2.t();
                    C4803p2 c4803p2T = C4807q2.t();
                    if (!c4803p2T.f54127b.g()) {
                        c4803p2T.f();
                    }
                    C4807q2.v((C4807q2) c4803p2T.f54127b, str2);
                    C4807q2 c4807q2 = (C4807q2) c4803p2T.b();
                    if (!c4743a2T.f54127b.g()) {
                        c4743a2T.f();
                    }
                    C4751c2.u((C4751c2) c4743a2T.f54127b).put("PLAY_BILLING_LIBRARY_VERSION", c4807q2);
                    C4803p2 c4803p2T2 = C4807q2.t();
                    String packageName2 = bVar2.f37639g.getPackageName();
                    if (!c4803p2T2.f54127b.g()) {
                        c4803p2T2.f();
                    }
                    C4807q2.v((C4807q2) c4803p2T2.f54127b, packageName2);
                    C4807q2 c4807q3 = (C4807q2) c4803p2T2.b();
                    if (!c4743a2T.f54127b.g()) {
                        c4743a2T.f();
                    }
                    C4751c2.u((C4751c2) c4743a2T.f54127b).put("CALLING_PACKAGE", c4807q3);
                    Bundle bundleA = S.a(e0B, (C4751c2) c4743a2T.b());
                    if (!TextUtils.isEmpty(null)) {
                        bundleA.putString("accountName", null);
                    }
                    interfaceC4760f.A3(bundleA, new V(interfaceC6262f2, bVar2.f37640h, bVar2.f37644m));
                    return null;
                } catch (DeadObjectException e10) {
                    bVar2.z(interfaceC6262f2, i.f37737j, A2.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    bVar2.z(interfaceC6262f2, i.f37735h, A2.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, 30000L, new RunnableC1960o3(bVar, interfaceC6262f), bVar.i(), bVar.g()) == null) {
            d dVarL = bVar.l();
            bVar.u(13, dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            interfaceC6262f.onBillingConfigResponse(dVarL, null);
        }
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs, reason: not valid java name */
    public final Object m318purchaseDFOHRDs(Activity activity, Bag bag, MediaAccount mediaAccount, String str, String str2, int i10, FinanceRequestHandler financeRequestHandler, AuthContext authContext, Continuation<? super Expected<MediaAccount>> continuation) {
        return m315runPurchasenV0Vn4s(activity, bag, mediaAccount, str, str2, i10, new a(financeRequestHandler, this, authContext, 0), continuation);
    }

    /* JADX INFO: renamed from: purchase-DFOHRDs$AMSKit_fullRelease, reason: not valid java name */
    public final Object m319purchaseDFOHRDs$AMSKit_fullRelease(Activity activity, Bag bag, MediaAccount mediaAccount, String str, String str2, int i10, final FinanceRequestHandlerAdaptor financeRequestHandlerAdaptor, final AuthContext authContext, Continuation<? super Expected<MediaAccount>> continuation) {
        return m315runPurchasenV0Vn4s(activity, bag, mediaAccount, str, str2, i10, new p308oi.l() { // from class: com.apple.mediaservices.amskit.purchase.google.b
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                return GooglePurchaseTask.purchase_DFOHRDs$lambda$11(authContext, financeRequestHandlerAdaptor, this, (ExecuteHTTPRequestTask.OptionsBuilder) obj);
            }
        }, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryPurchases(Continuation<? super Expected<List<C6267k>>> continuation) {
        AnonymousClass1 anonymousClass1;
        Expected.Companion companion;
        Throwable th2;
        AMSException aMSException;
        Expected.Companion companion2;
        Throwable th3;
        Expected.Companion companion3;
        Expected.Companion companion4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            companion = Expected.INSTANCE;
            try {
                anonymousClass1.L$0 = companion;
                anonymousClass1.L$1 = companion;
                anonymousClass1.label = 1;
                if (requireBillingIsConnected(anonymousClass1) != obj2) {
                    companion2 = companion;
                }
                return obj2;
            } catch (AMSException e10) {
                aMSException = e10;
                return companion.failure(aMSException);
            } catch (Throwable th4) {
                th2 = th4;
                th3 = th2;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion3 = (Expected.Companion) anonymousClass1.L$3;
            companion4 = (Expected.Companion) anonymousClass1.L$0;
            try {
                r.b(obj);
                return companion3.success((List) obj);
            } catch (AMSException e11) {
                aMSException = e11;
                companion = companion4;
                return companion.failure(aMSException);
            } catch (Throwable th5) {
                th3 = th5;
                companion = companion4;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }
        Expected.Companion companion5 = (Expected.Companion) anonymousClass1.L$1;
        companion2 = (Expected.Companion) anonymousClass1.L$0;
        try {
            r.b(obj);
            companion = companion5;
        } catch (AMSException e12) {
            aMSException = e12;
            companion = companion2;
            return companion.failure(aMSException);
        } catch (Throwable th6) {
            th2 = th6;
            companion = companion2;
            th3 = th2;
            return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
        }
        C6272p.a aVar = new C6272p.a();
        aVar.f75292a = "subs";
        C6272p c6272p = new C6272p(aVar);
        anonymousClass1.L$0 = companion2;
        anonymousClass1.L$1 = anonymousClass1;
        anonymousClass1.L$2 = c6272p;
        anonymousClass1.L$3 = companion;
        anonymousClass1.label = 2;
        final C1709l c1709l = new C1709l(1, W.c(anonymousClass1));
        c1709l.s();
        this.billingClient.e(c6272p, new InterfaceC6269m() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$queryPurchases$2$1$1
            @Override // p377s6.InterfaceC6269m
            public final void onQueryPurchasesResponse(d billingResult, List<C6267k> purchases) {
                l.g(billingResult, "billingResult");
                l.g(purchases, "purchases");
                GooglePurchaseTaskKt.resumeWithBillingErrorCheck(c1709l, billingResult, "queryPurchasesAsync", purchases);
            }
        });
        Object objR = c1709l.r();
        if (objR != obj2) {
            Expected.Companion companion6 = companion;
            obj = objR;
            companion3 = companion6;
            companion4 = companion2;
            return companion3.success((List) obj);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x032e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0346 A[Catch: all -> 0x0069, AMSException -> 0x006c, TryCatch #20 {AMSException -> 0x006c, all -> 0x0069, blocks: (B:16:0x005b, B:108:0x0340, B:110:0x0346, B:104:0x030d, B:111:0x034c, B:113:0x0350, B:116:0x0376, B:117:0x037b, B:40:0x011b, B:64:0x01bc, B:43:0x0136, B:46:0x0149), top: B:180:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x034c A[Catch: all -> 0x0069, AMSException -> 0x006c, TryCatch #20 {AMSException -> 0x006c, all -> 0x0069, blocks: (B:16:0x005b, B:108:0x0340, B:110:0x0346, B:104:0x030d, B:111:0x034c, B:113:0x0350, B:116:0x0376, B:117:0x037b, B:40:0x011b, B:64:0x01bc, B:43:0x0136, B:46:0x0149), top: B:180:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0350 A[Catch: all -> 0x0069, AMSException -> 0x006c, TryCatch #20 {AMSException -> 0x006c, all -> 0x0069, blocks: (B:16:0x005b, B:108:0x0340, B:110:0x0346, B:104:0x030d, B:111:0x034c, B:113:0x0350, B:116:0x0376, B:117:0x037b, B:40:0x011b, B:64:0x01bc, B:43:0x0136, B:46:0x0149), top: B:180:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0376 A[Catch: all -> 0x0069, AMSException -> 0x006c, TryCatch #20 {AMSException -> 0x006c, all -> 0x0069, blocks: (B:16:0x005b, B:108:0x0340, B:110:0x0346, B:104:0x030d, B:111:0x034c, B:113:0x0350, B:116:0x0376, B:117:0x037b, B:40:0x011b, B:64:0x01bc, B:43:0x0136, B:46:0x0149), top: B:180:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9 A[Catch: all -> 0x0201, AMSException -> 0x0205, TryCatch #0 {all -> 0x0201, blocks: (B:66:0x01e3, B:68:0x01e9, B:70:0x01fc, B:77:0x020c, B:79:0x0222, B:142:0x03e5, B:143:0x03f2, B:145:0x03f8, B:147:0x0412, B:148:0x041e, B:149:0x041f, B:153:0x042a), top: B:158:0x03e5 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01fc A[Catch: all -> 0x0201, AMSException -> 0x0205, TryCatch #0 {all -> 0x0201, blocks: (B:66:0x01e3, B:68:0x01e9, B:70:0x01fc, B:77:0x020c, B:79:0x0222, B:142:0x03e5, B:143:0x03f2, B:145:0x03f8, B:147:0x0412, B:148:0x041e, B:149:0x041f, B:153:0x042a), top: B:158:0x03e5 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Code duplicated, block: B:77:0x020c A[Catch: all -> 0x0201, AMSException -> 0x0205, TRY_LEAVE, TryCatch #0 {all -> 0x0201, blocks: (B:66:0x01e3, B:68:0x01e9, B:70:0x01fc, B:77:0x020c, B:79:0x0222, B:142:0x03e5, B:143:0x03f2, B:145:0x03f8, B:147:0x0412, B:148:0x041e, B:149:0x041f, B:153:0x042a), top: B:158:0x03e5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, com.apple.mediaservices.amskit.accounts.MediaAccount] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v23, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v24, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [T] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.apple.mediaservices.amskit.bindings.Expected$Companion] */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x032e -> B:108:0x0340). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x03e5 -> B:115:0x0373). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object recoverPurchaseTokenAndAcknowledgePurchase(com.apple.mediaservices.amskit.bag.Bag r28, com.apple.mediaservices.amskit.accounts.MediaAccount r29, com.apple.mediaservices.amskit.network.FinanceRequestHandler r30, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.RecoverPurchaseTokenResult>> r31) {
        /*
            Method dump skipped, instruction units count: 1102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.recoverPurchaseTokenAndAcknowledgePurchase(com.apple.mediaservices.amskit.bag.Bag, com.apple.mediaservices.amskit.accounts.MediaAccount, com.apple.mediaservices.amskit.network.FinanceRequestHandler, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object showInAppMessages(Activity activity, p308oi.l<? super C6263g.a, Unit> lVar, Continuation<? super Expected<C6265i>> continuation) {
        C42521 c42521;
        Throwable th2;
        Expected.Companion companion;
        AMSException aMSException;
        Activity activity2;
        p308oi.l<? super C6263g.a, Unit> lVar2;
        Expected.Companion companion2;
        Throwable th3;
        Expected.Companion companion3;
        Expected.Companion companion4;
        if (continuation instanceof C42521) {
            c42521 = (C42521) continuation;
            int i10 = c42521.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42521.label = i10 - Integer.MIN_VALUE;
            } else {
                c42521 = new C42521(continuation);
            }
        } else {
            c42521 = new C42521(continuation);
        }
        Object objF = c42521.result;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42521.label;
        if (i11 == 0) {
            r.b(objF);
            Expected.Companion companion5 = Expected.INSTANCE;
            try {
                c42521.L$0 = activity;
                c42521.L$1 = lVar;
                c42521.L$2 = companion5;
                c42521.L$3 = companion5;
                c42521.label = 1;
                if (requireBillingIsConnected(c42521) != obj) {
                    activity2 = activity;
                    lVar2 = lVar;
                    companion2 = companion5;
                    companion = companion2;
                }
                return obj;
            } catch (AMSException e10) {
                aMSException = e10;
                companion = companion5;
                return companion.failure(aMSException);
            } catch (Throwable th4) {
                th2 = th4;
                companion = companion5;
                th3 = th2;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion3 = (Expected.Companion) c42521.L$1;
            companion4 = (Expected.Companion) c42521.L$0;
            try {
                r.b(objF);
                return companion3.success((C6265i) objF);
            } catch (AMSException e11) {
                aMSException = e11;
                companion = companion4;
                return companion.failure(aMSException);
            } catch (Throwable th5) {
                th3 = th5;
                companion = companion4;
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
            }
        }
        companion2 = (Expected.Companion) c42521.L$3;
        companion = (Expected.Companion) c42521.L$2;
        lVar2 = (p308oi.l) c42521.L$1;
        activity2 = (Activity) c42521.L$0;
        try {
            r.b(objF);
        } catch (AMSException e12) {
            aMSException = e12;
            return companion.failure(aMSException);
        } catch (Throwable th6) {
            th2 = th6;
            th3 = th2;
            return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C5263g) null));
        }
        C6263g.a aVar = new C6263g.a();
        lVar2.invoke(aVar);
        C6263g c6263g = new C6263g(aVar.f75286a);
        Xj.c cVar = Y.f13596a;
        Oj.e eVar = q.f22955a;
        GooglePurchaseTask$showInAppMessages$3$1 googlePurchaseTask$showInAppMessages$3$1 = new GooglePurchaseTask$showInAppMessages$3$1(this, activity2, c6263g, null);
        c42521.L$0 = companion;
        c42521.L$1 = companion2;
        c42521.L$2 = null;
        c42521.L$3 = null;
        c42521.label = 2;
        objF = C1699g.f(eVar, googlePurchaseTask$showInAppMessages$3$1, c42521);
        if (objF != obj) {
            companion3 = companion2;
            companion4 = companion;
            return companion3.success((C6265i) objF);
        }
        return obj;
    }

    public GooglePurchaseTask(AMSKit amsKit, Context appContext, com.android.billingclient.api.a.C0456a billingClientBuilder) {
        l.g(amsKit, "amsKit");
        l.g(appContext, "appContext");
        l.g(billingClientBuilder, "billingClientBuilder");
        this.amsKit = amsKit;
        this.appContext = appContext;
        this.purchaseResults = k.a(-1, 6, null);
        billingClientBuilder.f37624c = new P0(this, 4);
        billingClientBuilder.f37622a = new Bh.b(11);
        this.billingClient = billingClientBuilder.a();
    }
}
