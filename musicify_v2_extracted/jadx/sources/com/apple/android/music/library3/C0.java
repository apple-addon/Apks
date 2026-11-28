package com.apple.android.music.library3;

import S.C2062f1;
import U1.C2424g;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f44315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(InterfaceC7000t0 interfaceC7000t0, U1.n nVar, p308oi.a aVar, Q7.e eVar) {
        super(2);
        this.f44314a = interfaceC7000t0;
        this.f44315b = nVar;
        this.f44316c = aVar;
        this.f44317d = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0241  */
    /* JADX WARN: Code duplicated, block: B:38:0x0277  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Y1.g {
        InterfaceC6988n.a.C0912a c0912a;
        C2424g c2424g;
        U1.j.b bVar;
        boolean zO;
        Object objA;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f44314a.setValue(Unit.f62964a);
            U1.n nVar = this.f44315b;
            int i10 = nVar.f21798b;
            nVar.n();
            interfaceC6988n2.P(1422109125);
            U1.j.b bVarF = nVar.f(E1.M.f(interfaceC6988n2, R.dimen.default_padding));
            U1.j.b bVarD = nVar.d(E1.M.f(interfaceC6988n2, R.dimen.default_padding));
            U1.j.a aVarG = nVar.g(E1.M.f(interfaceC6988n2, R.dimen.margin_26));
            U1.j.a aVarC = nVar.c(E1.M.f(interfaceC6988n2, R.dimen.margin_26));
            U1.n nVar2 = U1.n.this;
            C2424g c2424gL = nVar2.l();
            C2424g c2424gL2 = nVar2.l();
            C2424g c2424gL3 = nVar2.l();
            float f10 = E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_4);
            Q7.e eVar = this.f44317d;
            String str = eVar.f15699b;
            String str2 = str == null ? "" : str;
            E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(e10)).f35718v.d(interfaceC6988n2);
            E1 e11 = Rb.n.f17009d;
            long j10 = ((p036bc.a) interfaceC6988n2.y(e11)).f35623J;
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(-1893761798);
            boolean zO2 = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(aVarG) | interfaceC6988n2.O(c2424gL2) | interfaceC6988n2.d(f10);
            Object objA2 = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (zO2 || objA2 == c0912a2) {
                C3720x0 c3720x0 = new C3720x0(f10, c2424gL2, aVarG, bVarF, bVarD);
                interfaceC6988n2.t(c3720x0);
                objA2 = c3720x0;
            }
            interfaceC6988n2.J();
            S5.b(str2, U1.n.k(aVar, c2424gL, (p308oi.l) objA2), j10, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130040);
            float f11 = E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_10);
            String str3 = eVar.f15701d;
            String str4 = str3 == null ? "" : str3;
            p507z1.X xD2 = ((p036bc.g) interfaceC6988n2.y(e10)).f35716t.d(interfaceC6988n2);
            long j11 = ((p036bc.a) interfaceC6988n2.y(e11)).f35667z;
            interfaceC6988n2.P(-1893734131);
            U1.j.b bVar2 = bVarF;
            boolean zO3 = interfaceC6988n2.O(bVar2) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL) | interfaceC6988n2.O(c2424gL3) | interfaceC6988n2.d(f11);
            Object objA3 = interfaceC6988n2.A();
            if (zO3) {
                c0912a = c0912a2;
            } else {
                c0912a = c0912a2;
                if (objA3 != c0912a) {
                    c2424g = c2424gL3;
                }
                interfaceC6988n2.J();
                bVar = bVar2;
                InterfaceC6988n.a.C0912a c0912a3 = c0912a;
                C2424g c2424g2 = c2424g;
                S5.b(str4, U1.n.k(aVar, c2424gL2, (p308oi.l) objA3), j11, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD2, interfaceC6988n2, 0, 0, 130040);
                O0.i iVarF = Kf.f.f(C2062f1.e(aVar, 1.0f), ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35680e);
                interfaceC6988n2.P(-1893711346);
                zO = interfaceC6988n2.O(bVar) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL2) | interfaceC6988n2.O(aVarC);
                objA = interfaceC6988n2.A();
                if (zO || objA == c0912a3) {
                    objA = new C3724z0(c2424gL2, aVarC, bVar, bVarD);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C6522w3.d(U1.n.k(iVarF, c2424g2, (p308oi.l) objA), p411u1.a.a(interfaceC6988n2, R.color.transfer_progress_bar), p411u1.a.a(interfaceC6988n2, R.color.primary_fill_color), 0, 0, interfaceC6988n2, 24576, 8);
                interfaceC6988n2.J();
                if (nVar.f21798b != i10) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    interfaceC6988n2.D(this.f44316c);
                }
            }
            C3722y0 c3722y0 = new C3722y0(bVar2, bVarD, c2424gL, c2424gL3, f11);
            c2424g = c2424gL3;
            bVar2 = bVar2;
            interfaceC6988n2.t(c3722y0);
            objA3 = c3722y0;
            interfaceC6988n2.J();
            bVar = bVar2;
            InterfaceC6988n.a.C0912a c0912a4 = c0912a;
            C2424g c2424g3 = c2424g;
            S5.b(str4, U1.n.k(aVar, c2424gL2, (p308oi.l) objA3), j11, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD2, interfaceC6988n2, 0, 0, 130040);
            O0.i iVarF2 = Kf.f.f(C2062f1.e(aVar, 1.0f), ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35680e);
            interfaceC6988n2.P(-1893711346);
            zO = interfaceC6988n2.O(bVar) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.O(c2424gL2) | interfaceC6988n2.O(aVarC);
            objA = interfaceC6988n2.A();
            if (zO) {
                objA = new C3724z0(c2424gL2, aVarC, bVar, bVarD);
                interfaceC6988n2.t(objA);
            } else {
                objA = new C3724z0(c2424gL2, aVarC, bVar, bVarD);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            C6522w3.d(U1.n.k(iVarF2, c2424g3, (p308oi.l) objA), p411u1.a.a(interfaceC6988n2, R.color.transfer_progress_bar), p411u1.a.a(interfaceC6988n2, R.color.primary_fill_color), 0, 0, interfaceC6988n2, 24576, 8);
            interfaceC6988n2.J();
            if (nVar.f21798b != i10) {
                p506z0.S s11 = p506z0.V.f85954a;
                interfaceC6988n2.D(this.f44316c);
            }
        }
        return Unit.f62964a;
    }
}
