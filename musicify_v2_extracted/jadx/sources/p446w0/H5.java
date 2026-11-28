package p446w0;

import A.c;
import B3.h;
import O0.i;
import Q.k;
import S.C2062f1;
import V0.f0;
import V0.i0;
import com.apple.android.music.R;
import kotlin.Unit;
import p024b0.J;
import p024b0.S0;
import p024b0.T0;
import p308oi.l;
import p308oi.p;
import p466x0.G0;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ k f78253H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f78254L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ f0 f78255M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f78256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f78257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f78258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f78259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f78260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f78261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X f78262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ T0 f78263h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S0 f78264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f78265k;
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f78266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c f78267y;

    public H5(i iVar, boolean z10, C6510u5 c6510u5, String str, l lVar, boolean z11, X x10, T0 t9, S0 s10, boolean z12, int i10, int i11, c cVar, k kVar, p pVar, f0 f0Var) {
        this.f78256a = iVar;
        this.f78257b = z10;
        this.f78258c = c6510u5;
        this.f78259d = str;
        this.f78260e = lVar;
        this.f78261f = z11;
        this.f78262g = x10;
        this.f78263h = t9;
        this.f78264j = s10;
        this.f78265k = z12;
        this.l = i10;
        this.f78266x = i11;
        this.f78267y = cVar;
        this.f78253H = kVar;
        this.f78254L = pVar;
        this.f78255M = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            String strL = h.l(interfaceC6988n2, R.string.default_error_message);
            i iVar = this.f78256a;
            boolean z10 = this.f78257b;
            i iVarA = C2062f1.a(G0.d(iVar, z10, strL), B5.f78006c, B5.f78005b);
            C6510u5 c6510u5 = this.f78258c;
            i0 i0Var = new i0(z10 ? c6510u5.f79845j : c6510u5.f79844i);
            f0 f0Var = this.f78255M;
            String str = this.f78259d;
            boolean z11 = this.f78261f;
            boolean z12 = this.f78265k;
            c cVar = this.f78267y;
            k kVar = this.f78253H;
            J.b(str, this.f78260e, iVarA, z11, this.f78262g, this.f78263h, this.f78264j, z12, this.l, this.f78266x, cVar, null, kVar, i0Var, H0.i.c(1451491557, true, new G5(str, z11, z12, cVar, kVar, this.f78257b, this.f78254L, f0Var, c6510u5), interfaceC6988n2), interfaceC6988n2, 0, 196608, 4096);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
