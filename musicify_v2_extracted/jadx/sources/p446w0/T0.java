package p446w0;

import F9.f;
import H.W0;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2062f1;
import S.C2076l;
import Sa.T;
import V0.C2558y;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p447w1.v;
import p486y0.A;
import p486y0.C6894n;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f78581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F0 f78582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f78585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f78586f;

    public T0(String str, F0 f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f78581a = str;
        this.f78582b = f10;
        this.f78583c = z10;
        this.f78584d = z11;
        this.f78585e = z12;
        this.f78586f = z13;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        long j10;
        D1 d1A;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i.a aVar = i.a.f14365a;
            i iVarL = C2062f1.l(aVar, C6894n.f84647e, C6894n.f84645c);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarL, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new T(7);
                interfaceC6988n2.t(objA);
            }
            i iVarA = v.a(aVar, (p308oi.l) objA);
            F0 f10 = this.f78582b;
            boolean z10 = this.f78584d;
            boolean z11 = this.f78585e;
            boolean z12 = this.f78586f;
            if (z10 && z12) {
                j10 = f10.f78148p;
            } else if (z10 && !z12) {
                j10 = f10.f78149q;
            } else if (z11 && z12) {
                j10 = f10.w;
            } else {
                long j11 = f10.f78147o;
                if (z11 && !z12) {
                    j10 = j11;
                } else if (this.f78583c && z12) {
                    j10 = f10.f78152t;
                } else if (z12) {
                    j10 = f10.f78146n;
                } else {
                    j10 = j11;
                }
            }
            if (z11) {
                interfaceC6988n2.P(-969483020);
                d1A = C4.f.j(new C2558y(j10), interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-969417610);
                d1A = W0.a(j10, U2.b(A.DefaultEffects, interfaceC6988n2), interfaceC6988n2);
                interfaceC6988n2.J();
            }
            S5.b(this.f78581a, iVarA, ((C2558y) d1A.getValue()).f23313a, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 261112);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
