package com.apple.android.music.social.fragments;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.DialogInterface;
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
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.social.viewmodel.AbstractC15302a;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0660H;
import p064Ck.C0673V;
import p151H0.C1853i;
import p279N5.C3847B;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p389Sb.C5867G2;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p507Y9.C7956g;
import p508Yb.AbstractC7971e;
import p581cb.C10222b0;
import p602db.C18080f;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0016\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0016\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/a;", "uiState", "Lcom/apple/android/music/common/T0;", "", "saveResult", "deleteResult", "Landroid/net/Uri;", "croppedImageUri", "", "showDeletedDialog", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialEditProfileFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51403e;

    /* JADX INFO: renamed from: f */
    public C6138s1 f51404f;

    /* JADX INFO: renamed from: g */
    public boolean f51405g;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15117a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15117a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialEditProfileFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15118b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15117a f51407a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15118b(C15117a c15117a) {
            super(0);
            this.f51407a = c15117a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51407a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15119c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51408a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15119c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51408a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51408a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15120d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51409a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15120d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51409a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51409a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialEditProfileFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15121e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51411b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15121e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51411b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51411b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SocialEditProfileFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SocialEditProfileFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15118b(new C15117a()));
        this.f51403e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileEditViewModel.class), new C15119c(interfaceC8534kM11030a), new C15120d(interfaceC8534kM11030a), new C15121e(interfaceC8534kM11030a));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        boolean z10;
        interfaceC25604n.mo31810P(826317159);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(m19136g1().getEditUiState(), AbstractC15302a.b.f51879a, interfaceC25604n, 48);
        InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(m19136g1().getSaveResult(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(m19136g1().getDeleteResult(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M16722g3 = C13012j.m16722g(m19136g1().getPickedImageUri(), interfaceC25604n);
        interfaceC25604n.mo31810P(1941322379);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        EnumC11592U0 enumC11592U1 = EnumC11592U0.LOADING;
        if (enumC11592U0 == enumC11592U1) {
            z10 = true;
        } else {
            C11590T0 c11590t1 = (C11590T0) interfaceC25623t0M16722g2.getValue();
            if ((c11590t1 != null ? c11590t1.f41890a : null) == enumC11592U1) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(1941328776);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C15153c(this, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        C11590T0 c11590t2 = (C11590T0) interfaceC25623t0M16722g.getValue();
        interfaceC25604n.mo31810P(1941331737);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M16722g) | interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(context);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == obj) {
            objMo31795A3 = new C15154d(this, context, interfaceC25623t0M16722g, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        C11590T0 c11590t3 = (C11590T0) interfaceC25623t0M16722g2.getValue();
        interfaceC25604n.mo31810P(1941358641);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0M16722g2) | interfaceC25604n.mo31797C(context);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A4 == obj) {
            objMo31795A4 = new C15155e(context, null, interfaceC25623t0M16722g2, interfaceC25623t0);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c11590t3, (InterfaceC21237p) objMo31795A4, interfaceC25604n);
        AbstractC15302a abstractC15302a = (AbstractC15302a) interfaceC25623t0M16721f.getValue();
        Uri uri = (Uri) interfaceC25623t0M16722g3.getValue();
        C11590T0 c11590t4 = (C11590T0) interfaceC25623t0M16722g.getValue();
        Object obj2 = c11590t4 != null ? c11590t4.f41892c : null;
        C18080f c18080f = obj2 instanceof C18080f ? (C18080f) obj2 : null;
        String str = c18080f != null ? c18080f.f58220b : null;
        interfaceC25604n.mo31810P(1941378230);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A5 == obj) {
            objMo31795A5 = new C5811p(this, 5);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A5;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1941379432);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A6 == obj) {
            objMo31795A6 = new C0673V(this, 4);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A6;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1941381366);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(this);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A7 == obj) {
            objMo31795A7 = new C5813r(this, 4);
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A7;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1941383563);
        boolean zMo31797C5 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M16722g3);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31797C5 || objMo31795A8 == obj) {
            objMo31795A8 = new C7956g(this, 5, interfaceC25623t0M16722g3);
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A8;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1941386438);
        boolean zMo31797C6 = interfaceC25604n.mo31797C(this);
        Object objMo31795A9 = interfaceC25604n.mo31795A();
        if (zMo31797C6 || objMo31795A9 == obj) {
            objMo31795A9 = new C3847B(this, 7);
            interfaceC25604n.mo31830t(objMo31795A9);
        }
        interfaceC25604n.mo31804J();
        C10222b0.m14732i(abstractC15302a, z10, uri, str, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, interfaceC21233l, (InterfaceC21222a) objMo31795A9, interfaceC25604n, 0);
        if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
            interfaceC25604n.mo31810P(1941389935);
            boolean zMo31797C7 = interfaceC25604n.mo31797C(this);
            Object objMo31795A10 = interfaceC25604n.mo31795A();
            if (zMo31797C7 || objMo31795A10 == obj) {
                objMo31795A10 = new C5867G2(this, 2, interfaceC25623t0);
                interfaceC25604n.mo31830t(objMo31795A10);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A10;
            interfaceC25604n.mo31804J();
            C15457p.m19259a(interfaceC21222a4, C1853i.m3073c(1759023770, true, new C15156f(0, interfaceC21222a4), interfaceC25604n), null, null, C15151a.f51463a, C15151a.f51464b, interfaceC25604n, 221232, 12);
        }
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: g1 */
    public final SocialProfileEditViewModel m19136g1() {
        return (SocialProfileEditViewModel) this.f51403e.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51404f = C6124q1.m8437a(this, "temp_photo_upload.png", null, new C0660H(this, 6), null, new C5810o(this, 9), 10);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        C19754V.m26291d(C22902c.m29230a(new Pair("social_edit_profile_deleted", Boolean.valueOf(this.f51405g))), this, "social_edit_profile_result");
        super.onDismiss(dialog);
    }
}
