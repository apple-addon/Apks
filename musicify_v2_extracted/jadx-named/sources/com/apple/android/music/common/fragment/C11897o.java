package com.apple.android.music.common.fragment;

import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10996k0;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0318h0;
import p032Ba.C0322j0;
import p032Ba.C0326l0;
import p089E1.C0953M;
import p112F3.C1255m;
import p116F7.C1333p;
import p212K.C2949E;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p298O4.C4351H;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p378S0.C5662l;
import p568bc.C9916a;
import p568bc.C9921f;
import p757m1.C20534n0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11897o implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NavTabsViewModel f42772a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MusicContentFragment f42773b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f42774c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4351H f42775d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1333p f42776e;

    public C11897o(NavTabsViewModel navTabsViewModel, MusicContentFragment musicContentFragment, InterfaceC25623t0 interfaceC25623t0, C4351H c4351h, C1333p c1333p) {
        this.f42772a = navTabsViewModel;
        this.f42773b = musicContentFragment;
        this.f42774c = interfaceC25623t0;
        this.f42775d = c4351h;
        this.f42776e = c1333p;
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
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0322j0 c0322j0 = C0322j0.f1125a;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 3);
            interfaceC25604n2.mo31810P(-1959433268);
            final NavTabsViewModel navTabsViewModel = this.f42772a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(navTabsViewModel);
            final ?? r10 = this.f42773b;
            boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(r10);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (zMo31797C2 || objMo31795A == obj) {
                objMo31795A = new C10996k0(navTabsViewModel, 1, r10);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM8212w, (InterfaceC21233l) objMo31795A);
            float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.floating_view_elevation);
            C25519E1 c25519e1 = C5068n.f17227f;
            InterfaceC4280i applyColorSchemeRoundRect = ExtensionsKt.m19298d(interfaceC4280iM27074a, fM1665f, ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36235k);
            InterfaceC25623t0 interfaceC25623t0 = this.f42774c;
            C0326l0 c0326l0 = (C0326l0) interfaceC25623t0.getValue();
            float fM19294B = ExtensionsKt.m19294B(C0953M.m1665f(interfaceC25604n2, R.dimen.corner_radius_pill), interfaceC25604n2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM19294B)) << 32) | (((long) Float.floatToRawIntBits(fM19294B)) & 4294967295L);
            C19981l.m26525g(applyColorSchemeRoundRect, "$this$applyColorSchemeRoundRect");
            if (c0326l0 != null && !c0326l0.equals(C0326l0.f1142c)) {
                applyColorSchemeRoundRect = C5662l.m8256a(applyColorSchemeRoundRect, new C0318h0(c0326l0, jFloatToRawIntBits));
            }
            C25519E1 c25519e2 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(C0953M.m1665f(interfaceC25604n2, R.dimen.apple_material_bg_stroke), ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36180T, C3058w.m4886b(applyColorSchemeRoundRect, ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36179S, ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36235k), ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36235k);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4782a, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            r10.m16020f1(interfaceC25604n2, 0);
            InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(navTabsViewModel.getGetBottomTabsLiveData(), interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1608173542);
            boolean zMo31797C3 = interfaceC25604n2.mo31797C(navTabsViewModel) | interfaceC25604n2.mo31797C(r10);
            final C4351H c4351h = this.f42775d;
            boolean zMo31797C4 = zMo31797C3 | interfaceC25604n2.mo31797C(c4351h);
            final C1333p c1333p = this.f42776e;
            boolean zMo31809O = zMo31797C4 | interfaceC25604n2.mo31809O(c1333p);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A2 == obj) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.android.music.common.fragment.n
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C12177y navTab = (C12177y) obj2;
                        C19981l.m26525g(navTab, "navTab");
                        EnumC12179z enumC12179z = navTab.f43902a;
                        if (enumC12179z != null) {
                            NavTabsViewModel navTabsViewModel2 = navTabsViewModel;
                            if (navTabsViewModel2.getSelectedTab() != enumC12179z) {
                                navTabsViewModel2.setSelectedTab(enumC12179z);
                                MusicContentFragment musicContentFragment = r10;
                                AbstractC8989G childFragmentManager = musicContentFragment.getChildFragmentManager();
                                C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
                                C9008a c9008aM16025m1 = musicContentFragment.m16025m1(enumC12179z, c4351h, childFragmentManager);
                                c9008aM16025m1.m12267c(null);
                                c9008aM16025m1.m12297h(false);
                                musicContentFragment.getChildFragmentManager().m12155B();
                            } else {
                                c1333p.invoke();
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
            interfaceC25604n2.mo31804J();
            long jM29690a = C23396a.m29690a(interfaceC25604n2, R.color.bottom_navigation_active_indicator);
            List list = (List) interfaceC25623t0M16722g.getValue();
            interfaceC25604n2.mo31810P(-1608148561);
            if (list != null) {
                Iterator it = list.iterator();
                ?? r11 = r10;
                while (it.hasNext()) {
                    ?? r12 = r11;
                    r12.m16021g1((C12177y) it.next(), C19981l.m26521c((C0326l0) interfaceC25623t0.getValue(), C0326l0.f1142c) ? jM29690a : C1255m.m2189c(C15493F.m19321a(C1255m.m2187L(jM29690a), ((C0326l0) interfaceC25623t0.getValue()).f1144b.invoke().intValue(), ((C0326l0) interfaceC25623t0.getValue()).f1143a)), interfaceC21233l, interfaceC25604n2, 0);
                    r11 = r12;
                }
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
