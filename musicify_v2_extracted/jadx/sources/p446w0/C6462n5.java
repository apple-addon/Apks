package p446w0;

import F9.f;
import H0.h;
import K.M;
import K.U;
import Nj.K;
import O0.i;
import O1.c;
import Q.k;
import S.C2076l;
import V0.f0;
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

/* JADX INFO: renamed from: w0.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6462n5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f79436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f79438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f79439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f79440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f79441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f79442h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f79443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f79444k;

    public C6462n5(i iVar, f0 f0Var, long j10, float f10, M m10, k kVar, boolean z10, a aVar, float f11, h hVar) {
        this.f79435a = iVar;
        this.f79436b = f0Var;
        this.f79437c = j10;
        this.f79438d = f10;
        this.f79439e = m10;
        this.f79440f = kVar;
        this.f79441g = z10;
        this.f79442h = aVar;
        this.f79443j = f11;
        this.f79444k = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C5461o c5461o = W1.f78708a;
            i iVarC = Re.M.c(U.b(C6455m5.d(this.f79435a.d1(C6438k2.f79316a), this.f79436b, C6455m5.e(this.f79437c, this.f79438d, interfaceC6988n2), this.f79439e, ((c) interfaceC6988n2.y(C5675o0.f67966h)).A1(this.f79443j)), this.f79440f, C3.a(0.0f, 7, 0L, false), this.f79441g, null, this.f79442h, 24));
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
            this.f79444k.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
