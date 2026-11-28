package p097e7;

import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f57152a;

    /* JADX WARN: Multi-variable type inference failed */
    public f(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f57152a = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f57152a.invoke(interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
