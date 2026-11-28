package p233l0;

import O1.a;
import O1.n;
import R.d;
import Sa.J;
import Y.f;
import java.util.LinkedHashMap;
import java.util.Map;
import p020ai.h;
import p024b0.C3021l1;
import p024b0.T0;
import p252m1.AbstractC5433a;
import p252m1.C5435b;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.B;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5584t;
import p312p1.C5675o0;
import p507z1.Q;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends AbstractC5575m implements B, InterfaceC5584t, InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public l1 f63310Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f63311T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final f f63312U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Map<AbstractC5433a, Integer> f63313V;

    public k1(l1 l1Var, m1 m1Var, X x10, boolean z10, T0 t9) {
        this.f63310Q = l1Var;
        this.f63311T = z10;
        f fVar = new f(l1Var.f63322g);
        r2(fVar);
        this.f63312U = fVar;
        l1 l1Var2 = this.f63310Q;
        l1Var2.getClass();
        boolean z11 = this.f63311T;
        boolean z12 = !z11;
        i1 i1Var = l1Var2.f63316a;
        i1Var.getClass();
        i1Var.f63273a.setValue(new i1.c(m1Var, x10, z11, z12, t9.f34372c == 4));
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f63310Q.f63318c.setValue(abstractC5558d0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        l1 l1Var = this.f63310Q;
        n layoutDirection = interfaceC5440d0.getLayoutDirection();
        D1.f.a aVar = (D1.f.a) C5567i.a(this, C5675o0.f67969k);
        i1 i1Var = l1Var.f63316a;
        i1Var.getClass();
        i1.b bVar = new i1.b(interfaceC5440d0, layoutDirection, aVar, j10);
        i1Var.f63274b.setValue(bVar);
        i1.c cVar = (i1.c) i1Var.f63273a.getValue();
        if (cVar == null) {
            d.d("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
            throw new h();
        }
        Q qE = i1Var.e(cVar, bVar);
        long j11 = qE.f86315c;
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        y0 y0VarZ = z10.z(a.C0145a.b(i10, i10, i11, i11));
        this.f63310Q.f63321f.setValue(new O1.f(this.f63311T ? interfaceC5440d0.q1(C3021l1.a(qE.f86314b.b(0))) : 0));
        Map<AbstractC5433a, Integer> linkedHashMap = this.f63313V;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(C5435b.f64951a, Integer.valueOf(Math.round(qE.f86316d)));
        linkedHashMap.put(C5435b.f64952b, Integer.valueOf(Math.round(qE.f86317e)));
        this.f63313V = linkedHashMap;
        return interfaceC5440d0.G0(i10, i11, linkedHashMap, new J(y0VarZ, 5));
    }
}
