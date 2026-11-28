package com.apple.android.music.social.fragments;

import N5.S;
import N5.T;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.common.T0;
import com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p057cb.C3181p0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f²\u0006\u0014\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfileResult", "", "updateResult", "", "imageUrl", "name", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialPrivacyConsentFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p152h.c<String> f50052f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SocialPrivacyConsentFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50054a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50054a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50054a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50055a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50055a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50055a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50056a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50056a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50056a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50058b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50058b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50058b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SocialPrivacyConsentFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialPrivacyConsentFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50051e = a0.a(this, G.f62970a.b(SocialProfilePrivacyConfirmationViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
        p152h.c<String> cVarRegisterForActivityResult = registerForActivityResult(new p171i.e(), new G8.r(this, 7));
        kotlin.jvm.internal.l.f(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.f50052f = cVarRegisterForActivityResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1217644849);
        InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(g1().getUserProfileResult(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(g1().getUpdatePrivacyResult(), interfaceC6988n);
        interfaceC6988n.P(-564221664);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.h(null);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        Object objC = A.b.c(interfaceC6988n, -564219648);
        if (objC == obj) {
            objC = C4.f.h(null);
            interfaceC6988n.t(objC);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objC;
        interfaceC6988n.J();
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-564217323);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new i(this, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA2, interfaceC6988n);
        T0 t9 = (T0) interfaceC7000t0G.getValue();
        interfaceC6988n.P(-564214683);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == obj) {
            objA3 = new j(interfaceC7000t0G, interfaceC7000t1, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        V.g(t9, (p308oi.p) objA3, interfaceC6988n);
        T0 t10 = (T0) interfaceC7000t0G2.getValue();
        interfaceC6988n.P(-564204800);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t0G2) | interfaceC6988n.C(this);
        Object objA4 = interfaceC6988n.A();
        if (zO2 || objA4 == obj) {
            objA4 = new k(this, interfaceC7000t0G2, null);
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        V.g(t10, (p308oi.p) objA4, interfaceC6988n);
        String str = (String) interfaceC7000t0.getValue();
        String str2 = (String) interfaceC7000t1.getValue();
        interfaceC6988n.P(-564192597);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA5 = interfaceC6988n.A();
        if (zC2 || objA5 == obj) {
            objA5 = new S(this, 8);
            interfaceC6988n.t(objA5);
        }
        p308oi.a aVar = (p308oi.a) objA5;
        interfaceC6988n.J();
        interfaceC6988n.P(-564171982);
        boolean zC3 = interfaceC6988n.C(this);
        Object objA6 = interfaceC6988n.A();
        if (zC3 || objA6 == obj) {
            objA6 = new T(this, 9);
            interfaceC6988n.t(objA6);
        }
        interfaceC6988n.J();
        C3181p0.b(str, str2, aVar, (p308oi.a) objA6, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    public final SocialProfilePrivacyConfirmationViewModel g1() {
        return (SocialProfilePrivacyConfirmationViewModel) this.f50051e.getValue();
    }
}
