package Sb;

import S.C2062f1;
import U1.C2424g;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.C3716v0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f19348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f19349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f19353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f19354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f19355h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O1.h f19356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f19357k;
    public final /* synthetic */ C2558y l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(InterfaceC7000t0 interfaceC7000t0, U1.n nVar, p308oi.a aVar, boolean z10, p308oi.a aVar2, Integer num, String str, String str2, O1.h hVar, p003a0.g gVar, C2558y c2558y) {
        super(2);
        this.f19348a = interfaceC7000t0;
        this.f19349b = nVar;
        this.f19350c = aVar;
        this.f19351d = z10;
        this.f19352e = aVar2;
        this.f19353f = num;
        this.f19354g = str;
        this.f19355h = str2;
        this.f19356j = hVar;
        this.f19357k = gVar;
        this.l = c2558y;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Y1.g {
        U1.j.a aVar;
        float f10;
        C2424g c2424g;
        C2424g c2424g2;
        O0.e eVar;
        C2424g c2424g3;
        int i10;
        U1.j.a aVar2;
        C2424g c2424g4;
        C2424g c2424g5;
        U1.j.a aVar3;
        O0.i.a aVar4;
        U1.j.b bVar;
        String str;
        C2424g c2424g6;
        float f11;
        U1.j.a aVar5;
        U1.n nVar;
        int i11;
        float f12;
        InterfaceC6988n.a.C0912a c0912a;
        B0 b10;
        InterfaceC6988n.a.C0912a c0912a2;
        float f13;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f19348a.setValue(Unit.f62964a);
            U1.n nVar2 = this.f19349b;
            int i12 = nVar2.f21798b;
            nVar2.n();
            interfaceC6988n2.P(-35377828);
            float f14 = E1.M.f(interfaceC6988n2, R.dimen.tooltip_content_inset);
            interfaceC6988n2.P(-693884047);
            boolean z10 = this.f19351d;
            float f15 = z10 ? f14 : E1.M.f(interfaceC6988n2, R.dimen.tooltip_margin_horizontal);
            interfaceC6988n2.J();
            interfaceC6988n2.P(-693877674);
            float f16 = z10 ? V4.f19894b + f14 : E1.M.f(interfaceC6988n2, R.dimen.tooltip_margin_vertical);
            interfaceC6988n2.J();
            float f17 = z10 ? V4.f19895c : f15;
            U1.j.b bVarF = nVar2.f(f15);
            U1.j.b bVarD = nVar2.d(f17);
            U1.j.a aVarG = nVar2.g(f16);
            U1.j.a aVarC = nVar2.c(f16);
            if (!z10) {
                f14 = f16;
            }
            U1.j.a aVarG2 = nVar2.g(f14);
            O1.f fVar = new O1.f(V4.f19895c - ((V4.f19900h - V4.f19898f) / 2));
            float f18 = 0;
            O1.f fVar2 = new O1.f(f18);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            U1.n nVar3 = U1.n.this;
            C2424g c2424gL = nVar3.l();
            C2424g c2424gL2 = nVar3.l();
            C2424g c2424gL3 = nVar3.l();
            C2424g c2424gL4 = nVar3.l();
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            O0.i.a aVar6 = O0.i.a.f14365a;
            float f19 = f18;
            float f20 = fVar.f14397a;
            if (z10) {
                interfaceC6988n2.P(-33386978);
                interfaceC6988n2.P(-693804875);
                boolean zD = interfaceC6988n2.d(f20);
                Object objA = interfaceC6988n2.A();
                if (zD || objA == c0912a3) {
                    objA = new C2278s0(f20);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                c2424g = c2424gL4;
                aVar = aVarG2;
                c2424g2 = c2424gL2;
                f10 = f20;
                eVar = null;
                D0.b(this.f19352e, U1.n.k(aVar6, c2424gL, (p308oi.l) objA), 0L, 0L, interfaceC6988n2, 0);
                interfaceC6988n2.J();
                c2424g3 = c2424gL;
                i10 = 0;
            } else {
                aVar = aVarG2;
                f10 = f20;
                c2424g = c2424gL4;
                c2424g2 = c2424gL2;
                eVar = null;
                interfaceC6988n2.P(-32883352);
                O0.i iVarW = C2062f1.w(aVar6, null, 3);
                interfaceC6988n2.P(-693790840);
                p308oi.a aVar7 = this.f19352e;
                boolean zO = interfaceC6988n2.O(aVar7);
                Object objA2 = interfaceC6988n2.A();
                if (zO || objA2 == c0912a3) {
                    objA2 = new C2285t0(aVar7);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                O0.i iVarC = K.U.c(iVarW, false, null, null, (p308oi.a) objA2, 15);
                interfaceC6988n2.P(-693785219);
                Object objA3 = interfaceC6988n2.A();
                if (objA3 == c0912a3) {
                    objA3 = C2292u0.f20491a;
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                c2424g3 = c2424gL;
                O0.i iVarK = U1.n.k(iVarC, c2424g3, (p308oi.l) objA3);
                i10 = 0;
                C3716v0.a(iVarK, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.P(-693776097);
            Integer num2 = this.f19353f;
            if (num2 == null) {
                aVar2 = aVarC;
                c2424g4 = c2424g2;
            } else {
                Z0.c cVarA = p411u1.c.a(num2.intValue(), interfaceC6988n2, i10);
                O1.h hVar = this.f19356j;
                O0.i iVarW2 = C2062f1.w(hVar != null ? C2062f1.o(hVar.f14399a, aVar6) : aVar6, eVar, 3);
                p003a0.g gVar = this.f19357k;
                O0.i iVarD1 = iVarW2.d1(gVar != null ? Kf.f.f(aVar6, gVar) : aVar6);
                interfaceC6988n2.P(-1140928139);
                U1.j.a aVar8 = aVar;
                boolean zO2 = interfaceC6988n2.O(bVarF) | interfaceC6988n2.O(aVar8) | interfaceC6988n2.O(aVarC) | interfaceC6988n2.c(z10);
                Object objA4 = interfaceC6988n2.A();
                if (zO2 || objA4 == c0912a3) {
                    objA4 = new C2299v0(bVarF, aVar8, aVarC, z10);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                C2424g c2424g7 = c2424g2;
                O0.i iVarK2 = U1.n.k(iVarD1, c2424g7, (p308oi.l) objA4);
                C2558y c2558y = this.l;
                aVar2 = aVarC;
                c2424g4 = c2424g7;
                K.A0.a(cVarA, null, iVarK2, null, InterfaceC5453k.a.f64980b, 0.0f, c2558y != null ? new V0.r(c2558y.f23313a, 5) : null, interfaceC6988n2, 24632, 40);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-693712182);
            float f21 = z10 ? V4.f19896d : E1.M.f(interfaceC6988n2, R.dimen.tooltip_margin_text_horizontal);
            interfaceC6988n2.J();
            U1.j.b bVar2 = num2 != 0 ? c2424g4.f21795f : bVarF;
            if (num2 == null) {
                f21 = f19;
            }
            String str2 = this.f19354g;
            if (str2 != null) {
                c2424g5 = c2424g;
                aVar3 = c2424g5.f21794e;
            } else {
                c2424g5 = c2424g;
                aVar3 = aVar2;
            }
            String str3 = this.f19355h;
            U1.j.a aVar9 = str3 != null ? c2424gL3.f21796g : aVarG;
            if (str3 != null) {
                f19 = z10 ? V4.f19897e : V4.f19893a;
            }
            interfaceC6988n2.P(-693656077);
            if (str3 != null) {
                p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2);
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
                interfaceC6988n2.P(-693643097);
                boolean zO3 = interfaceC6988n2.O(bVar2) | interfaceC6988n2.O(c2424g3) | interfaceC6988n2.d(f21) | interfaceC6988n2.c(z10);
                float f22 = f10;
                boolean zD2 = zO3 | interfaceC6988n2.d(f22) | interfaceC6988n2.O(aVarG) | interfaceC6988n2.O(aVar3);
                U1.j.b bVar3 = bVar2;
                Object objA5 = interfaceC6988n2.A();
                if (zD2) {
                    c0912a2 = c0912a3;
                } else {
                    c0912a2 = c0912a3;
                    if (objA5 != c0912a2) {
                        f13 = f21;
                    }
                    interfaceC6988n2.J();
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    str = str2;
                    bVar = bVar3;
                    c0912a = c0912a2;
                    aVar4 = aVar6;
                    aVar5 = aVar9;
                    nVar = nVar2;
                    i11 = i12;
                    f12 = f19;
                    c2424g6 = c2424g5;
                    f11 = f13;
                    p446w0.S5.b(this.f19355h, U1.n.k(aVar6, c2424gL3, (p308oi.l) objA5), j10, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 2, false, 0, 0, null, xD, interfaceC6988n3, 0, BR.showDescription, 125944);
                    interfaceC6988n2 = interfaceC6988n3;
                }
                float f23 = f21;
                objA5 = new C2306w0(bVar3, c2424g3, f23, this.f19351d, f22, aVarG, aVar3);
                f13 = f23;
                interfaceC6988n2.t(objA5);
                interfaceC6988n2.J();
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n2;
                str = str2;
                bVar = bVar3;
                c0912a = c0912a2;
                aVar4 = aVar6;
                aVar5 = aVar9;
                nVar = nVar2;
                i11 = i12;
                f12 = f19;
                c2424g6 = c2424g5;
                f11 = f13;
                p446w0.S5.b(this.f19355h, U1.n.k(aVar6, c2424gL3, (p308oi.l) objA5), j10, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 2, false, 0, 0, null, xD, interfaceC6988n4, 0, BR.showDescription, 125944);
                interfaceC6988n2 = interfaceC6988n4;
            } else {
                aVar4 = aVar6;
                bVar = bVar2;
                str = str2;
                c2424g6 = c2424g5;
                f11 = f21;
                aVar5 = aVar9;
                nVar = nVar2;
                i11 = i12;
                f12 = f19;
                c0912a = c0912a3;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-693607468);
            if (str != null) {
                p507z1.X xD2 = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
                long j11 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A;
                interfaceC6988n2.P(-693597371);
                U1.j.a aVar10 = aVar2;
                float f24 = f12;
                U1.j.b bVar4 = bVar;
                float f25 = f11;
                boolean zO4 = interfaceC6988n2.O(aVar5) | interfaceC6988n2.O(aVar10) | interfaceC6988n2.d(f24) | interfaceC6988n2.O(bVar4) | interfaceC6988n2.O(bVarD) | interfaceC6988n2.d(f25);
                Object objA6 = interfaceC6988n2.A();
                if (zO4 || objA6 == c0912a) {
                    C2313x0 c2313x0 = new C2313x0(aVar5, aVar10, f24, bVar4, bVarD, f25);
                    interfaceC6988n2.t(c2313x0);
                    objA6 = c2313x0;
                }
                interfaceC6988n2.J();
                b10 = this;
                InterfaceC6988n interfaceC6988n5 = interfaceC6988n2;
                p446w0.S5.b(b10.f19354g, U1.n.k(aVar4, c2424g6, (p308oi.l) objA6), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, interfaceC6988n5, 0, 0, 131064);
                interfaceC6988n2 = interfaceC6988n5;
            } else {
                b10 = this;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            if (nVar.f21798b != i11) {
                p506z0.S s10 = p506z0.V.f85954a;
                interfaceC6988n2.D(b10.f19350c);
            }
        }
        return Unit.f62964a;
    }
}
