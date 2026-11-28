package com.apple.android.music.social.fragments;

import Ba.K;
import Sb.C2223k0;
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
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p057cb.Y0;
import p468x2.T;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/c;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileRoomFragment extends Yb.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f50080c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f50081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zb.f f50082b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            int i10 = 2;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i11 = SocialProfileRoomFragment.f50080c;
                final SocialProfileRoomFragment socialProfileRoomFragment = SocialProfileRoomFragment.this;
                InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(socialProfileRoomFragment.t1().getUiState(), com.apple.android.music.social.viewmodel.c.d.f50517a, interfaceC6988n2, 48);
                N8.q qVar = (N8.q) interfaceC6988n2.y(Rb.n.f17014i);
                com.apple.android.music.social.viewmodel.c cVar = (com.apple.android.music.social.viewmodel.c) interfaceC7000t0F.getValue();
                interfaceC6988n2.P(-1916302589);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0F) | interfaceC6988n2.C(socialProfileRoomFragment) | interfaceC6988n2.C(qVar);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new s(socialProfileRoomFragment, qVar, interfaceC7000t0F, null);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                V.g(cVar, (p308oi.p) objA, interfaceC6988n2);
                String strS = O1.q.s(interfaceC6988n2, socialProfileRoomFragment.t1().titleRes());
                com.apple.android.music.social.viewmodel.c cVar2 = (com.apple.android.music.social.viewmodel.c) interfaceC7000t0F.getValue();
                interfaceC6988n2.P(-1916289579);
                boolean zC = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new Aa.f(socialProfileRoomFragment, 9);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.a aVar = (p308oi.a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916286786);
                boolean zC2 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new C2223k0(socialProfileRoomFragment, 5);
                    interfaceC6988n2.t(objA3);
                }
                p308oi.l lVar = (p308oi.l) objA3;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916284508);
                boolean zC3 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC3 || objA4 == c0912a) {
                    objA4 = new p308oi.p() { // from class: com.apple.android.music.social.fragments.r
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj).intValue();
                            List<? extends MediaEntity> entities = (List) obj2;
                            kotlin.jvm.internal.l.g(entities, "entities");
                            int i12 = SocialProfileRoomFragment.f50080c;
                            socialProfileRoomFragment.onLockupLongClicked(iIntValue, entities, null);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA4);
                }
                p308oi.p pVar = (p308oi.p) objA4;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916280213);
                boolean zC4 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC4 || objA5 == c0912a) {
                    objA5 = new R4.i(socialProfileRoomFragment, 8);
                    interfaceC6988n2.t(objA5);
                }
                p308oi.l lVar2 = (p308oi.l) objA5;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916277455);
                boolean zC5 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA6 = interfaceC6988n2.A();
                if (zC5 || objA6 == c0912a) {
                    objA6 = new Aa.j(socialProfileRoomFragment, 1);
                    interfaceC6988n2.t(objA6);
                }
                p308oi.q qVar2 = (p308oi.q) objA6;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916267612);
                boolean zC6 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA7 = interfaceC6988n2.A();
                if (zC6 || objA7 == c0912a) {
                    objA7 = new Aa.k(socialProfileRoomFragment, i10);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.p pVar2 = (p308oi.p) objA7;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1916263465);
                boolean zC7 = interfaceC6988n2.C(socialProfileRoomFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC7 || objA8 == c0912a) {
                    objA8 = new K(socialProfileRoomFragment, 6);
                    interfaceC6988n2.t(objA8);
                }
                interfaceC6988n2.J();
                Y0.e(strS, cVar2, aVar, lVar, pVar, lVar2, qVar2, pVar2, (p308oi.a) objA8, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SocialProfileRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f50085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f50085a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50085a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50086a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50086a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50086a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50087a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50087a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50087a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public SocialProfileRoomFragment() {
        Aa.e eVar = new Aa.e(this, 9);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f50081a = a0.a(this, G.f62970a.b(SocialProfileRoomViewModel.class), new d(kVarA), new e(kVarA), eVar);
        this.f50082b = new Zb.f();
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1954772905);
        F.a(Rb.n.f17013h.b(this.f50082b), H0.i.c(1345194729, true, new a(), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f50082b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SocialProfileRoomViewModel socialProfileRoomViewModelT1 = t1();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("KEY_SOCIAL_PROFILE_MODULE_TYPE") : null;
        Bundle arguments2 = getArguments();
        socialProfileRoomViewModelT1.init(string, arguments2 != null ? arguments2.getString("key_profile_id") : null);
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
        t1().load();
    }

    public final SocialProfileRoomViewModel t1() {
        return (SocialProfileRoomViewModel) this.f50081a.getValue();
    }
}
