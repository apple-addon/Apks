package com.apple.android.music.social.fragments.onboarding;

import Ck.h0;
import Ck.v0;
import Gj.A;
import I.Q;
import O.H;
import Rb.C1879h;
import Sb.C2266q1;
import Sb.C2279s1;
import W.C2661u;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.common.T0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.T;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p057cb.P0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\t\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;", "LYb/e;", "<init>", "()V", "", "name", PersonalSocialProfile.Attribute.HANDLE, "", "isLoading", "serverImageUrl", "originalName", "originalHandle", "Landroid/net/Uri;", "croppedImageUri", "isLoadingLive", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;", "userProfileResult", "", "updateResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileSetupStepFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2279s1 f50149f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ProfileSetupStepFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50151a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50151a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50151a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50152a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50152a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50152a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50153a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50153a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50153a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50155b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50155b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50155b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ProfileSetupStepFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ProfileSetupStepFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50148e = a0.a(this, G.f62970a.b(SocialProfileSetupViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public static final void g1(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        InterfaceC7000t0 interfaceC7000t0;
        InterfaceC7000t0 interfaceC7000t1;
        Object pVar;
        Context context;
        final ProfileSetupStepFragment profileSetupStepFragment = this;
        interfaceC6988n.P(-305930160);
        boolean z10 = false;
        Object[] objArr = new Object[0];
        interfaceC6988n.P(1812353054);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new C1879h(3);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC6988n.P(1812355038);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new Rb.k(5);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t3 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, interfaceC6988n, 48);
        interfaceC6988n.P(1812356586);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj) {
            objA3 = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA3);
        }
        final InterfaceC7000t0 interfaceC7000t4 = (InterfaceC7000t0) objA3;
        interfaceC6988n.J();
        Object[] objArr3 = new Object[0];
        interfaceC6988n.P(1812359209);
        Object objA4 = interfaceC6988n.A();
        if (objA4 == obj) {
            objA4 = new Rb.l(4);
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t5 = (InterfaceC7000t0) L0.d.d(objArr3, (p308oi.a) objA4, interfaceC6988n, 48);
        Object[] objArr4 = new Object[0];
        interfaceC6988n.P(1812361737);
        Object objA5 = interfaceC6988n.A();
        if (objA5 == obj) {
            objA5 = new H(4);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) L0.d.d(objArr4, (p308oi.a) objA5, interfaceC6988n, 48);
        Object[] objArr5 = new Object[0];
        interfaceC6988n.P(1812364329);
        Object objA6 = interfaceC6988n.A();
        if (objA6 == obj) {
            objA6 = new v0(8);
            interfaceC6988n.t(objA6);
        }
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) L0.d.d(objArr5, (p308oi.a) objA6, interfaceC6988n, 48);
        final InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(profileSetupStepFragment.h1().getPickedImageUri(), interfaceC6988n);
        if (((String) interfaceC7000t2.getValue()).length() > 0 && ((String) interfaceC7000t3.getValue()).length() > 0 && !((Boolean) interfaceC7000t4.getValue()).booleanValue()) {
            z10 = true;
        }
        final boolean z11 = z10;
        InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(profileSetupStepFragment.h1().isLoadingLiveData(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G3 = com.apple.android.music.library3.librarypin.j.g(profileSetupStepFragment.h1().getUserProfileResult(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0G4 = com.apple.android.music.library3.librarypin.j.g(profileSetupStepFragment.h1().getUpdateSocialProfileResultLiveData(), interfaceC6988n);
        Context context2 = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(1812380817);
        boolean zC = interfaceC6988n.C(profileSetupStepFragment);
        Object objA7 = interfaceC6988n.A();
        if (zC || objA7 == obj) {
            objA7 = new m(profileSetupStepFragment, null);
            interfaceC6988n.t(objA7);
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA7, interfaceC6988n);
        Boolean bool = (Boolean) interfaceC7000t0G2.getValue();
        interfaceC6988n.P(1812385393);
        boolean zO = interfaceC6988n.O(interfaceC7000t0G2);
        Object objA8 = interfaceC6988n.A();
        if (zO || objA8 == obj) {
            objA8 = new n(interfaceC7000t0G2, interfaceC7000t4, null);
            interfaceC6988n.t(objA8);
        }
        interfaceC6988n.J();
        V.g(bool, (p308oi.p) objA8, interfaceC6988n);
        T0 t9 = (T0) interfaceC7000t0G3.getValue();
        interfaceC6988n.P(1812389268);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t0G3) | interfaceC6988n.C(profileSetupStepFragment) | interfaceC6988n.O(interfaceC7000t2) | interfaceC6988n.O(interfaceC7000t6) | interfaceC6988n.O(interfaceC7000t3) | interfaceC6988n.O(interfaceC7000t7) | interfaceC6988n.O(interfaceC7000t5);
        Object objA9 = interfaceC6988n.A();
        if (zO2 || objA9 == obj) {
            Object oVar = new o(profileSetupStepFragment, interfaceC7000t0G3, interfaceC7000t4, interfaceC7000t2, interfaceC7000t6, interfaceC7000t3, interfaceC7000t7, interfaceC7000t5, null);
            interfaceC7000t0 = interfaceC7000t6;
            interfaceC7000t3 = interfaceC7000t3;
            interfaceC7000t1 = interfaceC7000t7;
            interfaceC7000t2 = interfaceC7000t2;
            interfaceC6988n.t(oVar);
            objA9 = oVar;
        } else {
            interfaceC7000t1 = interfaceC7000t7;
            interfaceC7000t0 = interfaceC7000t6;
        }
        interfaceC6988n.J();
        V.g(t9, (p308oi.p) objA9, interfaceC6988n);
        T0 t10 = (T0) interfaceC7000t0G4.getValue();
        interfaceC6988n.P(1812428880);
        boolean zO3 = interfaceC6988n.O(interfaceC7000t0G4) | interfaceC6988n.C(profileSetupStepFragment) | interfaceC6988n.C(context2) | interfaceC6988n.O(interfaceC7000t3);
        Object objA10 = interfaceC6988n.A();
        if (zO3 || objA10 == obj) {
            context = context2;
            pVar = new p(profileSetupStepFragment, context, interfaceC7000t0G4, interfaceC7000t4, interfaceC7000t3, null);
            interfaceC6988n.t(pVar);
        } else {
            pVar = objA10;
            context = context2;
        }
        interfaceC6988n.J();
        V.g(t10, (p308oi.p) pVar, interfaceC6988n);
        Comparable comparable = (((Uri) interfaceC7000t0G.getValue()) == null || kotlin.jvm.internal.l.c((Uri) interfaceC7000t0G.getValue(), Uri.EMPTY)) ? (String) interfaceC7000t5.getValue() : (Uri) interfaceC7000t0G.getValue();
        String str = (String) interfaceC7000t2.getValue();
        String str2 = (String) interfaceC7000t3.getValue();
        boolean zBooleanValue = ((Boolean) interfaceC7000t4.getValue()).booleanValue();
        interfaceC6988n.P(1812480405);
        boolean zC2 = interfaceC6988n.C(profileSetupStepFragment);
        Object objA11 = interfaceC6988n.A();
        if (zC2 || objA11 == obj) {
            objA11 = new Fj.m(profileSetupStepFragment, 10);
            interfaceC6988n.t(objA11);
        }
        p308oi.a aVar = (p308oi.a) objA11;
        interfaceC6988n.J();
        interfaceC6988n.P(1812482772);
        boolean zC3 = interfaceC6988n.c(z11) | interfaceC6988n.O(interfaceC7000t3) | interfaceC6988n.C(profileSetupStepFragment) | interfaceC6988n.O(interfaceC7000t0G) | interfaceC6988n.O(interfaceC7000t2) | interfaceC6988n.O(interfaceC7000t0) | interfaceC6988n.O(interfaceC7000t1) | interfaceC6988n.C(context);
        Object objA12 = interfaceC6988n.A();
        if (zC3 || objA12 == obj) {
            final Context context3 = context;
            final InterfaceC7000t0 interfaceC7000t8 = interfaceC7000t0;
            final InterfaceC7000t0 interfaceC7000t9 = interfaceC7000t1;
            Object obj2 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.l
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    if (!z11) {
                        return Unit.f62964a;
                    }
                    interfaceC7000t4.setValue(Boolean.TRUE);
                    String strV = A.V((String) interfaceC7000t3.getValue(), "@");
                    ProfileSetupStepFragment profileSetupStepFragment2 = profileSetupStepFragment;
                    SocialProfileSetupViewModel socialProfileSetupViewModelH1 = profileSetupStepFragment2.h1();
                    InterfaceC7000t0 interfaceC7000t10 = interfaceC7000t0G;
                    Uri uri = (Uri) interfaceC7000t10.getValue();
                    if (uri == null || uri.equals(Uri.EMPTY)) {
                        uri = null;
                    }
                    socialProfileSetupViewModelH1.setCroppedImageFileUri(uri);
                    profileSetupStepFragment2.h1().setHasProfileImageChanged((((Uri) interfaceC7000t10.getValue()) == null || kotlin.jvm.internal.l.c((Uri) interfaceC7000t10.getValue(), Uri.EMPTY)) ? false : true);
                    profileSetupStepFragment2.h1().createProfile((String) interfaceC7000t2.getValue(), strV, (String) interfaceC7000t8.getValue(), (String) interfaceC7000t9.getValue());
                    com.apple.android.music.metrics.b.t(context3, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, "socialOnboardingSetupId", null, null, p042bi.H.r(new Pair("navigateTo", "Continue to Find Contacts")));
                    return Unit.f62964a;
                }
            };
            profileSetupStepFragment = profileSetupStepFragment;
            interfaceC6988n.t(obj2);
            objA12 = obj2;
        }
        p308oi.a aVar2 = (p308oi.a) objA12;
        interfaceC6988n.J();
        interfaceC6988n.P(1812528704);
        boolean zC4 = interfaceC6988n.C(profileSetupStepFragment);
        Object objA13 = interfaceC6988n.A();
        if (zC4 || objA13 == obj) {
            objA13 = new Ck.e0(profileSetupStepFragment, 8);
            interfaceC6988n.t(objA13);
        }
        p308oi.a aVar3 = (p308oi.a) objA13;
        interfaceC6988n.J();
        interfaceC6988n.P(1812516853);
        boolean zC5 = interfaceC6988n.C(profileSetupStepFragment);
        Object objA14 = interfaceC6988n.A();
        if (zC5 || objA14 == obj) {
            objA14 = new Q(profileSetupStepFragment, 7);
            interfaceC6988n.t(objA14);
        }
        p308oi.a aVar4 = (p308oi.a) objA14;
        interfaceC6988n.J();
        interfaceC6988n.P(1812519268);
        boolean zO4 = interfaceC6988n.O(interfaceC7000t2) | interfaceC6988n.C(profileSetupStepFragment);
        Object objA15 = interfaceC6988n.A();
        if (zO4 || objA15 == obj) {
            objA15 = new O.r(profileSetupStepFragment, 3, interfaceC7000t2);
            interfaceC6988n.t(objA15);
        }
        p308oi.l lVar = (p308oi.l) objA15;
        interfaceC6988n.J();
        interfaceC6988n.P(1812523206);
        boolean zO5 = interfaceC6988n.O(interfaceC7000t3) | interfaceC6988n.C(profileSetupStepFragment);
        Object objA16 = interfaceC6988n.A();
        if (zO5 || objA16 == obj) {
            objA16 = new C2661u(profileSetupStepFragment, 2, interfaceC7000t3);
            interfaceC6988n.t(objA16);
        }
        p308oi.l lVar2 = (p308oi.l) objA16;
        Object objC = A.b.c(interfaceC6988n, 1812527219);
        if (objC == obj) {
            objC = new T(1);
            interfaceC6988n.t(objC);
        }
        interfaceC6988n.J();
        P0.b(str, str2, comparable, zBooleanValue, aVar, aVar2, aVar3, aVar4, lVar, lVar2, (p308oi.p) objC, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageId() {
        return "socialOnboardingSetupId";
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageType() {
        return "Picker";
    }

    public final SocialProfileSetupViewModel h1() {
        return (SocialProfileSetupViewModel) this.f50148e.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f50149f = C2266q1.a(this, "temp_photo_upload.png", null, new E8.a(this, 4), null, new h0(this, 11), 10);
    }
}
