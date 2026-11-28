package com.apple.android.music.settings2.fragment;

import Ba.C0964g;
import E1.M;
import F7.C1126e;
import F7.C1128g;
import I.F0;
import I.G0;
import Nj.C1699g;
import Qj.C1822a0;
import Qj.InterfaceC1833h;
import Qj.x0;
import S.O0;
import S.T0;
import Sb.C2298v;
import Sb.C2305w;
import Sb.E1;
import U.C2403c;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.P;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.fragment.J1;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3964s;
import com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;", "LYb/f;", "LM9/m;", "<init>", "()V", "LSa/g0;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment extends Yb.f implements M9.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f49278h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ManageSubscriptionsBaseVM f49280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1126e f49283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2305w f49284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1128g f49285g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1", f = "AccountSettingsSubscriptionFragment.kt", l = {BR.isFirst}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49286a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1$1", f = "AccountSettingsSubscriptionFragment.kt", l = {BR.isFloatingSearchBarHidden}, m = "invokeSuspend")
        public static final class C0575a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49288a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsSubscriptionFragment f49289b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0576a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ AccountSettingsSubscriptionFragment f49290a;

                public C0576a(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment) {
                    this.f49290a = accountSettingsSubscriptionFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    com.apple.android.music.settings2.model.c cVar = (com.apple.android.music.settings2.model.c) obj;
                    int i10 = AccountSettingsSubscriptionFragment.f49278h;
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f49290a;
                    accountSettingsSubscriptionFragment.s1().onChangeHandled(cVar);
                    Objects.toString(cVar);
                    if (kotlin.jvm.internal.l.c(cVar, com.apple.android.music.settings2.model.c.b.f50003a)) {
                        M.g(accountSettingsSubscriptionFragment).f();
                    } else if (cVar instanceof com.apple.android.music.settings2.model.c.C0603c) {
                        String str = ((com.apple.android.music.settings2.model.c.C0603c) cVar).f50004a;
                        ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMA = Ma.a.C0116a.a(activityC2871tRequireActivity);
                        if (manageSubscriptionsBaseVMA != null) {
                            if (manageSubscriptionsBaseVMA != accountSettingsSubscriptionFragment.f49280b) {
                                accountSettingsSubscriptionFragment.f49280b = manageSubscriptionsBaseVMA;
                                manageSubscriptionsBaseVMA.parseArguments(accountSettingsSubscriptionFragment.getArguments());
                                accountSettingsSubscriptionFragment.t1(manageSubscriptionsBaseVMA);
                            }
                            accountSettingsSubscriptionFragment.s1().setLoading(true);
                            if (manageSubscriptionsBaseVMA.isReady()) {
                                manageSubscriptionsBaseVMA.loadSubscriptionData();
                            } else {
                                manageSubscriptionsBaseVMA.restartService();
                                H<Boolean> isReadyLiveData = manageSubscriptionsBaseVMA.getIsReadyLiveData();
                                isReadyLiveData.observe(accountSettingsSubscriptionFragment.getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$loadSubscriptions$1(isReadyLiveData, manageSubscriptionsBaseVMA));
                            }
                        }
                    } else {
                        if (!kotlin.jvm.internal.l.c(cVar, com.apple.android.music.settings2.model.c.a.f50002a)) {
                            throw new p020ai.n();
                        }
                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49280b;
                        if (manageSubscriptionsBaseVM != null) {
                            accountSettingsSubscriptionFragment.s1().setLoading(true);
                            manageSubscriptionsBaseVM.loadSubscriptionData();
                        }
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0575a(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super C0575a> continuation) {
                super(2, continuation);
                this.f49289b = accountSettingsSubscriptionFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0575a(this.f49289b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0575a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49288a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    int i11 = AccountSettingsSubscriptionFragment.f49278h;
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f49289b;
                    x0<com.apple.android.music.settings2.model.c> pendingChange = accountSettingsSubscriptionFragment.s1().getPendingChange();
                    C0576a c0576a = new C0576a(accountSettingsSubscriptionFragment);
                    this.f49288a = 1;
                    Object objCollect = pendingChange.collect(new C1822a0.a(c0576a), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f62964a;
                    }
                    if (objCollect == obj2) {
                        return obj2;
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

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49286a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = AccountSettingsSubscriptionFragment.this;
                androidx.lifecycle.C viewLifecycleOwner = accountSettingsSubscriptionFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                C0575a c0575a = new C0575a(accountSettingsSubscriptionFragment, null);
                this.f49286a = 1;
                if (P.b(viewLifecycleOwner, bVar, c0575a, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$render$1", f = "AccountSettingsSubscriptionFragment.kt", l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ManageSubscriptionsBaseVM f49292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AccountSettingsSubscriptionFragment f49293c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM, AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f49292b = manageSubscriptionsBaseVM;
            this.f49293c = accountSettingsSubscriptionFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f49292b, this.f49293c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, android.content.Context, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
            List<SubscriptionDetail> list;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49291a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f49291a = 1;
                if (I0.l(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = this.f49292b;
            List<SubscriptionDetail> listSubscriptionsList = manageSubscriptionsBaseVM2.subscriptionsList();
            String showDetailsForSubscription = manageSubscriptionsBaseVM2.getShowDetailsForSubscription();
            AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f49293c;
            if (showDetailsForSubscription == null && (list = listSubscriptionsList) != null && !list.isEmpty()) {
                int i11 = AccountSettingsSubscriptionFragment.f49278h;
                accountSettingsSubscriptionFragment.s1().showSubscriptionList(listSubscriptionsList);
                return Unit.f62964a;
            }
            K7.a currentSubscriptionUIDetails = manageSubscriptionsBaseVM2.getCurrentSubscriptionUIDetails();
            if (currentSubscriptionUIDetails == null) {
                int i12 = AccountSettingsSubscriptionFragment.f49278h;
                Object activity = accountSettingsSubscriptionFragment.getActivity();
                ?? r10 = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (r10 != 0) {
                    if (J0.h(r10, "subscribe")) {
                        r10.W(new K0("subscribe"));
                    } else {
                        r10.s0(J0.e(r10, "subscriptionoffers", "offers", null, "settings", null), 1001);
                    }
                }
                accountSettingsSubscriptionFragment.s1().setLoading(false);
                return Unit.f62964a;
            }
            int i13 = AccountSettingsSubscriptionFragment.f49278h;
            accountSettingsSubscriptionFragment.s1().showSubscriptionDetails(currentSubscriptionUIDetails, manageSubscriptionsBaseVM2.getOffersUIDetails(), manageSubscriptionsBaseVM2.getCancelSubUIDetails(), manageSubscriptionsBaseVM2.showRenewalOptions());
            if (!accountSettingsSubscriptionFragment.f49282d && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49280b) != null) {
                Uri studentVerificationTokens = manageSubscriptionsBaseVM.getStudentVerificationTokens();
                if ((studentVerificationTokens != null ? studentVerificationTokens.getQuery() : null) != null) {
                    accountSettingsSubscriptionFragment.f49282d = true;
                    String studentOfferId = manageSubscriptionsBaseVM.getStudentOfferId();
                    if (studentOfferId != null) {
                        accountSettingsSubscriptionFragment.f49284f.invoke(studentOfferId);
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AccountSettingsSubscriptionFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f49295a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f49295a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49295a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49296a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49296a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49296a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49297a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49297a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49297a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49299b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49299b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49299b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AccountSettingsSubscriptionFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountSettingsSubscriptionFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new d(new c()));
        this.f49279a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AccountSettingsSubscriptionViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
        this.f49283e = new C1126e(this, 4);
        this.f49284f = new C2305w(this, 3);
        this.f49285g = new C1128g(this, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(365834250);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getState(), interfaceC6988n);
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        O0.i iVarK = Gj.f.k(O0.i.a.f14365a, c5525wM, 0.0f, 6);
        C2298v.f20504a.getClass();
        T0 t0J = O2.j.j(C2298v.e(false, 0.0f, interfaceC6988n, BR.showMoreOptionsButton, 2), O0.a(((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 2), interfaceC6988n);
        interfaceC6988n.P(2061943376);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C) | interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new F0(this, 4, interfaceC7000t0C);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2403c.a(iVarK, null, t0J, null, null, null, false, null, (p308oi.l) objA, interfaceC6988n, 0, 506);
        interfaceC6988n.P(2061965992);
        if (((Sa.g0) interfaceC7000t0C.getValue()).f19291a) {
            E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        p506z0.F.a(Rb.n.f17007b.b(c5525wM), o.f49560b, interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        Uri uri;
        String query;
        super.onCreate(bundle);
        boolean z10 = false;
        this.f49281c = bundle != null && bundle.getBoolean("did_push_detail_screen");
        if (bundle != null && bundle.getBoolean("did_resume_student_verification")) {
            z10 = true;
        }
        this.f49282d = z10;
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMA = Ma.a.C0116a.a(activityC2871tRequireActivity);
        this.f49280b = manageSubscriptionsBaseVMA;
        if (manageSubscriptionsBaseVMA != null) {
            manageSubscriptionsBaseVMA.parseArguments(getArguments());
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = this.f49280b;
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

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("did_push_detail_screen", this.f49281c);
        outState.putBoolean("did_resume_student_verification", this.f49282d);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = this.f49280b;
        if (manageSubscriptionsBaseVM == null) {
            M.g(this).f();
            return;
        }
        if (this.f49281c) {
            Bundle arguments = getArguments();
            if ((arguments != null ? arguments.getString("show_subscription_detail") : null) == null) {
                this.f49281c = false;
                manageSubscriptionsBaseVM.clearDetailsFragmentParams();
            }
        }
        s1().setLoading(true);
        String showDetailsForSubscription = manageSubscriptionsBaseVM.getShowDetailsForSubscription();
        if (showDetailsForSubscription != null) {
            manageSubscriptionsBaseVM.loadSubscriptionDetails(showDetailsForSubscription);
        } else if (manageSubscriptionsBaseVM.isReady()) {
            manageSubscriptionsBaseVM.loadSubscriptionData();
        } else {
            manageSubscriptionsBaseVM.restartService();
            H<Boolean> isReadyLiveData = manageSubscriptionsBaseVM.getIsReadyLiveData();
            isReadyLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$loadSubscriptions$1(isReadyLiveData, manageSubscriptionsBaseVM));
        }
        t1(manageSubscriptionsBaseVM);
        s1().observeSubscriptionChanges();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(null), 3);
    }

    public final AccountSettingsSubscriptionViewModel s1() {
        return (AccountSettingsSubscriptionViewModel) this.f49279a.getValue();
    }

    public final void t1(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        manageSubscriptionsBaseVM.getSubscriptionsLiveData().observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0(new G0(this, 2, manageSubscriptionsBaseVM)));
        manageSubscriptionsBaseVM.getSubscriptionDetailLiveData().observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0(new C0964g(this, 3, manageSubscriptionsBaseVM)));
        MutableLiveData<Pair<Integer, Bundle>> pageAction = manageSubscriptionsBaseVM.getPageAction();
        if (pageAction != null) {
            pageAction.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0(new C3964s(this, 1, manageSubscriptionsBaseVM)));
        }
        MutableLiveData<Integer> fusePurchaseResultLiveData = manageSubscriptionsBaseVM.getFusePurchaseResultLiveData();
        if (fusePurchaseResultLiveData != null) {
            fusePurchaseResultLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0(new J1(this, 1, manageSubscriptionsBaseVM)));
        }
        SingleLiveEventObservable<K0> partnerBuyParamsLiveData = manageSubscriptionsBaseVM.getPartnerBuyParamsLiveData();
        if (partnerBuyParamsLiveData != null) {
            partnerBuyParamsLiveData.observe(getViewLifecycleOwner(), new AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0(new D1.h(this, 5, manageSubscriptionsBaseVM)));
        }
    }

    public final void u1(ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        if (manageSubscriptionsBaseVM != this.f49280b) {
            return;
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new b(manageSubscriptionsBaseVM, this, null), 3);
    }
}
