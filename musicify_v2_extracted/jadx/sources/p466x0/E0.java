package p466x0;

import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f82486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f82487b;

    /* JADX WARN: Multi-variable type inference failed */
    public E0(long j10, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f82486a = j10;
        this.f82487b = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            G0.c(this.f82486a, this.f82487b, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
