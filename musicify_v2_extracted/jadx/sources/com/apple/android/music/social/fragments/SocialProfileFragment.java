package com.apple.android.music.social.fragments;

import F7.C1123b;
import F7.C1127f;
import F7.C1128g;
import K.k1;
import K.l1;
import Nj.J0;
import O4.C;
import S.M0;
import Sa.J;
import Sa.L;
import Sb.K1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import com.apple.android.music.ui.modal.C4116p;
import com.apple.android.music.ui.modal.H;
import com.apple.android.music.ui.modal.X;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.v;
import p057cb.L0;
import p468x2.T;
import p506z0.C0;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileFragment;", "LYb/i;", "<init>", "()V", "Lab/g;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFragment extends Yb.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f50066g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J0 f50067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f50068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f50069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f50070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zb.f f50072f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            int i10 = 4;
            int i11 = 3;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i12 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(socialProfileFragment.t1().getSectionsState(), ab.g.b.f28962a, interfaceC6988n2, 48);
                N8.q qVar = (N8.q) interfaceC6988n2.y(Rb.n.f17014i);
                p013ab.g gVar = (p013ab.g) interfaceC7000t0F.getValue();
                interfaceC6988n2.P(-2034881020);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0F) | interfaceC6988n2.C(socialProfileFragment) | interfaceC6988n2.C(qVar);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new q(socialProfileFragment, qVar, interfaceC7000t0F, null);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                V.g(gVar, (p308oi.p) objA, interfaceC6988n2);
                p013ab.g gVar2 = (p013ab.g) interfaceC7000t0F.getValue();
                interfaceC6988n2.P(-2034872856);
                boolean zC = interfaceC6988n2.C(socialProfileFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new F7.l(socialProfileFragment, 10);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.a aVar = (p308oi.a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034870689);
                boolean zC2 = interfaceC6988n2.C(socialProfileFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new F7.m(socialProfileFragment, 9);
                    interfaceC6988n2.t(objA3);
                }
                p308oi.a aVar2 = (p308oi.a) objA3;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034868741);
                boolean zC3 = interfaceC6988n2.C(socialProfileFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC3 || objA4 == c0912a) {
                    objA4 = new F7.n(socialProfileFragment, 6);
                    interfaceC6988n2.t(objA4);
                }
                p308oi.a aVar3 = (p308oi.a) objA4;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034866654);
                boolean zC4 = interfaceC6988n2.C(socialProfileFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC4 || objA5 == c0912a) {
                    objA5 = new F7.o(socialProfileFragment, i11);
                    interfaceC6988n2.t(objA5);
                }
                p308oi.a aVar4 = (p308oi.a) objA5;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034864589);
                boolean zC5 = interfaceC6988n2.C(socialProfileFragment);
                Object objA6 = interfaceC6988n2.A();
                if (zC5 || objA6 == c0912a) {
                    objA6 = new J(socialProfileFragment, i10);
                    interfaceC6988n2.t(objA6);
                }
                p308oi.l lVar = (p308oi.l) objA6;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034861834);
                boolean zC6 = interfaceC6988n2.C(socialProfileFragment);
                Object objA7 = interfaceC6988n2.A();
                if (zC6 || objA7 == c0912a) {
                    objA7 = new p(socialProfileFragment, 0);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.q qVar2 = (p308oi.q) objA7;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034852087);
                boolean zC7 = interfaceC6988n2.C(socialProfileFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC7 || objA8 == c0912a) {
                    objA8 = new F7.s(socialProfileFragment, 1);
                    interfaceC6988n2.t(objA8);
                }
                p308oi.p pVar = (p308oi.p) objA8;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034847837);
                boolean zC8 = interfaceC6988n2.C(socialProfileFragment);
                Object objA9 = interfaceC6988n2.A();
                if (zC8 || objA9 == c0912a) {
                    objA9 = new L(socialProfileFragment, 7);
                    interfaceC6988n2.t(objA9);
                }
                p308oi.l lVar2 = (p308oi.l) objA9;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034845469);
                boolean zC9 = interfaceC6988n2.C(socialProfileFragment);
                Object objA10 = interfaceC6988n2.A();
                if (zC9 || objA10 == c0912a) {
                    objA10 = new C(socialProfileFragment, i10);
                    interfaceC6988n2.t(objA10);
                }
                p308oi.a aVar5 = (p308oi.a) objA10;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2034843451);
                boolean zC10 = interfaceC6988n2.C(socialProfileFragment);
                Object objA11 = interfaceC6988n2.A();
                if (zC10 || objA11 == c0912a) {
                    objA11 = new M0(socialProfileFragment, 14);
                    interfaceC6988n2.t(objA11);
                }
                interfaceC6988n2.J();
                L0.e(gVar2, aVar, aVar2, aVar3, aVar4, lVar, qVar2, pVar, lVar2, aVar5, (p308oi.l) objA11, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.block_user);
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35651h;
                interfaceC6988n2.P(-2034826135);
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                boolean zC = interfaceC6988n2.C(socialProfileFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new k1(socialProfileFragment, 5);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, j10, null, interfaceC6988n2, 0, 20);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public c() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.cancel);
                interfaceC6988n2.P(-2034815168);
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                boolean zC = interfaceC6988n2.C(socialProfileFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new l1(socialProfileFragment, 4);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SocialProfileFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f50077a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f50077a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50077a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50078a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f50078a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50078a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50079a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f50079a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50079a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public SocialProfileFragment() {
        Boolean bool = Boolean.FALSE;
        this.f50068b = C4.f.h(bool);
        this.f50069c = C4.f.h(bool);
        this.f50070d = C4.f.h("");
        C1123b c1123b = new C1123b(this, 5);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new e(new d()));
        this.f50071e = a0.a(this, G.f62970a.b(SocialProfileViewModel.class), new f(kVarA), new g(kVarA), c1123b);
        this.f50072f = new Zb.f();
    }

    public static final X w1(SocialProfileFragment socialProfileFragment, int i10) {
        float f10 = H.f50686g;
        return new X(Integer.valueOf(i10), null, null, null, F3.m.c(socialProfileFragment.requireContext().getColor(R.color.label_color)), f10, 0.0f, null, null, false, null, null, null, 1048526);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        p013ab.c cVar;
        ArrayList arrayList;
        interfaceC6988n.P(930776671);
        F.a(Rb.n.f17013h.b(this.f50072f), H0.i.c(999053727, true, new a(), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.P(-581490158);
        boolean zBooleanValue = ((Boolean) this.f50068b.getValue()).booleanValue();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zBooleanValue) {
            interfaceC6988n.P(-581488191);
            boolean zC = interfaceC6988n.C(this);
            Object objA = interfaceC6988n.A();
            if (zC || objA == c0912a) {
                objA = new p035bb.b(this, 3);
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) objA, H0.i.c(653449164, true, new b(), interfaceC6988n), null, H0.i.c(-1541779702, true, new c(), interfaceC6988n), null, com.apple.android.music.social.fragments.b.f50096a, interfaceC6988n, 199728, 20);
        }
        interfaceC6988n.J();
        if (((Boolean) this.f50069c.getValue()).booleanValue()) {
            p013ab.g value = t1().getSectionsState().getValue();
            ab.g.c cVar2 = value instanceof ab.g.c ? (ab.g.c) value : null;
            if (cVar2 == null || (arrayList = cVar2.f28963a) == null) {
                cVar = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof ab.f.c) {
                        arrayList2.add(obj);
                    }
                }
                ab.f.c cVar3 = (ab.f.c) v.d0(arrayList2);
                if (cVar3 != null) {
                    cVar = cVar3.f28955a;
                } else {
                    cVar = null;
                }
            }
            String str = cVar != null ? cVar.f28946d : null;
            String str2 = cVar != null ? cVar.f28944b : null;
            String str3 = (String) this.f50070d.getValue();
            interfaceC6988n.P(-581447316);
            boolean zC2 = interfaceC6988n.C(this);
            Object objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new C1127f(this, 10);
                interfaceC6988n.t(objA2);
            }
            p308oi.a aVar = (p308oi.a) objA2;
            interfaceC6988n.J();
            interfaceC6988n.P(-581443141);
            boolean zC3 = interfaceC6988n.C(this);
            Object objA3 = interfaceC6988n.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new C1128g(this, 7);
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            p057cb.l1.a(str, str2, str3, aVar, (p308oi.a) objA3, interfaceC6988n, 0);
        }
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f50072f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Profile_0";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        if (!this.f50071e.isInitialized()) {
            return super.getMetricPageDetails();
        }
        p079db.e profileMetrics = t1().getProfileMetrics();
        return profileMetrics == null ? super.getMetricPageDetails() : p042bi.H.r(new Pair(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE, profileMetrics.f56710a.toString()), new Pair("isVerified", Boolean.valueOf(profileMetrics.f56711b)), new Pair(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(profileMetrics.f56712c)));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            t1().init(bundle);
            return;
        }
        SocialProfileViewModel socialProfileViewModelT1 = t1();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        socialProfileViewModelT1.init(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (t1().isSelfProfile()) {
            t1().reload(true);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("key_profile_id", t1().getProfileId());
        outState.putString("url", t1().getUrl());
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        t1().onStart();
        J0 j10 = this.f50067a;
        if (j10 != null) {
            j10.a(null);
        }
        this.f50067a = null;
        if (getView() == null) {
            return;
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f50067a = P9.f.b(E.a.g(viewLifecycleOwner), new K1(this, 8));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        getFloatingElementsViewModel().setTopGradientVisible(true);
        t1().onStop();
        J0 j10 = this.f50067a;
        if (j10 != null) {
            j10.a(null);
        }
        this.f50067a = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ActivityC2871t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            T.a(window, false);
        }
        getFloatingElementsViewModel().setTopGradientVisible(false);
        t1().reload(false);
        p221k8.V.e(this, "social_edit_profile_result", new o(this));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        t1().reload(false);
    }

    public final SocialProfileViewModel t1() {
        return (SocialProfileViewModel) this.f50071e.getValue();
    }

    public final void u1() {
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            t1().toggleFollow();
            return;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        this.f50070d.setValue(p057cb.l1.g(contextRequireContext));
        this.f50069c.setValue(Boolean.TRUE);
    }

    public final void v1(boolean z10) {
        this.f50068b.setValue(Boolean.valueOf(z10));
    }
}
