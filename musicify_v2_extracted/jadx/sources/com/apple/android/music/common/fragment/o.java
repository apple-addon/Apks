package com.apple.android.music.common.fragment;

import Ba.h0;
import Ba.j0;
import Ba.l0;
import E1.M;
import K.C1565w;
import K.E;
import Nj.K;
import O4.H;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.Y0;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.G;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3295k0;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.F;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p252m1.C5460n0;
import p291o1.InterfaceC5563g;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NavTabsViewModel f41579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f41581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H f41582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F7.p f41583e;

    public o(NavTabsViewModel navTabsViewModel, MusicContentFragment musicContentFragment, InterfaceC7000t0 interfaceC7000t0, H h3, F7.p pVar) {
        this.f41579a = navTabsViewModel;
        this.f41580b = musicContentFragment;
        this.f41581c = interfaceC7000t0;
        this.f41582d = h3;
        this.f41583e = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.apple.android.music.common.fragment.MusicContentFragment] */
    /* JADX WARN: Type inference failed for: r5v1, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.apple.android.music.common.fragment.MusicContentFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            j0 j0Var = j0.f1143a;
            O0.i iVarW = C2062f1.w(O0.i.a.f14365a, null, 3);
            interfaceC6988n2.P(-1959433268);
            final NavTabsViewModel navTabsViewModel = this.f41579a;
            boolean zC = interfaceC6988n2.C(navTabsViewModel);
            final ?? r10 = this.f41580b;
            boolean zC2 = zC | interfaceC6988n2.C(r10);
            Object objA = interfaceC6988n2.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (zC2 || objA == obj) {
                objA = new C3295k0(navTabsViewModel, 1, r10);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarA = C5460n0.a(iVarW, (p308oi.l) objA);
            float f10 = M.f(interfaceC6988n2, R.dimen.floating_view_elevation);
            E1 e10 = Rb.n.f17011f;
            O0.i applyColorSchemeRoundRect = ExtensionsKt.d(iVarA, f10, ((p036bc.f) interfaceC6988n2.y(e10)).f35686k);
            InterfaceC7000t0 interfaceC7000t0 = this.f41581c;
            l0 l0Var = (l0) interfaceC7000t0.getValue();
            float fB = ExtensionsKt.B(M.f(interfaceC6988n2, R.dimen.corner_radius_pill), interfaceC6988n2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
            kotlin.jvm.internal.l.g(applyColorSchemeRoundRect, "$this$applyColorSchemeRoundRect");
            if (l0Var != null && !l0Var.equals(l0.f1160c)) {
                applyColorSchemeRoundRect = S0.l.a(applyColorSchemeRoundRect, new h0(l0Var, jFloatToRawIntBits));
            }
            E1 e11 = Rb.n.f17009d;
            O0.i iVarA2 = E.a(M.f(interfaceC6988n2, R.dimen.apple_material_bg_stroke), ((p036bc.a) interfaceC6988n2.y(e11)).f35633T, C1565w.b(applyColorSchemeRoundRect, ((p036bc.a) interfaceC6988n2.y(e11)).f35632S, ((p036bc.f) interfaceC6988n2.y(e10)).f35686k), ((p036bc.f) interfaceC6988n2.y(e10)).f35686k);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarA2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            r10.f1(interfaceC6988n2, 0);
            InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(navTabsViewModel.getGetBottomTabsLiveData(), interfaceC6988n2);
            interfaceC6988n2.P(-1608173542);
            boolean zC3 = interfaceC6988n2.C(navTabsViewModel) | interfaceC6988n2.C(r10);
            final H h3 = this.f41582d;
            boolean zC4 = zC3 | interfaceC6988n2.C(h3);
            final F7.p pVar = this.f41583e;
            boolean zO = zC4 | interfaceC6988n2.O(pVar);
            Object objA2 = interfaceC6988n2.A();
            if (zO || objA2 == obj) {
                objA2 = new p308oi.l() { // from class: com.apple.android.music.common.fragment.n
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        C3569y navTab = (C3569y) obj2;
                        kotlin.jvm.internal.l.g(navTab, "navTab");
                        EnumC3570z enumC3570z = navTab.f42696a;
                        if (enumC3570z != null) {
                            NavTabsViewModel navTabsViewModel2 = navTabsViewModel;
                            if (navTabsViewModel2.getSelectedTab() != enumC3570z) {
                                navTabsViewModel2.setSelectedTab(enumC3570z);
                                MusicContentFragment musicContentFragment = r10;
                                G childFragmentManager = musicContentFragment.getChildFragmentManager();
                                kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
                                C2853a c2853aM1 = musicContentFragment.m1(enumC3570z, h3, childFragmentManager);
                                c2853aM1.c(null);
                                c2853aM1.h(false);
                                musicContentFragment.getChildFragmentManager().B();
                            } else {
                                pVar.invoke();
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            p308oi.l lVar = (p308oi.l) objA2;
            interfaceC6988n2.J();
            long jA = p411u1.a.a(interfaceC6988n2, R.color.bottom_navigation_active_indicator);
            List list = (List) interfaceC7000t0G.getValue();
            interfaceC6988n2.P(-1608148561);
            if (list != null) {
                Iterator it = list.iterator();
                ?? r11 = r10;
                while (it.hasNext()) {
                    ?? r12 = r11;
                    r12.g1((C3569y) it.next(), kotlin.jvm.internal.l.c((l0) interfaceC7000t0.getValue(), l0.f1160c) ? jA : F3.m.c(F.a(F3.m.L(jA), ((l0) interfaceC7000t0.getValue()).f1162b.invoke().intValue(), ((l0) interfaceC7000t0.getValue()).f1161a)), lVar, interfaceC6988n2, 0);
                    r11 = r12;
                }
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
