package com.apple.android.music.social.fragments.onboarding;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0314f0;
import p048C4.C0558f;
import p137G7.C1578f;
import p234L0.C3411d;
import p388Sa.C5809n;
import p388Sa.C5811p;
import p437V.C6928b0;
import p507Y9.C7954e;
import p508Yb.AbstractC7971e;
import p567b9.C9870W;
import p581cb.C10276w0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;", "LYb/e;", "<init>", "()V", "", PersonalSocialProfile.Attribute.IS_PRIVATE, "isContactsCheckAllowed", PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, "isLoading", "showError", "Lcom/apple/android/music/common/T0;", "", "updateResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacySetupStepFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51512e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15171a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15171a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return PrivacySetupStepFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15172b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15171a f51514a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15172b(C15171a c15171a) {
            super(0);
            this.f51514a = c15171a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51514a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15173c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51515a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15173c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51515a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51515a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15174d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51516a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15174d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51516a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51516a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15175e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51518b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15175e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51518b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51518b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = PrivacySetupStepFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PrivacySetupStepFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15172b(new C15171a()));
        this.f51512e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfilePrivacySetupViewModel.class), new C15173c(interfaceC8534kM11030a), new C15174d(interfaceC8534kM11030a), new C15175e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: g1 */
    public static final void m19149g1(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        InterfaceC25623t0 interfaceC25623t0;
        Object obj;
        final InterfaceC25623t0 interfaceC25623t1;
        final InterfaceC25623t0 interfaceC25623t2;
        final InterfaceC25623t0 interfaceC25623t3;
        interfaceC25604n.mo31810P(-1092079666);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(-1308540673);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj2) {
            objMo31795A = new C5809n(4);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t4 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC25604n.mo31810P(-1308538113);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj2) {
            objMo31795A2 = new C7954e(2);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t5 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, interfaceC25604n, 48);
        Object[] objArr3 = new Object[0];
        interfaceC25604n.mo31810P(-1308535520);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj2) {
            objMo31795A3 = new C6928b0(2);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) C3411d.m5323d(objArr3, (InterfaceC21222a) objMo31795A3, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(-1308533879);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (objMo31795A4 == obj2) {
            objMo31795A4 = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        final InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) objMo31795A4;
        Object objM3c = C0001b.m3c(interfaceC25604n, -1308531959);
        if (objM3c == obj2) {
            objM3c = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC25623t0 interfaceC25623t8 = (InterfaceC25623t0) objM3c;
        interfaceC25604n.mo31804J();
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-1308526628);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A5 == obj2) {
            objMo31795A5 = new C15195j(this, null);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A5, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(((SocialProfilePrivacySetupViewModel) this.f51512e.getValue()).getUpdateResult(), interfaceC25604n);
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
        interfaceC25604n.mo31810P(-1308522119);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g) | interfaceC25604n.mo31797C(this);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A6 == obj2) {
            interfaceC25623t0 = interfaceC25623t8;
            Object c15196k = new C15196k(this, interfaceC25623t0M16722g, interfaceC25623t7, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(c15196k);
            objMo31795A6 = c15196k;
        } else {
            interfaceC25623t0 = interfaceC25623t8;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t0, (InterfaceC21237p) objMo31795A6, interfaceC25604n);
        boolean zBooleanValue = ((Boolean) interfaceC25623t4.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC25623t6.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) interfaceC25623t5.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) interfaceC25623t7.getValue()).booleanValue();
        boolean zBooleanValue5 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
        interfaceC25604n.mo31810P(-1308499093);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A7 == obj2) {
            objMo31795A7 = new C5811p(this, 6);
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1308496839);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t4);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A8 == obj2) {
            objMo31795A8 = new C1578f(interfaceC25623t4, 3);
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A8;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1308494745);
        boolean zMo31809O3 = interfaceC25604n.mo31809O(interfaceC25623t6);
        Object objMo31795A9 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A9 == obj2) {
            objMo31795A9 = new C0314f0(interfaceC25623t6, 6);
            interfaceC25604n.mo31830t(objMo31795A9);
        }
        InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A9;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1308492250);
        boolean zMo31809O4 = interfaceC25604n.mo31809O(interfaceC25623t5);
        Object objMo31795A10 = interfaceC25604n.mo31795A();
        if (zMo31809O4 || objMo31795A10 == obj2) {
            objMo31795A10 = new C9870W(interfaceC25623t5, 1);
            interfaceC25604n.mo31830t(objMo31795A10);
        }
        InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A10;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1308490329);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t4) | interfaceC25604n.mo31809O(interfaceC25623t6) | interfaceC25604n.mo31809O(interfaceC25623t5);
        Object objMo31795A11 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A11 == obj2) {
            final InterfaceC25623t0 interfaceC25623t9 = interfaceC25623t0;
            obj = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.h
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25623t9.setValue(Boolean.FALSE);
                    interfaceC25623t7.setValue(Boolean.TRUE);
                    ((SocialProfilePrivacySetupViewModel) this.f51565a.f51512e.getValue()).commitPrivacyAndOnboard(((Boolean) interfaceC25623t4.getValue()).booleanValue(), ((Boolean) interfaceC25623t6.getValue()).booleanValue(), ((Boolean) interfaceC25623t5.getValue()).booleanValue());
                    return Unit.f64582a;
                }
            };
            interfaceC25623t1 = interfaceC25623t4;
            interfaceC25623t2 = interfaceC25623t6;
            interfaceC25623t3 = interfaceC25623t5;
            interfaceC25604n.mo31830t(obj);
        } else {
            obj = objMo31795A11;
            interfaceC25623t1 = interfaceC25623t4;
            interfaceC25623t3 = interfaceC25623t5;
            interfaceC25623t2 = interfaceC25623t6;
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) obj;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1308483323);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t1) | interfaceC25604n.mo31809O(interfaceC25623t2) | interfaceC25604n.mo31809O(interfaceC25623t3);
        Object objMo31795A12 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A12 == obj2) {
            Object obj3 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.i
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25623t7.setValue(Boolean.TRUE);
                    ((SocialProfilePrivacySetupViewModel) this.f51571a.f51512e.getValue()).commitPrivacyAndOnboard(((Boolean) interfaceC25623t1.getValue()).booleanValue(), ((Boolean) interfaceC25623t2.getValue()).booleanValue(), ((Boolean) interfaceC25623t3.getValue()).booleanValue());
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj3);
            objMo31795A12 = obj3;
        }
        interfaceC25604n.mo31804J();
        C10276w0.m14755e(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, interfaceC21222a, interfaceC21233l, interfaceC21233l2, interfaceC21233l3, interfaceC21222a2, (InterfaceC21222a) objMo31795A12, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "socialOnboardingPrivacy";
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }
}
