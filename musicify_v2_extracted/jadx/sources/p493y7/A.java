package p493y7;

import D7.n;
import D7.t;
import D7.u;
import Sb.C2332z5;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f84883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f84884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f84885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f84887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f84888f;

    public A(t tVar, n nVar, u uVar, C2332z5 c2332z5, boolean z10, boolean z11) {
        this.f84883a = tVar;
        this.f84884b = nVar;
        this.f84885c = uVar;
        this.f84886d = c2332z5;
        this.f84887e = z10;
        this.f84888f = z11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            t tVar = this.f84883a;
            boolean z10 = tVar instanceof t.a;
            n nVar = this.f84884b;
            if (z10) {
                interfaceC6988n2.P(2090205514);
                E.a(nVar.f2715e, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                if (!(tVar instanceof t.c) && !(tVar instanceof t.b)) {
                    interfaceC6988n2.P(2090204071);
                    interfaceC6988n2.J();
                    throw new p020ai.n();
                }
                interfaceC6988n2.P(2090213420);
                E.c(null, tVar, nVar, this.f84885c, this.f84886d, this.f84887e, this.f84888f, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
