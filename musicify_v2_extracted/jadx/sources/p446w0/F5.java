package p446w0;

import H0.h;
import K.p1;
import O0.i;
import Q.k;
import S.C2062f1;
import S.T0;
import V0.f0;
import V0.i0;
import com.apple.android.music.R;
import kotlin.Unit;
import p024b0.J;
import p213k0.d;
import p213k0.e;
import p308oi.p;
import p466x0.G0;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i.a f78172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f78173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f78174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d.b f78176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f78177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J5.b f78178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f78179h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T0 f78180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ X f78181k;
    public final /* synthetic */ p024b0.T0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p1 f78182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ f0 f78183y;

    public F5(i.a aVar, C6510u5 c6510u5, e eVar, boolean z10, d.b bVar, k kVar, J5.b bVar2, h hVar, T0 t9, X x10, p024b0.T0 t10, p1 p1Var, f0 f0Var) {
        this.f78172a = aVar;
        this.f78173b = c6510u5;
        this.f78174c = eVar;
        this.f78175d = z10;
        this.f78176e = bVar;
        this.f78177f = kVar;
        this.f78178g = bVar2;
        this.f78179h = hVar;
        this.f78180j = t9;
        this.f78181k = x10;
        this.l = t10;
        this.f78182x = p1Var;
        this.f78183y = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            B3.h.l(interfaceC6988n2, R.string.default_error_message);
            float f10 = G0.f82511a;
            B5 b10 = B5.f78004a;
            i iVarA = C2062f1.a(this.f78172a, B5.f78006c, B5.f78005b);
            C6510u5 c6510u5 = this.f78173b;
            i0 i0Var = new i0(c6510u5.f79844i);
            f0 f0Var = this.f78183y;
            boolean z10 = this.f78175d;
            k kVar = this.f78177f;
            h hVarC = H0.i.c(-2009308227, true, new S3(z10, kVar, c6510u5, f0Var, 1), interfaceC6988n2);
            e eVar = this.f78174c;
            d.b bVar = this.f78176e;
            J.d(eVar, iVarA, this.f78175d, this.f78181k, this.l, bVar, this.f78177f, i0Var, new A5(eVar, bVar, this.f78178g, this.f78179h, z10, kVar, this.f78180j, c6510u5, hVarC), this.f78182x, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
