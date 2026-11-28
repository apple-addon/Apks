package p567b9;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b9.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9875a0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36021a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f36022b;

    public /* synthetic */ C9875a0(int i10, InterfaceC21222a interfaceC21222a) {
        this.f36021a = i10;
        this.f36022b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC21222a interfaceC21222a = this.f36022b;
        switch (this.f36021a) {
            case 0:
                int i10 = AbstractC9881d0.f36047d;
                interfaceC21222a.invoke();
                break;
            default:
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                break;
        }
        return Unit.f64582a;
    }
}
