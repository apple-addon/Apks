package com.apple.android.music.profiles;

import O4.C1791a;
import S.C2062f1;
import S.C2076l;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import U.C2403c;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S {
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
    public static final void a(final O0.i iVar, final U.L l, final W.d dVar, final D d10, final Zb.g gVar, InterfaceC6988n interfaceC6988n, final int i10) {
        O0.i iVar2;
        int i11;
        D d11;
        C7015c c7015cB;
        T0 t0E;
        C6994q c6994qI = interfaceC6988n.i(-1640589969);
        if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i11 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(l) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(dVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            d11 = d10;
            i11 |= c6994qI.O(d11) ? 2048 : 1024;
        } else {
            d11 = d10;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? c6994qI.O(gVar) : c6994qI.C(gVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(1443904115);
            if (dVar.f47682c.f47717f) {
                Ba.j0.f1143a.g(l, c6994qI, ((i12 >> 3) & 14) | BR.textColorOverride);
            }
            c6994qI.Y(false);
            final Zb.g gVar2 = (Zb.g) c6994qI.y(Rb.n.f17013h);
            d0 d0Var = dVar.f47682c;
            String str = d0Var.f47714c;
            c6994qI.P(1443917478);
            if (str == null) {
                c7015cB = null;
            } else {
                c6994qI.P(-1533616101);
                c7015cB = p140g8.c.b(str, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q, c6994qI);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            boolean z10 = true;
            if (d0Var.f47717f) {
                c6994qI.P(1811941127);
                C2298v c2298v = C2298v.f20504a;
                float f10 = T.f47673a;
                c2298v.getClass();
                t0E = C2298v.d(f10, c6994qI, 54, 0);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1812068785);
                C2298v c2298v2 = C2298v.f20504a;
                float f11 = T.f47673a;
                c2298v2.getClass();
                t0E = C2298v.e(false, f11, c6994qI, BR.textColorOverride, 1);
                c6994qI.Y(false);
            }
            T0 t9 = t0E;
            c6994qI.P(1443933091);
            boolean zC = ((i12 & 7168) == 2048) | c6994qI.C(dVar) | c6994qI.O(c7015cB);
            if ((57344 & i12) != 16384 && ((i12 & 32768) == 0 || !c6994qI.C(gVar))) {
                z10 = false;
            }
            boolean zC2 = zC | z10 | c6994qI.C(gVar2);
            Object objA = c6994qI.A();
            if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                final D d12 = d11;
                final C7015c c7015c = c7015cB;
                p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.profiles.H
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        D d13 = d12;
                        W.d dVar2 = dVar;
                        U.E.f(LazyColumn, null, new H0.h(840475962, new K(dVar2, c7015c, d13), true), 3);
                        U.E.d(LazyColumn, dVar2.f47683d.size(), null, new H0.h(-1132798191, new P(dVar2, gVar, gVar2, d13), true), 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA = lVar;
            }
            c6994qI.Y(false);
            C2403c.a(iVar2, l, t9, null, null, null, false, null, (p308oi.l) objA, c6994qI, i12 & 126, 504);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.profiles.I
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    D d13 = d10;
                    Zb.g gVar3 = gVar;
                    S.a(iVar, l, dVar, d13, gVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final W uiState, final String str, final D d10, final Zb.g mixedContentLockupFactory, final U.L l, p308oi.l lVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        p308oi.l lVar2;
        final p308oi.l lVar3;
        kotlin.jvm.internal.l.g(uiState, "uiState");
        kotlin.jvm.internal.l.g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C6994q c6994qI = interfaceC6988n.i(-1946599354);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(d10) ? 256 : 128) | (c6994qI.O(mixedContentLockupFactory) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(l) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c6994qI.C(aVar) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            lVar3 = lVar;
        } else {
            c6994qI.z0();
            int i12 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i12 == 0 || c6994qI.g0()) {
                c6994qI.P(1041068970);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new C1791a(3);
                    c6994qI.t(objA);
                }
                lVar2 = (p308oi.l) objA;
                c6994qI.Y(false);
            } else {
                c6994qI.I();
                lVar2 = lVar;
            }
            c6994qI.Z();
            if (uiState instanceof W.b) {
                c6994qI.P(-2086487766);
                E1.a(null, c6994qI, 0, 1);
                c6994qI.Y(false);
            } else {
                boolean z10 = uiState instanceof W.d;
                p308oi.a<Unit> aVar2 = d10.f47591e;
                if (z10) {
                    c6994qI.P(-2086373066);
                    W.d dVar = (W.d) uiState;
                    if (kotlin.jvm.internal.l.c(dVar.f47680a, str)) {
                        c6994qI.P(-2086284065);
                        lVar2.invoke(dVar.f47681b);
                        c(dVar, d10, mixedContentLockupFactory, l, c6994qI, (i11 >> 3) & 8176);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(-2085965912);
                        c6994qI.P(1041090071);
                        boolean z11 = ((i11 & 112) == 32) | ((i11 & 14) == 4);
                        Object objA2 = c6994qI.A();
                        if (z11 || objA2 == c0912a) {
                            objA2 = new E(uiState, 0, str);
                            c6994qI.t(objA2);
                        }
                        p308oi.a message = (p308oi.a) objA2;
                        c6994qI.Y(false);
                        kotlin.jvm.internal.l.g(message, "message");
                        aVar.invoke();
                        C2189f1.d(null, aVar2, c6994qI, 6, 0);
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(false);
                } else if (uiState instanceof W.c) {
                    c6994qI.P(-2085606529);
                    C2189f1.d(((W.c) uiState).f47679a, aVar2, c6994qI, 0, 0);
                    c6994qI.Y(false);
                } else {
                    if (!(uiState instanceof W.a)) {
                        throw J3.A.a(1041071913, c6994qI, false);
                    }
                    c6994qI.P(-2085402177);
                    C2189f1.d(((W.a) uiState).f47677a, aVar2, c6994qI, 0, 0);
                    c6994qI.Y(false);
                }
            }
            lVar3 = lVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, d10, mixedContentLockupFactory, l, lVar3, aVar, i10) { // from class: com.apple.android.music.profiles.F

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f47597b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ D f47598c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Zb.g f47599d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ U.L f47600e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f47601f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f47602g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    D d11 = this.f47598c;
                    p308oi.l lVar4 = this.f47601f;
                    p308oi.a aVar3 = this.f47602g;
                    S.b(this.f47596a, this.f47597b, d11, this.f47599d, this.f47600e, lVar4, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(W.d dVar, D d10, Zb.g gVar, U.L l, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final U.L l10;
        final W.d dVar2;
        final D d11;
        final Zb.g gVar2;
        C6994q c6994qI = interfaceC6988n.i(-223863085);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(dVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(d10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(gVar) : c6994qI.C(gVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(l) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            l10 = l;
            gVar2 = gVar;
            d11 = d10;
            dVar2 = dVar;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C5525w c5525wM = Gj.f.m(c6994qI);
            O0.i iVarK = Gj.f.k(aVar, c5525wM, 0.0f, 6);
            int i12 = (i11 >> 6) & 112;
            int i13 = i11 << 6;
            a(iVarK, l, dVar, d10, gVar, c6994qI, i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344));
            l10 = l;
            dVar2 = dVar;
            d11 = d10;
            gVar2 = gVar;
            p506z0.F.a(Rb.n.f17007b.b(c5525wM), H0.i.c(-2054523571, true, new Q(d11), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.profiles.G
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    D d12 = d11;
                    Zb.g gVar3 = gVar2;
                    U.L l11 = l10;
                    S.c(dVar2, d12, gVar3, l11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
