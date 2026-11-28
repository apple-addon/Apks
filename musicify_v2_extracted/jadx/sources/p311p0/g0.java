package p311p0;

import Bd.c;
import E1.B;
import E1.C1043b;
import E1.I;
import E1.InterfaceC1051j;
import E1.L;
import U0.d;
import java.util.List;
import p024b0.O1;
import p042bi.o;
import p252m1.A;
import p308oi.l;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AbstractC5628k<g0> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L f67611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O1 f67612i;

    public g0(L l, B b10, O1 o10, z0 z0Var) {
        super(l.f3071a, l.f3072b, o10 != null ? o10.f34333a : null, b10, z0Var);
        this.f67611h = l;
        this.f67612i = o10;
    }

    public final List<InterfaceC1051j> q(l<? super g0, ? extends InterfaceC1051j> lVar) {
        if (!W.d(this.f67632f)) {
            return o.t(new C1043b("", 0), new I(W.g(this.f67632f), W.g(this.f67632f)));
        }
        InterfaceC1051j interfaceC1051jInvoke = lVar.invoke(this);
        if (interfaceC1051jInvoke != null) {
            return c.l(interfaceC1051jInvoke);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final int r(O1 o10, int i10) {
        d dVarN;
        A a10 = o10.f34334b;
        if (a10 == null) {
            dVarN = d.f21744e;
        } else {
            A a11 = o10.f34335c;
            dVarN = a11 != null ? a11.N(a10, true) : null;
            if (dVarN == null) {
                dVarN = d.f21744e;
            }
        }
        long j10 = this.f67611h.f3072b;
        int i11 = W.f86328c;
        B b10 = this.f67630d;
        int iB = b10.b((int) (j10 & 4294967295L));
        Q q2 = o10.f34333a;
        d dVarC = q2.c(iB);
        return b10.a(q2.f86314b.g((((long) Float.floatToRawIntBits(dVarC.f21745a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (dVarN.e() & 4294967295L)) * i10) + dVarC.f21746b)) & 4294967295L)));
    }
}
