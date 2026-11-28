package Ba;

import kotlin.Unit;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C.d f1045a;

    public S(C.d dVar) {
        this.f1045a = dVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C.d dVar = this.f1045a;
            R1.c(p411u1.f.b(dVar.f1003b, interfaceC6988n2, 6), dVar.f1002a, null, 0L, interfaceC6988n2, 0, 12);
        }
        return Unit.f62964a;
    }
}
