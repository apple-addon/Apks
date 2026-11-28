package p446w0;

import F9.f;
import H0.h;
import K.M;
import Nj.K;
import O0.i;
import Q.k;
import S.C2076l;
import V0.f0;
import Z.c;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p312p1.C5675o0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: w0.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6469o5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f79561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f79563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f79564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f79565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f79566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f79567h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f79568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f79569k;
    public final /* synthetic */ h l;

    public C6469o5(i iVar, f0 f0Var, long j10, float f10, M m10, boolean z10, k kVar, boolean z11, a aVar, float f11, h hVar) {
        this.f79560a = iVar;
        this.f79561b = f0Var;
        this.f79562c = j10;
        this.f79563d = f10;
        this.f79564e = m10;
        this.f79565f = z10;
        this.f79566g = kVar;
        this.f79567h = z11;
        this.f79568j = aVar;
        this.f79569k = f11;
        this.l = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C5461o c5461o = W1.f78708a;
            i iVarC = Re.M.c(c.a(C6455m5.d(this.f79560a.d1(C6438k2.f79316a), this.f79561b, C6455m5.e(this.f79562c, this.f79563d, interfaceC6988n2), this.f79564e, ((O1.c) interfaceC6988n2.y(C5675o0.f67966h)).A1(this.f79569k)), this.f79565f, this.f79566g, C3.a(0.0f, 7, 0L, false), this.f79567h, null, this.f79568j));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.l.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
