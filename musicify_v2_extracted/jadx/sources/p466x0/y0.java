package p466x0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f82730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F0 f82731b;

    public y0(h hVar, F0 f10) {
        this.f82730a = hVar;
        this.f82731b = f10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            this.f82730a.invoke(this.f82731b, interfaceC6988n2, 6);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
