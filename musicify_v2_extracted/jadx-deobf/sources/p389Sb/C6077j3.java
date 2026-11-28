package p389Sb;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.j3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6077j3 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20515a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f20516b;

    public /* synthetic */ C6077j3(int i10, InterfaceC21222a interfaceC21222a) {
        this.f20515a = i10;
        this.f20516b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f20515a) {
            case 0:
                InterfaceC21222a interfaceC21222a = this.f20516b;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                break;
            default:
                this.f20516b.invoke();
                break;
        }
        return Unit.f64582a;
    }
}
