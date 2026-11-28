package com.apple.android.music.widget.charts;

import Ba.C;
import E1.M;
import F9.k;
import J3.C1366x;
import K.C1565w;
import Nj.K;
import O1.q;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import Sa.Q;
import Sb.C2298v;
import T0.InterfaceC2347o;
import Ta.b0;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import V0.i0;
import android.os.Bundle;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.r;
import p024b0.J;
import p024b0.S0;
import p042bi.o;
import p252m1.InterfaceC5434a0;
import p263mc.AbstractC5502v;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/widget/charts/a;", "Lmc/v;", "<init>", "()V", "g", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends AbstractC5502v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f51624b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f51625a = a0.a(this, G.f62970a.b(ChartsWidgetConfigViewModel.class), new h(), new i(), new j());

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetDataSourceFragment$PageContent$1$1", f = "ChartsWidgetDataSourceFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C0622a extends p150gi.i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ L f51626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC2347o f51627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5645a1 f51628c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0622a(L l, InterfaceC2347o interfaceC2347o, InterfaceC5645a1 interfaceC5645a1, Continuation<? super C0622a> continuation) {
            super(2, continuation);
            this.f51626a = l;
            this.f51627b = interfaceC2347o;
            this.f51628c = interfaceC5645a1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0622a(this.f51626a, this.f51627b, this.f51628c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C0622a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (this.f51626a.f21611i.b()) {
                this.f51627b.x(false);
                InterfaceC5645a1 interfaceC5645a1 = this.f51628c;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChartsWidgetConfigViewModel.a f51629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f51630b;

        public b(ChartsWidgetConfigViewModel.a aVar, a aVar2) {
            this.f51629a = aVar;
            this.f51630b = aVar2;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            InterfaceC2404d stickyHeader = interfaceC2404d;
            num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num2.intValue();
            l.g(stickyHeader, "$this$stickyHeader");
            if ((iIntValue & 129) == 128 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                ChartsWidgetConfigViewModel.a aVar = this.f51629a;
                Integer num3 = aVar.f51590b;
                interfaceC6988n2.P(429345143);
                String strS = num3 == null ? null : q.s(interfaceC6988n2, num3.intValue());
                interfaceC6988n2.J();
                if (strS == null && (strS = aVar.f51589a) == null) {
                    strS = "";
                }
                this.f51630b.f1(strS, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f51631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f51632b;

        public c(Q q2, a aVar) {
            this.f51631a = q2;
            this.f51632b = aVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            Serializable serializable = this.f51631a.f19232a;
            String str = serializable instanceof String ? (String) serializable : null;
            if (str != null) {
                a aVar = this.f51632b;
                aVar.g1().selectDataSource(str);
                aVar.d1();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.controls.j f51633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f51634b;

        public d(com.apple.mediaservices.amsuikit.pageview.controls.j jVar, ArrayList arrayList) {
            this.f51633a = jVar;
            this.f51634b = arrayList;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f51633a.invoke(Integer.valueOf(iIntValue), this.f51634b.get(iIntValue));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f51635a;

        public e(ArrayList arrayList) {
            this.f51635a = arrayList;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f51635a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f51636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ChartsWidgetConfigViewModel.a f51637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f51638c;

        public f(ArrayList arrayList, ChartsWidgetConfigViewModel.a aVar, a aVar2) {
            this.f51636a = arrayList;
            this.f51637b = aVar;
            this.f51638c = aVar2;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                Q q2 = (Q) this.f51636a.get(iIntValue);
                interfaceC6988n2.P(425211894);
                boolean z10 = iIntValue == o.s(this.f51637b.f51591c);
                String str = q2.f19233b;
                a aVar = this.f51638c;
                boolean zC = l.c(q2.f19232a, aVar.g1().getDataSourcePlaylistId());
                interfaceC6988n2.P(429366736);
                boolean zC2 = interfaceC6988n2.C(q2) | interfaceC6988n2.C(aVar);
                Object objA = interfaceC6988n2.A();
                if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new c(q2, aVar);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar2 = (p308oi.a) objA;
                interfaceC6988n2.J();
                p263mc.L.c(0, C1565w.b(Kf.f.f(O0.i.a.f14365a, p263mc.L.d(iIntValue == 0, z10, interfaceC6988n2)), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35659q, V0.a0.f23213a), str, aVar2, interfaceC6988n2, zC);
                interfaceC6988n2.P(429384828);
                if (!z10) {
                    p263mc.L.a(interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float f51639a = 12;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f51640b = 8;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return a.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return a.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = a.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5502v
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-889724048);
        L lA = O.a(0, interfaceC6988n, 3);
        float f10 = ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b;
        C2298v.f20504a.getClass();
        T0 t0E = C2298v.e(false, 0.0f, interfaceC6988n, BR.showMoreOptionsButton, 2);
        InterfaceC2347o interfaceC2347o = (InterfaceC2347o) interfaceC6988n.y(C5675o0.f67967i);
        InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) interfaceC6988n.y(C5675o0.f67973p);
        Boolean boolValueOf = Boolean.valueOf(lA.f21611i.b());
        interfaceC6988n.P(-637546778);
        boolean zO = interfaceC6988n.O(lA) | interfaceC6988n.C(interfaceC2347o) | interfaceC6988n.O(interfaceC5645a1);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = new C0622a(lA, interfaceC2347o, interfaceC5645a1, null);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        V.g(boolValueOf, (p) objA, interfaceC6988n);
        O0.i.a aVar = O0.i.a.f14365a;
        O0.i iVarD = C2062f1.d(aVar, 1.0f);
        C2057e.l lVar = C2057e.f18733c;
        O0.e.a aVar2 = O0.c.a.f14350m;
        C2103z c2103zA = C2099x.a(lVar, aVar2, interfaceC6988n, 0);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar3 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar3);
        } else {
            interfaceC6988n.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(c2103zA, cVar, interfaceC6988n);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n);
        O0.i iVarJ = O0.j(aVar, f10, t0E.f18671c, f10, 0.0f, 8);
        C2103z c2103zA2 = C2099x.a(lVar, aVar2, interfaceC6988n, 0);
        int iHashCode2 = Long.hashCode(interfaceC6988n.m());
        J0 j0Q2 = interfaceC6988n.q();
        O0.i iVarC2 = O0.h.c(iVarJ, interfaceC6988n);
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar3);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA2, cVar, interfaceC6988n);
        H1.c(j0Q2, eVar, interfaceC6988n);
        k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
        H1.c(iVarC2, dVar, interfaceC6988n);
        C.f988a.d(q.s(interfaceC6988n, R.string.appwidget_config_charts_title), 0, interfaceC6988n, BR.showDescription, 2);
        String searchQuery = g1().getSearchQuery();
        interfaceC6988n.P(319516357);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new R4.i(this, 13);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        e1(searchQuery, (p308oi.l) objA2, interfaceC6988n, 0);
        interfaceC6988n.u();
        if (1.0f <= 0.0d) {
            T.a.a("invalid weight; must be greater than zero");
        }
        O0.i iVarG = Bh.b.g(new C2100x0(1.0f, true));
        T0 t0J = O2.j.j(C2298v.d(M.f(interfaceC6988n, R.dimen.default_padding), interfaceC6988n, 48, 0), O0.a(f10, 2), interfaceC6988n);
        interfaceC6988n.P(59971222);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj) {
            objA3 = new L0.g(this, 9);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        C2403c.a(iVarG, lA, t0J, null, null, null, false, null, (p308oi.l) objA3, interfaceC6988n, 0, 504);
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    public final void e1(String str, p308oi.l<? super String, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        InterfaceC5645a1 interfaceC5645a1;
        O0.i.a aVar;
        ?? r10;
        C6994q c6994q;
        C6994q c6994q2;
        final String str2 = str;
        final p308oi.l<? super String, Unit> lVar2 = lVar;
        C6994q c6994qI = interfaceC6988n.i(297399930);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.O(str2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(lVar2) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q2 = c6994qI;
        } else {
            InterfaceC5645a1 interfaceC5645a2 = (InterfaceC5645a1) c6994qI.y(C5675o0.f67973p);
            String strS = q.s(c6994qI, R.string.search);
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarF = Kf.f.f(O0.h(C2062f1.e(aVar2, 1.0f), 0.0f, M.f(c6994qI, R.dimen.padding_8), 1), p003a0.h.a(M.f(c6994qI, R.dimen.corner_radius_xl)));
            E1 e10 = n.f17009d;
            O0.i iVarG = O0.g(C1565w.b(iVarF, ((p036bc.a) c6994qI.y(e10)).f35659q, V0.a0.f23213a), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), g.f51639a);
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.e.b bVar2 = O0.c.a.f14349k;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = Y0.a(C2057e.g(g.f51640b), bVar2, c6994qI, 54);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(aVar2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C6994q c6994q3 = c6994qI;
            R1.b(p411u1.c.a(R.drawable.ic_search_magnifyingglass, c6994qI, 6), null, null, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994q3, 56, 4);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode3 = Long.hashCode(c6994q3.f86140T);
            J0 j0T3 = c6994q3.T();
            O0.i iVarC3 = O0.h.c(c2100x0, c6994q3);
            c6994q3.G();
            if (c6994q3.f86139S) {
                c6994q3.H(aVar3);
            } else {
                c6994q3.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994q3);
            H1.c(j0T3, eVar2, c6994q3);
            C1366x.f(iHashCode3, c6994q3, bVar, c6994q3, c0784a);
            H1.c(iVarC3, dVar, c6994q3);
            c6994q3.P(-1128069277);
            if (str.length() == 0) {
                interfaceC5645a1 = interfaceC5645a2;
                r10 = 0;
                aVar = aVar2;
                S5.b(strS, null, ((p036bc.a) c6994q3.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q3.y(n.f17010e)).l.d(c6994q3), c6994q3, 0, 0, 131066);
                c6994q = c6994q3;
            } else {
                interfaceC5645a1 = interfaceC5645a2;
                aVar = aVar2;
                r10 = 0;
                c6994q = c6994q3;
            }
            c6994q.Y(r10);
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            X xA = X.a(((p036bc.g) c6994q.y(n.f17010e)).l.d(c6994q), ((p036bc.a) c6994q.y(e10)).f35667z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            i0 i0Var = new i0(((p036bc.a) c6994q.y(e10)).f35623J);
            p024b0.T0 t9 = new p024b0.T0(r10, r10, 3, BR.duration);
            c6994q.P(-1128038779);
            InterfaceC5645a1 interfaceC5645a3 = interfaceC5645a1;
            boolean zO = c6994q.O(interfaceC5645a3);
            Object objA = c6994q.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new R4.j(interfaceC5645a3, 9);
                c6994q.t(objA);
            }
            c6994q.Y(r10);
            C6994q c6994q4 = c6994q;
            lVar2 = lVar;
            str2 = str;
            J.b(str2, lVar2, iVarE, false, xA, t9, new S0(null, null, null, (p308oi.l) objA, null, 47), true, 0, 0, null, null, null, i0Var, null, c6994q4, (i12 & 14) | 102236544 | (i12 & 112), 0, 48664);
            C6994q c6994q5 = c6994q4;
            k.g(c6994q5, true, true, true);
            c6994q2 = c6994q5;
        }
        p506z0.S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: nc.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f65825a.e1(str2, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void f1(String str, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(876526087);
        if ((((c6994qI.O(str) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            E1 e10 = n.f17009d;
            O0.i iVarG = O0.g(C1565w.b(iVarE, ((p036bc.a) c6994qI.y(e10)).f35658p, V0.a0.f23213a), M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.padding_8));
            Locale locale = Locale.getDefault();
            l.f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            l.f(upperCase, "toUpperCase(...)");
            c6994q = c6994qI;
            S5.b(upperCase, iVarG, ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI), c6994q, 0, 0, 131064);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b0(i10, 3, this, str);
        }
    }

    public final ChartsWidgetConfigViewModel g1() {
        return (ChartsWidgetConfigViewModel) this.f51625a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g1().loadChartSections();
        g1().resetSearch();
    }
}
