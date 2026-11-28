package com.apple.android.music.commerce.subscription;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.subscription.ChannelInfo;
import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse;
import com.apple.android.music.storeapi.model.responses.subscription.UserInfo;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15513O0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreLoc;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1364j;
import p149Gj.C1732w;
import p195J3.C2446B;
import p220K7.C3242a;
import p284Nb.C3965f;
import p284Nb.C3969j;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p347Qb.C4778b;
import p347Qb.EnumC4783g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u0017J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b)\u0010!J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J#\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180-H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b3\u0010'J\u0019\u00104\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b4\u0010\u0014J\u0019\u00106\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b8\u0010!J\u000f\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u0010\u0010J\u0017\u0010;\u001a\u00020%2\u0006\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u00152\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bA\u0010?J-\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0018\u00010\u00182\b\u0010B\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020%2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u0011H\u0002¢\u0006\u0004\bJ\u0010\u0014R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010TR(\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00180\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u00101R\u001a\u0010[\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010!R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010]R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010RR\u0016\u0010^\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010W¨\u0006`"}, m26487d2 = {"Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;", "Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/utils/K0;", "getPartnerBuyParamsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptionsList", "()Ljava/util/List;", "", "loadSubscriptionData", "()V", "", "subscriptionId", "loadSubscriptionDetails", "(Ljava/lang/String;)V", "LK7/a;", "getCurrentSubscriptionUIDetails", "()LK7/a;", "Lkotlin/Pair;", "getOffersUIDetails", "()Lkotlin/Pair;", "Landroid/app/Activity;", "activity", "offerId", "onOfferClicked", "(Landroid/app/Activity;Ljava/lang/String;)V", "getStudentOfferId", "()Ljava/lang/String;", "onCancelSubClicked", "(Landroid/app/Activity;)V", "getCancelSubUIDetails", "", "isCancellationButtonVisible", "()Z", "showRenewalOptions", "getChosenOfferId", "Landroid/content/Intent;", "getPageResultIntent", "()Landroid/content/Intent;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroid/os/Bundle;", "getPageAction", "()Landroidx/lifecycle/MutableLiveData;", "getFusePurchaseResultLiveData", "swapOutViewModel", "purchaseSubscription", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "showDetailsForSubscription", "clearDetailsFragmentParams", "currentlySelectedSubscription", "isExpiredOrCancelledSubscription", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Z", "activeMusicSubscription", "displayMainSubscriptionDetails", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;", "musicSubscription", "displayCancellationButtonDetails", "subscriptionToShowRenewOptionsFor", "displaySubscriptionRenewalOptions", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Lkotlin/Pair;", "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "option", "isYearlySub", "(Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;)Z", "chosenOfferId", "updateSubscription", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "subscriptionDetailResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "subscriptionResponse", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "TAG", "Ljava/lang/String;", "isSubscriptionCancelled", "Z", "isSubscriptionChanged", "subscriptionPageAction", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "purchaseResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "getPurchaseResultLiveData", "SUBSCRIPTIONTYPE_MUSIC", "getSUBSCRIPTIONTYPE_MUSIC", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "viewmodelUpdateNeeded", "partnerBuyParamsLiveData", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Subscriptions3ViewModel extends ManageSubscriptionsBaseVM {
    public static final int $stable = 8;
    private final String SUBSCRIPTIONTYPE_MUSIC;
    private final String TAG;
    private SubscriptionDetail currentlySelectedSubscription;
    private boolean isSubscriptionCancelled;
    private boolean isSubscriptionChanged;
    private final SingleLiveEventObservable<C15504K0> partnerBuyParamsLiveData;
    private final MutableLiveData<Integer> purchaseResultLiveData;
    private String showDetailsForSubscription;
    private SubscriptionDetailResponse subscriptionDetailResponse;
    private final SingleLiveEventObservable<Pair<Integer, Bundle>> subscriptionPageAction;
    private SubscriptionsResponse subscriptionResponse;
    private boolean viewmodelUpdateNeeded;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$displayCancellationButtonDetails$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {C13449BR.menuAction}, m24906m = "invokeSuspend")
    public static final class C11413a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41489a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<String> f41491c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3242a f41492d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SubscriptionDetail f41493e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11413a(C19964F<String> c19964f, C3242a c3242a, SubscriptionDetail subscriptionDetail, Continuation<? super C11413a> continuation) {
            super(2, continuation);
            this.f41491c = c19964f;
            this.f41492d = c3242a;
            this.f41493e = subscriptionDetail;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Subscriptions3ViewModel.this.new C11413a(this.f41491c, this.f41492d, this.f41493e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11413a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41489a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C15500I0 c15500i0 = C15500I0.f52516a;
                C19981l.m26524f(Subscriptions3ViewModel.this.getApplication().getApplicationContext(), "getApplicationContext(...)");
                String str = this.f41491c.f64587a;
                this.f41489a = 1;
                obj = c15500i0.m19350h(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            String str2 = (String) obj;
            C3242a c3242a = this.f41492d;
            if (str2 != null) {
                c3242a.f10818b = str2;
            } else {
                c3242a.f10818b = C15513O0.m19374c(this.f41493e);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionData$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {73}, m24906m = "invokeSuspend")
    public static final class C11414b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41494a;

        public C11414b(Continuation<? super C11414b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Subscriptions3ViewModel.this.new C11414b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11414b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41494a;
            Subscriptions3ViewModel subscriptions3ViewModel = Subscriptions3ViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    String subscriptiontype_music = subscriptions3ViewModel.getSUBSCRIPTIONTYPE_MUSIC();
                    this.f41494a = 1;
                    obj = C3969j.m6058a(subscriptiontype_music, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                SubscriptionsResponse subscriptionsResponse = (SubscriptionsResponse) obj;
                subscriptions3ViewModel.subscriptionResponse = subscriptionsResponse;
                SubscriptionDetail subscriptionDetail = (SubscriptionDetail) C10083v.m14415B0(subscriptionsResponse.getActive());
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
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionDetails$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {96}, m24906m = "invokeSuspend")
    public static final class C11415c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41496a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f41497b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Subscriptions3ViewModel f41498c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11415c(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super C11415c> continuation) {
            super(2, continuation);
            this.f41497b = str;
            this.f41498c = subscriptions3ViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11415c(this.f41497b, this.f41498c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11415c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41496a;
            Subscriptions3ViewModel subscriptions3ViewModel = this.f41498c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    String str = this.f41497b;
                    this.f41496a = 1;
                    obj = C3965f.m6056a(str, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                SubscriptionDetailResponse subscriptionDetailResponse = (SubscriptionDetailResponse) obj;
                subscriptions3ViewModel.subscriptionDetailResponse = subscriptionDetailResponse;
                subscriptions3ViewModel.currentlySelectedSubscription = subscriptionDetailResponse.getSubscription();
                subscriptions3ViewModel.getSubscriptionDetailLiveData().postValue(Boolean.TRUE);
            } catch (Exception unused) {
                String unused2 = subscriptions3ViewModel.TAG;
                subscriptions3ViewModel.getSubscriptionDetailLiveData().postValue(Boolean.FALSE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {132}, m24906m = "invokeSuspend")
    public static final class C11416d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41499a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f41500b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Subscriptions3ViewModel f41501c;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$onCancelSubClicked$1$1$1$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {C13449BR.explanation}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f41502a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41502a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4777a c4777a = C4777a.f15977a;
                    this.f41502a = 1;
                    c4777a.getClass();
                    if (C4777a.m7050d(c4777a, true, this, 2) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11416d(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super C11416d> continuation) {
            super(2, continuation);
            this.f41500b = str;
            this.f41501c = subscriptions3ViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11416d(this.f41500b, this.f41501c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11416d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41499a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f41499a = 1;
                c4777a.getClass();
                C7858c c7858c = C4087Y.f13770a;
                if (C4101g.m6224f(ExecutorC7857b.f26834b, new C4778b(this.f41500b, null), this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Subscriptions3ViewModel subscriptions3ViewModel = this.f41501c;
            subscriptions3ViewModel.isSubscriptionCancelled = true;
            C4101g.m6221c(C9161c0.m12808a(subscriptions3ViewModel), null, null, new a(2, null), 3);
            subscriptions3ViewModel.loadSubscriptionData();
            subscriptions3ViewModel.getPurchaseResultLiveData().postValue(new Integer(114));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$purchaseSubscription$2$1", m24904f = "Subscriptions3ViewModel.kt", m24905l = {388, C13449BR.showShareButtons}, m24906m = "invokeSuspend")
    public static final class C11417e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41503a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f41504b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Subscriptions3ViewModel f41505c;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f41506a;

            static {
                int[] iArr = new int[EnumC4783g.values().length];
                try {
                    iArr[EnumC4783g.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4783g.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4783g.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f41506a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11417e(String str, Subscriptions3ViewModel subscriptions3ViewModel, Continuation<? super C11417e> continuation) {
            super(2, continuation);
            this.f41504b = str;
            this.f41505c = subscriptions3ViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11417e(this.f41504b, this.f41505c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11417e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
        
            if (r8 == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41503a;
            Subscriptions3ViewModel subscriptions3ViewModel = this.f41505c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f41503a = 1;
                String str = this.f41504b;
                c4777a.getClass();
                obj = C4777a.m7058l(str, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            subscriptions3ViewModel.setPurchaseSubscriptionInProgress(false);
            subscriptions3ViewModel.loadSubscriptionData();
            return Unit.f64582a;
            int i11 = a.f41506a[((EnumC4783g) obj).ordinal()];
            if (i11 == 1) {
                subscriptions3ViewModel.getPurchaseResultLiveData().postValue(new Integer(110));
                subscriptions3ViewModel.isSubscriptionChanged = true;
                C4777a c4777a2 = C4777a.f15977a;
                this.f41503a = 2;
                c4777a2.getClass();
                obj = C4777a.m7050d(c4777a2, true, this, 2);
            } else if (i11 == 2) {
                subscriptions3ViewModel.getPurchaseResultLiveData().postValue(new Integer(112));
                subscriptions3ViewModel.setPurchaseSubscriptionInProgress(false);
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                subscriptions3ViewModel.getPurchaseResultLiveData().postValue(new Integer(111));
                subscriptions3ViewModel.setPurchaseSubscriptionInProgress(false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Subscriptions3ViewModel(Application app) {
        super(app);
        C19981l.m26525g(app, "app");
        this.TAG = "Subscriptions3ViewModel";
        this.subscriptionPageAction = new SingleLiveEventObservable<>();
        this.purchaseResultLiveData = new MutableLiveData<>();
        this.SUBSCRIPTIONTYPE_MUSIC = "Music";
        this.partnerBuyParamsLiveData = new SingleLiveEventObservable<>();
    }

    private final C3242a displayCancellationButtonDetails(SubscriptionDetail musicSubscription) {
        C3242a c3242a = new C3242a();
        if (musicSubscription != null && !isExpiredOrCancelledSubscription(musicSubscription) && (musicSubscription.isAutoRenewEnabled() || musicSubscription.isInFreeTrialPeriod())) {
            ChannelInfo channelInfo = musicSubscription.getChannelInfo();
            if (channelInfo == null || !channelInfo.isChannelFundedSubscription()) {
                channelInfo = null;
            }
            if (channelInfo != null) {
                channelInfo.getPartnerSpecificLink();
                String partnerSpecificLink = channelInfo.getPartnerSpecificLink();
                if (partnerSpecificLink == null || partnerSpecificLink.length() == 0) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    c3242a.f10818b = AppleMusicApplication.C10541a.m15195c().getString(R.string.cip_managesub_subtext, channelInfo.getProviderName());
                    return c3242a;
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                c3242a.f10818b = AppleMusicApplication.C10541a.m15195c().getString(R.string.cip_managesub_subtext_with_link, channelInfo.getProviderName(), channelInfo.getPartnerSpecificLink());
                return c3242a;
            }
            if (musicSubscription.isServiceTypeMusic()) {
                musicSubscription.isInFreeTrialPeriod();
                musicSubscription.isEligibleForTrialCancellation();
                String str = (musicSubscription.isInFreeTrialPeriod() || musicSubscription.isEligibleForTrialCancellation()) ? "Finance.Subscriptions.CancelFreeTrial" : "Finance.Subscriptions.CancelSubscription";
                C15500I0.f52516a.getClass();
                StoreLoc storeLocM19342e = C15500I0.m19342e();
                c3242a.f10817a = storeLocM19342e != null ? storeLocM19342e.getValueByKey(str) : null;
                C19964F c19964f = new C19964F();
                if (musicSubscription.isInFreeTrialPeriod() && musicSubscription.isEligibleForTrialCancellation()) {
                    c19964f.f64587a = "Finance.Subscriptions.HardCancelSubscriptionDetail";
                } else if (this.isSubscriptionCancelled) {
                    c19964f.f64587a = "Finance.Subscriptions.States.HardCancels.Now";
                }
                if (c19964f.f64587a != 0) {
                    C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11413a(c19964f, c3242a, musicSubscription, null), 3);
                    return c3242a;
                }
                String strM19374c = C15513O0.m19374c(musicSubscription);
                if (strM19374c != null) {
                    c3242a.f10818b = strM19374c;
                }
            }
        }
        return c3242a;
    }

    private final C3242a displayMainSubscriptionDetails(SubscriptionDetail activeMusicSubscription) {
        String str;
        String string;
        ChannelInfo channelInfo = null;
        if (activeMusicSubscription == null) {
            return null;
        }
        Context applicationContext = getApplication().getApplicationContext();
        C3242a c3242a = new C3242a();
        boolean z10 = activeMusicSubscription.getChannelInfo() != null && activeMusicSubscription.getChannelInfo().isChannelFundedSubscription();
        if (activeMusicSubscription.getLatestPlan() == null) {
            str = null;
        } else if (activeMusicSubscription.isServiceTypeBundle()) {
            str = String.format(applicationContext.getString(R.string.applemusic_with_aristotle_title), activeMusicSubscription.getLatestPlan().getDisplayName());
        } else {
            if (activeMusicSubscription.getShowFamilyName() && activeMusicSubscription.getFamilyName() != null && !activeMusicSubscription.getFamilyName().equals(activeMusicSubscription.getPublicationName())) {
                activeMusicSubscription.getFamilyName().equals(activeMusicSubscription.getLatestPlan().getDisplayName());
            }
            String strM19340c = C15500I0.m19340c(activeMusicSubscription.getLatestPlan().getPeriod(), true);
            String strM2297c = strM19340c != null ? C1364j.m2297c(" (", strM19340c, ")") : "";
            if (z10) {
                str = "" + activeMusicSubscription.getLatestPlan().getDisplayName();
            } else {
                str = "" + activeMusicSubscription.getLatestPlan().getDisplayName() + strM2297c;
            }
        }
        c3242a.f10818b = str;
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        boolean zIsServiceTypeBundle = subscriptionDetail != null ? subscriptionDetail.isServiceTypeBundle() : false;
        if (zIsServiceTypeBundle && activeMusicSubscription.isInFreeTrialPeriod()) {
            SubscriptionDetail subscriptionDetail2 = this.currentlySelectedSubscription;
            C19981l.m26522d(subscriptionDetail2);
            c3242a.f10821e = applicationContext.getString(R.string.aristotle_main_more_info, DateFormat.getDateInstance(2).format(Long.valueOf(subscriptionDetail2.getExpirationTimestamp() + 86400000)));
            string = applicationContext.getString(R.string.applemusic_with_aristotle_subtext, activeMusicSubscription.getExpirationDateValue());
        } else if (zIsServiceTypeBundle) {
            Plan latestPlan = activeMusicSubscription.getLatestPlan();
            String strM19340c2 = C15500I0.m19340c(latestPlan != null ? latestPlan.getPeriod() : null, false);
            c3242a.f10820d = applicationContext.getString(R.string.aristotle_main_subtext, strM19340c2 != null ? C1364j.m2297c(" (", strM19340c2, ")") : "");
            HashMap map = new HashMap();
            if (activeMusicSubscription.getExpirationDate() != null) {
                map.put("date", activeMusicSubscription.getExpirationDate());
            } else if (activeMusicSubscription.getLatestPlan() != null) {
                map.put("date", activeMusicSubscription.getLatestPlan().getExpirationDateFormattedInShortMonthDayYear());
            }
            boolean z11 = (activeMusicSubscription.isInFreeTrialPeriod() || activeMusicSubscription.getLatestPlan() == null || activeMusicSubscription.getNextPlan() == null || activeMusicSubscription.getNextPlan().getSalableAdamId() == activeMusicSubscription.getLatestPlan().getSalableAdamId()) ? false : true;
            if (activeMusicSubscription.isAutoRenewEnabled() && activeMusicSubscription.isInFreeTrialPeriod()) {
                string = C15500I0.m19343f("Finance.Subscriptions.RenewDate", map);
            } else {
                string = (!activeMusicSubscription.isAutoRenewEnabled() || z11) ? C15500I0.m19343f("Finance.Subscriptions.ExpiresDate", map) : C15500I0.m19343f("Finance.Subscriptions.NextBillingDate", map);
            }
        } else {
            Plan latestPlan2 = activeMusicSubscription.getLatestPlan();
            String expirationDateFormattedInShortMonthDayYear = latestPlan2 != null ? latestPlan2.getExpirationDateFormattedInShortMonthDayYear() : null;
            if (latestPlan2 == null || expirationDateFormattedInShortMonthDayYear == null) {
                string = null;
            } else {
                String salableAdamId = latestPlan2.getSalableAdamId();
                Plan nextPlan = activeMusicSubscription.getNextPlan();
                string = (C19981l.m26521c(salableAdamId, nextPlan != null ? nextPlan.getSalableAdamId() : null) && activeMusicSubscription.isAutoRenewEnabled()) ? applicationContext.getString(R.string.subcription_renews, expirationDateFormattedInShortMonthDayYear) : applicationContext.getString(R.string.subcription_ends, expirationDateFormattedInShortMonthDayYear);
            }
        }
        ChannelInfo channelInfo2 = activeMusicSubscription.getChannelInfo();
        if (channelInfo2 != null && channelInfo2.isChannelFundedSubscription()) {
            channelInfo = channelInfo2;
        }
        if (channelInfo != null) {
            c3242a.f10822f = applicationContext.getString(R.string.cip_managesub_main_subtext, channelInfo.getProviderName());
            return c3242a;
        }
        c3242a.f10819c = string;
        return c3242a;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01a6  */
    private final Pair<C3242a, List<C3242a>> displaySubscriptionRenewalOptions(SubscriptionDetail subscriptionToShowRenewOptionsFor) {
        List<RenewalOptions> renewalOptions;
        String strM19340c;
        String strM19343f;
        String str;
        String str2;
        if (subscriptionToShowRenewOptionsFor == null || (renewalOptions = subscriptionToShowRenewOptionsFor.getRenewalOptions()) == null || !(!renewalOptions.isEmpty())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String strM26799k = C0767v.m1394e().m26799k();
        boolean z10 = C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA.getStoreFrontId(), false) || C1732w.m2973E(strM26799k, AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL.getStoreFrontId(), false);
        Context applicationContext = getApplication().getApplicationContext();
        C3242a c3242a = new C3242a();
        String string = applicationContext.getString(z10 ? R.string.account_subscription_renewal_options_altern : R.string.account_subscription_renewal_options);
        C19981l.m26524f(string, "getString(...)");
        c3242a.f10817a = string;
        c3242a.toString();
        List<RenewalOptions> renewalOptions2 = subscriptionToShowRenewOptionsFor.getRenewalOptions();
        if (renewalOptions2 != null) {
            for (RenewalOptions renewalOptions3 : renewalOptions2) {
                Objects.toString(renewalOptions3);
                C3242a c3242a2 = new C3242a();
                c3242a2.f10824h = renewalOptions3.getAdamIdValue();
                HashMap map = new HashMap();
                map.put("price", renewalOptions3.getPrice());
                map.put("period", C15500I0.m19340c(renewalOptions3.getPeriod(), true));
                map.put("trialPrice", renewalOptions3.getTrialPrice());
                map.put("trialPeriod", C15500I0.m19340c(renewalOptions3.getPeriod(), true));
                if (renewalOptions3.getTrialPeriod() != null) {
                    if (renewalOptions3.isFreeTrial()) {
                        str2 = "Finance.Subscriptions.RenewalOption.period.FreeTrialOffer";
                    } else if (renewalOptions3.getTrialOfferPeriod() == null || renewalOptions3.getTrialOfferPeriod() == renewalOptions3.getTrialPeriod()) {
                        str2 = renewalOptions3.isDiscounted() ? "Finance.Subscriptions.RenewalOption.period.DiscountedOffer" : "Finance.Subscriptions.RenewalOption.period.PaidTrialOffer";
                    } else {
                        str2 = renewalOptions3.isDiscounted() ? "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidDiscountedOffer" : "Finance.Subscriptions.RenewalOption.period.PeriodicallyPaidTrialOffer";
                        map.put("trialPaymentPeriod", C15500I0.m19340c(renewalOptions3.getPeriod(), true));
                    }
                    strM19340c = C15500I0.m19343f(str2, map);
                } else {
                    strM19340c = C15500I0.m19340c(renewalOptions3.getPeriod(), true);
                }
                if (!subscriptionToShowRenewOptionsFor.isServiceTypeAppleCare()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(renewalOptions3.getDisplayName());
                    sb2.append(strM19340c == null ? "" : C1364j.m2297c(" (", strM19340c, ")"));
                    strM19340c = sb2.toString();
                }
                c3242a2.f10817a = strM19340c;
                if (subscriptionToShowRenewOptionsFor.isAutoRenewEnabled()) {
                    if (subscriptionToShowRenewOptionsFor.isServiceTypeBundle()) {
                        c3242a2.f10818b = applicationContext.getString(R.string.aristotle_renewaloption_subtext);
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
                            strM19343f = C15500I0.m19343f(str, map2);
                        } else {
                            strM19343f = null;
                        }
                        c3242a2.f10818b = strM19343f;
                    }
                    if (renewalOptions3.isStudent()) {
                        c3242a2.f10818b = applicationContext.getString(R.string.add_child_ask_cvv_actionbar);
                    }
                    c3242a2.f10821e = renewalOptions3.getPrice();
                    if (renewalOptions3.isSalableSelected()) {
                        c3242a2.f10823g = true;
                    }
                } else {
                    c3242a2.f10821e = renewalOptions3.getPrice();
                    c3242a2.f10818b = "";
                    c3242a2.f10823g = false;
                }
                if (!isYearlySub(renewalOptions3)) {
                    arrayList.add(c3242a2);
                }
            }
        }
        return new Pair<>(c3242a, arrayList);
    }

    private final boolean isExpiredOrCancelledSubscription(SubscriptionDetail currentlySelectedSubscription) {
        Plan latestPlan = currentlySelectedSubscription.getLatestPlan();
        boolean z10 = latestPlan != null && latestPlan.getInGracePeriod();
        if (C1732w.m2980y(currentlySelectedSubscription.getStatus(), C15513O0.b.EXPIRED.m19375a(), true) && z10) {
            return true;
        }
        return C1732w.m2980y(currentlySelectedSubscription.getStatus(), C15513O0.b.CANCELLED.m19375a(), true) && !currentlySelectedSubscription.isInFreeTrialPeriod();
    }

    private final boolean isYearlySub(RenewalOptions option) {
        C15513O0.a aVarM19373b = C15513O0.m19373b(option.getPeriod());
        option.getPeriod();
        return aVarM19373b.f52537a > 0;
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
                if (C1732w.m2980y(renewalOptions3.getAdamIdValue(), chosenOfferId, false)) {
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
                C19981l.m26522d(userInfo);
                z10 = userInfo.isStudent();
            } else {
                SubscriptionsResponse subscriptionsResponse3 = this.subscriptionResponse;
                UserInfo userInfo2 = subscriptionsResponse3 != null ? subscriptionsResponse3.getUserInfo() : null;
                C19981l.m26522d(userInfo2);
                if (!userInfo2.isValidStudent()) {
                    subscriptionsResponse = this.subscriptionResponse;
                    if (subscriptionsResponse != null) {
                        userInfo = subscriptionsResponse.getUserInfo();
                    } else {
                        userInfo = null;
                    }
                    C19981l.m26522d(userInfo);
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
    public C3242a getCancelSubUIDetails() {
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
    public C3242a getCurrentSubscriptionUIDetails() {
        return displayMainSubscriptionDetails(this.currentlySelectedSubscription);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public MutableLiveData<Integer> getFusePurchaseResultLiveData() {
        return this.purchaseResultLiveData;
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public Pair<C3242a, List<C3242a>> getOffersUIDetails() {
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
    public SingleLiveEventObservable<C15504K0> getPartnerBuyParamsLiveData() {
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
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11414b(null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void loadSubscriptionDetails(String subscriptionId) {
        C19981l.m26525g(subscriptionId, "subscriptionId");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11415c(subscriptionId, this, null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onCancelSubClicked(Activity activity) {
        String subscriptionId;
        C19981l.m26525g(activity, "activity");
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (subscriptionId = subscriptionDetail.getSubscriptionId()) == null) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11416d(subscriptionId, this, null), 3);
    }

    @Override // com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM
    public void onOfferClicked(Activity activity, String offerId) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(offerId, "offerId");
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
        C19981l.m26522d(applicationContext);
        C15564i.m19439v(applicationContext);
        this.subscriptionPageAction.postValue(new Pair<>(103, null));
        if (C15564i.m19439v(applicationContext)) {
            HashMap<String, String> mapM3848b = C2446B.m3848b("adamId_to_buy", offerId);
            this.viewmodelUpdateNeeded = true;
            SingleLiveEventObservable<C15504K0> singleLiveEventObservable = this.partnerBuyParamsLiveData;
            C15504K0 c15504k0 = new C15504K0("goslo");
            c15504k0.f52524d = mapM3848b;
            singleLiveEventObservable.postValue(c15504k0);
            return;
        }
        SubscriptionDetail subscriptionDetail = this.currentlySelectedSubscription;
        if (subscriptionDetail == null || (renewalOptions2 = subscriptionDetail.getRenewalOptions()) == null) {
            renewalOptions = null;
        } else {
            renewalOptions = null;
            for (RenewalOptions renewalOptions3 : renewalOptions2) {
                if (C1732w.m2980y(renewalOptions3.getAdamIdValue(), offerId, false)) {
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
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11417e(buyParams, this, null), 3);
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
