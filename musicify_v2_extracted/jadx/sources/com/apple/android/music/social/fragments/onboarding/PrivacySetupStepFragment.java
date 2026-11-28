package com.apple.android.music.social.fragments.onboarding;

import Sa.C2140n;
import Sa.C2142p;
import V.b0;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.common.T0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.social.viewmodel.SocialProfilePrivacySetupViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p033b9.W;
import p057cb.C3194w0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;", "LYb/e;", "<init>", "()V", "", PersonalSocialProfile.Attribute.IS_PRIVATE, "isContactsCheckAllowed", PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, "isLoading", "showError", "Lcom/apple/android/music/common/T0;", "", "updateResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivacySetupStepFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50141e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PrivacySetupStepFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50143a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50143a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50143a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50144a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50144a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50144a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50145a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50145a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50145a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50147b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50147b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50147b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = PrivacySetupStepFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PrivacySetupStepFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50141e = a0.a(this, G.f62970a.b(SocialProfilePrivacySetupViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public static final void g1(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        InterfaceC7000t0 interfaceC7000t0;
        Object obj;
        final InterfaceC7000t0 interfaceC7000t1;
        final InterfaceC7000t0 interfaceC7000t2;
        final InterfaceC7000t0 interfaceC7000t3;
        interfaceC6988n.P(-1092079666);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(-1308540673);
        Object objA = interfaceC6988n.A();
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (objA == obj2) {
            objA = new C2140n(4);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t4 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC6988n.P(-1308538113);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj2) {
            objA2 = new Y9.e(2);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t5 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, interfaceC6988n, 48);
        Object[] objArr3 = new Object[0];
        interfaceC6988n.P(-1308535520);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj2) {
            objA3 = new b0(2);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) L0.d.d(objArr3, (p308oi.a) objA3, interfaceC6988n, 48);
        interfaceC6988n.P(-1308533879);
        Object objA4 = interfaceC6988n.A();
        if (objA4 == obj2) {
            objA4 = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA4);
        }
        final InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) objA4;
        Object objC = A.b.c(interfaceC6988n, -1308531959);
        if (objC == obj2) {
            objC = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objC);
        }
        InterfaceC7000t0 interfaceC7000t8 = (InterfaceC7000t0) objC;
        interfaceC6988n.J();
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-1308526628);
        boolean zC = interfaceC6988n.C(this);
        Object objA5 = interfaceC6988n.A();
        if (zC || objA5 == obj2) {
            objA5 = new j(this, null);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA5, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((SocialProfilePrivacySetupViewModel) this.f50141e.getValue()).getUpdateResult(), interfaceC6988n);
        T0 t9 = (T0) interfaceC7000t0G.getValue();
        interfaceC6988n.P(-1308522119);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G) | interfaceC6988n.C(this);
        Object objA6 = interfaceC6988n.A();
        if (zO || objA6 == obj2) {
            interfaceC7000t0 = interfaceC7000t8;
            Object kVar = new k(this, interfaceC7000t0G, interfaceC7000t7, interfaceC7000t0, null);
            interfaceC6988n.t(kVar);
            objA6 = kVar;
        } else {
            interfaceC7000t0 = interfaceC7000t8;
        }
        interfaceC6988n.J();
        V.g(t9, (p308oi.p) objA6, interfaceC6988n);
        boolean zBooleanValue = ((Boolean) interfaceC7000t4.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC7000t6.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) interfaceC7000t5.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) interfaceC7000t7.getValue()).booleanValue();
        boolean zBooleanValue5 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
        interfaceC6988n.P(-1308499093);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA7 = interfaceC6988n.A();
        if (zC2 || objA7 == obj2) {
            objA7 = new C2142p(this, 6);
            interfaceC6988n.t(objA7);
        }
        p308oi.a aVar = (p308oi.a) objA7;
        interfaceC6988n.J();
        interfaceC6988n.P(-1308496839);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t4);
        Object objA8 = interfaceC6988n.A();
        if (zO2 || objA8 == obj2) {
            objA8 = new G7.f(interfaceC7000t4, 3);
            interfaceC6988n.t(objA8);
        }
        p308oi.l lVar = (p308oi.l) objA8;
        interfaceC6988n.J();
        interfaceC6988n.P(-1308494745);
        boolean zO3 = interfaceC6988n.O(interfaceC7000t6);
        Object objA9 = interfaceC6988n.A();
        if (zO3 || objA9 == obj2) {
            objA9 = new Ba.f0(interfaceC7000t6, 6);
            interfaceC6988n.t(objA9);
        }
        p308oi.l lVar2 = (p308oi.l) objA9;
        interfaceC6988n.J();
        interfaceC6988n.P(-1308492250);
        boolean zO4 = interfaceC6988n.O(interfaceC7000t5);
        Object objA10 = interfaceC6988n.A();
        if (zO4 || objA10 == obj2) {
            objA10 = new W(interfaceC7000t5, 1);
            interfaceC6988n.t(objA10);
        }
        p308oi.l lVar3 = (p308oi.l) objA10;
        interfaceC6988n.J();
        interfaceC6988n.P(-1308490329);
        boolean zC3 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t4) | interfaceC6988n.O(interfaceC7000t6) | interfaceC6988n.O(interfaceC7000t5);
        Object objA11 = interfaceC6988n.A();
        if (zC3 || objA11 == obj2) {
            final InterfaceC7000t0 interfaceC7000t9 = interfaceC7000t0;
            obj = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.h
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC7000t9.setValue(Boolean.FALSE);
                    interfaceC7000t7.setValue(Boolean.TRUE);
                    ((SocialProfilePrivacySetupViewModel) this.f50194a.f50141e.getValue()).commitPrivacyAndOnboard(((Boolean) interfaceC7000t4.getValue()).booleanValue(), ((Boolean) interfaceC7000t6.getValue()).booleanValue(), ((Boolean) interfaceC7000t5.getValue()).booleanValue());
                    return Unit.f62964a;
                }
            };
            interfaceC7000t1 = interfaceC7000t4;
            interfaceC7000t2 = interfaceC7000t6;
            interfaceC7000t3 = interfaceC7000t5;
            interfaceC6988n.t(obj);
        } else {
            obj = objA11;
            interfaceC7000t1 = interfaceC7000t4;
            interfaceC7000t3 = interfaceC7000t5;
            interfaceC7000t2 = interfaceC7000t6;
        }
        p308oi.a aVar2 = (p308oi.a) obj;
        interfaceC6988n.J();
        interfaceC6988n.P(-1308483323);
        boolean zC4 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t1) | interfaceC6988n.O(interfaceC7000t2) | interfaceC6988n.O(interfaceC7000t3);
        Object objA12 = interfaceC6988n.A();
        if (zC4 || objA12 == obj2) {
            Object obj3 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.i
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC7000t7.setValue(Boolean.TRUE);
                    ((SocialProfilePrivacySetupViewModel) this.f50200a.f50141e.getValue()).commitPrivacyAndOnboard(((Boolean) interfaceC7000t1.getValue()).booleanValue(), ((Boolean) interfaceC7000t2.getValue()).booleanValue(), ((Boolean) interfaceC7000t3.getValue()).booleanValue());
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj3);
            objA12 = obj3;
        }
        interfaceC6988n.J();
        C3194w0.e(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, aVar, lVar, lVar2, lVar3, aVar2, (p308oi.a) objA12, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageId() {
        return "socialOnboardingPrivacy";
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageType() {
        return "Picker";
    }
}
