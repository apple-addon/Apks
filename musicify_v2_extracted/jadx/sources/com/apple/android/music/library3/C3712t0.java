package com.apple.android.music.library3;

import K.C1565w;
import Ri.C2031j;
import S.C2062f1;
import U1.C2424g;
import U5.C2449x;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.S5;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3712t0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f44781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2449x f44783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3712t0(InterfaceC7000t0 interfaceC7000t0, U1.n nVar, p308oi.a aVar, C2449x c2449x, Q7.e eVar, com.apple.android.music.collection.mediaapi.fragment.U0 u9) {
        super(2);
        this.f44780a = interfaceC7000t0;
        this.f44781b = nVar;
        this.f44782c = aVar;
        this.f44783d = c2449x;
        this.f44784e = eVar;
        this.f44785f = u9;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0418  */
    /* JADX WARN: Code duplicated, block: B:63:0x0464  */
    /* JADX WARN: Code duplicated, block: B:67:0x0499  */
    /* JADX WARN: Code duplicated, block: B:70:0x04e8  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Y1.g {
        C2424g c2424g;
        float f10;
        InterfaceC6988n.a.C0912a c0912a;
        C2424g c2424g2;
        float f11;
        O0.i.a aVar;
        U1.j.a aVar2;
        InterfaceC6988n.a.C0912a c0912a2;
        C2424g c2424g3;
        C2424g c2424g4;
        float f12;
        String str;
        U1.j.b bVar;
        boolean zO;
        Object objA;
        com.apple.android.music.collection.mediaapi.fragment.U0 u9;
        boolean zO2;
        Object objA2;
        InterfaceC6988n interfaceC6988n2;
        InterfaceC6988n.a.C0912a c0912a3;
        float f13;
        U1.j.a aVar3;
        U1.j.b bVar2;
        C2424g c2424g5;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            this.f44780a.setValue(Unit.f62964a);
            U1.n nVar = this.f44781b;
            int i10 = nVar.f21798b;
            nVar.n();
            interfaceC6988n3.P(-543272489);
            U1.j.b bVarF = nVar.f(E1.M.f(interfaceC6988n3, R.dimen.tooltip_margin_horizontal));
            U1.j.b bVarD = nVar.d(E1.M.f(interfaceC6988n3, R.dimen.tooltip_margin_horizontal));
            U1.j.a aVarG = nVar.g(E1.M.f(interfaceC6988n3, R.dimen.tooltip_margin_vertical));
            U1.j.a aVarC = nVar.c(E1.M.f(interfaceC6988n3, R.dimen.tooltip_margin_vertical));
            U1.n nVar2 = U1.n.this;
            C2424g c2424gL = nVar2.l();
            C2424g c2424gL2 = nVar2.l();
            C2424g c2424gL3 = nVar2.l();
            C2424g c2424gL4 = nVar2.l();
            C2424g c2424gL5 = nVar2.l();
            C2424g c2424gL6 = nVar2.l();
            U1.D[] dArr = {c2424gL4, c2424gL3};
            float f14 = 0;
            U1.E e10 = new U1.E(Integer.valueOf(nVar.h()));
            Y1.a aVar4 = new Y1.a(new char[0]);
            for (int i11 = 0; i11 < 2; i11++) {
                aVar4.s(Y1.h.s(dArr[i11].a().toString()));
            }
            Y1.f fVarB = nVar.b(e10);
            fVarB.R("type", "barrier");
            fVarB.R("direction", "bottom");
            fVarB.Q("margin", f14);
            fVarB.P("contains", aVar4);
            nVar.j(15);
            for (int i12 = 0; i12 < 2; i12++) {
                nVar.j(dArr[i12].hashCode());
            }
            nVar.j(Float.hashCode(f14));
            U1.j.a aVar5 = new U1.j.a(e10.f21758a, 0, e10);
            O0.i.a aVar6 = O0.i.a.f14365a;
            O0.i iVarW = C2062f1.w(aVar6, null, 3);
            interfaceC6988n3.P(-987332070);
            C2449x c2449x = this.f44783d;
            boolean zO3 = interfaceC6988n3.O(c2449x);
            Object objA3 = interfaceC6988n3.A();
            InterfaceC6988n.a.C0912a c0912a4 = InterfaceC6988n.a.f86081a;
            if (zO3 || objA3 == c0912a4) {
                objA3 = new C2031j(c2449x, 1);
                interfaceC6988n3.t(objA3);
            }
            interfaceC6988n3.J();
            O0.i iVarC = K.U.c(iVarW, false, null, null, (p308oi.a) objA3, 15);
            interfaceC6988n3.P(-987328815);
            Object objA4 = interfaceC6988n3.A();
            if (objA4 == c0912a4) {
                objA4 = C3693j0.f44646a;
                interfaceC6988n3.t(objA4);
            }
            interfaceC6988n3.J();
            C3716v0.a(U1.n.k(iVarC, c2424gL, (p308oi.l) objA4), interfaceC6988n3, 0);
            Q7.e eVar = this.f44784e;
            p025b1.d dVarB = p411u1.f.b(eVar.f15700c, interfaceC6988n3, 6);
            O0.i iVarS = C2062f1.s(C2062f1.f(aVar6, E1.M.f(interfaceC6988n3, R.dimen.tooltip_symbol_height)), E1.M.f(interfaceC6988n3, R.dimen.tooltip_symbol_height));
            interfaceC6988n3.P(-987312978);
            boolean zO4 = interfaceC6988n3.O(bVarF) | interfaceC6988n3.O(aVarG) | interfaceC6988n3.O(aVarC);
            Object objA5 = interfaceC6988n3.A();
            if (zO4 || objA5 == c0912a4) {
                objA5 = new C3695k0(bVarF, aVarG, aVarC);
                interfaceC6988n3.t(objA5);
            }
            interfaceC6988n3.J();
            K.A0.b(dVarB, "", U1.n.k(iVarS, c2424gL2, (p308oi.l) objA5), new V0.r(p411u1.a.a(interfaceC6988n3, R.color.secondary_label_color), 5), interfaceC6988n3, 24624, 40);
            float f15 = E1.M.f(interfaceC6988n3, R.dimen.tooltip_margin_text_horizontal);
            String str2 = eVar.f15699b;
            if (str2 == null) {
                str2 = "";
            }
            E1 e11 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n3.y(e11)).f35710n.d(interfaceC6988n3);
            E1 e12 = Rb.n.f17009d;
            String str3 = str2;
            long j10 = ((p036bc.a) interfaceC6988n3.y(e12)).f35667z;
            interfaceC6988n3.P(-987280002);
            boolean zO5 = interfaceC6988n3.O(c2424gL2) | interfaceC6988n3.O(c2424gL) | interfaceC6988n3.d(f15) | interfaceC6988n3.O(aVarG) | interfaceC6988n3.O(aVar5);
            Object objA6 = interfaceC6988n3.A();
            if (zO5 || objA6 == c0912a4) {
                c2424g = c2424gL2;
                objA6 = new C3697l0(c2424g, c2424gL, f15, aVarG, aVar5);
                f10 = f15;
                interfaceC6988n3.t(objA6);
            } else {
                f10 = f15;
                c2424g = c2424gL2;
            }
            interfaceC6988n3.J();
            C2424g c2424g6 = c2424g;
            float f16 = f10;
            U1.j.b bVar3 = bVarD;
            S5.b(str3, U1.n.k(aVar6, c2424gL3, (p308oi.l) objA6), j10, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 2, false, 0, 0, null, xD, interfaceC6988n3, 0, BR.showDescription, 125944);
            InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
            interfaceC6988n4.P(-987263213);
            String str4 = eVar.f15701d;
            if (str4 == null || str4.length() == 0) {
                c0912a = c0912a4;
                c2424g2 = c2424g6;
                f11 = f16;
                aVar = aVar6;
                aVar2 = aVar5;
            } else {
                p507z1.X xD2 = ((p036bc.g) interfaceC6988n4.y(e11)).f35716t.d(interfaceC6988n4);
                long j11 = ((p036bc.a) interfaceC6988n4.y(e12)).f35614A;
                interfaceC6988n4.P(-987252395);
                boolean zO6 = interfaceC6988n4.O(c2424gL3) | interfaceC6988n4.O(aVar5) | interfaceC6988n4.O(c2424g6) | interfaceC6988n4.O(bVar3) | interfaceC6988n4.d(f16);
                Object objA7 = interfaceC6988n4.A();
                if (zO6) {
                    c0912a3 = c0912a4;
                } else {
                    c0912a3 = c0912a4;
                    if (objA7 != c0912a3) {
                        aVar3 = aVar5;
                        bVar2 = bVar3;
                        f13 = f16;
                        c2424g5 = c2424g6;
                    }
                    interfaceC6988n4.J();
                    O0.i iVarK = U1.n.k(aVar6, c2424gL4, (p308oi.l) objA7);
                    bVar3 = bVar2;
                    c0912a = c0912a3;
                    aVar = aVar6;
                    c2424g2 = c2424g5;
                    f11 = f13;
                    aVar2 = aVar3;
                    S5.b(eVar.f15701d, iVarK, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, interfaceC6988n4, 0, 0, 131064);
                    interfaceC6988n4 = interfaceC6988n4;
                }
                f13 = f16;
                C3699m0 c3699m0 = new C3699m0(c2424gL3, aVar5, c2424g6, bVar3, f13);
                aVar3 = aVar5;
                bVar2 = bVar3;
                c2424g5 = c2424g6;
                interfaceC6988n4.t(c3699m0);
                objA7 = c3699m0;
                interfaceC6988n4.J();
                O0.i iVarK2 = U1.n.k(aVar6, c2424gL4, (p308oi.l) objA7);
                bVar3 = bVar2;
                c0912a = c0912a3;
                aVar = aVar6;
                c2424g2 = c2424g5;
                f11 = f13;
                aVar2 = aVar3;
                S5.b(eVar.f15701d, iVarK2, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, interfaceC6988n4, 0, 0, 131064);
                interfaceC6988n4 = interfaceC6988n4;
            }
            interfaceC6988n4.J();
            float f17 = E1.M.f(interfaceC6988n4, R.dimen.tooltip_margin_vertical);
            O0.i iVarB = C1565w.b(C2062f1.f(aVar, E1.M.f(interfaceC6988n4, R.dimen.line_divider_stroke)), p411u1.a.a(interfaceC6988n4, R.color.separator_color), V0.a0.f23213a);
            interfaceC6988n4.P(-987224044);
            boolean zO7 = interfaceC6988n4.O(c2424g2) | interfaceC6988n4.d(f11) | interfaceC6988n4.O(aVar2) | interfaceC6988n4.O(c2424gL6) | interfaceC6988n4.d(f17);
            Object objA8 = interfaceC6988n4.A();
            if (zO7) {
                c0912a2 = c0912a;
            } else {
                c0912a2 = c0912a;
                if (objA8 != c0912a2) {
                    c2424g3 = c2424g2;
                    f12 = f17;
                    c2424g4 = c2424gL6;
                }
                interfaceC6988n4.J();
                E1.M.c(U1.n.k(iVarB, c2424gL5, (p308oi.l) objA8), interfaceC6988n4);
                str = eVar.f15702e;
                if (str == null) {
                    str = "";
                }
                p507z1.X xD3 = ((p036bc.g) interfaceC6988n4.y(e11)).l.d(interfaceC6988n4);
                long jA = p411u1.a.a(interfaceC6988n4, R.color.color_primary);
                O0.i iVarW2 = C2062f1.w(aVar, null, 3);
                interfaceC6988n4.P(-987194192);
                bVar = bVar3;
                zO = interfaceC6988n4.O(c2424g3) | interfaceC6988n4.O(bVar) | interfaceC6988n4.d(f11) | interfaceC6988n4.O(c2424gL5) | interfaceC6988n4.O(aVarC) | interfaceC6988n4.d(f12);
                objA = interfaceC6988n4.A();
                if (zO || objA == c0912a2) {
                    C3703o0 c3703o0 = new C3703o0(c2424g3, bVar, f11, c2424gL5, aVarC, f12);
                    interfaceC6988n4.t(c3703o0);
                    objA = c3703o0;
                }
                interfaceC6988n4.J();
                O0.i iVarK3 = U1.n.k(iVarW2, c2424g4, (p308oi.l) objA);
                interfaceC6988n4.P(-987174629);
                u9 = this.f44785f;
                zO2 = interfaceC6988n4.O(u9);
                objA2 = interfaceC6988n4.A();
                if (zO2 || objA2 == c0912a2) {
                    objA2 = new C3705p0(u9, 0);
                    interfaceC6988n4.t(objA2);
                }
                interfaceC6988n4.J();
                interfaceC6988n2 = interfaceC6988n4;
                S5.b(str, K.U.c(iVarK3, false, null, null, (p308oi.a) objA2, 15), jA, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, xD3, interfaceC6988n2, 0, 0, 130040);
                interfaceC6988n2.J();
                if (nVar.f21798b != i10) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    interfaceC6988n2.D(this.f44782c);
                }
            }
            C2424g c2424g7 = c2424g2;
            objA8 = new C3701n0(c2424g7, f11, aVar2, c2424gL6, f17);
            c2424g3 = c2424g7;
            c2424g4 = c2424gL6;
            f12 = f17;
            interfaceC6988n4.t(objA8);
            interfaceC6988n4.J();
            E1.M.c(U1.n.k(iVarB, c2424gL5, (p308oi.l) objA8), interfaceC6988n4);
            str = eVar.f15702e;
            if (str == null) {
                str = "";
            }
            p507z1.X xD4 = ((p036bc.g) interfaceC6988n4.y(e11)).l.d(interfaceC6988n4);
            long jA2 = p411u1.a.a(interfaceC6988n4, R.color.color_primary);
            O0.i iVarW3 = C2062f1.w(aVar, null, 3);
            interfaceC6988n4.P(-987194192);
            bVar = bVar3;
            zO = interfaceC6988n4.O(c2424g3) | interfaceC6988n4.O(bVar) | interfaceC6988n4.d(f11) | interfaceC6988n4.O(c2424gL5) | interfaceC6988n4.O(aVarC) | interfaceC6988n4.d(f12);
            objA = interfaceC6988n4.A();
            if (zO) {
                C3703o0 c3703o1 = new C3703o0(c2424g3, bVar, f11, c2424gL5, aVarC, f12);
                interfaceC6988n4.t(c3703o1);
                objA = c3703o1;
            } else {
                C3703o0 c3703o2 = new C3703o0(c2424g3, bVar, f11, c2424gL5, aVarC, f12);
                interfaceC6988n4.t(c3703o2);
                objA = c3703o2;
            }
            interfaceC6988n4.J();
            O0.i iVarK4 = U1.n.k(iVarW3, c2424g4, (p308oi.l) objA);
            interfaceC6988n4.P(-987174629);
            u9 = this.f44785f;
            zO2 = interfaceC6988n4.O(u9);
            objA2 = interfaceC6988n4.A();
            if (zO2) {
                objA2 = new C3705p0(u9, 0);
                interfaceC6988n4.t(objA2);
            } else {
                objA2 = new C3705p0(u9, 0);
                interfaceC6988n4.t(objA2);
            }
            interfaceC6988n4.J();
            interfaceC6988n2 = interfaceC6988n4;
            S5.b(str, K.U.c(iVarK4, false, null, null, (p308oi.a) objA2, 15), jA2, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, xD4, interfaceC6988n2, 0, 0, 130040);
            interfaceC6988n2.J();
            if (nVar.f21798b != i10) {
                p506z0.S s11 = p506z0.V.f85954a;
                interfaceC6988n2.D(this.f44782c);
            }
        }
        return Unit.f62964a;
    }
}
