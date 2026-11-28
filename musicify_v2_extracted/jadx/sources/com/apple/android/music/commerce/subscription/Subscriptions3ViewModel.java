package com.apple.android.music.commerce.subscription;

import D1.v;
import Gj.w;
import J3.B;
import Nb.f;
import Nb.j;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qb.g;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo;
import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse;
import com.apple.android.music.storeapi.model.responses.subscription.UserInfo;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.O0;
import com.apple.android.music.utils.StoreLoc;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u0017J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b)\u0010!J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J#\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180-H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b3\u0010'J\u0019\u00104\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b4\u0010\u0014J\u0019\u00106\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b8\u0010!J\u000f\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u0010\u0010J\u0017\u0010;\u001a\u00020%2\u0006\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u00152\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bA\u0010?J-\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u00182\b\u0010B\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020%2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0011H\u0002¢\u0006\u0004\bJ\u0010\u0014R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010TR(\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u00101R\u001a\u0010[\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010!R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010]R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010RR\u0016\u0010^\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010W¨\u0006`"}, d2 = {"Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptionsList", "()Ljava/util/List;", "", "loadSubscriptionData", "()V", "", "subscriptionId", "loadSubscriptionDetails", "(Ljava/lang/String;)V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "getOffersUIDetails", "()Lkotlin/Pair;", "Landroid/app/Activity;", "activity", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "", "isCancellationButtonVisible", "()Z", "showRenewalOptions", "getChosenOfferId", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroid/os/Bundle;", "getPageAction", "()Landroidx/lifecycle/MutableLiveData;", "getFusePurchaseResultLiveData", "swapOutViewModel", "purchaseSubscription", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "showDetailsForSubscription", "clearDetailsFragmentParams", "currentlySelectedSubscription", "isExpiredOrCancelledSubscription", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z", "activeMusicSubscription", "displayMainSubscriptionDetails", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;", "musicSubscription", "displayCancellationButtonDetails", "subscriptionToShowRenewOptionsFor", "displaySubscriptionRenewalOptions", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;", "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "option", "isYearlySub", "(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z", "chosenOfferId", "updateSubscription", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "subscriptionDetailResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "subscriptionResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "TAG", "Ljava/lang/String;", "isSubscriptionCancelled", "Z", "isSubscriptionChanged", "subscriptionPageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "purchaseResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "getPurchaseResultLiveData", "SUBSCRIPTIONTYPE_MUSIC", "getSUBSCRIPTIONTYPE_MUSIC", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "viewmodelUpdateNeeded", "partnerBuyParamsLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Subscriptions3ViewModel extends ManageSubscriptionsBaseVM {
    public static final int $stable = 8;
    private final String SUBSCRIPTIONTYPE_MUSIC;
    private final String TAG;
    private SubscriptionDetail currentlySelectedSubscription;
    private boolean isSubscriptionCancelled;
    private boolean isSubscriptionChanged;
    private final SingleLiveEventObservable<K0> partnerBuyParamsLiveData;
    private final MutableLiveData<Integer> purchaseResultLiveData;
    private String showDetailsForSubscription;
    private SubscriptionDetailResponse subscriptionDetailResponse;
    private final SingleLiveEventObservable<Pair<Integer, Bundle>> subscriptionPageAction;
    private SubscriptionsResponse subscriptionResponse;
    private boolean viewmodelUpdateNeeded;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$displayCancellationButtonDetails$1", f = "Subscriptions3ViewModel.kt", l = {BR.menuAction}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40306a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<String> f40308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K7.a f40309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ SubscriptionDetail f40310e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F<String> f10, K7.a aVar, SubscriptionDetail subscriptionDetail, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40308c = f10;
            this.f40309d = aVar;
            this.f40310e = subscriptionDetail;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Subscriptions3ViewModel.this.new a(this.f40308c, this.f40309d, this.f40310e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40306a;
            if (i10 == 0) {
                r.b(obj);
                I0 i11 = I0.f51136a;
                l.f(Subscriptions3ViewModel.this.getApplication().getApplicationContext(), "getApplicationContext(...)");
                String str = this.f40308c.f62969a;
                this.f40306a = 1;
                obj = i11.h(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            String str2 = (String) obj;
            K7.a aVar2 = this.f40309d;
            if (str2 != null) {
                aVar2.f10696b = str2;
            } else {
                aVar2.f10696b = O0.c(this.f40310e);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionData$1", f = "Subscriptions3ViewModel.kt", l = {73}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40311a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Subscriptions3ViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40311a;
            Subscriptions3ViewModel subscriptions3ViewModel = Subscriptions3ViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String subscriptiontype_music = subscriptions3ViewModel.getSUBSCRIPTIONTYPE_MUSIC();
                    this.f40311a = 1;
                    obj = j.a(subscriptiontype_music, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                SubscriptionsResponse subscriptionsResponse = (SubscriptionsResponse) obj;
                subscriptions3ViewModel.subscriptionResponse = subscriptionsResponse;
                SubscriptionDetail subscriptionDetail = (SubscriptionDetail) p042bi.v.B0(subscriptionsResponse.getActive());
                String subscriptionId = subscriptionDetail != null ? subscriptionDetail.getSubscriptionId() : null;
                if (subscriptionId != null) {
                    subscriptions3ViewModel.showDetailsForSubscription = subscriptionId;
                    subscriptions3ViewModel.loadSubscriptionDetails(subscriptionId);
                } else {
                    String unused = subscriptions3ViewModel.TAG;
                    subscriptionsResponse.getActive().size();
                    subscriptions3ViewModel.getSubscriptionsLiveData().postValue(Boolean.TRUE);
                }
                for (SubscriptionDetail subscriptionDetail2 : subscriptionsResponse.getActive()) {
                    String unused2 = subscriptions3ViewModel.TAG;
                    subscriptionDetail2.getSubscriptionId();
                }
            } catch (Exception unused3) {
                String unused4 = subscriptions3ViewModel.TAG;
                subscriptions3ViewModel.getSubscriptionsLiveData().postValue(Boolean.FALSE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionDetails$1", f = "Subscriptions3ViewModel.kt", l = {96}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f40314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Subscriptions3ViewModel f40315c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40314b = str;
            this.f40315c = subscriptions3ViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40314b, this.f40315c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40313a;
            Subscriptions3ViewModel subscriptions3ViewModel = this.f40315c;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String str = this.f40314b;
                    this.f40313a = 1;
                    obj = f.a(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                SubscriptionDetailResponse subscriptionDetailResponse = (SubscriptionDetailResponse) obj;
                subscriptions3ViewModel.subscriptionDetailResponse = subscriptionDetailResponse;
                subscriptions3ViewModel.currentlySelectedSubscription = subscriptionDetailResponse.getSubscription();
                subscriptions3ViewModel.getSubscriptionDetailLiveData().postValue(Boolean.TRUE);
            } catch (Exception unused) {
                String unused2 = subscriptions3ViewModel.TAG;
                subscriptions3ViewModel.getSubscriptionDetailLiveData().postValue(Boolean.FALSE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1", f = "Subscriptions3ViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f40317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Subscriptions3ViewModel f40318c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1$1$1", f = "Subscriptions3ViewModel.kt", l = {BR.explanation}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f40319a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f40319a;
                if (i10 == 0) {
                    r.b(obj);
                    Qb.a aVar2 = Qb.a.f15781a;
                    this.f40319a = 1;
                    aVar2.getClass();
                    if (Qb.a.d(aVar2, true, this, 2) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f40317b = str;
            this.f40318c = subscriptions3ViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f40317b, this.f40318c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40316a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f40316a = 1;
                aVar2.getClass();
                Xj.c cVar = Y.f13596a;
                if (C1699g.f(Xj.b.f26480b, new Qb.b(this.f40317b, null), this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Subscriptions3ViewModel subscriptions3ViewModel = this.f40318c;
            subscriptions3ViewModel.isSubscriptionCancelled = true;
            C1699g.c(c0.a(subscriptions3ViewModel), null, null, new a(2, null), 3);
            subscriptions3ViewModel.loadSubscriptionData();
            subscriptions3ViewModel.getPurchaseResultLiveData().postValue(new Integer(114));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$purchaseSubscription$2$1", f = "Subscriptions3ViewModel.kt", l = {388, BR.showShareButtons}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f40321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Subscriptions3ViewModel f40322c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40323a;

            static {
                int[] iArr = new int[g.values().length];
                try {
                    iArr[g.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[g.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f40323a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40321b = str;
            this.f40322c = subscriptions3ViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f40321b, this.f40322c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
        
            if (r8 == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f40320a
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r2 = r7.f40322c
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r8)
                goto L8d
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                goto L33
            L20:
                p020ai.r.b(r8)
                Qb.a r8 = Qb.a.f15781a
                r7.f40320a = r3
                java.lang.String r1 = r7.f40321b
                r8.getClass()
                java.lang.Object r8 = Qb.a.l(r1, r7)
                if (r8 != r0) goto L33
                goto L8c
            L33:
                Qb.g r8 = (Qb.g) r8
                int[] r1 = com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e.a.f40323a
                int r8 = r8.ordinal()
                r8 = r1[r8]
                if (r8 == r3) goto L6e
                if (r8 == r4) goto L5c
                r7 = 3
                if (r8 != r7) goto L56
                androidx.lifecycle.MutableLiveData r7 = r2.getPurchaseResultLiveData()
                java.lang.Integer r8 = new java.lang.Integer
                r0 = 111(0x6f, float:1.56E-43)
                r8.<init>(r0)
                r7.postValue(r8)
                r2.setPurchaseSubscriptionInProgress(r5)
                goto L95
            L56:
                ai.n r7 = new ai.n
                r7.<init>()
                throw r7
            L5c:
                androidx.lifecycle.MutableLiveData r7 = r2.getPurchaseResultLiveData()
                java.lang.Integer r8 = new java.lang.Integer
                r0 = 112(0x70, float:1.57E-43)
                r8.<init>(r0)
                r7.postValue(r8)
                r2.setPurchaseSubscriptionInProgress(r5)
                goto L95
            L6e:
                androidx.lifecycle.MutableLiveData r8 = r2.getPurchaseResultLiveData()
                java.lang.Integer r1 = new java.lang.Integer
                r6 = 110(0x6e, float:1.54E-43)
                r1.<init>(r6)
                r8.postValue(r1)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.access$setSubscriptionChanged$p(r2, r3)
                Qb.a r8 = Qb.a.f15781a
                r7.f40320a = r4
                r8.getClass()
                java.lang.Object r8 = Qb.a.d(r8, r3, r7, r4)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r8 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r8
                r2.setPurchaseSubscriptionInProgress(r5)
                r2.loadSubscriptionData()
            L95:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Subscriptions3ViewModel(Application app) {
        super(app);
        l.g(app, "app");
        this.TAG = "Subscriptions3ViewModel";
        this.subscriptionPageAction = new SingleLiveEventObservable<>();
        this.purchaseResultLiveData = new MutableLiveData<>();
        this.SUBSCRIPTIONTYPE_MUSIC = "Music";
        this.partnerBuyParamsLiveData = new SingleLiveEventObservable<>();
    }

    private final K7.a displayCancellationButtonDetails(SubscriptionDetail musicSubscription) {
        K7.a aVar = new K7.a();
        if (musicSubscription != null && !isExpiredOrCancelledSubscription(musicSubscription) && (musicSubscription.isAutoRenewEnabled() || musicSubscription.isInFreeTrialPeriod())) {
            ChannelInfo channelInfo = musicSubscription.getChannelInfo();
            if (channelInfo == null || !channelInfo.isChannelFundedSubscription()) {
                channelInfo = null;
            }
            if (channelInfo != null) {
                channelInfo.getPartnerSpecificLink();
                String partnerSpecificLink = channelInfo.getPartnerSpecificLink();
                if (partnerSpecificLink == null || partnerSpecificLink.length() == 0) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    aVar.f10696b = AppleMusicApplication.a.c().getString(R.string.cip_managesub_subtext, channelInfo.getProviderName());
                    return aVar;
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                aVar.f10696b = AppleMusicApplication.a.c().getString(R.string.cip_managesub_subtext_with_link, channelInfo.getProviderName(), channelInfo.getPartnerSpecificLink());
                return aVar;
            }
            if (musicSubscription.isServiceTypeMusic()) {
                musicSubscription.isInFreeTrialPeriod();
                musicSubscription.isEligibleForTrialCancellation();
                String str = (musicSubscription.isInFreeTrialPeriod() || musicSubscription.isEligibleForTrialCancellation()) ? "Finance.Subscriptions.CancelFreeTrial" : "Finance.Subscriptions.CancelSubscription";
                I0.f51136a.getClass();
                StoreLoc storeLocE = I0.e();
                aVar.f10695a = storeLocE != null ? storeLocE.getValueByKey(str) : null;
                F f10 = new F();
                if (musicSubscription.isInFreeTrialPeriod() && musicSubscription.isEligibleForTrialCancellation()) {
                    f10.f62969a = "Finance.Subscriptions.HardCancelSubscriptionDetail";
                } else if (this.isSubscriptionCancelled) {
                    f10.f62969a = "Finance.Subscriptions.States.HardCancels.Now";
                }
                if (f10.f62969a != 0) {
                    C1699g.c(c0.a(this), null, null, new a(f10, aVar, musicSubscription, null), 3);
                    return aVar;
                }
                String strC = O0.c(musicSubscription);
                if (strC != null) {
                    aVar.f10696b = strC;
                }
            }
        }
        return aVar;
    }

    private final K7.a displayMainSubscriptionDetails(SubscriptionDetail activeMusicSubscription) {
        String str;
        String string;
        ChannelInfo channelInfo = null;
        if (activeMusicSubscription == null) {
            return null;
        }
        Context applicationContext = getApplication().getApplicationContext();
        K7.a aVar = new K7.a();
        boolean z10 = activeMusicSubscription.getChannelInfo() != null && activeMusicSubscription.getChannelInfo().isChannelFundedSubscription();
        if (activeMusicSubscription.getLatestPlan() == null) {
            str = null;
        } else if (activeMusicSubscription.isServiceTypeBundle()) {
            str = String.format(applicationContext.getString(R.string.applemusic_with_aristotle_title), activeMusicSubscription.getLatestPlan().getDisplayName());
        } else {
            if (activeMusicSubscription.getShowFamilyName() && activeMusicSubscription.getFamilyName() != null && !activeMusicSubscription.getFamilyName().equals(activeMusicSubscription.getPublicationName())) {
                activeMusicSubscription.getFamilyName().equals(activeMusicSubscription.getLatestPlan().getDisplayName());
            }
            String strC = I0.c(activeMusicSubscription.getLatestPlan().getPeriod(), true);
            String strC2 = strC != null ? F9.j.c(" (", strC, ")") : "";
            if (z10) {
                str = "" + activeMusicSubscription.getLatestPlan().getDisplayName();
            } else {
                str = "" + activeMusicSubscription.getLatestPlan().getDisplayName() + strC2;
            }
        }
        aVar.f10696b = str;
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        boolean zIsServiceTypeBundle = subscriptionDetail != null ? subscriptionDetail.isServiceTypeBundle() : false;
        if (zIsServiceTypeBundle && activeMusicSubscription.isInFreeTrialPeriod()) {
            SubscriptionDetail subscriptionDetail2 = this.currentlySelectedSubscription;
            l.d(subscriptionDetail2);
            aVar.f10699e = applicationContext.getString(R.string.aristotle_main_more_info, DateFormat.getDateInstance(2).format(Long.valueOf(subscriptionDetail2.getExpirationTimestamp() + 86400000)));
            string = applicationContext.getString(R.string.applemusic_with_aristotle_subtext, activeMusicSubscription.getExpirationDateValue());
        } else if (zIsServiceTypeBundle) {
            Plan latestPlan = activeMusicSubscription.getLatestPlan();
            String strC3 = I0.c(latestPlan != null ? latestPlan.getPeriod() : null, false);
            aVar.f10698d = applicationContext.getString(R.string.aristotle_main_subtext, strC3 != null ? F9.j.c(" (", strC3, ")") : "");
            HashMap map = new HashMap();
            if (activeMusicSubscription.getExpirationDate() != null) {
                map.put("date", activeMusicSubscription.getExpirationDate());
            } else if (activeMusicSubscription.getLatestPlan() != null) {
                map.put("date", activeMusicSubscription.getLatestPlan().getExpirationDateFormattedInShortMonthDayYear());
            }
            boolean z11 = (activeMusicSubscription.isInFreeTrialPeriod() || activeMusicSubscription.getLatestPlan() == null || activeMusicSubscription.getNextPlan() == null || activeMusicSubscription.getNextPlan().getSalableAdamId() == activeMusicSubscription.getLatestPlan().getSalableAdamId()) ? false : true;
            if (activeMusicSubscription.isAutoRenewEnabled() && activeMusicSubscription.isInFreeTrialPeriod()) {
                string = I0.f("Finance.Subscriptions.RenewDate", map);
            } else {
                string = (!activeMusicSubscription.isAutoRenewEnabled() || z11) ? I0.f("Finance.Subscriptions.ExpiresDate", map) : I0.f("Finance.Subscriptions.NextBillingDate", map);
            }
        } else {
            Plan latestPlan2 = activeMusicSubscription.getLatestPlan();
            String expirationDateFormattedInShortMonthDayYear = latestPlan2 != null ? latestPlan2.getExpirationDateFormattedInShortMonthDayYear() : null;
            if (latestPlan2 == null || expirationDateFormattedInShortMonthDayYear == null) {
                string = null;
            } else {
                String salableAdamId = latestPlan2.getSalableAdamId();
                Plan nextPlan = activeMusicSubscription.getNextPlan();
                string = (l.c(salableAdamId, nextPlan != null ? nextPlan.getSalableAdamId() : null) && activeMusicSubscription.isAutoRenewEnabled()) ? applicationContext.getString(R.string.subcription_renews, expirationDateFormattedInShortMonthDayYear) : applicationContext.getString(R.string.subcription_ends, expirationDateFormattedInShortMonthDayYear);
            }
        }
        ChannelInfo channelInfo2 = activeMusicSubscription.getChannelInfo();
        if (channelInfo2 != null && channelInfo2.isChannelFundedSubscription()) {
            channelInfo = channelInfo2;
        }
        if (channelInfo != null) {
            aVar.f10700f = applicationContext.getString(R.string.cip_managesub_main_subtext, channelInfo.getProviderName());
            return aVar;
        }
        aVar.f10697c = string;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01a6  */
    private final Pair<K7.a, List<K7.a>> displaySubscriptionRenewalOptions(SubscriptionDetail subscriptionToShowRenewOptionsFor) {
        List<RenewalOptions> renewalOptions;
        String strC;
        String strF;
        String str;
        String str2;
        if (subscriptionToShowRenewOptionsFor == null || (renewalOptions = subscriptionToShowRenewOptionsFor.getRenewalOptions()) == null || !(!renewalOptions.isEmpty())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String strK = v.e().k();
        boolean z10 = w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA.getStoreFrontId(), false) || w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL.getStoreFrontId(), false);
        Context applicationContext = getApplication().getApplicationContext();
        K7.a aVar = new K7.a();
        String string = applicationContext.getString(z10 ? R.string.account_subscription_renewal_options_altern : R.string.account_subscription_renewal_options);
        l.f(string, "getString(...)");
        aVar.f10695a = string;
        aVar.toString();
        List<RenewalOptions> renewalOptions2 = subscriptionToShowRenewOptionsFor.getRenewalOptions();
        if (renewalOptions2 != null) {
            for (RenewalOptions renewalOptions3 : renewalOptions2) {
                Objects.toString(renewalOptions3);
                K7.a aVar2 = new K7.a();
                aVar2.f10702h = renewalOptions3.getAdamIdValue();
                HashMap map = new HashMap();
                map.put("price", renewalOptions3.getPrice());
                map.put("period", I0.c(renewalOptions3.getPeriod(), true));
                map.put("trialPrice", renewalOptions3.getTrialPrice());
                map.put("trialPeriod", I0.c(renewalOptions3.getPeriod(), true));
                if (renewalOptions3.getTrialPeriod() != null) {
                    if (renewalOptions3.isFreeTrial()) {
                        str2 = "Finance.Subscriptions.RenewalOption.period.FreeTrialOffer";
                    } else if (renewalOptions3.getTrialOfferPeriod() == null || renewalOptions3.getTrialOfferPeriod() == renewalOptions3.getTrialPeriod()) {
                        str2 = renewalOptions3.isDiscounted() ? "Finance.Subscriptions.RenewalOption.period.DiscountedOffer" : "Finance.Subscriptions.RenewalOption.period.PaidTrialOffer";
                    } else {
                        str2 = renewalOptions3.isDiscounted() ? "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidDiscountedOffer" : "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidTrialOffer";
                        map.put("trialPaymentPeriod", I0.c(renewalOptions3.getPeriod(), true));
                    }
                    strC = I0.f(str2, map);
                } else {
                    strC = I0.c(renewalOptions3.getPeriod(), true);
                }
                if (!subscriptionToShowRenewOptionsFor.isServiceTypeAppleCare()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(renewalOptions3.getDisplayName());
                    sb2.append(strC == null ? "" : F9.j.c(" (", strC, ")"));
                    strC = sb2.toString();
                }
                aVar2.f10695a = strC;
                if (subscriptionToShowRenewOptionsFor.isAutoRenewEnabled()) {
                    if (subscriptionToShowRenewOptionsFor.isServiceTypeBundle()) {
                        aVar2.f10696b = applicationContext.getString(R.string.aristotle_renewaloption_subtext);
                    } else {
                        if (renewalOptions3.isSalableSelected()) {
                            HashMap map2 = new HashMap();
                            map2.put("date", subscriptionToShowRenewOptionsFor.getExpirationDateValue());
                            if (subscriptionToShowRenewOptionsFor.getLatestPlan() == null || subscriptionToShowRenewOptionsFor.getNextPlan() == null) {
                                str = "Finance.Subscriptions.RenewDate";
                            } else {
                                boolean zEqualsIgnoreCase = subscriptionToShowRenewOptionsFor.getNextPlan().getSalableAdamId().equalsIgnoreCase(renewalOptions3.getAdamIdValue());
                                boolean zEqualsIgnoreCase2 = subscriptionToShowRenewOptionsFor.getNextPlan().getSalableAdamId().equalsIgnoreCase(subscriptionToShowRenewOptionsFor.getLatestPlan().getSalableAdamId());
                                if (zEqualsIgnoreCase && !zEqualsIgnoreCase2 && subscriptionToShowRenewOptionsFor.isInFreeTrialPeriod()) {
                                    str = "Finance.Subscriptions.Begins";
                                } else {
                                    str = "Finance.Subscriptions.RenewDate";
                                }
                            }
                            strF = I0.f(str, map2);
                        } else {
                            strF = null;
                        }
                        aVar2.f10696b = strF;
                    }
                    if (renewalOptions3.isStudent()) {
                        aVar2.f10696b = applicationContext.getString(R.string.add_child_ask_cvv_actionbar);
                    }
                    aVar2.f10699e = renewalOptions3.getPrice();
                    if (renewalOptions3.isSalableSelected()) {
                        aVar2.f10701g = true;
                    }
                } else {
                    aVar2.f10699e = renewalOptions3.getPrice();
                    aVar2.f10696b = "";
                    aVar2.f10701g = false;
                }
                if (!isYearlySub(renewalOptions3)) {
                    arrayList.add(aVar2);
                }
            }
        }
        return new Pair<>(aVar, arrayList);
    }

    private final boolean isExpiredOrCancelledSubscription(SubscriptionDetail currentlySelectedSubscription) {
        Plan latestPlan = currentlySelectedSubscription.getLatestPlan();
        boolean z10 = latestPlan != null && latestPlan.getInGracePeriod();
        if (w.y(currentlySelectedSubscription.getStatus(), O0.b.EXPIRED.a(), true) && z10) {
            return true;
        }
        return w.y(currentlySelectedSubscription.getStatus(), O0.b.CANCELLED.a(), true) && !currentlySelectedSubscription.isInFreeTrialPeriod();
    }

    private final boolean isYearlySub(RenewalOptions option) {
        O0.a aVarB = O0.b(option.getPeriod());
        option.getPeriod();
        return aVarB.f51157a > 0;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    private final void updateSubscription(String chosenOfferId) {
        RenewalOptions renewalOptions;
        SubscriptionsResponse subscriptionsResponse;
        UserInfo userInfo;
        boolean z10;
        SubscriptionDetail subscriptionDetail;
        List<RenewalOptions> renewalOptions2;
        SubscriptionDetail subscriptionDetail2 = this.currentlySelectedSubscription;
        if (subscriptionDetail2 == null || (renewalOptions2 = subscriptionDetail2.getRenewalOptions()) == null) {
            renewalOptions = null;
        } else {
            renewalOptions = null;
            for (RenewalOptions renewalOptions3 : renewalOptions2) {
                if (w.y(renewalOptions3.getAdamIdValue(), chosenOfferId, false)) {
                    renewalOptions = renewalOptions3;
                }
            }
        }
        if (renewalOptions != null) {
            renewalOptions.toString();
            if (renewalOptions.isSalableSelected() && (!renewalOptions.isSalableSelected() || (subscriptionDetail = this.currentlySelectedSubscription) == null || subscriptionDetail.isAutoRenewEnabled())) {
                return;
            }
            SubscriptionsResponse subscriptionsResponse2 = this.subscriptionResponse;
            if ((subscriptionsResponse2 != null ? subscriptionsResponse2.getUserInfo() : null) == null) {
                subscriptionsResponse = this.subscriptionResponse;
                if (subscriptionsResponse != null) {
                    userInfo = subscriptionsResponse.getUserInfo();
                } else {
                    userInfo = null;
                }
                l.d(userInfo);
                z10 = userInfo.isStudent();
            } else {
                SubscriptionsResponse subscriptionsResponse3 = this.subscriptionResponse;
                UserInfo userInfo2 = subscriptionsResponse3 != null ? subscriptionsResponse3.getUserInfo() : null;
                l.d(userInfo2);
                if (!userInfo2.isValidStudent()) {
                    subscriptionsResponse = this.subscriptionResponse;
                    if (subscriptionsResponse != null) {
                        userInfo = subscriptionsResponse.getUserInfo();
                    } else {
                        userInfo = null;
                    }
                    l.d(userInfo);
                    if (userInfo.isStudent()) {
                    }
                }
            }
            if (renewalOptions.getIsStudent() && !z10 && getStudentVerificationTokens() == null) {
                this.subscriptionPageAction.postValue(new Pair<>(3, null));
            } else {
                purchaseSubscription(renewalOptions.getAdamIdValue());
            }
        }
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void clearDetailsFragmentParams() {
        this.showDetailsForSubscription = null;
        this.currentlySelectedSubscription = null;
        this.subscriptionDetailResponse = null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCancelSubUIDetails() {
        return displayCancellationButtonDetails(this.currentlySelectedSubscription);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public String getChosenOfferId() {
        List<RenewalOptions> renewalOptions;
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (renewalOptions = subscriptionDetail.getRenewalOptions()) == null) {
            return null;
        }
        for (RenewalOptions renewalOptions2 : renewalOptions) {
            if (renewalOptions2.isSalableSelected()) {
                return renewalOptions2.getAdamIdValue();
            }
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public K7.a getCurrentSubscriptionUIDetails() {
        return displayMainSubscriptionDetails(this.currentlySelectedSubscription);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public MutableLiveData<Integer> getFusePurchaseResultLiveData() {
        return this.purchaseResultLiveData;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public Pair<K7.a, List<K7.a>> getOffersUIDetails() {
        return displaySubscriptionRenewalOptions(this.currentlySelectedSubscription);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM, com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi
    public MutableLiveData<Pair<Integer, Bundle>> getPageAction() {
        return this.subscriptionPageAction;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public Intent getPageResultIntent() {
        if (this.isSubscriptionChanged || this.isSubscriptionCancelled) {
            return new Intent();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public SingleLiveEventObservable<K0> getPartnerBuyParamsLiveData() {
        return this.partnerBuyParamsLiveData;
    }

    public final MutableLiveData<Integer> getPurchaseResultLiveData() {
        return this.purchaseResultLiveData;
    }

    public final String getSUBSCRIPTIONTYPE_MUSIC() {
        return this.SUBSCRIPTIONTYPE_MUSIC;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public String getStudentOfferId() {
        List<RenewalOptions> renewalOptions;
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (renewalOptions = subscriptionDetail.getRenewalOptions()) == null) {
            return null;
        }
        for (RenewalOptions renewalOptions2 : renewalOptions) {
            if (renewalOptions2.isStudent()) {
                return renewalOptions2.getAdamIdValue();
            }
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean isCancellationButtonVisible() {
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null) {
            return true;
        }
        if (!subscriptionDetail.isServiceTypeMusic() || isExpiredOrCancelledSubscription(subscriptionDetail)) {
            return false;
        }
        return subscriptionDetail.isAutoRenewEnabled() || subscriptionDetail.isInFreeTrialPeriod();
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionData() {
        this.viewmodelUpdateNeeded = false;
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionDetails(String subscriptionId) {
        l.g(subscriptionId, "subscriptionId");
        C1699g.c(c0.a(this), null, null, new c(subscriptionId, this, null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(Activity activity) {
        String subscriptionId;
        l.g(activity, "activity");
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (subscriptionId = subscriptionDetail.getSubscriptionId()) == null) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new d(subscriptionId, this, null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onOfferClicked(Activity activity, String offerId) {
        l.g(activity, "activity");
        l.g(offerId, "offerId");
        updateSubscription(offerId);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void parseArguments(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("show_subscription_detail")) {
            return;
        }
        this.showDetailsForSubscription = bundle.getString("show_subscription_detail");
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void purchaseSubscription(String offerId) {
        RenewalOptions renewalOptions;
        String buyParams;
        List<RenewalOptions> renewalOptions2;
        Context applicationContext = getApplication().getApplicationContext();
        l.d(applicationContext);
        C4153i.v(applicationContext);
        this.subscriptionPageAction.postValue(new Pair<>(103, null));
        if (C4153i.v(applicationContext)) {
            HashMap<String, String> mapB = B.b("adamId_to_buy", offerId);
            this.viewmodelUpdateNeeded = true;
            SingleLiveEventObservable<K0> singleLiveEventObservable = this.partnerBuyParamsLiveData;
            K0 k10 = new K0("goslo");
            k10.f51144d = mapB;
            singleLiveEventObservable.postValue(k10);
            return;
        }
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (renewalOptions2 = subscriptionDetail.getRenewalOptions()) == null) {
            renewalOptions = null;
        } else {
            renewalOptions = null;
            for (RenewalOptions renewalOptions3 : renewalOptions2) {
                if (w.y(renewalOptions3.getAdamIdValue(), offerId, false)) {
                    renewalOptions = renewalOptions3;
                }
            }
        }
        if ((renewalOptions != null ? renewalOptions.getBuyParams() : null) == null) {
            this.purchaseResultLiveData.postValue(112);
        }
        if (renewalOptions == null || (buyParams = renewalOptions.getBuyParams()) == null) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new e(buyParams, this, null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    /* JADX INFO: renamed from: showDetailsForSubscription, reason: from getter */
    public String getShowDetailsForSubscription() {
        return this.showDetailsForSubscription;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public boolean showRenewalOptions() {
        return true;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public List<SubscriptionDetail> subscriptionsList() {
        SubscriptionsResponse subscriptionsResponse = this.subscriptionResponse;
        if (subscriptionsResponse != null) {
            return subscriptionsResponse.getActive();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    /* JADX INFO: renamed from: swapOutViewModel, reason: from getter */
    public boolean getViewmodelUpdateNeeded() {
        return this.viewmodelUpdateNeeded;
    }
}
