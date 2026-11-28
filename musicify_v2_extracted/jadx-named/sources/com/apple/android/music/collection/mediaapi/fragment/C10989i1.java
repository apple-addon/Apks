package com.apple.android.music.collection.mediaapi.fragment;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15409Y0;
import com.apple.android.music.p586ui.modal.C15458p0;
import com.apple.android.music.p586ui.modal.C15478z;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p000A.C0001b;
import p032Ba.C0335u;
import p048C4.C0558f;
import p116F7.C1313G;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2957I;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p293O.C4211f1;
import p293O.C4214g1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p298O4.C4345B;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5916N2;
import p389Sb.C5982X;
import p398T0.InterfaceC6251o;
import p408Ta.C6416j0;
import p408Ta.C6421m;
import p408Ta.C6423n;
import p408Ta.C6427q;
import p408Ta.C6428r;
import p424U5.C6626J;
import p438V0.C7017y;
import p568bc.C9916a;
import p581cb.C10231e0;
import p628f.C18345d;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21430a1;
import p828q7.C21867k;
import p828q7.EnumC21868l;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10989i1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f40342H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC25617r0 f40343L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC4052G f40344M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40345Q;

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40346T;

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ InterfaceC25623t0 f40347U;

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40348V;

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ int f40349W;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ int f40350X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ float f40351Y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40352a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15409Y0 f40353b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25617r0 f40354c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6427q f40355d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6428r f40356e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6423n f40357f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6421m f40358g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f40359h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21430a1 f40360j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC6251o f40361k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f40362l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40363x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC25623t0<EnumC21868l> f40364y;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40365a;

        static {
            int[] iArr = new int[EnumC15469u0.values().length];
            try {
                iArr[EnumC15469u0.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15469u0.HALF_EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15469u0.COLLAPSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40365a = iArr;
        }
    }

    public C10989i1(PlaylistEditFragment playlistEditFragment, C15409Y0 c15409y0, InterfaceC25617r0 interfaceC25617r0, C6427q c6427q, C6428r c6428r, C6423n c6423n, C6421m c6421m, float f10, InterfaceC21430a1 interfaceC21430a1, InterfaceC6251o interfaceC6251o, boolean z10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, int i10, InterfaceC25617r0 interfaceC25617r1, InterfaceC4052G interfaceC4052G, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4, InterfaceC25623t0 interfaceC25623t5, int i11, int i12, float f11) {
        this.f40352a = playlistEditFragment;
        this.f40353b = c15409y0;
        this.f40354c = interfaceC25617r0;
        this.f40355d = c6427q;
        this.f40356e = c6428r;
        this.f40357f = c6423n;
        this.f40358g = c6421m;
        this.f40359h = f10;
        this.f40360j = interfaceC21430a1;
        this.f40361k = interfaceC6251o;
        this.f40362l = z10;
        this.f40363x = interfaceC25623t0;
        this.f40364y = interfaceC25623t1;
        this.f40342H = i10;
        this.f40343L = interfaceC25617r1;
        this.f40344M = interfaceC4052G;
        this.f40345Q = interfaceC25623t2;
        this.f40346T = interfaceC25623t3;
        this.f40347U = interfaceC25623t4;
        this.f40348V = interfaceC25623t5;
        this.f40349W = i11;
        this.f40350X = i12;
        this.f40351Y = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        C21867k c21867k;
        Object obj;
        InterfaceC4280i.a aVar;
        int i10;
        InterfaceC25604n interfaceC25604n2;
        int i11 = 3;
        int i12 = 1;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n3);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n3.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n3.mo31801G();
            if (interfaceC25604n3.mo31817g()) {
                interfaceC25604n3.mo31802H(aVar3);
            } else {
                interfaceC25604n3.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n3);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
            C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
            interfaceC25604n3.mo31810P(-336425900);
            Object objMo31795A = interfaceC25604n3.mo31795A();
            Object obj2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj2) {
                objMo31795A = new C25506A0(-1);
                interfaceC25604n3.mo31830t(objMo31795A);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            interfaceC25604n3.mo31804J();
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f40363x;
            boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
            InterfaceC25623t0<EnumC21868l> interfaceC25623t1 = this.f40364y;
            EnumC21868l value = interfaceC25623t1.getValue();
            int iMo31950p = interfaceC25617r0.mo31950p();
            interfaceC25604n3.mo31810P(-336415622);
            Object objMo31795A2 = interfaceC25604n3.mo31795A();
            if (objMo31795A2 == obj2) {
                objMo31795A2 = new C6626J(interfaceC25623t0, i12, interfaceC25623t1);
                interfaceC25604n3.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n3, -336407590);
            if (objM3c == obj2) {
                objM3c = new C4211f1(interfaceC25623t1, i12);
                interfaceC25604n3.mo31830t(objM3c);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objM3c;
            Object objM3c2 = C0001b.m3c(interfaceC25604n3, -336404032);
            if (objM3c2 == obj2) {
                objM3c2 = new C4214g1(interfaceC25617r0, 2);
                interfaceC25604n3.mo31830t(objM3c2);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objM3c2;
            interfaceC25604n3.mo31804J();
            PlaylistEditFragment playlistEditFragment = this.f40352a;
            playlistEditFragment.getClass();
            interfaceC25604n3.mo31810P(-1650696875);
            Object objMo31795A3 = interfaceC25604n3.mo31795A();
            if (objMo31795A3 == obj2) {
                C25549S c25549s = C25555V.f87862a;
                Object c25579e1 = new C25579e1(interfaceC25604n3.mo31826p());
                interfaceC25604n3.mo31830t(c25579e1);
                objMo31795A3 = c25579e1;
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A3;
            interfaceC25604n3.mo31810P(1440225549);
            Object objMo31795A4 = interfaceC25604n3.mo31795A();
            if (objMo31795A4 == obj2) {
                objMo31795A4 = new C10827J0(interfaceC4052G, playlistEditFragment, interfaceC21233l);
                interfaceC25604n3.mo31830t(objMo31795A4);
            }
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A4;
            Object objM3c3 = C0001b.m3c(interfaceC25604n3, 1440236808);
            if (objM3c3 == obj2) {
                objM3c3 = new C2957I(interfaceC4052G, i11, playlistEditFragment);
                interfaceC25604n3.mo31830t(objM3c3);
            }
            InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) objM3c3;
            Object objM3c4 = C0001b.m3c(interfaceC25604n3, 1440262450);
            if (objM3c4 == obj2) {
                objM3c4 = new C10831K0(interfaceC4052G, playlistEditFragment, interfaceC21233l2);
                interfaceC25604n3.mo31830t(objM3c4);
            }
            InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objM3c4;
            Object objM3c5 = C0001b.m3c(interfaceC25604n3, 1440273677);
            if (objM3c5 == obj2) {
                objM3c5 = new C5916N2(playlistEditFragment, i11);
                interfaceC25604n3.mo31830t(objM3c5);
            }
            interfaceC25604n3.mo31804J();
            C21867k c21867k2 = new C21867k(zBooleanValue, value, interfaceC21237p, interfaceC21233l4, (InterfaceC21233l) objM3c5, interfaceC21237p2, iMo31950p, interfaceC21233l3);
            Object objM3c6 = C0001b.m3c(interfaceC25604n3, -336396236);
            if (objM3c6 == obj2) {
                objM3c6 = new C25506A0(-1);
                interfaceC25604n3.mo31830t(objM3c6);
            }
            InterfaceC25617r0 interfaceC25617r1 = (InterfaceC25617r0) objM3c6;
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-336393797);
            if (interfaceC25617r1.mo31950p() >= 0) {
                int iMo31950p2 = interfaceC25617r1.mo31950p();
                interfaceC25604n3.mo31810P(-336384125);
                Object objMo31795A5 = interfaceC25604n3.mo31795A();
                if (objMo31795A5 == obj2) {
                    objMo31795A5 = new C4345B(interfaceC25617r1, 6);
                    interfaceC25604n3.mo31830t(objMo31795A5);
                }
                interfaceC25604n3.mo31804J();
                playlistEditFragment.m15521t1(c21867k2, iMo31950p2, (InterfaceC21222a) objMo31795A5, interfaceC25604n3, C13449BR.showDescription);
                c21867k = c21867k2;
            } else {
                c21867k = c21867k2;
            }
            interfaceC25604n3.mo31804J();
            C15390O0 c15390o0ShowModalSheet = playlistEditFragment.showModalSheet();
            interfaceC25604n3.mo31810P(-336377060);
            boolean zMo31797C = interfaceC25604n3.mo31797C(playlistEditFragment);
            Object objMo31795A6 = interfaceC25604n3.mo31795A();
            if (zMo31797C || objMo31795A6 == obj2) {
                objMo31795A6 = new C10973e1(playlistEditFragment, interfaceC25617r1, null);
                interfaceC25604n3.mo31830t(objMo31795A6);
            }
            interfaceC25604n3.mo31804J();
            C25555V.m31754g(c15390o0ShowModalSheet, (InterfaceC21237p) objMo31795A6, interfaceC25604n3);
            interfaceC25604n3.mo31810P(-336363586);
            C15409Y0 c15409y0 = this.f40353b;
            boolean zMo31809O = interfaceC25604n3.mo31809O(c15409y0) | interfaceC25604n3.mo31797C(playlistEditFragment);
            Object objMo31795A7 = interfaceC25604n3.mo31795A();
            if (zMo31809O || objMo31795A7 == obj2) {
                objMo31795A7 = new C5982X(c15409y0, i12, playlistEditFragment);
                interfaceC25604n3.mo31830t(objMo31795A7);
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31798D((InterfaceC21222a) objMo31795A7);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditFragment.m15517A1().getRationaleState(), interfaceC25604n3);
            InterfaceC25617r0 interfaceC25617r2 = this.f40354c;
            float fM19316v = ExtensionsKt.m19316v(interfaceC25604n3, interfaceC25617r2.mo31950p());
            interfaceC25604n3.mo31810P(-336325552);
            boolean zMo31809O2 = interfaceC25604n3.mo31809O(interfaceC25623t0M1089c);
            Object objMo31795A8 = interfaceC25604n3.mo31795A();
            if (zMo31809O2 || objMo31795A8 == obj2) {
                objMo31795A8 = new C10231e0(interfaceC25623t0M1089c, 1);
                interfaceC25604n3.mo31830t(objMo31795A8);
            }
            interfaceC25604n3.mo31804J();
            C6416j0.m8667e(fM19316v, (InterfaceC21222a) objMo31795A8, this.f40355d, this.f40356e, this.f40357f, this.f40358g, interfaceC25604n3, 0);
            interfaceC25604n3.mo31810P(-336311884);
            Object objMo31795A9 = interfaceC25604n3.mo31795A();
            if (objMo31795A9 == obj2) {
                objMo31795A9 = C0558f.m1093h(Boolean.FALSE);
                interfaceC25604n3.mo31830t(objMo31795A9);
            }
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objMo31795A9;
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-336308352);
            boolean zMo31797C2 = interfaceC25604n3.mo31797C(playlistEditFragment);
            Object objMo31795A10 = interfaceC25604n3.mo31795A();
            if (zMo31797C2 || objMo31795A10 == obj2) {
                objMo31795A10 = new C0335u(playlistEditFragment, i12, interfaceC25623t2);
                interfaceC25604n3.mo31830t(objMo31795A10);
            }
            interfaceC25604n3.mo31804J();
            C18345d.m24458a(true, (InterfaceC21222a) objMo31795A10, interfaceC25604n3, 6, 0);
            interfaceC25604n3.mo31810P(-336295207);
            if (((Boolean) interfaceC25623t2.getValue()).booleanValue()) {
                String dismissDialogTitle = playlistEditFragment.m15517A1().getDismissDialogTitle();
                String string = playlistEditFragment.getString(R.string.exitplaylist_message);
                String string2 = playlistEditFragment.getString(R.string.exitplaylist_confirm_button);
                interfaceC25604n3.mo31810P(-336278711);
                Object objMo31795A11 = interfaceC25604n3.mo31795A();
                if (objMo31795A11 == obj2) {
                    objMo31795A11 = new C10944W0(interfaceC25623t2, 0);
                    interfaceC25604n3.mo31830t(objMo31795A11);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A11;
                interfaceC25604n3.mo31804J();
                interfaceC25604n3.mo31810P(-336276051);
                boolean zMo31797C3 = interfaceC25604n3.mo31797C(playlistEditFragment);
                Object objMo31795A12 = interfaceC25604n3.mo31795A();
                if (zMo31797C3 || objMo31795A12 == obj2) {
                    objMo31795A12 = new C1313G(playlistEditFragment, 1, interfaceC25623t2);
                    interfaceC25604n3.mo31830t(objMo31795A12);
                }
                interfaceC25604n3.mo31804J();
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                obj = obj2;
                i10 = 2;
                aVar = aVar2;
                C15478z.m19266a(dismissDialogTitle, string, string2, false, true, interfaceC21222a, (InterfaceC21222a) objMo31795A12, null, interfaceC25604n4, 1794048, C13449BR.isUsedInSwipingLists);
                interfaceC25604n2 = interfaceC25604n4;
            } else {
                obj = obj2;
                aVar = aVar2;
                i10 = 2;
                interfaceC25604n2 = interfaceC25604n3;
            }
            Object objM3c7 = C0001b.m3c(interfaceC25604n2, -336263045);
            if (objM3c7 == obj) {
                objM3c7 = C0558f.m1093h(new Pair(Integer.valueOf((int) r7), -1));
                interfaceC25604n2.mo31830t(objM3c7);
            }
            InterfaceC25623t0 interfaceC25623t3 = (InterfaceC25623t0) objM3c7;
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(C5550O0.m8150h(aVar, this.f40359h, 0.0f, i10), 1.0f);
            Unit unit = Unit.f64582a;
            interfaceC25604n2.mo31810P(-336252372);
            InterfaceC21430a1 interfaceC21430a1 = this.f40360j;
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC21430a1);
            InterfaceC6251o interfaceC6251o = this.f40361k;
            boolean zMo31797C4 = zMo31809O3 | interfaceC25604n2.mo31797C(interfaceC6251o);
            Object objMo31795A13 = interfaceC25604n2.mo31795A();
            if (zMo31797C4 || objMo31795A13 == obj) {
                objMo31795A13 = new C10977f1(interfaceC21430a1, interfaceC6251o);
                interfaceC25604n2.mo31830t(objMo31795A13);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM8193d, unit, (PointerInputEventHandler) objMo31795A13);
            interfaceC25604n2.mo31810P(-336241728);
            boolean z10 = this.f40362l;
            long j10 = z10 ? ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q : C7017y.f23611h;
            interfaceC25604n2.mo31804J();
            long j11 = C7017y.f23611h;
            C1852h c1852hM3073c = C1853i.m3073c(-1267899917, true, new C10985h1(playlistEditFragment, z10, this.f40342H, interfaceC25617r2, interfaceC25623t0, c15409y0, this.f40343L), interfaceC25604n2);
            InterfaceC25623t0 interfaceC25623t4 = this.f40347U;
            InterfaceC25604n interfaceC25604n5 = interfaceC25604n2;
            C15458p0.m19261a(interfaceC4280iM25265b, c15409y0.f52205a, j10, c1852hM3073c, j11, C1853i.m3073c(-1541737115, true, new C10950Y0(playlistEditFragment, this.f40344M, interfaceC25623t0, this.f40345Q, this.f40346T, interfaceC25623t4, interfaceC25617r2, interfaceC25623t1, this.f40348V, interfaceC25623t2), interfaceC25604n2), C1853i.m3073c(-1412190167, true, new C10969d1(interfaceC25617r2, playlistEditFragment, this.f40349W, this.f40350X, c21867k, interfaceC6251o, this.f40351Y, z10, c15409y0, interfaceC25623t4, interfaceC25623t0, interfaceC25623t3, interfaceC25617r1), interfaceC25604n2), interfaceC25604n5, 1797120);
            interfaceC25604n5.mo31831u();
        }
        return Unit.f64582a;
    }
}
