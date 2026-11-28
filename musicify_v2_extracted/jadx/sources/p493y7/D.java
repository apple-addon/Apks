package p493y7;

import D7.t;
import H.InterfaceC1175m;
import Sb.C2332z5;
import Sb.M0;
import Vb.J0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p036bc.g;
import p308oi.r;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements r<InterfaceC1175m, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f84901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f84902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84903d;

    public D(C2332z5 c2332z5, boolean z10, t tVar, boolean z11) {
        this.f84900a = c2332z5;
        this.f84901b = z10;
        this.f84902c = tVar;
        this.f84903d = z11;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        Integer num2;
        X xD;
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(AnimatedContent, "$this$AnimatedContent");
        boolean z10 = this.f84901b;
        C2332z5 c2332z5 = this.f84900a;
        if (zBooleanValue) {
            interfaceC6988n2.P(-2075219013);
            M0.a(c2332z5.f20615e.a(z10), interfaceC6988n2, 0);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-2075097741);
            t tVar = this.f84902c;
            if (tVar instanceof t.b) {
                num2 = 0;
            } else if (tVar instanceof t.c) {
                num2 = ((t.c) tVar).f2745a;
            } else {
                if (!(tVar instanceof t.a)) {
                    throw new n();
                }
                num2 = null;
            }
            Integer num3 = num2;
            boolean z11 = this.f84903d;
            long jA = z11 ? c2332z5.f20611a.a(z10) : c2332z5.f20615e.a(z10);
            if (z11) {
                interfaceC6988n2.P(-2074469712);
                xD = ((g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-2074362607);
                xD = ((g) interfaceC6988n2.y(Rb.n.f17010e)).f35713q.d(interfaceC6988n2);
                interfaceC6988n2.J();
            }
            J0.b(null, num3, jA, xD, interfaceC6988n2, 0, 1);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
