package com.apple.android.music.social.fragments;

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
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15416b0;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.android.music.p586ui.modal.ContextMenuImageKt;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0687e0;
import p064Ck.C0693h0;
import p064Ck.C0699k0;
import p212K.C2980U;
import p234L0.C3411d;
import p279N5.C3861P;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p345Q9.C4762f;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p389Sb.C6157v;
import p480X2.C7606i;
import p485X8.C7744t;
import p487Xa.C7768q;
import p507Y9.C7958i;
import p508Yb.AbstractC7971e;
import p558b0.C9611K;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p581cb.C10242i;
import p602db.C18077c;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u0016\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/common/T0;", "", "saveResult", "", "showEditNameDialog", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialEditProfileOptionsFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: g */
    public static final float f51412g = 12;

    /* JADX INFO: renamed from: h */
    public static final float f51413h = 8;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51414e;

    /* JADX INFO: renamed from: f */
    public C6138s1 f51415f;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15122a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15122a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialEditProfileOptionsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15123b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15122a f51417a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15123b(C15122a c15122a) {
            super(0);
            this.f51417a = c15122a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51417a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15124c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51418a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15124c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51418a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51418a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15125d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51419a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15125d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51419a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51419a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15126e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51421b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15126e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51421b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51421b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SocialEditProfileOptionsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialEditProfileOptionsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15123b(new C15122a()));
        this.f51414e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileEditViewModel.class), new C15124c(interfaceC8534kM11030a), new C15125d(interfaceC8534kM11030a), new C15126e(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h1 */
    public static void m19137h1(SocialEditProfileOptionsFragment socialEditProfileOptionsFragment, String str, Uri uri, int i10) {
        Attributes attributes;
        String handle = null;
        String str2 = (i10 & 1) != 0 ? null : str;
        Uri uri2 = (i10 & 2) != 0 ? null : uri;
        socialEditProfileOptionsFragment.getClass();
        C7768q.f26510a.getClass();
        PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) C7768q.f26513d.f16334a.getValue();
        String title = personalSocialProfile != null ? personalSocialProfile.getTitle() : null;
        String str3 = title == null ? "" : title;
        if (personalSocialProfile != null && (attributes = personalSocialProfile.getAttributes()) != null) {
            handle = attributes.getHandle();
        }
        String str4 = handle == null ? "" : handle;
        SocialProfileEditViewModel socialProfileEditViewModel = (SocialProfileEditViewModel) socialEditProfileOptionsFragment.f51414e.getValue();
        String str5 = str2 == null ? str3 : str2;
        boolean z10 = false;
        boolean z11 = personalSocialProfile != null && personalSocialProfile.isPrivate();
        C10085x c10085x = C10085x.f36819a;
        if (personalSocialProfile != null && personalSocialProfile.hideListeningTo()) {
            z10 = true;
        }
        socialProfileEditViewModel.saveEditProfile(new C18077c(str5, str4, z11, c10085x, !z10, str3, str4, false, false, false), uri2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        int i10 = 7;
        interfaceC25604n.mo31810P(-1767268783);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(((SocialProfileEditViewModel) this.f51414e.getValue()).getSaveResult(), interfaceC25604n);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(-337336286);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C7606i(1);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
        interfaceC25604n.mo31810P(-337333873);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g) | interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(context);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C15158h(this, context, interfaceC25623t0M16722g, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t0, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        interfaceC25604n.mo31810P(-337319218);
        if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
            C7768q.f26510a.getClass();
            PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) C7768q.f26513d.f16334a.getValue();
            String title = personalSocialProfile != null ? personalSocialProfile.getTitle() : null;
            if (title == null) {
                title = "";
            }
            interfaceC25604n.mo31810P(-337315417);
            boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31809O2 || objMo31795A3 == obj) {
                objMo31795A3 = new C0687e0(interfaceC25623t0, 7);
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-337313588);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A4 == obj) {
                objMo31795A4 = new C7958i(this, i10);
                interfaceC25604n.mo31830t(objMo31795A4);
            }
            interfaceC25604n.mo31804J();
            C10242i.m14736a(title, interfaceC21222a, (InterfaceC21233l) objMo31795A4, interfaceC25604n, 0);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
        C6157v.f20766a.getClass();
        InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8147e(interfaceC4280iM8194e, C6157v.m8444d(0.0f, interfaceC25604n, 48, 1)), 0.0f, f51413h, 1);
        C5584e.k kVar = C5584e.f18972a;
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.m8186g(f51412g), InterfaceC4274c.a.f14532m, interfaceC25604n, 6);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.select_image_dialog_name);
        interfaceC25604n.mo31810P(235291333);
        boolean zMo31809O3 = interfaceC25604n.mo31809O(interfaceC25623t0);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A5 == obj) {
            objMo31795A5 = new C9611K(interfaceC25623t0, 1);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        m19138g1(R.drawable.ic_social_edit_pencil, strM6520s, null, (InterfaceC21222a) objMo31795A5, interfaceC25604n, 6, 4);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.select_image_dialog_file);
        interfaceC25604n.mo31810P(235298604);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A6 == obj) {
            objMo31795A6 = new C0693h0(this, 10);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        interfaceC25604n.mo31804J();
        m19138g1(R.drawable.actionsheet_photo, strM6520s2, null, (InterfaceC21222a) objMo31795A6, interfaceC25604n, 6, 4);
        interfaceC25604n.mo31810P(235301009);
        if (context.getPackageManager().hasSystemFeature("android.hardware.camera.any")) {
            String strM6520s3 = C4303q.m6520s(interfaceC25604n, R.string.select_image_dialog_camera);
            Float fValueOf = Float.valueOf(1.3f);
            interfaceC25604n.mo31810P(235312230);
            boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
            Object objMo31795A7 = interfaceC25604n.mo31795A();
            if (zMo31797C3 || objMo31795A7 == obj) {
                objMo31795A7 = new C4762f(this, 8);
                interfaceC25604n.mo31830t(objMo31795A7);
            }
            interfaceC25604n.mo31804J();
            m19138g1(R.drawable.playlistcollaboration_camera_coverart, strM6520s3, fValueOf, (InterfaceC21222a) objMo31795A7, interfaceC25604n, C13449BR.showMoreOptionsButton, 0);
        }
        interfaceC25604n.mo31804J();
        String strM6520s4 = C4303q.m6520s(interfaceC25604n, R.string.select_image_dialog_remove);
        interfaceC25604n.mo31810P(235320102);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(this);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A8 == obj) {
            objMo31795A8 = new C7744t(this, 5);
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        interfaceC25604n.mo31804J();
        m19138g1(R.drawable.ic_swipe_delete, strM6520s4, null, (InterfaceC21222a) objMo31795A8, interfaceC25604n, 6, 4);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g1 */
    public final void m19138g1(int i10, final String str, Float f10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        int i14;
        Float f11;
        Float f12;
        C20956E.a aVar;
        final Float f13;
        C25550S0 c25550s0M31919a0;
        int i15;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1732562292);
        if ((i11 & 6) == 0) {
            i13 = i10;
            i14 = (c25613qMo31819i.mo31815e(i13) ? 4 : 2) | i11;
        } else {
            i13 = i10;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        int i16 = i12 & 4;
        if (i16 == 0) {
            if ((i11 & C13449BR.showDescription) == 0) {
                f11 = f10;
                i14 |= c25613qMo31819i.mo31809O(f11) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i14 |= i15;
            }
            if ((i14 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    f12 = null;
                } else {
                    f12 = f11;
                }
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), false, null, null, interfaceC21222a, 15);
                C25519E1 c25519e1 = C5068n.f17224c;
                InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM4801c, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, C15375H.f52053a);
                C4276e.b bVar = InterfaceC4274c.a.f14530k;
                C5584e.k kVar = C5584e.f18972a;
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g), bVar, c25613qMo31819i, 48);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                ContextMenuImageKt.m19246a(new C15406X(Integer.valueOf(i13), null, null, null, 0L, C15375H.f52059g, 0.0f, null, f12, false, null, null, null, 1048030), c25613qMo31819i, 0);
                C15416b0.m19256a(new C15419c0(null, str, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, 113), c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(true);
                f13 = f12;
            } else {
                c25613qMo31819i.mo31803I();
                f13 = f11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                final int i17 = i13;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.social.fragments.g
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        ((Integer) obj2).getClass();
                        float f14 = SocialEditProfileOptionsFragment.f51412g;
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        this.f51480a.m19138g1(i17, str, f13, interfaceC21222a, interfaceC25604n2, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i14 |= C13449BR.showDescription;
        f11 = f10;
        if ((i11 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i14 |= i15;
        }
        if ((i14 & 1171) == 1170) {
            if (i16 != 0) {
                f12 = null;
            } else {
                f12 = f11;
            }
            InterfaceC4280i interfaceC4280iM4801c2 = C2980U.m4801c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), false, null, null, interfaceC21222a, 15);
            C25519E1 c25519e2 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8149g2 = C5550O0.m8149g(interfaceC4280iM4801c2, ((C9927l) c25613qMo31819i.mo31835y(c25519e2)).f36375g, C15375H.f52053a);
            C4276e.b bVar2 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar2 = C5584e.f18972a;
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e2)).f36375g), bVar2, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            ContextMenuImageKt.m19246a(new C15406X(Integer.valueOf(i13), null, null, null, 0L, C15375H.f52059g, 0.0f, null, f12, false, null, null, null, 1048030), c25613qMo31819i, 0);
            C15416b0.m19256a(new C15419c0(null, str, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, 113), c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
            f13 = f12;
        } else {
            if (i16 != 0) {
                f12 = null;
            } else {
                f12 = f11;
            }
            InterfaceC4280i interfaceC4280iM4801c3 = C2980U.m4801c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), false, null, null, interfaceC21222a, 15);
            C25519E1 c25519e3 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8149g3 = C5550O0.m8149g(interfaceC4280iM4801c3, ((C9927l) c25613qMo31819i.mo31835y(c25519e3)).f36375g, C15375H.f52053a);
            C4276e.b bVar3 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar3 = C5584e.f18972a;
            C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(C5584e.m8186g(((C9927l) c25613qMo31819i.mo31835y(c25519e3)).f36375g), bVar3, c25613qMo31819i, 48);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8149g3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            ContextMenuImageKt.m19246a(new C15406X(Integer.valueOf(i13), null, null, null, 0L, C15375H.f52059g, 0.0f, null, f12, false, null, null, null, 1048030), c25613qMo31819i, 0);
            C15416b0.m19256a(new C15419c0(null, str, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, 113), c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
            f13 = f12;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final int i18 = i13;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.social.fragments.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    float f14 = SocialEditProfileOptionsFragment.f51412g;
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    this.f51480a.m19138g1(i18, str, f13, interfaceC21222a, interfaceC25604n2, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51415f = C6124q1.m8437a(this, "temp_light_identity_photo.png", null, new C0699k0(this, 5), null, new C3861P(this, 8), 10);
    }
}
