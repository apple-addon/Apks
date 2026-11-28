package com.apple.android.music.settings2.fragment;

import ac.C8475b;
import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.utils.C15502J0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p064Ck.C0693h0;
import p066D0.C0732b;
import p067D1.C0767v;
import p089E1.C0953M;
import p116F7.C1319b;
import p128Fj.C1464m;
import p128Fj.C1465n;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2073Q;
import p170I.C2147s0;
import p170I.C2162x0;
import p262M9.C3671p;
import p279N5.C3861P;
import p279N5.C3862Q;
import p279N5.C3863S;
import p279N5.C3864T;
import p279N5.C3869Y;
import p292Nj.InterfaceC4052G;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p298O4.C4355L;
import p345Q9.C4762f;
import p368Rb.C5068n;
import p388Sa.C5800f0;
import p389Sb.C6111o2;
import p389Sb.C6166w1;
import p485X8.C7744t;
import p508Yb.AbstractC7972f;
import p508Yb.C7967a;
import p565b7.C9820a;
import p568bc.C9916a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isLoggedIn", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "socialProfile", "", "LS9/e;", "linkedApps", "LSa/f0;", "subscriptionOfferState", "isSignOutDialogOpen", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: U */
    public static final /* synthetic */ int f50618U = 0;

    /* JADX INFO: renamed from: H */
    public final C1464m f50619H;

    /* JADX INFO: renamed from: L */
    public final C1465n f50620L;

    /* JADX INFO: renamed from: M */
    public final C0732b f50621M;

    /* JADX INFO: renamed from: Q */
    public final C6166w1 f50622Q;

    /* JADX INFO: renamed from: T */
    public final C2147s0 f50623T;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50624a;

    /* JADX INFO: renamed from: b */
    public final C4355L f50625b;

    /* JADX INFO: renamed from: c */
    public final C3863S f50626c;

    /* JADX INFO: renamed from: d */
    public final C3869Y f50627d;

    /* JADX INFO: renamed from: e */
    public final C2162x0 f50628e;

    /* JADX INFO: renamed from: f */
    public final C9820a f50629f;

    /* JADX INFO: renamed from: g */
    public final C0693h0 f50630g;

    /* JADX INFO: renamed from: h */
    public final C4762f f50631h;

    /* JADX INFO: renamed from: j */
    public final C7744t f50632j;

    /* JADX INFO: renamed from: k */
    public final C7967a f50633k;

    /* JADX INFO: renamed from: l */
    public final C3861P f50634l;

    /* JADX INFO: renamed from: x */
    public final C3862Q f50635x;

    /* JADX INFO: renamed from: y */
    public final C3864T f50636y;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14823a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14823a() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.logout);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                interfaceC25604n2.mo31810P(173274922);
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(accountSettingsFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C1319b(accountSettingsFragment, 4);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, j10, null, interfaceC25604n2, 0, 20);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14824b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14824b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.cancel);
                interfaceC25604n2.mo31810P(173296846);
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(accountSettingsFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C2042A0(accountSettingsFragment, 11);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.AccountSettingsFragment$onSubscriptionUpgradeFamilyClicked$1$1", m24904f = "AccountSettingsFragment.kt", m24905l = {C13449BR.initials}, m24906m = "invokeSuspend")
    public static final class C14825c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50639a;

        public C14825c(Continuation<? super C14825c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsFragment.this.new C14825c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14825c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50639a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20307b c20307bM1394e = C0767v.m1394e();
                    this.f50639a = 1;
                    obj = C20307b.m26789b(c20307bM1394e, null, this, 3);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Bag bag = (Bag) obj;
                AccountSettingsFragment accountSettingsFragment = AccountSettingsFragment.this;
                C19981l.m26524f(accountSettingsFragment.requireContext(), "requireContext(...)");
                new C15502J0();
                String strUrlFromPath = bag.urlFromPath(new String[]{"financeApp", "baseUrl"});
                if (strUrlFromPath == null || strUrlFromPath.length() == 0) {
                    int i11 = AccountSettingsFragment.f50618U;
                    return Unit.f64582a;
                }
                Bundle bundleM19362f = C15502J0.m19362f(strUrlFromPath.concat("subscribe-family"), "settings");
                bundleM19362f.putInt("fragment_requestcode", 1003);
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.store_page_fragment_dialog, bundleM19362f, accountSettingsFragment.f50625b, null, 8);
                return Unit.f64582a;
            } catch (CancellationException e10) {
                int i12 = AccountSettingsFragment.f50618U;
                throw e10;
            } catch (Exception unused) {
                int i13 = AccountSettingsFragment.f50618U;
                return Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14826d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14826d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AccountSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14827e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14826d f50642a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14827e(C14826d c14826d) {
            super(0);
            this.f50642a = c14826d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50642a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14828f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50643a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14828f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50643a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50643a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14829g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50644a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14829g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50644a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50644a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14830h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50646b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14830h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50646b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50646b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AccountSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14827e(new C14826d()));
        this.f50624a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AccountSettingsViewModel.class), new C14828f(interfaceC8534kM11030a), new C14829g(interfaceC8534kM11030a), new C14830h(interfaceC8534kM11030a));
        this.f50625b = new C4355L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f50626c = new C3863S(this, 6);
        this.f50627d = new C3869Y(this, 3);
        this.f50628e = new C2162x0(this, 5);
        this.f50629f = new C9820a(this, 4);
        this.f50630g = new C0693h0(this, 8);
        this.f50631h = new C4762f(this, 7);
        this.f50632j = new C7744t(this, 4);
        this.f50633k = new C7967a(this, 2);
        this.f50634l = new C3861P(this, 7);
        this.f50635x = new C3862Q(this, 6);
        this.f50636y = new C3864T(this, 7);
        this.f50619H = new C1464m(this, 8);
        this.f50620L = new C1465n(this, 7);
        int i10 = 6;
        this.f50621M = new C0732b(this, i10);
        this.f50622Q = new C6166w1(this, i10);
        this.f50623T = new C2147s0(this, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-783846460);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m18984s1().getPreferencesStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m18984s1().isLoggedIn(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m18984s1().getSocialProfile(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(m18984s1().getMusicSDKAccessList(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m18984s1().getSubscriptionOfferState(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c6 = C21844b.m28510c(m18984s1().isSignOutDialogOpen(), interfaceC25604n);
        boolean zBooleanValue = ((Boolean) interfaceC25623t0M28510c2.getValue()).booleanValue();
        AbstractC4310e abstractC4310e = (AbstractC4310e) interfaceC25623t0M28510c.getValue();
        List list = (List) interfaceC25623t0M28510c4.getValue();
        PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) interfaceC25623t0M28510c3.getValue();
        C5800f0 c5800f0 = (C5800f0) interfaceC25623t0M28510c5.getValue();
        interfaceC25604n.mo31810P(1475996054);
        boolean zMo31813c = interfaceC25604n.mo31813c(zBooleanValue) | interfaceC25604n.mo31809O(abstractC4310e) | interfaceC25604n.mo31809O(list) | interfaceC25604n.mo31809O(personalSocialProfile) | interfaceC25604n.mo31809O(c5800f0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31813c || objMo31795A == c26305a) {
            objMo31795A = m18984s1().getPreferenceItems(this.f50626c, this.f50627d, this.f50628e, this.f50629f, this.f50630g, this.f50631h, this.f50632j, this.f50633k, this.f50634l, this.f50635x, this.f50636y, this.f50619H, this.f50620L, this.f50621M, this.f50622Q, this.f50623T);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, m18984s1().getSettingsManager(), null, (AbstractC4310e) interfaceC25623t0M28510c.getValue(), C4303q.m6520s(interfaceC25604n, R.string.account_settings), 0.0f, null, null, null, interfaceC25604n, 0, 484);
        if (((Boolean) interfaceC25623t0M28510c6.getValue()).booleanValue()) {
            interfaceC25604n.mo31810P(1476046063);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C2073Q(this, 6);
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) objMo31795A2, C1853i.m3073c(-1517928591, true, new C14823a(), interfaceC25604n), null, C1853i.m3073c(1052430383, true, new C14824b(), interfaceC25604n), C14966n.f50926a, C14966n.f50927b, interfaceC25604n, 224304, 4);
        }
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m18984s1().loadInitialDataIfNeeded();
    }

    /* JADX INFO: renamed from: s1 */
    public final AccountSettingsViewModel m18984s1() {
        return (AccountSettingsViewModel) this.f50624a.getValue();
    }
}
