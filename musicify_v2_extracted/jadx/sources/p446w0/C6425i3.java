package p446w0;

import E1.L;
import E1.Z;
import H0.h;
import I.Z0;
import O0.i;
import Q.k;
import S.C2062f1;
import S.O0;
import V0.f0;
import V0.i0;
import com.apple.android.music.R;
import kotlin.Unit;
import p024b0.J;
import p024b0.S0;
import p024b0.T0;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p466x0.G0;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: renamed from: w0.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6425i3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Z f79240H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ k f79241L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ h f79242M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ h f79243Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ f0 f79244T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L f79249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l<L, Unit> f79250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f79251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f79252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T0 f79253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S0 f79254k;
    public final /* synthetic */ boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f79255x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f79256y;

    public C6425i3(i iVar, h hVar, boolean z10, C6510u5 c6510u5, L l, l lVar, boolean z11, X x10, T0 t9, S0 s10, boolean z12, int i10, int i11, Z z13, k kVar, h hVar2, h hVar3, f0 f0Var) {
        this.f79245a = iVar;
        this.f79246b = hVar;
        this.f79247c = z10;
        this.f79248d = c6510u5;
        this.f79249e = l;
        this.f79250f = lVar;
        this.f79251g = z11;
        this.f79252h = x10;
        this.f79253j = t9;
        this.f79254k = s10;
        this.l = z12;
        this.f79255x = i10;
        this.f79256y = i11;
        this.f79240H = z13;
        this.f79241L = kVar;
        this.f79242M = hVar2;
        this.f79243Q = hVar3;
        this.f79244T = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            h hVar = this.f79246b;
            i iVarJ = i.a.f14365a;
            if (hVar != null) {
                interfaceC6988n2.P(-1901539802);
                Object objA = interfaceC6988n2.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new Z0(3);
                    interfaceC6988n2.t(objA);
                }
                iVarJ = O0.j(v.b(iVarJ, true, (l) objA), 0.0f, G0.g(interfaceC6988n2), 0.0f, 0.0f, 13);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1901156115);
                interfaceC6988n2.J();
            }
            i iVarD1 = this.f79245a.d1(iVarJ);
            String strL = B3.h.l(interfaceC6988n2, R.string.default_error_message);
            boolean z10 = this.f79247c;
            i iVarA = C2062f1.a(G0.d(iVarD1, z10, strL), Y2.f78797c, Y2.f78796b);
            C6510u5 c6510u5 = this.f79248d;
            i0 i0Var = new i0(z10 ? c6510u5.f79845j : c6510u5.f79844i);
            Z z11 = this.f79240H;
            f0 f0Var = this.f79244T;
            L l = this.f79249e;
            boolean z12 = this.f79251g;
            boolean z13 = this.l;
            k kVar = this.f79241L;
            J.a(l, this.f79250f, iVarA, z12, this.f79252h, this.f79253j, this.f79254k, z13, this.f79255x, this.f79256y, z11, null, kVar, i0Var, H0.i.c(674541106, true, new C6418h3(l, z12, z13, z11, kVar, this.f79247c, this.f79246b, this.f79242M, this.f79243Q, c6510u5, f0Var), interfaceC6988n2), interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
