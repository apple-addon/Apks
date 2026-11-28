package com.apple.android.music.social.fragments;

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
import com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p138G8.C1597r;
import p279N5.C3863S;
import p279N5.C3864T;
import p508Yb.AbstractC7971e;
import p581cb.C10262p0;
import p661h.AbstractC18834c;
import p681i.C19025e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f²\u0006\u0014\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialPrivacyConsentFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfileResult", "", "updateResult", "", "imageUrl", "name", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialPrivacyConsentFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51422e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18834c<String> f51423f;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15127a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15127a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialPrivacyConsentFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15128b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15127a f51425a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15128b(C15127a c15127a) {
            super(0);
            this.f51425a = c15127a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51425a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15129c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51426a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15129c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51426a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51426a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15130d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51427a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15130d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51427a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51427a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15131e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51429b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15131e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51429b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51429b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SocialPrivacyConsentFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialPrivacyConsentFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15128b(new C15127a()));
        this.f51422e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfilePrivacyConfirmationViewModel.class), new C15129c(interfaceC8534kM11030a), new C15130d(interfaceC8534kM11030a), new C15131e(interfaceC8534kM11030a));
        AbstractC18834c<String> abstractC18834cRegisterForActivityResult = registerForActivityResult(new C19025e(), new C1597r(this, 7));
        C19981l.m26524f(abstractC18834cRegisterForActivityResult, "registerForActivityResult(...)");
        this.f51423f = abstractC18834cRegisterForActivityResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1217644849);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(m19139g1().getUserProfileResult(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(m19139g1().getUpdatePrivacyResult(), interfaceC25604n);
        interfaceC25604n.mo31810P(-564221664);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, -564219648);
        if (objM3c == obj) {
            objM3c = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3c;
        interfaceC25604n.mo31804J();
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-564217323);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C15159i(this, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
        interfaceC25604n.mo31810P(-564214683);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == obj) {
            objMo31795A3 = new C15160j(interfaceC25623t0M16722g, interfaceC25623t1, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t0, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        C11590T0 c11590t1 = (C11590T0) interfaceC25623t0M16722g2.getValue();
        interfaceC25604n.mo31810P(-564204800);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0M16722g2) | interfaceC25604n.mo31797C(this);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A4 == obj) {
            objMo31795A4 = new C15161k(this, interfaceC25623t0M16722g2, null);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t1, (InterfaceC21237p) objMo31795A4, interfaceC25604n);
        String str = (String) interfaceC25623t0.getValue();
        String str2 = (String) interfaceC25623t1.getValue();
        interfaceC25604n.mo31810P(-564192597);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A5 == obj) {
            objMo31795A5 = new C3863S(this, 8);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A5;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-564171982);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A6 == obj) {
            objMo31795A6 = new C3864T(this, 9);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        interfaceC25604n.mo31804J();
        C10262p0.m14750b(str, str2, interfaceC21222a, (InterfaceC21222a) objMo31795A6, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: g1 */
    public final SocialProfilePrivacyConfirmationViewModel m19139g1() {
        return (SocialProfilePrivacyConfirmationViewModel) this.f51422e.getValue();
    }
}
