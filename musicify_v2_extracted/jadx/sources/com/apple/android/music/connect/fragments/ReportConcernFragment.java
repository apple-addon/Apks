package com.apple.android.music.connect.fragments;

import E1.M;
import I.C1265t0;
import I.C1277z0;
import J3.C1366x;
import K.C1541j0;
import K.C1565w;
import K.U;
import Nj.C1699g;
import Nj.K;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.B1;
import Sb.F5;
import U.C2403c;
import U.InterfaceC2404d;
import V0.C2558y;
import V0.L;
import V0.a0;
import V0.f0;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.model.QueryContext;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p042bi.o;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p308oi.r;
import p446w0.C1;
import p446w0.C6432j3;
import p446w0.C6510u5;
import p446w0.S5;
import p446w0.W1;
import p446w0.Y2;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/connect/fragments/ReportConcernFragment;", "LYb/f;", "<init>", "()V", "Ll8/b;", "concernsResponse", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "postConcernResult", "", "selectedConcernId", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "lyricsViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportConcernFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f42932c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f42933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f42934b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Map.Entry<String, String>> f42935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReportConcernFragment f42936b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Map.Entry<String, String>> list, ReportConcernFragment reportConcernFragment) {
            this.f42935a = list;
            this.f42936b = reportConcernFragment;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            f0 gVar;
            InterfaceC5563g.a.e eVar;
            InterfaceC5563g.a.c cVar;
            InterfaceC5563g.a.C0784a c0784a;
            InterfaceC5563g.a.b bVar;
            InterfaceC2404d items = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            kotlin.jvm.internal.l.g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            int i10 = iIntValue2;
            if ((i10 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                long jA = p411u1.a.a(interfaceC6988n2, R.color.credits_section_background_color);
                List<Map.Entry<String, String>> list = this.f42935a;
                if (iIntValue == 0) {
                    interfaceC6988n2.P(-1736118639);
                    E1 e10 = n.f17011f;
                    gVar = new p003a0.g(((p036bc.f) interfaceC6988n2.y(e10)).f35685j.f28628a, ((p036bc.f) interfaceC6988n2.y(e10)).f35685j.f28629b, new p003a0.f(), new p003a0.f());
                    interfaceC6988n2.J();
                } else if (iIntValue == o.s(list)) {
                    interfaceC6988n2.P(-1735522261);
                    E1 e11 = n.f17011f;
                    gVar = new p003a0.g(new p003a0.f(), new p003a0.f(), ((p036bc.f) interfaceC6988n2.y(e11)).f35685j.f28630c, ((p036bc.f) interfaceC6988n2.y(e11)).f35685j.f28631d);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1734946715);
                    interfaceC6988n2.J();
                    gVar = a0.f23213a;
                }
                O0.i iVarB = C1565w.b(aVar, jA, gVar);
                E1 e12 = n.f17008c;
                float f10 = ((p036bc.l) interfaceC6988n2.y(e12)).f35822g;
                float f11 = ((p036bc.l) interfaceC6988n2.y(e12)).f35822g;
                interfaceC6988n2.P(82595103);
                float f12 = iIntValue == 0 ? M.f(interfaceC6988n2, R.dimen.line_divider_stroke) : 0;
                interfaceC6988n2.J();
                interfaceC6988n2.P(82604047);
                float f13 = iIntValue == o.s(list) ? M.f(interfaceC6988n2, R.dimen.line_divider_stroke) : 0;
                interfaceC6988n2.J();
                O0.i iVarI = O0.i(iVarB, f10, f12, f11, f13);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarI, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA, cVar2, interfaceC6988n2);
                InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                H1.c(j0Q, eVar2, interfaceC6988n2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                H1.a(interfaceC6988n2, numValueOf, bVar2);
                InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                H1.b(interfaceC6988n2, c0784a2);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar, interfaceC6988n2);
                interfaceC6988n2.P(-1407651255);
                if (iIntValue > 0) {
                    c0784a = c0784a2;
                    bVar = bVar2;
                    cVar = cVar2;
                    eVar = eVar2;
                    C1.a(C2062f1.e(aVar, 1.0f), M.f(interfaceC6988n2, R.dimen.line_divider_stroke), 0L, interfaceC6988n2, 6, 4);
                } else {
                    eVar = eVar2;
                    cVar = cVar2;
                    c0784a = c0784a2;
                    bVar = bVar2;
                }
                interfaceC6988n2.J();
                O0.i iVarH = C2062f1.h(aVar, M.f(interfaceC6988n2, R.dimen.report_concern_item_height), 0.0f, 2);
                interfaceC6988n2.P(-1407629940);
                ReportConcernFragment reportConcernFragment = this.f42936b;
                boolean zC = interfaceC6988n2.C(reportConcernFragment) | interfaceC6988n2.C(list) | ((i10 & 112) == 32);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Zb.d(reportConcernFragment, list, iIntValue);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                O0.i iVarC2 = U.c(iVarH, false, null, null, (p308oi.a) objA, 15);
                C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 48);
                int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q2 = interfaceC6988n2.q();
                O0.i iVarC3 = O0.h.c(iVarC2, interfaceC6988n2);
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2047a1A, cVar, interfaceC6988n2);
                H1.c(j0Q2, eVar, interfaceC6988n2);
                F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
                H1.c(iVarC3, dVar, interfaceC6988n2);
                O0.i iVarJ = O0.j(aVar, 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(e12)).f35822g, 0.0f, 11);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                S5.b(list.get(iIntValue).getValue(), iVarJ.d1(new C2100x0(1.0f, true)), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 130040);
                F.a(W1.f78710c.b(new O1.f(Float.NaN)), H0.i.c(999995823, true, new com.apple.android.music.connect.fragments.c(reportConcernFragment, list, iIntValue), interfaceC6988n2), interfaceC6988n2, 56);
                interfaceC6988n2.u();
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarJ = O0.j(C2062f1.e(O0.i.a.f14365a, 1.0f), 0.0f, M.f(interfaceC6988n2, R.dimen.larger_margin), 0.0f, M.f(interfaceC6988n2, R.dimen.default_padding), 5);
                long jA = p411u1.a.a(interfaceC6988n2, R.color.credits_section_background_color);
                E1 e10 = n.f17011f;
                O0.i iVarB = C1565w.b(iVarJ, jA, ((p036bc.f) interfaceC6988n2.y(e10)).f35685j);
                X xD = ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35716t.d(interfaceC6988n2);
                Y2 y10 = Y2.f78795a;
                E1 e11 = n.f17009d;
                long j10 = ((p036bc.a) interfaceC6988n2.y(e11)).f35667z;
                long j11 = ((p036bc.a) interfaceC6988n2.y(e11)).f35667z;
                long jA2 = p411u1.a.a(interfaceC6988n2, R.color.credits_section_background_color);
                long jA3 = p411u1.a.a(interfaceC6988n2, R.color.credits_section_background_color);
                long j12 = C2558y.f23310h;
                C6510u5 c6510u5C = Y2.c(j10, j11, jA2, jA3, j12, j12, 0L, 0L, interfaceC6988n2, 2147477452);
                p003a0.g gVar = ((p036bc.f) interfaceC6988n2.y(e10)).f35685j;
                int i10 = ReportConcernFragment.f42932c;
                ReportConcernFragment reportConcernFragment = ReportConcernFragment.this;
                String concernComments = reportConcernFragment.t1().getConcernComments();
                if (concernComments == null) {
                    concernComments = "";
                }
                interfaceC6988n2.P(82793605);
                boolean zC = interfaceC6988n2.C(reportConcernFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new F5(reportConcernFragment, 7);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C6432j3.b(concernComments, (p308oi.l) objA, iVarB, false, xD, com.apple.android.music.connect.fragments.a.f42950a, null, null, null, 0, 5, gVar, c6510u5C, interfaceC6988n2, 12582912, C.ENCODING_PCM_32BIT, 1572696);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ReportConcernFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ReportConcernFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = ReportConcernFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ReportConcernFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ReportConcernFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = ReportConcernFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReportConcernFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f42945a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(i iVar) {
            super(0);
            this.f42945a = iVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f42945a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42946a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f42946a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((g0) this.f42946a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42947a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f42947a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f42947a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42949b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f42949b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f42949b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ReportConcernFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ReportConcernFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new j(new i()));
        H h3 = G.f62970a;
        this.f42933a = androidx.fragment.app.a0.a(this, h3.b(ReportConcernViewModel.class), new k(kVarA), new l(kVarA), new m(kVarA));
        this.f42934b = androidx.fragment.app.a0.a(this, h3.b(DialogFlowViewModel.class), new f(), new g(), new h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1413335356);
        p240l8.b bVar = (p240l8.b) com.apple.android.music.library3.librarypin.j.g(t1().getConcernBagResponseLiveResult(), interfaceC6988n).getValue();
        interfaceC6988n.P(1820593890);
        if (bVar == null) {
            bVar = null;
        } else {
            s1(bVar, interfaceC6988n, (i10 << 3) & 112);
        }
        interfaceC6988n.J();
        if (bVar == null) {
            Sb.E1.a(null, interfaceC6988n, 0, 1);
        }
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        ReportConcernViewModel reportConcernViewModelT1 = t1();
        Bundle arguments = getArguments();
        reportConcernViewModelT1.requestConcernsFromBag((arguments == null || (string = arguments.getString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE)) == null) ? null : p240l8.a.valueOf(string));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return;
        }
        ((DialogFlowViewModel) this.f42934b.getValue()).notifyPromptMessage(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        String string;
        p240l8.a aVarValueOf;
        DialogHostViewModel dialogHostViewModelD1;
        kotlin.jvm.internal.l.g(item, "item");
        Object systemService = requireActivity().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(requireView().getWindowToken(), 0);
        }
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelD1 = dialogHostFragment.d1()) != null) {
            dialogHostViewModelD1.notifyPositiveOptionEnabled(false);
        }
        d0 d0VarA = androidx.fragment.app.a0.a(this, G.f62970a.b(PlayerLyricsViewModel.class), new c(), new d(), new e());
        ReportConcernViewModel reportConcernViewModelT1 = t1();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE)) == null || (aVarValueOf = p240l8.a.valueOf(string)) == null) {
            throw new IllegalStateException(F9.j.c("Mandatory BUNDLE_KEY_CONCERN_TYPE argument missing for ", "ReportConcernFragment", "!"));
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(ReportConcernViewModel.BUNDLE_KEY_ID) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(ReportConcernViewModel.BUNDLE_KEY_POST_COMMENT_ID) : null;
        Bundle arguments4 = getArguments();
        String string4 = arguments4 != null ? arguments4.getString(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_ID) : null;
        Bundle arguments5 = getArguments();
        int i10 = arguments5 != null ? arguments5.getInt(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_TYPE) : 0;
        Bundle arguments6 = getArguments();
        String string5 = arguments6 != null ? arguments6.getString(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_AUC_TYPE) : null;
        Bundle arguments7 = getArguments();
        String string6 = arguments7 != null ? arguments7.getString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER) : null;
        Bundle arguments8 = getArguments();
        String string7 = arguments8 != null ? arguments8.getString(ReportConcernViewModel.REQUEST_PARAM_LINE_ID) : null;
        String currentSystemLyricsLanguage = ((PlayerLyricsViewModel) d0VarA.getValue()).getCurrentSystemLyricsLanguage();
        Bundle arguments9 = getArguments();
        String string8 = arguments9 != null ? arguments9.getString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID) : null;
        Bundle arguments10 = getArguments();
        String string9 = arguments10 != null ? arguments10.getString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID) : null;
        Bundle arguments11 = getArguments();
        QueryContext queryContext = arguments11 != null ? (QueryContext) ExtensionsKt.l(arguments11, "intent_key_report_a_concern_item", QueryContext.class) : null;
        Bundle arguments12 = getArguments();
        String string10 = arguments12 != null ? arguments12.getString(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID) : null;
        Bundle arguments13 = getArguments();
        reportConcernViewModelT1.postConcern(new p240l8.c(aVarValueOf, string2, string3, string4, i10, string6, string7, currentSystemLyricsLanguage, string5, string8, string9, queryContext, string10, arguments13 != null ? arguments13.getString(ReportConcernViewModel.RAC_REQUEST_PARAM_REVISION_ID) : null));
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        DialogHostViewModel dialogHostViewModelD1;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            ((DialogFlowViewModel) this.f42934b.getValue()).notifyPromptMessage(getString(R.string.report_concern_activity_action_bar_title));
            ComponentCallbacksC2867o parentFragment = getParentFragment();
            DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
            if (dialogHostFragment != null && (dialogHostViewModelD1 = dialogHostFragment.d1()) != null) {
                dialogHostViewModelD1.notifyPositiveOptionEnabled(false);
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && DialogHostFragmentKt.c(arguments2)) {
            ComponentCallbacksC2867o parentFragment2 = getParentFragment();
            DialogHostFragment dialogHostFragment2 = parentFragment2 instanceof DialogHostFragment ? (DialogHostFragment) parentFragment2 : null;
            if (dialogHostFragment2 != null) {
                androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new com.apple.android.music.connect.fragments.d(this, dialogHostFragment2, null), 3);
            }
        }
        t1().getResponseLiveData().observe(getViewLifecycleOwner(), new ReportConcernFragment$sam$androidx_lifecycle_Observer$0(new C1265t0(this, 5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(p240l8.b bVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        boolean z10;
        C6994q c6994qI = interfaceC6988n.i(-396453765);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(bVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(t1().getResponseLiveData(), c6994qI);
            c6994qI.P(-1673573015);
            T0 t9 = (T0) interfaceC7000t0G.getValue();
            U0 u9 = t9 != null ? t9.f40702a : null;
            U0 u10 = U0.LOADING;
            O0.i iVarD2 = C2062f1.d(L.c(aVar, 0.0f, 0.0f, u9 == u10 ? 0.5f : 1.0f, 0.0f, null, false, 524283), 1.0f);
            c6994qI.P(-1673571890);
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
                iVarD2 = O0.j(C1565w.b(iVarD2, p411u1.a.a(c6994qI, R.color.credits_page_background_color), a0.f23213a), 0.0f, ((p036bc.l) c6994qI.y(n.f17008c)).f35822g, 0.0f, 0.0f, 13);
            }
            c6994qI.Y(false);
            c6994qI.Y(false);
            E1 e10 = n.f17008c;
            O0.i iVarH = O0.h(iVarD2, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            S5.b(O1.q.s(c6994qI, bVar.f63437b), O0.h(aVar, ((p036bc.l) c6994qI.y(e10)).f35822g, 0.0f, 2), ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35719x.d(c6994qI), c6994qI, 0, 0, 130040);
            c6994qI = c6994qI;
            List listM0 = v.M0(bVar.f63439d.entrySet());
            O0.i iVarE = C2062f1.e(O0.j(aVar, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35822g, 0.0f, 0.0f, 13), 1.0f);
            c6994qI.P(-936435109);
            boolean zC = c6994qI.C(listM0) | c6994qI.C(this);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new C1541j0(listM0, 1, this);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.a(iVarE, null, null, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 510);
            c6994qI.Y(true);
            c6994qI.P(-1673244523);
            T0 t10 = (T0) interfaceC7000t0G.getValue();
            if ((t10 != null ? t10.f40702a : null) == u10) {
                c6994qI.P(-1673235224);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new B1(2);
                    c6994qI.t(objA2);
                }
                z10 = false;
                c6994qI.Y(false);
                Sb.E1.a(U.b(aVar, null, null, false, null, (p308oi.a) objA2, 28), c6994qI, 0, 0);
            } else {
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1277z0(i10, 1, this, bVar);
        }
    }

    public final ReportConcernViewModel t1() {
        return (ReportConcernViewModel) this.f42933a.getValue();
    }
}
