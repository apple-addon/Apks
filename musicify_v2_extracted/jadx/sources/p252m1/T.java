package p252m1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;
import p506z0.InterfaceC6970f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P.b f64914a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(P.b bVar) {
        super(0);
        this.f64914a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Unit invoke() {
        InterfaceC6970f1 interfaceC6970f1;
        P.b bVar = this.f64914a;
        if (!((Boolean) bVar.f64886g.getValue()).booleanValue() && (interfaceC6970f1 = bVar.f64882c) != null) {
            interfaceC6970f1.w();
        }
        return Unit.f62964a;
    }
}
