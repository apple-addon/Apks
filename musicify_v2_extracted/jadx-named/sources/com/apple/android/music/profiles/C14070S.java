package com.apple.android.music.profiles;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0322j0;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p298O4.C4368a;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p529Zb.InterfaceC8260g;
import p568bc.C9922g;
import p656g8.C18690c;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: com.apple.android.music.profiles.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14070S {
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
    /* JADX INFO: renamed from: a */
    public static final void m17620a(final InterfaceC4280i interfaceC4280i, final C6509L c6509l, final AbstractC14074W.d dVar, final C14042D c14042d, final InterfaceC8260g interfaceC8260g, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i interfaceC4280i2;
        int i11;
        C14042D c14042d2;
        C25672c c25672cM24825b;
        C5559T0 c5559t0M8445e;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1640589969);
        if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c6509l) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(dVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c14042d2 = c14042d;
            i11 |= c25613qMo31819i.mo31809O(c14042d2) ? 2048 : 1024;
        } else {
            c14042d2 = c14042d;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? c25613qMo31819i.mo31809O(interfaceC8260g) : c25613qMo31819i.mo31797C(interfaceC8260g) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1443904115);
            if (dVar.f48970c.f49005f) {
                C0322j0.f1125a.m550g(c6509l, c25613qMo31819i, ((i12 >> 3) & 14) | C13449BR.textColorOverride);
            }
            c25613qMo31819i.m31917Y(false);
            final InterfaceC8260g interfaceC8260g2 = (InterfaceC8260g) c25613qMo31819i.mo31835y(C5068n.f17229h);
            C14085d0 c14085d0 = dVar.f48970c;
            String str = c14085d0.f49002c;
            c25613qMo31819i.mo31810P(1443917478);
            if (str == null) {
                c25672cM24825b = null;
            } else {
                c25613qMo31819i.mo31810P(-1533616101);
                c25672cM24825b = C18690c.m24825b(str, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            boolean z10 = true;
            if (c14085d0.f49005f) {
                c25613qMo31819i.mo31810P(1811941127);
                C6157v c6157v = C6157v.f20766a;
                float f10 = C14071T.f48961a;
                c6157v.getClass();
                c5559t0M8445e = C6157v.m8444d(f10, c25613qMo31819i, 54, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1812068785);
                C6157v c6157v2 = C6157v.f20766a;
                float f11 = C14071T.f48961a;
                c6157v2.getClass();
                c5559t0M8445e = C6157v.m8445e(false, f11, c25613qMo31819i, C13449BR.textColorOverride, 1);
                c25613qMo31819i.m31917Y(false);
            }
            C5559T0 c5559t0 = c5559t0M8445e;
            c25613qMo31819i.mo31810P(1443933091);
            boolean zMo31797C = ((i12 & 7168) == 2048) | c25613qMo31819i.mo31797C(dVar) | c25613qMo31819i.mo31809O(c25672cM24825b);
            if ((57344 & i12) != 16384 && ((i12 & 32768) == 0 || !c25613qMo31819i.mo31797C(interfaceC8260g))) {
                z10 = false;
            }
            boolean zMo31797C2 = zMo31797C | z10 | c25613qMo31819i.mo31797C(interfaceC8260g2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                final C14042D c14042d3 = c14042d2;
                final C25672c c25672c = c25672cM24825b;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.profiles.H
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        C14042D c14042d4 = c14042d3;
                        AbstractC14074W.d dVar2 = dVar;
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(840475962, new C14062K(dVar2, c25672c, c14042d4), true), 3);
                        InterfaceC6502E.m8743d(LazyColumn, dVar2.f48971d.size(), null, new C1852h(-1132798191, new C14067P(dVar2, interfaceC8260g, interfaceC8260g2, c14042d4), true), 6);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280i2, c6509l, c5559t0, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, i12 & 126, 504);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.profiles.I
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C14042D c14042d4 = c14042d;
                    InterfaceC8260g interfaceC8260g3 = interfaceC8260g;
                    C14070S.m17620a(interfaceC4280i, c6509l, dVar, c14042d4, interfaceC8260g3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17621b(final AbstractC14074W uiState, final String str, final C14042D c14042d, final InterfaceC8260g mixedContentLockupFactory, final C6509L c6509l, InterfaceC21233l interfaceC21233l, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21233l interfaceC21233l2;
        final InterfaceC21233l interfaceC21233l3;
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1946599354);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(c14042d) ? 256 : 128) | (c25613qMo31819i.mo31809O(mixedContentLockupFactory) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c6509l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21233l3 = interfaceC21233l;
        } else {
            c25613qMo31819i.m31941z0();
            int i12 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i12 == 0 || c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31810P(1041068970);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C4368a(3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC21233l2 = (InterfaceC21233l) objMo31795A;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l2 = interfaceC21233l;
            }
            c25613qMo31819i.m31918Z();
            if (uiState instanceof AbstractC14074W.b) {
                c25613qMo31819i.mo31810P(-2086487766);
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
                c25613qMo31819i.m31917Y(false);
            } else {
                boolean z10 = uiState instanceof AbstractC14074W.d;
                InterfaceC21222a<Unit> interfaceC21222a2 = c14042d.f48878e;
                if (z10) {
                    c25613qMo31819i.mo31810P(-2086373066);
                    AbstractC14074W.d dVar = (AbstractC14074W.d) uiState;
                    if (C19981l.m26521c(dVar.f48968a, str)) {
                        c25613qMo31819i.mo31810P(-2086284065);
                        interfaceC21233l2.invoke(dVar.f48969b);
                        m17622c(dVar, c14042d, mixedContentLockupFactory, c6509l, c25613qMo31819i, (i11 >> 3) & 8176);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(-2085965912);
                        c25613qMo31819i.mo31810P(1041090071);
                        boolean z11 = ((i11 & 112) == 32) | ((i11 & 14) == 4);
                        Object objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z11 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new C14043E(uiState, 0, str);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        InterfaceC21222a message = (InterfaceC21222a) objMo31795A2;
                        c25613qMo31819i.m31917Y(false);
                        C19981l.m26525g(message, "message");
                        interfaceC21222a.invoke();
                        C6045f1.m8398d(null, interfaceC21222a2, c25613qMo31819i, 6, 0);
                        c25613qMo31819i.m31917Y(false);
                    }
                    c25613qMo31819i.m31917Y(false);
                } else if (uiState instanceof AbstractC14074W.c) {
                    c25613qMo31819i.mo31810P(-2085606529);
                    C6045f1.m8398d(((AbstractC14074W.c) uiState).f48967a, interfaceC21222a2, c25613qMo31819i, 0, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (!(uiState instanceof AbstractC14074W.a)) {
                        throw C2444A.m3845a(1041071913, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-2085402177);
                    C6045f1.m8398d(((AbstractC14074W.a) uiState).f48965a, interfaceC21222a2, c25613qMo31819i, 0, 0);
                    c25613qMo31819i.m31917Y(false);
                }
            }
            interfaceC21233l3 = interfaceC21233l2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c14042d, mixedContentLockupFactory, c6509l, interfaceC21233l3, interfaceC21222a, i10) { // from class: com.apple.android.music.profiles.F

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f48884b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C14042D f48885c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC8260g f48886d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6509L f48887e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21233l f48888f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f48889g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C14042D c14042d2 = this.f48885c;
                    InterfaceC21233l interfaceC21233l4 = this.f48888f;
                    InterfaceC21222a interfaceC21222a3 = this.f48889g;
                    C14070S.m17621b(this.f48883a, this.f48884b, c14042d2, this.f48886d, this.f48887e, interfaceC21233l4, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17622c(AbstractC14074W.d dVar, C14042D c14042d, InterfaceC8260g interfaceC8260g, C6509L c6509l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final C6509L c6509l2;
        final AbstractC14074W.d dVar2;
        final C14042D c14042d2;
        final InterfaceC8260g interfaceC8260g2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-223863085);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(dVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c14042d) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(interfaceC8260g) : c25613qMo31819i.mo31797C(interfaceC8260g) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c6509l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c6509l2 = c6509l;
            interfaceC8260g2 = interfaceC8260g;
            c14042d2 = c14042d;
            dVar2 = dVar;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6);
            int i12 = (i11 >> 6) & 112;
            int i13 = i11 << 6;
            m17620a(interfaceC4280iM2925k, c6509l, dVar, c14042d, interfaceC8260g, c25613qMo31819i, i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344));
            c6509l2 = c6509l;
            dVar2 = dVar;
            c14042d2 = c14042d;
            interfaceC8260g2 = interfaceC8260g;
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-2054523571, true, new C14068Q(c14042d2), c25613qMo31819i), c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.profiles.G
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C14042D c14042d3 = c14042d2;
                    InterfaceC8260g interfaceC8260g3 = interfaceC8260g2;
                    C6509L c6509l3 = c6509l2;
                    C14070S.m17622c(dVar2, c14042d3, interfaceC8260g3, c6509l3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
