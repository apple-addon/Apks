package com.apple.android.music.social.fragments;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.viewmodel.AbstractC15304c;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p010Aa.C0104j;
import p010Aa.C0105k;
import p032Ba.C0288K;
import p151H0.C1853i;
import p282N8.InterfaceC3945q;
import p295O1.C4303q;
import p361R4.C5012i;
import p368Rb.C5068n;
import p389Sb.C6081k0;
import p508Yb.AbstractC7975i;
import p529Zb.C8259f;
import p529Zb.InterfaceC8260g;
import p581cb.C10215Y0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p865s3.AbstractC23015a;
import p943x2.C24875T;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/c;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileRoomFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f51451c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f51452a;

    /* JADX INFO: renamed from: b */
    public final C8259f f51453b;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15145a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C15145a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            int i10 = 2;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i11 = SocialProfileRoomFragment.f51451c;
                final SocialProfileRoomFragment socialProfileRoomFragment = SocialProfileRoomFragment.this;
                InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(socialProfileRoomFragment.m19145t1().getUiState(), AbstractC15304c.d.f51888a, interfaceC25604n2, 48);
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i);
                AbstractC15304c abstractC15304c = (AbstractC15304c) interfaceC25623t0M16721f.getValue();
                interfaceC25604n2.mo31810P(-1916302589);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0M16721f) | interfaceC25604n2.mo31797C(socialProfileRoomFragment) | interfaceC25604n2.mo31797C(interfaceC3945q);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C15212s(socialProfileRoomFragment, interfaceC3945q, interfaceC25623t0M16721f, null);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31754g(abstractC15304c, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                String strM6520s = C4303q.m6520s(interfaceC25604n2, socialProfileRoomFragment.m19145t1().titleRes());
                AbstractC15304c abstractC15304c2 = (AbstractC15304c) interfaceC25623t0M16721f.getValue();
                interfaceC25604n2.mo31810P(-1916289579);
                boolean zMo31797C = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0100f(socialProfileRoomFragment, 9);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916286786);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C6081k0(socialProfileRoomFragment, 5);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A3;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916284508);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21237p() { // from class: com.apple.android.music.social.fragments.r
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj).intValue();
                            List<? extends MediaEntity> entities = (List) obj2;
                            C19981l.m26525g(entities, "entities");
                            int i12 = SocialProfileRoomFragment.f51451c;
                            socialProfileRoomFragment.onLockupLongClicked(iIntValue, entities, null);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A4;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916280213);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C5012i(socialProfileRoomFragment, 8);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A5;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916277455);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C0104j(socialProfileRoomFragment, 1);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A6;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916267612);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new C0105k(socialProfileRoomFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objMo31795A7;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1916263465);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(socialProfileRoomFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C0288K(socialProfileRoomFragment, 6);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                interfaceC25604n2.mo31804J();
                C10215Y0.m14723e(strM6520s, abstractC15304c2, interfaceC21222a, interfaceC21233l, interfaceC21237p, interfaceC21233l2, interfaceC21238q, interfaceC21237p2, (InterfaceC21222a) objMo31795A8, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15146b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15146b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialProfileRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15147c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15146b f51456a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15147c(C15146b c15146b) {
            super(0);
            this.f51456a = c15146b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51456a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15148d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51457a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15148d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51457a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51457a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15149e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51458a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15149e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51458a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51458a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SocialProfileRoomFragment() {
        C0099e c0099e = new C0099e(this, 9);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15147c(new C15146b()));
        this.f51452a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileRoomViewModel.class), new C15148d(interfaceC8534kM11030a), new C15149e(interfaceC8534kM11030a), c0099e);
        this.f51453b = new C8259f();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1954772905);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f51453b), C1853i.m3073c(1345194729, true, new C15145a(), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f51453b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SocialProfileRoomViewModel socialProfileRoomViewModelM19145t1 = m19145t1();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("KEY_SOCIAL_PROFILE_MODULE_TYPE") : null;
        Bundle arguments2 = getArguments();
        socialProfileRoomViewModelM19145t1.init(string, arguments2 != null ? arguments2.getString("key_profile_id") : null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ActivityC9033t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C24875T.m30975a(window, false);
        }
        m19145t1().load();
    }

    /* JADX INFO: renamed from: t1 */
    public final SocialProfileRoomViewModel m19145t1() {
        return (SocialProfileRoomViewModel) this.f51452a.getValue();
    }
}
