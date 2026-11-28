package p731k8;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19791f1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f63976b;

    public /* synthetic */ C19791f1(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f63975a = i10;
        this.f63976b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f63975a) {
            case 0:
                this.f63976b.setValue(Boolean.FALSE);
                return Unit.f64582a;
            default:
                Boolean bool = (Boolean) this.f63976b.getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
