package Yb;

import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f26939a;

    public h(f fVar) {
        this.f26939a = fVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            f fVar = this.f26939a;
            p036bc.e.b(fVar.isDarkTheme(interfaceC6988n2, 0), H0.i.c(1653012775, true, new g(fVar), interfaceC6988n2), interfaceC6988n2, 48, 0);
        }
        return Unit.f62964a;
    }
}
