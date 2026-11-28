package p446w0;

import E1.L;
import E1.Z;
import H0.h;
import H0.i;
import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6418h3 implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f79200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z f79203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f79204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f79205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f79206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f79207h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f79208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79209k;
    public final /* synthetic */ f0 l;

    public C6418h3(L l, boolean z10, boolean z11, Z z12, k kVar, boolean z13, h hVar, h hVar2, h hVar3, C6510u5 c6510u5, f0 f0Var) {
        this.f79200a = l;
        this.f79201b = z10;
        this.f79202c = z11;
        this.f79203d = z12;
        this.f79204e = kVar;
        this.f79205f = z13;
        this.f79206g = hVar;
        this.f79207h = hVar2;
        this.f79208j = hVar3;
        this.f79209k = c6510u5;
        this.l = f0Var;
    }

    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar2 = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(pVar2) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            Y2 y10 = Y2.f78795a;
            String str = this.f79200a.f3071a.f86347b;
            C6510u5 c6510u5 = this.f79209k;
            f0 f0Var = this.l;
            boolean z10 = this.f79201b;
            boolean z11 = this.f79205f;
            k kVar = this.f79204e;
            y10.b(str, pVar2, z10, this.f79202c, this.f79203d, kVar, z11, this.f79206g, this.f79207h, this.f79208j, c6510u5, null, i.c(1409265477, true, new C6411g3(z10, z11, kVar, c6510u5, f0Var), interfaceC6988n2), interfaceC6988n2, (iIntValue << 3) & 112);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
