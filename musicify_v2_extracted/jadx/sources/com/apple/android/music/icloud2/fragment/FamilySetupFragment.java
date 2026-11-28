package com.apple.android.music.icloud2.fragment;

import Ba.k0;
import E1.M;
import K.A0;
import K.i1;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import O1.q;
import O4.L;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sa.C2141o;
import Sb.C2293u1;
import Sb.C2298v;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.P;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.icloud2.fragment.FamilySetupFragment;
import com.apple.android.music.icloud2.model.FamilySetupViewModel;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5257a;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.InterfaceC5264h;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;
import p020ai.m;
import p020ai.n;
import p020ai.r;
import p033b9.S;
import p033b9.U;
import p033b9.Z;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;", "state", "", "shouldLeave", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilySetupFragment extends Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43395e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f43396d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$1$1", f = "FamilySetupFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = FamilySetupFragment.f43395e;
            FamilySetupFragment familySetupFragment = FamilySetupFragment.this;
            familySetupFragment.x1().checkEligibility(familySetupFragment.t1());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$ScreenContent$2$1", f = "FamilySetupFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43399b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
            super(2, continuation);
            this.f43399b = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new b(this.f43399b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            InterfaceC7000t0 interfaceC7000t0 = this.f43399b;
            int i10 = FamilySetupFragment.f43395e;
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                FamilySetupFragment.this.y1();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            FamilySetupFragment familySetupFragment = (FamilySetupFragment) this.receiver;
            int i10 = FamilySetupFragment.f43395e;
            String bag_value_family_setup_learn_more = familySetupFragment.t1().getBAG_VALUE_FAMILY_SETUP_LEARN_MORE();
            Intent intent = new Intent(familySetupFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
            intent.putExtra("settings_detail_page_type", bag_value_family_setup_learn_more);
            intent.putExtra("key_webview_url", bag_value_family_setup_learn_more);
            familySetupFragment.startActivity(intent);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1", f = "FamilySetupFragment.kt", l = {70}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43400a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilySetupFragment$onViewCreated$1$1", f = "FamilySetupFragment.kt", l = {71}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f43402a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FamilySetupFragment f43403b;

            /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.FamilySetupFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0520a implements InterfaceC1833h, InterfaceC5264h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ FamilySetupFragment f43404a;

                public C0520a(FamilySetupFragment familySetupFragment) {
                    this.f43404a = familySetupFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    FamilySetupViewModel.b bVar = (FamilySetupViewModel.b) obj;
                    int i10 = FamilySetupFragment.f43395e;
                    FamilySetupFragment familySetupFragment = this.f43404a;
                    familySetupFragment.getClass();
                    if (kotlin.jvm.internal.l.c(bVar, FamilySetupViewModel.b.a.f43556a)) {
                        familySetupFragment.y1();
                    } else {
                        if (!(bVar instanceof FamilySetupViewModel.b.C0524b)) {
                            throw new n();
                        }
                        FamilySetupViewModel.b.C0524b c0524b = (FamilySetupViewModel.b.C0524b) bVar;
                        familySetupFragment.w1(c0524b.f43557a, c0524b.f43558b, new S(0, familySetupFragment, FamilySetupFragment.class, "finish", "finish()V", 0));
                    }
                    Unit unit = Unit.f62964a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    return unit;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof InterfaceC1833h) && (obj instanceof InterfaceC5264h)) {
                        return kotlin.jvm.internal.l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.InterfaceC5264h
                public final InterfaceC2826f<?> getFunctionDelegate() {
                    return new C5257a(2, this.f43404a, FamilySetupFragment.class, "onCreateOutcome", "onCreateOutcome(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$FamilySetupOutcome;)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FamilySetupFragment familySetupFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43403b = familySetupFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43403b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f43402a;
                if (i10 == 0) {
                    r.b(obj);
                    int i11 = FamilySetupFragment.f43395e;
                    FamilySetupFragment familySetupFragment = this.f43403b;
                    InterfaceC1832g<FamilySetupViewModel.b> createOutcome = familySetupFragment.x1().getCreateOutcome();
                    C0520a c0520a = new C0520a(familySetupFragment);
                    this.f43402a = 1;
                    if (createOutcome.collect(c0520a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilySetupFragment.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43400a;
            if (i10 == 0) {
                r.b(obj);
                FamilySetupFragment familySetupFragment = FamilySetupFragment.this;
                C viewLifecycleOwner = familySetupFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                a aVar2 = new a(familySetupFragment, null);
                this.f43400a = 1;
                if (P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return FamilySetupFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f43406a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f43406a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43406a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43407a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f43407a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43407a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43408a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f43408a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43408a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43410b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f43410b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43410b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = FamilySetupFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public FamilySetupFragment() {
        p020ai.k kVarA = p020ai.l.a(m.NONE, new f(new e()));
        this.f43396d = a0.a(this, kotlin.jvm.internal.G.f62970a.b(FamilySetupViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new d(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p033b9.Z
    public final void s1(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1398018280);
        final InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(x1().getState(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(x1().getNavigateToFamilyInfo(), interfaceC6988n);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-2060823254);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj) {
            objA = new a(null);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        V.g(unit, (p) objA, interfaceC6988n);
        Boolean bool = (Boolean) interfaceC7000t0C2.getValue();
        bool.getClass();
        interfaceC6988n.P(-2060817388);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C2) | interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new b(interfaceC7000t0C2, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(bool, (p) objA2, interfaceC6988n);
        O0.i.a aVar = O0.i.a.f14365a;
        O0.i iVarD = C2062f1.d(aVar, 1.0f);
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(interfaceC5434a0D, cVar, interfaceC6988n);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n);
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        O0.i iVarC2 = i1.c(Gj.f.k(C2062f1.d(aVar, 1.0f), c5525wM, 0.0f, 6), i1.b(interfaceC6988n), true, true);
        C2298v.f20504a.getClass();
        O0.i iVarJ = O0.j(iVarC2, 0.0f, 0.0f, 0.0f, C2298v.d(0.0f, interfaceC6988n, 48, 1).f18673e, 7);
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, interfaceC6988n, 48);
        int iHashCode2 = Long.hashCode(interfaceC6988n.m());
        J0 j0Q2 = interfaceC6988n.q();
        O0.i iVarC3 = O0.h.c(iVarJ, interfaceC6988n);
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA, cVar, interfaceC6988n);
        H1.c(j0Q2, eVar, interfaceC6988n);
        F9.k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
        H1.c(iVarC3, dVar, interfaceC6988n);
        A0.a(p411u1.c.a(R.drawable.family_upsell_artwork, interfaceC6988n, 6), null, S.J0.a(C2062f1.e(aVar, 1.0f), 1.1f, false), null, InterfaceC5453k.a.f64979a, 0.0f, null, interfaceC6988n, 25016, 104);
        String strS = q.s(interfaceC6988n, R.string.family_setup_page_header);
        E1 e10 = Rb.n.f17010e;
        U.a(strS, ((p036bc.g) interfaceC6988n.y(e10)).f35701d, null, M.f(interfaceC6988n, R.dimen.margin_24), interfaceC6988n, 0, 4);
        U.a(q.s(interfaceC6988n, R.string.description_family_setup), ((p036bc.g) interfaceC6988n.y(e10)).l, null, 0.0f, interfaceC6988n, 0, 12);
        U.a(q.s(interfaceC6988n, R.string.footer_family_setup), ((p036bc.g) interfaceC6988n.y(e10)).l, null, 0.0f, interfaceC6988n, 0, 12);
        M.c(C2062f1.f(aVar, M.f(interfaceC6988n, R.dimen.margin_24)), interfaceC6988n);
        O0.i iVarH = O0.h(C2062f1.e(aVar, 1.0f), M.f(interfaceC6988n, R.dimen.margin_24), 0.0f, 2);
        String strS2 = q.s(interfaceC6988n, R.string.continue_button);
        E1 e11 = Rb.n.f17009d;
        long j10 = ((p036bc.a) interfaceC6988n.y(e11)).f35623J;
        long j11 = ((p036bc.a) interfaceC6988n.y(e11)).f35624K;
        interfaceC6988n.P(-1473451880);
        boolean zO2 = interfaceC6988n.O(interfaceC7000t0C) | interfaceC6988n.C(this);
        Object objA3 = interfaceC6988n.A();
        if (zO2 || objA3 == obj) {
            objA3 = new p308oi.a() { // from class: b9.Q
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.a
                public final Object invoke() {
                    int i11 = FamilySetupFragment.f43395e;
                    FamilySetupViewModel.c cVar2 = (FamilySetupViewModel.c) interfaceC7000t0C.getValue();
                    if (l.c(cVar2.f43559a, Boolean.TRUE) && !cVar2.f43560b) {
                        FamilySetupFragment familySetupFragment = this.f35443a;
                        familySetupFragment.x1().createFamily(familySetupFragment.t1());
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        C2293u1.a(strS2, (p308oi.a) objA3, iVarH, null, j11, j10, null, false, interfaceC6988n, 12582912, 72);
        M.c(C2062f1.f(aVar, M.f(interfaceC6988n, R.dimen.padding_8)), interfaceC6988n);
        O0.i iVarH2 = O0.h(C2062f1.e(aVar, 1.0f), M.f(interfaceC6988n, R.dimen.margin_24), 0.0f, 2);
        String strS3 = q.s(interfaceC6988n, R.string.learn_more_family_sharing);
        long j12 = ((p036bc.a) interfaceC6988n.y(e11)).f35623J;
        interfaceC6988n.P(-1473424536);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA4 = interfaceC6988n.A();
        if (zC2 || objA4 == obj) {
            Object cVar2 = new c(0, this, FamilySetupFragment.class, "showLearnMore", "showLearnMore()V", 0);
            interfaceC6988n.t(cVar2);
            objA4 = cVar2;
        }
        interfaceC6988n.J();
        C2293u1.a(strS3, (p308oi.a) ((p445vi.g) objA4), iVarH2, null, j12, 0L, null, false, interfaceC6988n, 0, BR.isInitialized);
        interfaceC6988n.u();
        interfaceC6988n.P(2036682855);
        if (((FamilySetupViewModel.c) interfaceC7000t0C.getValue()).f43560b) {
            Sb.E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
        F.a(Rb.n.f17007b.b(c5525wM), p033b9.F.f35410a, interfaceC6988n, 56);
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1().onRequestFailed();
        if (!(error instanceof com.apple.android.music.common.viewmodel.a.b)) {
            super.u1(error);
            return;
        }
        com.apple.android.music.common.viewmodel.a.b bVar = (com.apple.android.music.common.viewmodel.a.b) error;
        String string = getString(R.string.ok);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        List listL = Bd.c.l(new com.apple.android.music.ui.modal.V.b(string, new C2141o(this, 3), 2));
        showAlertDialog(new com.apple.android.music.ui.modal.V(bVar.f42146a, bVar.f42147b, listL, null, 56));
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a error) {
        kotlin.jvm.internal.l.g(error, "error");
        x1().onRequestFailed();
        if (error instanceof com.apple.android.music.common.viewmodel.a.h) {
            Y8.a aVar = ((com.apple.android.music.common.viewmodel.a.h) error).f42155a;
            w1(aVar != null ? aVar.c() : null, aVar != null ? aVar.b() : null, new k0(1));
        }
    }

    public final FamilySetupViewModel x1() {
        return (FamilySetupViewModel) this.f43396d.getValue();
    }

    public final void y1() {
        M9.p.p(M.g(this), R.id.family_info_fragment, null, new L(true, false, R.id.family_setup_fragment, true, false, -1, -1, -1, -1), null, 10);
    }
}
