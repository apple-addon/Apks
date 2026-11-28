package com.apple.android.music.settings2.fragment;

import Ck.h0;
import E1.M;
import F7.C1123b;
import I.A0;
import I.C1263s0;
import I.C1273x0;
import N5.P;
import N5.Q;
import N5.S;
import N5.T;
import N5.Y;
import O4.L;
import Sb.C2253o2;
import Sb.C2307w1;
import X8.C2735t;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.ui.modal.C4116p;
import com.apple.android.music.utils.J0;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p031b7.C3063a;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isLoggedIn", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "socialProfile", "", "LS9/e;", "linkedApps", "LSa/f0;", "subscriptionOfferState", "isSignOutDialogOpen", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f49250U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Fj.m f49251H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Fj.n f49252L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final D0.b f49253M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C2307w1 f49254Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C1263s0 f49255T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f49257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f49258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f49259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1273x0 f49260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3063a f49261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0 f49262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q9.f f49263h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2735t f49264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Yb.a f49265k;
    public final P l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Q f49266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final T f49267y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.logout);
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J;
                interfaceC6988n2.P(173274922);
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                boolean zC = interfaceC6988n2.C(accountSettingsFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1123b(accountSettingsFragment, 4);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, j10, null, interfaceC6988n2, 0, 20);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.cancel);
                interfaceC6988n2.P(173296846);
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                boolean zC = interfaceC6988n2.C(accountSettingsFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new A0(accountSettingsFragment, 11);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsFragment$onSubscriptionUpgradeFamilyClicked$1$1", f = "AccountSettingsFragment.kt", l = {BR.initials}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49270a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsFragment.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49270a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p243lb.b bVarE = D1.v.e();
                    this.f49270a = 1;
                    obj = p243lb.b.b(bVarE, null, this, 3);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                Bag bag = (Bag) obj;
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                kotlin.jvm.internal.l.f(accountSettingsFragment.requireContext(), "requireContext(...)");
                new J0();
                String strUrlFromPath = bag.urlFromPath(new String[]{"financeApp", "baseUrl"});
                if (strUrlFromPath == null || strUrlFromPath.length() == 0) {
                    int i11 = AccountSettingsFragment.f49250U;
                    return Unit.f62964a;
                }
                Bundle bundleF = J0.f(strUrlFromPath.concat("subscribe-family"), "settings");
                bundleF.putInt("fragment_requestcode", 1003);
                M9.p.p(M.g(accountSettingsFragment), R.id.store_page_fragment_dialog, bundleF, accountSettingsFragment.f49257b, null, 8);
                return Unit.f62964a;
            } catch (CancellationException e10) {
                int i12 = AccountSettingsFragment.f49250U;
                throw e10;
            } catch (Exception unused) {
                int i13 = AccountSettingsFragment.f49250U;
                return Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AccountSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f49273a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f49273a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49273a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49274a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49274a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49274a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49275a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49275a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49275a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49277b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f49277b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49277b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AccountSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new e(new d()));
        this.f49256a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AccountSettingsViewModel.class), new f(kVarA), new g(kVarA), new h(kVarA));
        this.f49257b = new L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f49258c = new S(this, 6);
        this.f49259d = new Y(this, 3);
        this.f49260e = new C1273x0(this, 5);
        this.f49261f = new C3063a(this, 4);
        this.f49262g = new h0(this, 8);
        this.f49263h = new Q9.f(this, 7);
        this.f49264j = new C2735t(this, 4);
        this.f49265k = new Yb.a(this, 2);
        this.l = new P(this, 7);
        this.f49266x = new Q(this, 6);
        this.f49267y = new T(this, 7);
        this.f49251H = new Fj.m(this, 8);
        this.f49252L = new Fj.n(this, 7);
        int i10 = 6;
        this.f49253M = new D0.b(this, i10);
        this.f49254Q = new C2307w1(this, i10);
        this.f49255T = new C1263s0(this, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-783846460);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getPreferencesStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(s1().isLoggedIn(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(s1().getSocialProfile(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(s1().getMusicSDKAccessList(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(s1().getSubscriptionOfferState(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C6 = p333q3.b.c(s1().isSignOutDialogOpen(), interfaceC6988n);
        boolean zBooleanValue = ((Boolean) interfaceC7000t0C2.getValue()).booleanValue();
        O2.e eVar = (O2.e) interfaceC7000t0C.getValue();
        List list = (List) interfaceC7000t0C4.getValue();
        PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) interfaceC7000t0C3.getValue();
        Sa.f0 f0Var = (Sa.f0) interfaceC7000t0C5.getValue();
        interfaceC6988n.P(1475996054);
        boolean zC = interfaceC6988n.c(zBooleanValue) | interfaceC6988n.O(eVar) | interfaceC6988n.O(list) | interfaceC6988n.O(personalSocialProfile) | interfaceC6988n.O(f0Var);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zC || objA == c0912a) {
            objA = s1().getPreferenceItems(this.f49258c, this.f49259d, this.f49260e, this.f49261f, this.f49262g, this.f49263h, this.f49264j, this.f49265k, this.l, this.f49266x, this.f49267y, this.f49251H, this.f49252L, this.f49253M, this.f49254Q, this.f49255T);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2253o2.a((List) objA, s1().getSettingsManager(), null, (O2.e) interfaceC7000t0C.getValue(), O1.q.s(interfaceC6988n, R.string.account_settings), 0.0f, null, null, null, interfaceC6988n, 0, 484);
        if (((Boolean) interfaceC7000t0C6.getValue()).booleanValue()) {
            interfaceC6988n.P(1476046063);
            boolean zC2 = interfaceC6988n.C(this);
            Object objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new I.Q(this, 6);
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) objA2, H0.i.c(-1517928591, true, new a(), interfaceC6988n), null, H0.i.c(1052430383, true, new b(), interfaceC6988n), n.f49555a, n.f49556b, interfaceC6988n, 224304, 4);
        }
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        s1().loadInitialDataIfNeeded();
    }

    public final AccountSettingsViewModel s1() {
        return (AccountSettingsViewModel) this.f49256a.getValue();
    }
}
