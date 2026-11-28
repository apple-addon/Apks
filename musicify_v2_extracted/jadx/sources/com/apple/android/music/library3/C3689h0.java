package com.apple.android.music.library3;

import S.C2062f1;
import U1.C2424g;
import U5.C2449x;
import X.C2680g;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3689h0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f44631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2680g f44634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2449x f44635f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3689h0(InterfaceC7000t0 interfaceC7000t0, U1.n nVar, p308oi.a aVar, Q7.e eVar, C2680g c2680g, C2449x c2449x) {
        super(2);
        this.f44630a = interfaceC7000t0;
        this.f44631b = nVar;
        this.f44632c = aVar;
        this.f44633d = eVar;
        this.f44634e = c2680g;
        this.f44635f = c2449x;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x0226  */
    /* JADX WARN: Code duplicated, block: B:34:0x022b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x0256  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x030a  */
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
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Y1.g {
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC6988n.a.C0912a c0912a2;
        boolean zO;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a3;
        C2680g c2680g;
        boolean zO2;
        Object objA2;
        InterfaceC6988n.a.C0912a c0912a4;
        boolean zO3;
        Object objA3;
        InterfaceC6988n.a.C0912a c0912a5;
        Object objA4;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f44630a.setValue(Unit.f62964a);
            U1.n nVar = this.f44631b;
            int i10 = nVar.f21798b;
            nVar.n();
            interfaceC6988n2.P(9112794);
            U1.j.a aVarG = nVar.g(E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_12));
            U1.j.a aVarC = nVar.c(E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_12));
            U1.j.b bVarF = nVar.f(E1.M.f(interfaceC6988n2, R.dimen.completion_banner_text_margin_horizontal));
            U1.j.b bVarD = nVar.d(E1.M.f(interfaceC6988n2, R.dimen.completion_banner_text_margin_horizontal));
            U1.n nVar2 = U1.n.this;
            C2424g c2424gL = nVar2.l();
            C2424g c2424gL2 = nVar2.l();
            C2424g c2424gL3 = nVar2.l();
            C2424g c2424gL4 = nVar2.l();
            Q7.e eVar = this.f44633d;
            String str = eVar.f15699b;
            if (str == null) {
                str = "";
            }
            E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(e10)).f35717u.d(interfaceC6988n2);
            E1 e11 = Rb.n.f17009d;
            long j10 = ((p036bc.a) interfaceC6988n2.y(e11)).f35667z;
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(321806);
            boolean zO4 = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(aVarG) | interfaceC6988n2.O(c2424gL2);
            Object objA5 = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a6 = InterfaceC6988n.a.f86081a;
            if (zO4 || objA5 == c0912a6) {
                objA5 = new Y(c2424gL2, aVarG, bVarF, bVarD);
                interfaceC6988n2.t(objA5);
            }
            interfaceC6988n2.J();
            S5.b(str, U1.n.k(aVar, c2424gL, (p308oi.l) objA5), j10, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130040);
            String str2 = eVar.f15701d;
            if (str2 == null) {
                str2 = "";
            }
            p507z1.X xD2 = ((p036bc.g) interfaceC6988n2.y(e10)).f35716t.d(interfaceC6988n2);
            long j11 = ((p036bc.a) interfaceC6988n2.y(e11)).f35667z;
            interfaceC6988n2.P(341146);
            boolean zO5 = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL) | interfaceC6988n2.O(c2424gL3);
            Object objA6 = interfaceC6988n2.A();
            if (zO5) {
                c0912a = c0912a6;
            } else {
                c0912a = c0912a6;
                if (objA6 == c0912a) {
                }
                interfaceC6988n2.J();
                c0912a2 = c0912a;
                S5.b(str2, U1.n.k(aVar, c2424gL2, (p308oi.l) objA6), j11, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD2, interfaceC6988n2, 0, 0, 130040);
                String str3 = eVar.f15702e;
                String str4 = str3 != null ? str3 : "";
                p507z1.X xD3 = ((p036bc.g) interfaceC6988n2.y(e10)).f35717u.d(interfaceC6988n2);
                long jA = p411u1.a.a(interfaceC6988n2, R.color.key_color);
                O0.i iVarX = C2062f1.x(aVar, 3);
                interfaceC6988n2.P(369880);
                zO = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL2) | interfaceC6988n2.O(aVarC);
                objA = interfaceC6988n2.A();
                if (zO) {
                    c0912a3 = c0912a2;
                } else {
                    c0912a3 = c0912a2;
                    if (objA == c0912a3) {
                    }
                    interfaceC6988n2.J();
                    O0.i iVarK = U1.n.k(iVarX, c2424gL3, (p308oi.l) objA);
                    interfaceC6988n2.P(388626);
                    c2680g = this.f44634e;
                    zO2 = interfaceC6988n2.O(c2680g);
                    objA2 = interfaceC6988n2.A();
                    if (zO2 || objA2 == c0912a3) {
                        objA2 = new C3677b0(c2680g, 0);
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    c0912a4 = c0912a3;
                    S5.b(str4, K.U.c(iVarK, false, null, null, (p308oi.a) objA2, 15), jA, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD3, interfaceC6988n2, 0, 0, 130040);
                    O0.i iVarW = C2062f1.w(aVar, null, 3);
                    interfaceC6988n2.P(396514);
                    C2449x c2449x = this.f44635f;
                    zO3 = interfaceC6988n2.O(c2449x) | interfaceC6988n2.C(eVar);
                    objA3 = interfaceC6988n2.A();
                    if (zO3) {
                        c0912a5 = c0912a4;
                    } else {
                        c0912a5 = c0912a4;
                        if (objA3 == c0912a5) {
                        }
                        interfaceC6988n2.J();
                        O0.i iVarC = K.U.c(iVarW, false, null, null, (p308oi.a) objA3, 15);
                        interfaceC6988n2.P(400786);
                        objA4 = interfaceC6988n2.A();
                        if (objA4 == c0912a5) {
                            objA4 = C3681d0.f44584a;
                            interfaceC6988n2.t(objA4);
                        }
                        interfaceC6988n2.J();
                        C3716v0.a(U1.n.k(iVarC, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                        interfaceC6988n2.J();
                        if (nVar.f21798b != i10) {
                            p506z0.S s10 = p506z0.V.f85954a;
                            interfaceC6988n2.D(this.f44632c);
                        }
                    }
                    objA3 = new C3679c0(c2449x, eVar);
                    interfaceC6988n2.t(objA3);
                    interfaceC6988n2.J();
                    O0.i iVarC2 = K.U.c(iVarW, false, null, null, (p308oi.a) objA3, 15);
                    interfaceC6988n2.P(400786);
                    objA4 = interfaceC6988n2.A();
                    if (objA4 == c0912a5) {
                        objA4 = C3681d0.f44584a;
                        interfaceC6988n2.t(objA4);
                    }
                    interfaceC6988n2.J();
                    C3716v0.a(U1.n.k(iVarC2, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                    if (nVar.f21798b != i10) {
                        p506z0.S s11 = p506z0.V.f85954a;
                        interfaceC6988n2.D(this.f44632c);
                    }
                }
                objA = new C3675a0(c2424gL2, aVarC, bVarF, bVarD);
                interfaceC6988n2.t(objA);
                interfaceC6988n2.J();
                O0.i iVarK2 = U1.n.k(iVarX, c2424gL3, (p308oi.l) objA);
                interfaceC6988n2.P(388626);
                c2680g = this.f44634e;
                zO2 = interfaceC6988n2.O(c2680g);
                objA2 = interfaceC6988n2.A();
                if (zO2) {
                    objA2 = new C3677b0(c2680g, 0);
                    interfaceC6988n2.t(objA2);
                } else {
                    objA2 = new C3677b0(c2680g, 0);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                c0912a4 = c0912a3;
                S5.b(str4, K.U.c(iVarK2, false, null, null, (p308oi.a) objA2, 15), jA, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD3, interfaceC6988n2, 0, 0, 130040);
                O0.i iVarW2 = C2062f1.w(aVar, null, 3);
                interfaceC6988n2.P(396514);
                C2449x c2449x2 = this.f44635f;
                zO3 = interfaceC6988n2.O(c2449x2) | interfaceC6988n2.C(eVar);
                objA3 = interfaceC6988n2.A();
                if (zO3) {
                    c0912a5 = c0912a4;
                    if (objA3 == c0912a5) {
                    }
                    interfaceC6988n2.J();
                    O0.i iVarC3 = K.U.c(iVarW2, false, null, null, (p308oi.a) objA3, 15);
                    interfaceC6988n2.P(400786);
                    objA4 = interfaceC6988n2.A();
                    if (objA4 == c0912a5) {
                        objA4 = C3681d0.f44584a;
                        interfaceC6988n2.t(objA4);
                    }
                    interfaceC6988n2.J();
                    C3716v0.a(U1.n.k(iVarC3, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                    if (nVar.f21798b != i10) {
                        p506z0.S s12 = p506z0.V.f85954a;
                        interfaceC6988n2.D(this.f44632c);
                    }
                } else {
                    c0912a5 = c0912a4;
                }
                objA3 = new C3679c0(c2449x2, eVar);
                interfaceC6988n2.t(objA3);
                interfaceC6988n2.J();
                O0.i iVarC4 = K.U.c(iVarW2, false, null, null, (p308oi.a) objA3, 15);
                interfaceC6988n2.P(400786);
                objA4 = interfaceC6988n2.A();
                if (objA4 == c0912a5) {
                    objA4 = C3681d0.f44584a;
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                C3716v0.a(U1.n.k(iVarC4, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                interfaceC6988n2.J();
                if (nVar.f21798b != i10) {
                    p506z0.S s13 = p506z0.V.f85954a;
                    interfaceC6988n2.D(this.f44632c);
                }
            }
            objA6 = new Z(bVarF, bVarD, c2424gL, c2424gL3);
            interfaceC6988n2.t(objA6);
            interfaceC6988n2.J();
            c0912a2 = c0912a;
            S5.b(str2, U1.n.k(aVar, c2424gL2, (p308oi.l) objA6), j11, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD2, interfaceC6988n2, 0, 0, 130040);
            String str5 = eVar.f15702e;
            if (str5 != null) {
            }
            p507z1.X xD4 = ((p036bc.g) interfaceC6988n2.y(e10)).f35717u.d(interfaceC6988n2);
            long jA2 = p411u1.a.a(interfaceC6988n2, R.color.key_color);
            O0.i iVarX2 = C2062f1.x(aVar, 3);
            interfaceC6988n2.P(369880);
            zO = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL2) | interfaceC6988n2.O(aVarC);
            objA = interfaceC6988n2.A();
            if (zO) {
                c0912a3 = c0912a2;
                if (objA == c0912a3) {
                }
                interfaceC6988n2.J();
                O0.i iVarK3 = U1.n.k(iVarX2, c2424gL3, (p308oi.l) objA);
                interfaceC6988n2.P(388626);
                c2680g = this.f44634e;
                zO2 = interfaceC6988n2.O(c2680g);
                objA2 = interfaceC6988n2.A();
                if (zO2) {
                    objA2 = new C3677b0(c2680g, 0);
                    interfaceC6988n2.t(objA2);
                } else {
                    objA2 = new C3677b0(c2680g, 0);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                c0912a4 = c0912a3;
                S5.b(str4, K.U.c(iVarK3, false, null, null, (p308oi.a) objA2, 15), jA2, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD4, interfaceC6988n2, 0, 0, 130040);
                O0.i iVarW3 = C2062f1.w(aVar, null, 3);
                interfaceC6988n2.P(396514);
                C2449x c2449x3 = this.f44635f;
                zO3 = interfaceC6988n2.O(c2449x3) | interfaceC6988n2.C(eVar);
                objA3 = interfaceC6988n2.A();
                if (zO3) {
                    c0912a5 = c0912a4;
                    if (objA3 == c0912a5) {
                    }
                    interfaceC6988n2.J();
                    O0.i iVarC5 = K.U.c(iVarW3, false, null, null, (p308oi.a) objA3, 15);
                    interfaceC6988n2.P(400786);
                    objA4 = interfaceC6988n2.A();
                    if (objA4 == c0912a5) {
                        objA4 = C3681d0.f44584a;
                        interfaceC6988n2.t(objA4);
                    }
                    interfaceC6988n2.J();
                    C3716v0.a(U1.n.k(iVarC5, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                    if (nVar.f21798b != i10) {
                        p506z0.S s14 = p506z0.V.f85954a;
                        interfaceC6988n2.D(this.f44632c);
                    }
                } else {
                    c0912a5 = c0912a4;
                }
                objA3 = new C3679c0(c2449x3, eVar);
                interfaceC6988n2.t(objA3);
                interfaceC6988n2.J();
                O0.i iVarC6 = K.U.c(iVarW3, false, null, null, (p308oi.a) objA3, 15);
                interfaceC6988n2.P(400786);
                objA4 = interfaceC6988n2.A();
                if (objA4 == c0912a5) {
                    objA4 = C3681d0.f44584a;
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                C3716v0.a(U1.n.k(iVarC6, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                interfaceC6988n2.J();
                if (nVar.f21798b != i10) {
                    p506z0.S s15 = p506z0.V.f85954a;
                    interfaceC6988n2.D(this.f44632c);
                }
            } else {
                c0912a3 = c0912a2;
            }
            objA = new C3675a0(c2424gL2, aVarC, bVarF, bVarD);
            interfaceC6988n2.t(objA);
            interfaceC6988n2.J();
            O0.i iVarK4 = U1.n.k(iVarX2, c2424gL3, (p308oi.l) objA);
            interfaceC6988n2.P(388626);
            c2680g = this.f44634e;
            zO2 = interfaceC6988n2.O(c2680g);
            objA2 = interfaceC6988n2.A();
            if (zO2) {
                objA2 = new C3677b0(c2680g, 0);
                interfaceC6988n2.t(objA2);
            } else {
                objA2 = new C3677b0(c2680g, 0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            c0912a4 = c0912a3;
            S5.b(str4, K.U.c(iVarK4, false, null, null, (p308oi.a) objA2, 15), jA2, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD4, interfaceC6988n2, 0, 0, 130040);
            O0.i iVarW4 = C2062f1.w(aVar, null, 3);
            interfaceC6988n2.P(396514);
            C2449x c2449x4 = this.f44635f;
            zO3 = interfaceC6988n2.O(c2449x4) | interfaceC6988n2.C(eVar);
            objA3 = interfaceC6988n2.A();
            if (zO3) {
                c0912a5 = c0912a4;
                if (objA3 == c0912a5) {
                }
                interfaceC6988n2.J();
                O0.i iVarC7 = K.U.c(iVarW4, false, null, null, (p308oi.a) objA3, 15);
                interfaceC6988n2.P(400786);
                objA4 = interfaceC6988n2.A();
                if (objA4 == c0912a5) {
                    objA4 = C3681d0.f44584a;
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                C3716v0.a(U1.n.k(iVarC7, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
                interfaceC6988n2.J();
                if (nVar.f21798b != i10) {
                    p506z0.S s16 = p506z0.V.f85954a;
                    interfaceC6988n2.D(this.f44632c);
                }
            } else {
                c0912a5 = c0912a4;
            }
            objA3 = new C3679c0(c2449x4, eVar);
            interfaceC6988n2.t(objA3);
            interfaceC6988n2.J();
            O0.i iVarC8 = K.U.c(iVarW4, false, null, null, (p308oi.a) objA3, 15);
            interfaceC6988n2.P(400786);
            objA4 = interfaceC6988n2.A();
            if (objA4 == c0912a5) {
                objA4 = C3681d0.f44584a;
                interfaceC6988n2.t(objA4);
            }
            interfaceC6988n2.J();
            C3716v0.a(U1.n.k(iVarC8, c2424gL4, (p308oi.l) objA4), interfaceC6988n2, 0);
            interfaceC6988n2.J();
            if (nVar.f21798b != i10) {
                p506z0.S s17 = p506z0.V.f85954a;
                interfaceC6988n2.D(this.f44632c);
            }
        }
        return Unit.f62964a;
    }
}
