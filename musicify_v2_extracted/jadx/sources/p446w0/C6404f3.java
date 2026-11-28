package p446w0;

import A.c;
import H0.h;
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

/* JADX INFO: renamed from: w0.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6404f3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ f0 f79133H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f79136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f79137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f79138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f79139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T0 f79140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S0 f79141h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f79142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f79143k;
    public final /* synthetic */ c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ k f79144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h f79145y;

    public C6404f3(i iVar, C6510u5 c6510u5, String str, l lVar, boolean z10, X x10, T0 t9, S0 s10, int i10, int i11, c cVar, k kVar, h hVar, f0 f0Var) {
        this.f79134a = iVar;
        this.f79135b = c6510u5;
        this.f79136c = str;
        this.f79137d = lVar;
        this.f79138e = z10;
        this.f79139f = x10;
        this.f79140g = t9;
        this.f79141h = s10;
        this.f79142j = i10;
        this.f79143k = i11;
        this.l = cVar;
        this.f79144x = kVar;
        this.f79145y = hVar;
        this.f79133H = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            interfaceC6988n2.P(-903106918);
            interfaceC6988n2.J();
            i iVarD1 = this.f79134a.d1(i.a.f14365a);
            B3.h.l(interfaceC6988n2, R.string.default_error_message);
            float f10 = G0.f82511a;
            i iVarA = C2062f1.a(iVarD1, Y2.f78797c, Y2.f78796b);
            C6510u5 c6510u5 = this.f79135b;
            i0 i0Var = new i0(c6510u5.f79844i);
            f0 f0Var = this.f79133H;
            String str = this.f79136c;
            boolean z10 = this.f79138e;
            c cVar = this.l;
            k kVar = this.f79144x;
            J.b(str, this.f79137d, iVarA, z10, this.f79139f, this.f79140g, this.f79141h, false, this.f79142j, this.f79143k, cVar, null, kVar, i0Var, H0.i.c(-1189274459, true, new C6397e3(str, z10, cVar, kVar, this.f79145y, c6510u5, f0Var), interfaceC6988n2), interfaceC6988n2, 0, 196608, 4096);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
