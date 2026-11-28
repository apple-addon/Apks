package p057cb;

import A.c;
import E1.Z;
import Q.k;
import Rb.n;
import S.T0;
import V0.C2558y;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p308oi.p;
import p308oi.q;
import p446w0.B5;
import p446w0.C6510u5;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: cb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3164h implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f37001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f37002b;

    public C3164h(k kVar, InterfaceC7000t0<String> interfaceC7000t0) {
        this.f37001a = kVar;
        this.f37002b = interfaceC7000t0;
    }

    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> innerTextField = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(innerTextField, "innerTextField");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(innerTextField) ? 4 : 2;
        }
        int i10 = iIntValue;
        if ((i10 & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            B5 b10 = B5.f78004a;
            String value = this.f37002b.getValue();
            c cVar = Z.a.f3106a;
            long j10 = C2558y.f23310h;
            E1 e10 = n.f17009d;
            C6510u5 c6510u5D = B5.d(0L, 0L, j10, j10, 0L, 0L, 0L, ((a) interfaceC6988n2.y(e10)).f35623J, ((a) interfaceC6988n2.y(e10)).f35620G, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC6988n2, 2147477455, 4095);
            float f10 = 0;
            float f11 = 8;
            b10.b(value, innerTextField, true, true, cVar, this.f37001a, false, null, null, null, null, null, null, c6510u5D, new T0(f10, f11, f10, f11), null, interfaceC6988n2, ((i10 << 3) & 112) | 224640, 100663296, 163776);
        }
        return Unit.f62964a;
    }
}
