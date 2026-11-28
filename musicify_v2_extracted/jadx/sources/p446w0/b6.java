package p446w0;

import I.C0;
import I.E;
import I.P0;
import I.T0;
import I.i1;
import O0.i;
import V0.L;
import p308oi.q;
import p486y0.A;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b6 implements q<i, InterfaceC6988n, Integer, i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0<Boolean> f78970a;

    public b6(C0<Boolean> c10) {
        this.f78970a = c10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final i invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        i iVar2 = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        interfaceC6988n2.P(-1498516085);
        E eB = U2.b(A.FastSpatial, interfaceC6988n2);
        E eB2 = U2.b(A.FastEffects, interfaceC6988n2);
        T0 t9 = i1.f6768a;
        C0<Boolean> c10 = this.f78970a;
        boolean zBooleanValue = ((Boolean) c10.f6558a.f6712b.getValue()).booleanValue();
        interfaceC6988n2.P(-1553362193);
        float f10 = zBooleanValue ? 1.0f : 0.8f;
        interfaceC6988n2.J();
        Float fValueOf = Float.valueOf(f10);
        p506z0.C0 c11 = c10.f6561d;
        boolean zBooleanValue2 = ((Boolean) c11.getValue()).booleanValue();
        interfaceC6988n2.P(-1553362193);
        float f11 = zBooleanValue2 ? 1.0f : 0.8f;
        interfaceC6988n2.J();
        Float fValueOf2 = Float.valueOf(f11);
        c10.e();
        interfaceC6988n2.P(386845748);
        interfaceC6988n2.J();
        C0.d dVarC = P0.c(c10, fValueOf, fValueOf2, eB, t9, interfaceC6988n2, 196608);
        boolean zBooleanValue3 = ((Boolean) c10.f6558a.f6712b.getValue()).booleanValue();
        interfaceC6988n2.P(2073045083);
        float f12 = zBooleanValue3 ? 1.0f : 0.0f;
        interfaceC6988n2.J();
        Float fValueOf3 = Float.valueOf(f12);
        boolean zBooleanValue4 = ((Boolean) c11.getValue()).booleanValue();
        interfaceC6988n2.P(2073045083);
        float f13 = zBooleanValue4 ? 1.0f : 0.0f;
        interfaceC6988n2.J();
        Float fValueOf4 = Float.valueOf(f13);
        c10.e();
        interfaceC6988n2.P(-281714272);
        interfaceC6988n2.J();
        i iVarB = L.b(iVar2, ((Number) dVarC.f6585h.getValue()).floatValue(), ((Number) dVarC.f6585h.getValue()).floatValue(), ((Number) P0.c(c10, fValueOf3, fValueOf4, eB2, t9, interfaceC6988n2, 196608).f6585h.getValue()).floatValue(), 0.0f, null, 131064);
        interfaceC6988n2.J();
        return iVarB;
    }
}
