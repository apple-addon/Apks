package p036bc;

import H0.h;
import H0.i;
import kotlin.Unit;
import p308oi.p;
import p446w0.C6464o0;
import p446w0.Z1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6464o0 f35673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f35674b;

    public d(C6464o0 c6464o0, h hVar) {
        this.f35673a = c6464o0;
        this.f35674b = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Z1.b(this.f35673a, null, null, i.c(-435702183, true, new c(this.f35674b), interfaceC6988n2), interfaceC6988n2, 3072);
        }
        return Unit.f62964a;
    }
}
