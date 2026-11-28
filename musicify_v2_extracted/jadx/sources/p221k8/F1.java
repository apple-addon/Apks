package p221k8;

import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import S.T0;
import androidx.work.impl.utils.v;
import kotlin.Unit;
import p036bc.a;
import p200j8.C;
import p308oi.l;
import p308oi.p;
import p446w0.B;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p446w0.L;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f61967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f61968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f61969c;

    /* JADX WARN: Multi-variable type inference failed */
    public F1(l<? super C, Unit> lVar, C c10, l<? super C, Unit> lVar2) {
        this.f61967a = lVar;
        this.f61968b = c10;
        this.f61969c = lVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i iVarJ = O0.j(C2062f1.e(i.a.f14365a, 1.0f), 0.0f, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h, 0.0f, 0.0f, 13);
            T0 t9 = p446w0.C.f78010a;
            B bC = p446w0.C.c((C6464o0) interfaceC6988n2.y(C6478q0.f79637a));
            E1 e10 = n.f17009d;
            B b10 = B.b(bC, ((a) interfaceC6988n2.y(e10)).f35623J, ((a) interfaceC6988n2.y(e10)).l, 12);
            interfaceC6988n2.P(1755976060);
            l<C, Unit> lVar = this.f61967a;
            boolean zO = interfaceC6988n2.O(lVar);
            C c10 = this.f61968b;
            boolean zO2 = zO | interfaceC6988n2.O(c10);
            l<C, Unit> lVar2 = this.f61969c;
            boolean zO3 = zO2 | interfaceC6988n2.O(lVar2);
            Object objA = interfaceC6988n2.A();
            if (zO3 || objA == InterfaceC6988n.a.f86081a) {
                objA = new v(lVar, c10, lVar2, 1);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            L.a((p308oi.a) objA, iVarJ, false, null, b10, null, null, null, null, H0.i.c(-1988831778, true, new E1(c10), interfaceC6988n2), interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 492);
        }
        return Unit.f62964a;
    }
}
