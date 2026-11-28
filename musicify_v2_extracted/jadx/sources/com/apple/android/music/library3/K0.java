package com.apple.android.music.library3;

import S.C2062f1;
import U1.C2424g;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f44368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44370d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(InterfaceC7000t0 interfaceC7000t0, U1.n nVar, p308oi.a aVar, Q7.e eVar) {
        super(2);
        this.f44367a = interfaceC7000t0;
        this.f44368b = nVar;
        this.f44369c = aVar;
        this.f44370d = eVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Y1.g {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f44367a.setValue(Unit.f62964a);
            U1.n nVar = this.f44368b;
            int i10 = nVar.f21798b;
            nVar.n();
            interfaceC6988n2.P(1074205375);
            U1.j.a aVarG = nVar.g(E1.M.f(interfaceC6988n2, R.dimen.margin_26));
            U1.j.a aVarC = nVar.c(E1.M.f(interfaceC6988n2, R.dimen.margin_26));
            U1.j.b bVarF = nVar.f(E1.M.f(interfaceC6988n2, R.dimen.default_padding));
            U1.j.b bVarD = nVar.d(E1.M.f(interfaceC6988n2, R.dimen.default_padding));
            U1.n nVar2 = U1.n.this;
            C2424g c2424gL = nVar2.l();
            C2424g c2424gL2 = nVar2.l();
            Q7.e eVar = this.f44370d;
            String str = eVar.f15699b;
            if (str == null) {
                str = "";
            }
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
            long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(1974336342);
            boolean zO = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(aVarG) | interfaceC6988n2.O(c2424gL2);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new D0(c2424gL2, aVarG, bVarF, bVarD);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            S5.b(str, U1.n.k(aVar, c2424gL, (p308oi.l) objA), j10, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130040);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            float f10 = E1.M.f(interfaceC6988n3, R.dimen.smaller_margin_10);
            Float f11 = eVar.f15703f;
            if ((f11 != null ? f11.floatValue() : -1.0f) <= 0.0f) {
                interfaceC6988n3.P(1075261823);
                O0.i iVarF = Kf.f.f(C2062f1.e(aVar, 1.0f), ((p036bc.f) interfaceC6988n3.y(Rb.n.f17011f)).f35680e);
                interfaceC6988n3.P(1974357421);
                boolean zO2 = interfaceC6988n3.O(bVarF) | interfaceC6988n3.O(bVarD) | interfaceC6988n3.O(c2424gL) | interfaceC6988n3.O(aVarC) | interfaceC6988n3.d(f10);
                Object objA2 = interfaceC6988n3.A();
                if (zO2 || objA2 == c0912a) {
                    E0 e10 = new E0(f10, c2424gL, aVarC, bVarF, bVarD);
                    interfaceC6988n3.t(e10);
                    objA2 = e10;
                }
                interfaceC6988n3.J();
                C6522w3.d(U1.n.k(iVarF, c2424gL2, (p308oi.l) objA2), p411u1.a.a(interfaceC6988n3, R.color.label_color), p411u1.a.a(interfaceC6988n3, R.color.primary_fill_color), 0, 0, interfaceC6988n3, 24576, 8);
                interfaceC6988n3.J();
            } else {
                interfaceC6988n3.P(1076269602);
                O0.i iVarF2 = Kf.f.f(C2062f1.e(aVar, 1.0f), ((p036bc.f) interfaceC6988n3.y(Rb.n.f17011f)).f35680e);
                interfaceC6988n3.P(1974388653);
                boolean zO3 = interfaceC6988n3.O(bVarF) | interfaceC6988n3.O(bVarD) | interfaceC6988n3.O(c2424gL) | interfaceC6988n3.O(aVarC) | interfaceC6988n3.d(f10);
                Object objA3 = interfaceC6988n3.A();
                if (zO3 || objA3 == c0912a) {
                    objA3 = new F0(f10, c2424gL, aVarC, bVarF, bVarD);
                    interfaceC6988n3.t(objA3);
                }
                interfaceC6988n3.J();
                O0.i iVarK = U1.n.k(iVarF2, c2424gL2, (p308oi.l) objA3);
                long jA = p411u1.a.a(interfaceC6988n3, R.color.label_color);
                long jA2 = p411u1.a.a(interfaceC6988n3, R.color.primary_fill_color);
                float f12 = 0;
                interfaceC6988n3.P(1974409897);
                boolean zC = interfaceC6988n3.C(eVar);
                Object objA4 = interfaceC6988n3.A();
                if (zC || objA4 == c0912a) {
                    objA4 = new G0(eVar);
                    interfaceC6988n3.t(objA4);
                }
                p308oi.a aVar2 = (p308oi.a) objA4;
                Object objC = A.b.c(interfaceC6988n3, 1974413847);
                if (objC == c0912a) {
                    objC = H0.f44346a;
                    interfaceC6988n3.t(objC);
                }
                interfaceC6988n3.J();
                C6522w3.c(aVar2, iVarK, jA, jA2, 0, f12, (p308oi.l) objC, interfaceC6988n3, 1769472);
                interfaceC6988n3 = interfaceC6988n3;
                interfaceC6988n3.J();
            }
            interfaceC6988n3.J();
            if (nVar.f21798b != i10) {
                p506z0.S s10 = p506z0.V.f85954a;
                interfaceC6988n3.D(this.f44369c);
            }
        }
        return Unit.f62964a;
    }
}
