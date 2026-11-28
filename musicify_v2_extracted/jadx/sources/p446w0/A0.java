package p446w0;

import Gj.A;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f77940a;

    public A0(InterfaceC7000t0<String> interfaceC7000t0) {
        this.f77940a = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC7000t0<String> interfaceC7000t0 = this.f77940a;
            if (A.Q(interfaceC7000t0.getValue())) {
                interfaceC6988n2.P(-1548950640);
            } else {
                interfaceC6988n2.P(-327061465);
                S5.b(interfaceC7000t0.getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
