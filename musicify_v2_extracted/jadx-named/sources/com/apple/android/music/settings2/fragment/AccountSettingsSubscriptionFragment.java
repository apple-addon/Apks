package com.apple.android.music.settings2.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.collection.mediaapi.fragment.C10828J1;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13881s;
import com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel;
import com.apple.android.music.settings2.model.InterfaceC15101c;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0315g;
import p067D1.C0753h;
import p087E.C0911a;
import p089E1.C0953M;
import p116F7.C1322e;
import p116F7.C1324g;
import p149Gj.C1715f;
import p170I.C2052F0;
import p170I.C2054G0;
import p220K7.C3242a;
import p262M9.InterfaceC3668m;
import p263Ma.C3676a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p296O2.C4315j;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p388Sa.C5802g0;
import p389Sb.C5852E1;
import p389Sb.C6157v;
import p389Sb.C6164w;
import p418U.C6517c;
import p508Yb.AbstractC7972f;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;", "LYb/f;", "LM9/m;", "<init>", "()V", "LSa/g0;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsSubscriptionFragment extends AbstractC7972f implements InterfaceC3668m {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f50647h = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50648a;

    /* JADX INFO: renamed from: b */
    public ManageSubscriptionsBaseVM f50649b;

    /* JADX INFO: renamed from: c */
    public boolean f50650c;

    /* JADX INFO: renamed from: d */
    public boolean f50651d;

    /* JADX INFO: renamed from: e */
    public final C1322e f50652e;

    /* JADX INFO: renamed from: f */
    public final C6164w f50653f;

    /* JADX INFO: renamed from: g */
    public final C1324g f50654g;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1", m24904f = "AccountSettingsSubscriptionFragment.kt", m24905l = {C13449BR.isFirst}, m24906m = "invokeSuspend")
    public static final class C14831a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50655a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1$1", m24904f = "AccountSettingsSubscriptionFragment.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50657a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AccountSettingsSubscriptionFragment f50658b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26181a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AccountSettingsSubscriptionFragment f50659a;

                public C26181a(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment) {
                    this.f50659a = accountSettingsSubscriptionFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    InterfaceC15101c interfaceC15101c = (InterfaceC15101c) obj;
                    int i10 = AccountSettingsSubscriptionFragment.f50647h;
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f50659a;
                    accountSettingsSubscriptionFragment.m18985s1().onChangeHandled(interfaceC15101c);
                    Objects.toString(interfaceC15101c);
                    if (C19981l.m26521c(interfaceC15101c, InterfaceC15101c.b.f51374a)) {
                        C0953M.m1666g(accountSettingsSubscriptionFragment).m6721f();
                    } else if (interfaceC15101c instanceof InterfaceC15101c.c) {
                        String str = ((InterfaceC15101c.c) interfaceC15101c).f51375a;
                        ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMM5702a = C3676a.a.m5702a(activityC9033tRequireActivity);
                        if (manageSubscriptionsBaseVMM5702a != null) {
                            if (manageSubscriptionsBaseVMM5702a != accountSettingsSubscriptionFragment.f50649b) {
                                accountSettingsSubscriptionFragment.f50649b = manageSubscriptionsBaseVMM5702a;
                                manageSubscriptionsBaseVMM5702a.parseArguments(accountSettingsSubscriptionFragment.getArguments());
                                accountSettingsSubscriptionFragment.m18986t1(manageSubscriptionsBaseVMM5702a);
                            }
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(true);
                            if (manageSubscriptionsBaseVMM5702a.isReady()) {
                                manageSubscriptionsBaseVMM5702a.loadSubscriptionData();
                            } else {
                                manageSubscriptionsBaseVMM5702a.restartService();
                                AbstractC9138H<Boolean> isReadyLiveData = manageSubscriptionsBaseVMM5702a.getIsReadyLiveData();
                                isReadyLiveData.observe(accountSettingsSubscriptionFragment.getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$loadSubscriptions$1(isReadyLiveData, manageSubscriptionsBaseVMM5702a));
                            }
                        }
                    } else {
                        if (!C19981l.m26521c(interfaceC15101c, InterfaceC15101c.a.f51373a)) {
                            throw new C8537n();
                        }
                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50649b;
                        if (manageSubscriptionsBaseVM != null) {
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(true);
                            manageSubscriptionsBaseVM.loadSubscriptionData();
                        }
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50658b = accountSettingsSubscriptionFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f50658b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50657a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    int i11 = AccountSettingsSubscriptionFragment.f50647h;
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f50658b;
                    InterfaceC4899x0<InterfaceC15101c> pendingChange = accountSettingsSubscriptionFragment.m18985s1().getPendingChange();
                    C26181a c26181a = new C26181a(accountSettingsSubscriptionFragment);
                    this.f50657a = 1;
                    Object objCollect = pendingChange.collect(new C4853a0.a(c26181a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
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

        public C14831a(Continuation<? super C14831a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionFragment.this.new C14831a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14831a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50655a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = AccountSettingsSubscriptionFragment.this;
                InterfaceC9131C viewLifecycleOwner = accountSettingsSubscriptionFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(accountSettingsSubscriptionFragment, null);
                this.f50655a = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$render$1", m24904f = "AccountSettingsSubscriptionFragment.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m24906m = "invokeSuspend")
    public static final class C14832b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50660a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ManageSubscriptionsBaseVM f50661b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AccountSettingsSubscriptionFragment f50662c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14832b(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM, AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super C14832b> continuation) {
            super(2, continuation);
            this.f50661b = manageSubscriptionsBaseVM;
            this.f50662c = accountSettingsSubscriptionFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14832b(this.f50661b, this.f50662c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14832b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, android.content.Context, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
            List<SubscriptionDetail> list;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50660a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f50660a = 1;
                if (C15500I0.m19347l(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = this.f50661b;
            List<SubscriptionDetail> listSubscriptionsList = manageSubscriptionsBaseVM2.subscriptionsList();
            String showDetailsForSubscription = manageSubscriptionsBaseVM2.getShowDetailsForSubscription();
            AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f50662c;
            if (showDetailsForSubscription == null && (list = listSubscriptionsList) != null && !list.isEmpty()) {
                int i11 = AccountSettingsSubscriptionFragment.f50647h;
                accountSettingsSubscriptionFragment.m18985s1().showSubscriptionList(listSubscriptionsList);
                return Unit.f64582a;
            }
            C3242a currentSubscriptionUIDetails = manageSubscriptionsBaseVM2.getCurrentSubscriptionUIDetails();
            if (currentSubscriptionUIDetails == null) {
                int i12 = AccountSettingsSubscriptionFragment.f50647h;
                Object activity = accountSettingsSubscriptionFragment.getActivity();
                ?? r10 = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (r10 != 0) {
                    if (C15502J0.m19364h(r10, "subscribe")) {
                        r10.m15658W(new C15504K0("subscribe"));
                    } else {
                        r10.m15653s0(C15502J0.m19361e(r10, "subscriptionoffers", "offers", null, "settings", null), 1001);
                    }
                }
                accountSettingsSubscriptionFragment.m18985s1().setLoading(false);
                return Unit.f64582a;
            }
            int i13 = AccountSettingsSubscriptionFragment.f50647h;
            accountSettingsSubscriptionFragment.m18985s1().showSubscriptionDetails(currentSubscriptionUIDetails, manageSubscriptionsBaseVM2.getOffersUIDetails(), manageSubscriptionsBaseVM2.getCancelSubUIDetails(), manageSubscriptionsBaseVM2.showRenewalOptions());
            if (!accountSettingsSubscriptionFragment.f50651d && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50649b) != null) {
                Uri studentVerificationTokens = manageSubscriptionsBaseVM.getStudentVerificationTokens();
                if ((studentVerificationTokens != null ? studentVerificationTokens.getQuery() : null) != null) {
                    accountSettingsSubscriptionFragment.f50651d = true;
                    String studentOfferId = manageSubscriptionsBaseVM.getStudentOfferId();
                    if (studentOfferId != null) {
                        accountSettingsSubscriptionFragment.f50653f.invoke(studentOfferId);
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14833c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14833c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AccountSettingsSubscriptionFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14834d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14833c f50664a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14834d(C14833c c14833c) {
            super(0);
            this.f50664a = c14833c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50664a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14835e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50665a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14835e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50665a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50665a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14836f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14836f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50666a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50666a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14837g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50668b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14837g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50668b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50668b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AccountSettingsSubscriptionFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountSettingsSubscriptionFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14834d(new C14833c()));
        this.f50648a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AccountSettingsSubscriptionViewModel.class), new C14835e(interfaceC8534kM11030a), new C14836f(interfaceC8534kM11030a), new C14837g(interfaceC8534kM11030a));
        this.f50652e = new C1322e(this, 4);
        this.f50653f = new C6164w(this, 3);
        this.f50654g = new C1324g(this, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(365834250);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m18985s1().getState(), interfaceC25604n);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(InterfaceC4280i.a.f14547a, c20704wM2927m, 0.0f, 6);
        C6157v.f20766a.getClass();
        C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8445e(false, 0.0f, interfaceC25604n, C13449BR.showMoreOptionsButton, 2), C5550O0.m8143a(((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 2), interfaceC25604n);
        interfaceC25604n.mo31810P(2061943376);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M28510c) | interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C2052F0(this, 4, interfaceC25623t0M28510c);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6517c.m8768a(interfaceC4280iM2925k, null, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A, interfaceC25604n, 0, 506);
        interfaceC25604n.mo31810P(2061965992);
        if (((C5802g0) interfaceC25623t0M28510c.getValue()).f19538a) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C14967o.f50931b, interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        Uri uri;
        String query;
        super.onCreate(bundle);
        boolean z10 = false;
        this.f50650c = bundle != null && bundle.getBoolean("did_push_detail_screen");
        if (bundle != null && bundle.getBoolean("did_resume_student_verification")) {
            z10 = true;
        }
        this.f50651d = z10;
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMM5702a = C3676a.a.m5702a(activityC9033tRequireActivity);
        this.f50649b = manageSubscriptionsBaseVMM5702a;
        if (manageSubscriptionsBaseVMM5702a != null) {
            manageSubscriptionsBaseVMM5702a.parseArguments(getArguments());
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = this.f50649b;
        if (manageSubscriptionsBaseVM == null) {
            return;
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("url") : null;
        if (string == null || string.length() == 0 || (query = (uri = Uri.parse(string)).getQuery()) == null || query.length() == 0) {
            return;
        }
        manageSubscriptionsBaseVM.setStudentVerificationTokens(uri);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("did_push_detail_screen", this.f50650c);
        outState.putBoolean("did_resume_student_verification", this.f50651d);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = this.f50649b;
        if (manageSubscriptionsBaseVM == null) {
            C0953M.m1666g(this).m6721f();
            return;
        }
        if (this.f50650c) {
            Bundle arguments = getArguments();
            if ((arguments != null ? arguments.getString("show_subscription_detail") : null) == null) {
                this.f50650c = false;
                manageSubscriptionsBaseVM.clearDetailsFragmentParams();
            }
        }
        m18985s1().setLoading(true);
        String showDetailsForSubscription = manageSubscriptionsBaseVM.getShowDetailsForSubscription();
        if (showDetailsForSubscription != null) {
            manageSubscriptionsBaseVM.loadSubscriptionDetails(showDetailsForSubscription);
        } else if (manageSubscriptionsBaseVM.isReady()) {
            manageSubscriptionsBaseVM.loadSubscriptionData();
        } else {
            manageSubscriptionsBaseVM.restartService();
            AbstractC9138H<Boolean> isReadyLiveData = manageSubscriptionsBaseVM.getIsReadyLiveData();
            isReadyLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$loadSubscriptions$1(isReadyLiveData, manageSubscriptionsBaseVM));
        }
        m18986t1(manageSubscriptionsBaseVM);
        m18985s1().observeSubscriptionChanges();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14831a(null), 3);
    }

    /* JADX INFO: renamed from: s1 */
    public final AccountSettingsSubscriptionViewModel m18985s1() {
        return (AccountSettingsSubscriptionViewModel) this.f50648a.getValue();
    }

    /* JADX INFO: renamed from: t1 */
    public final void m18986t1(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        manageSubscriptionsBaseVM.getSubscriptionsLiveData().observe(getViewLifecycleOwner(), new C14838x67c62faa(new C2054G0(this, 2, manageSubscriptionsBaseVM)));
        manageSubscriptionsBaseVM.getSubscriptionDetailLiveData().observe(getViewLifecycleOwner(), new C14838x67c62faa(new C0315g(this, 3, manageSubscriptionsBaseVM)));
        MutableLiveData<Pair<Integer, Bundle>> pageAction = manageSubscriptionsBaseVM.getPageAction();
        if (pageAction != null) {
            pageAction.observe(getViewLifecycleOwner(), new C14838x67c62faa(new C13881s(this, 1, manageSubscriptionsBaseVM)));
        }
        MutableLiveData<Integer> fusePurchaseResultLiveData = manageSubscriptionsBaseVM.getFusePurchaseResultLiveData();
        if (fusePurchaseResultLiveData != null) {
            fusePurchaseResultLiveData.observe(getViewLifecycleOwner(), new C14838x67c62faa(new C10828J1(this, 1, manageSubscriptionsBaseVM)));
        }
        SingleLiveEventObservable<C15504K0> partnerBuyParamsLiveData = manageSubscriptionsBaseVM.getPartnerBuyParamsLiveData();
        if (partnerBuyParamsLiveData != null) {
            partnerBuyParamsLiveData.observe(getViewLifecycleOwner(), new C14838x67c62faa(new C0753h(this, 5, manageSubscriptionsBaseVM)));
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m18987u1(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        if (manageSubscriptionsBaseVM != this.f50649b) {
            return;
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14832b(manageSubscriptionsBaseVM, this, null), 3);
    }
}
