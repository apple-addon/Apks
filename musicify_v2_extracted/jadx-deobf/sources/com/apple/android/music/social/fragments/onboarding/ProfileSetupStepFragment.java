package com.apple.android.music.social.fragments.onboarding;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12951T;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p064Ck.C0687e0;
import p064Ck.C0693h0;
import p064Ck.C0721v0;
import p096E8.C1030a;
import p128Fj.C1464m;
import p149Gj.C1708A;
import p170I.C2073Q;
import p234L0.C3411d;
import p293O.C4157H;
import p293O.C4245r;
import p368Rb.C5062h;
import p368Rb.C5065k;
import p368Rb.C5066l;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p457W.C7354u;
import p508Yb.AbstractC7971e;
import p581cb.C10198P0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\t\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;", "LYb/e;", "<init>", "()V", "", "name", PersonalSocialProfile.Attribute.HANDLE, "", "isLoading", "serverImageUrl", "originalName", "originalHandle", "Landroid/net/Uri;", "croppedImageUri", "isLoadingLive", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;", "userProfileResult", "", "updateResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ProfileSetupStepFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51519e;

    /* JADX INFO: renamed from: f */
    public C6138s1 f51520f;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15176a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15176a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ProfileSetupStepFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15177b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15176a f51522a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15177b(C15176a c15176a) {
            super(0);
            this.f51522a = c15176a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51522a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15178c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51523a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15178c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51523a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51523a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15179d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51524a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15179d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51524a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51524a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15180e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51526b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15180e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51526b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51526b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ProfileSetupStepFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ProfileSetupStepFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15177b(new C15176a()));
        this.f51519e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileSetupViewModel.class), new C15178c(interfaceC8534kM11030a), new C15179d(interfaceC8534kM11030a), new C15180e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: g1 */
    public static final void m19150g1(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        InterfaceC25623t0 interfaceC25623t0;
        InterfaceC25623t0 interfaceC25623t1;
        Object c15201p;
        Context context;
        final ProfileSetupStepFragment profileSetupStepFragment = this;
        interfaceC25604n.mo31810P(-305930160);
        boolean z10 = false;
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(1812353054);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C5062h(3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        Object[] objArr2 = new Object[0];
        interfaceC25604n.mo31810P(1812355038);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C5065k(5);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t3 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(1812356586);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj) {
            objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        final InterfaceC25623t0 interfaceC25623t4 = (InterfaceC25623t0) objMo31795A3;
        interfaceC25604n.mo31804J();
        Object[] objArr3 = new Object[0];
        interfaceC25604n.mo31810P(1812359209);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (objMo31795A4 == obj) {
            objMo31795A4 = new C5066l(4);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t5 = (InterfaceC25623t0) C3411d.m5323d(objArr3, (InterfaceC21222a) objMo31795A4, interfaceC25604n, 48);
        Object[] objArr4 = new Object[0];
        interfaceC25604n.mo31810P(1812361737);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (objMo31795A5 == obj) {
            objMo31795A5 = new C4157H(4);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) C3411d.m5323d(objArr4, (InterfaceC21222a) objMo31795A5, interfaceC25604n, 48);
        Object[] objArr5 = new Object[0];
        interfaceC25604n.mo31810P(1812364329);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (objMo31795A6 == obj) {
            objMo31795A6 = new C0721v0(8);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) C3411d.m5323d(objArr5, (InterfaceC21222a) objMo31795A6, interfaceC25604n, 48);
        final InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(profileSetupStepFragment.m19151h1().getPickedImageUri(), interfaceC25604n);
        if (((String) interfaceC25623t2.getValue()).length() > 0 && ((String) interfaceC25623t3.getValue()).length() > 0 && !((Boolean) interfaceC25623t4.getValue()).booleanValue()) {
            z10 = true;
        }
        final boolean z11 = z10;
        InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(profileSetupStepFragment.m19151h1().isLoadingLiveData(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g3 = C13012j.m16722g(profileSetupStepFragment.m19151h1().getUserProfileResult(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g4 = C13012j.m16722g(profileSetupStepFragment.m19151h1().getUpdateSocialProfileResultLiveData(), interfaceC25604n);
        Context context2 = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(1812380817);
        boolean zMo31797C = interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A7 == obj) {
            objMo31795A7 = new C15198m(profileSetupStepFragment, null);
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A7, interfaceC25604n);
        Boolean bool = (Boolean) interfaceC25623t0M16722g2.getValue();
        interfaceC25604n.mo31810P(1812385393);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g2);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A8 == obj) {
            objMo31795A8 = new C15199n(interfaceC25623t0M16722g2, interfaceC25623t4, null);
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A8, interfaceC25604n);
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g3.getValue();
        interfaceC25604n.mo31810P(1812389268);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0M16722g3) | interfaceC25604n.mo31797C(profileSetupStepFragment) | interfaceC25604n.mo31809O(interfaceC25623t2) | interfaceC25604n.mo31809O(interfaceC25623t6) | interfaceC25604n.mo31809O(interfaceC25623t3) | interfaceC25604n.mo31809O(interfaceC25623t7) | interfaceC25604n.mo31809O(interfaceC25623t5);
        Object objMo31795A9 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A9 == obj) {
            Object c15200o = new C15200o(profileSetupStepFragment, interfaceC25623t0M16722g3, interfaceC25623t4, interfaceC25623t2, interfaceC25623t6, interfaceC25623t3, interfaceC25623t7, interfaceC25623t5, null);
            interfaceC25623t0 = interfaceC25623t6;
            interfaceC25623t3 = interfaceC25623t3;
            interfaceC25623t1 = interfaceC25623t7;
            interfaceC25623t2 = interfaceC25623t2;
            interfaceC25604n.mo31830t(c15200o);
            objMo31795A9 = c15200o;
        } else {
            interfaceC25623t1 = interfaceC25623t7;
            interfaceC25623t0 = interfaceC25623t6;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t0, (InterfaceC21237p) objMo31795A9, interfaceC25604n);
        C11590T0 c11590t1 = (C11590T0) interfaceC25623t0M16722g4.getValue();
        interfaceC25604n.mo31810P(1812428880);
        boolean zMo31809O3 = interfaceC25604n.mo31809O(interfaceC25623t0M16722g4) | interfaceC25604n.mo31797C(profileSetupStepFragment) | interfaceC25604n.mo31797C(context2) | interfaceC25604n.mo31809O(interfaceC25623t3);
        Object objMo31795A10 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A10 == obj) {
            context = context2;
            c15201p = new C15201p(profileSetupStepFragment, context, interfaceC25623t0M16722g4, interfaceC25623t4, interfaceC25623t3, null);
            interfaceC25604n.mo31830t(c15201p);
        } else {
            c15201p = objMo31795A10;
            context = context2;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t1, (InterfaceC21237p) c15201p, interfaceC25604n);
        Comparable comparable = (((Uri) interfaceC25623t0M16722g.getValue()) == null || C19981l.m26521c((Uri) interfaceC25623t0M16722g.getValue(), Uri.EMPTY)) ? (String) interfaceC25623t5.getValue() : (Uri) interfaceC25623t0M16722g.getValue();
        String str = (String) interfaceC25623t2.getValue();
        String str2 = (String) interfaceC25623t3.getValue();
        boolean zBooleanValue = ((Boolean) interfaceC25623t4.getValue()).booleanValue();
        interfaceC25604n.mo31810P(1812480405);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A11 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A11 == obj) {
            objMo31795A11 = new C1464m(profileSetupStepFragment, 10);
            interfaceC25604n.mo31830t(objMo31795A11);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A11;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1812482772);
        boolean zMo31813c = interfaceC25604n.mo31813c(z11) | interfaceC25604n.mo31809O(interfaceC25623t3) | interfaceC25604n.mo31797C(profileSetupStepFragment) | interfaceC25604n.mo31809O(interfaceC25623t0M16722g) | interfaceC25604n.mo31809O(interfaceC25623t2) | interfaceC25604n.mo31809O(interfaceC25623t0) | interfaceC25604n.mo31809O(interfaceC25623t1) | interfaceC25604n.mo31797C(context);
        Object objMo31795A12 = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A12 == obj) {
            final Context context3 = context;
            final InterfaceC25623t0 interfaceC25623t8 = interfaceC25623t0;
            final InterfaceC25623t0 interfaceC25623t9 = interfaceC25623t1;
            Object obj2 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.l
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (!z11) {
                        return Unit.f64582a;
                    }
                    interfaceC25623t4.setValue(Boolean.TRUE);
                    String strM2865V = C1708A.m2865V((String) interfaceC25623t3.getValue(), "@");
                    ProfileSetupStepFragment profileSetupStepFragment2 = profileSetupStepFragment;
                    SocialProfileSetupViewModel socialProfileSetupViewModelM19151h1 = profileSetupStepFragment2.m19151h1();
                    InterfaceC25623t0 interfaceC25623t10 = interfaceC25623t0M16722g;
                    Uri uri = (Uri) interfaceC25623t10.getValue();
                    if (uri == null || uri.equals(Uri.EMPTY)) {
                        uri = null;
                    }
                    socialProfileSetupViewModelM19151h1.setCroppedImageFileUri(uri);
                    profileSetupStepFragment2.m19151h1().setHasProfileImageChanged((((Uri) interfaceC25623t10.getValue()) == null || C19981l.m26521c((Uri) interfaceC25623t10.getValue(), Uri.EMPTY)) ? false : true);
                    profileSetupStepFragment2.m19151h1().createProfile((String) interfaceC25623t2.getValue(), strM2865V, (String) interfaceC25623t8.getValue(), (String) interfaceC25623t9.getValue());
                    EnumC13331b.m16921t(context3, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, "socialOnboardingSetupId", null, null, C10056H.m14323r(new Pair("navigateTo", "Continue to Find Contacts")));
                    return Unit.f64582a;
                }
            };
            profileSetupStepFragment = profileSetupStepFragment;
            interfaceC25604n.mo31830t(obj2);
            objMo31795A12 = obj2;
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A12;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1812528704);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A13 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A13 == obj) {
            objMo31795A13 = new C0687e0(profileSetupStepFragment, 8);
            interfaceC25604n.mo31830t(objMo31795A13);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A13;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1812516853);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A14 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A14 == obj) {
            objMo31795A14 = new C2073Q(profileSetupStepFragment, 7);
            interfaceC25604n.mo31830t(objMo31795A14);
        }
        InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A14;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1812519268);
        boolean zMo31809O4 = interfaceC25604n.mo31809O(interfaceC25623t2) | interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A15 = interfaceC25604n.mo31795A();
        if (zMo31809O4 || objMo31795A15 == obj) {
            objMo31795A15 = new C4245r(profileSetupStepFragment, 3, interfaceC25623t2);
            interfaceC25604n.mo31830t(objMo31795A15);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A15;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1812523206);
        boolean zMo31809O5 = interfaceC25604n.mo31809O(interfaceC25623t3) | interfaceC25604n.mo31797C(profileSetupStepFragment);
        Object objMo31795A16 = interfaceC25604n.mo31795A();
        if (zMo31809O5 || objMo31795A16 == obj) {
            objMo31795A16 = new C7354u(profileSetupStepFragment, 2, interfaceC25623t3);
            interfaceC25604n.mo31830t(objMo31795A16);
        }
        InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A16;
        Object objM3c = C0001b.m3c(interfaceC25604n, 1812527219);
        if (objM3c == obj) {
            objM3c = new C12951T(1);
            interfaceC25604n.mo31830t(objM3c);
        }
        interfaceC25604n.mo31804J();
        C10198P0.m14718b(str, str2, comparable, zBooleanValue, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, interfaceC21222a4, interfaceC21233l, interfaceC21233l2, (InterfaceC21237p) objM3c, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "socialOnboardingSetupId";
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }

    /* JADX INFO: renamed from: h1 */
    public final SocialProfileSetupViewModel m19151h1() {
        return (SocialProfileSetupViewModel) this.f51519e.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51520f = C6124q1.m8437a(this, "temp_photo_upload.png", null, new C1030a(this, 4), null, new C0693h0(this, 11), 10);
    }
}
