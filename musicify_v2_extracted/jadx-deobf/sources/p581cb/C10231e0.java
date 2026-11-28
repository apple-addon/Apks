package p581cb;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: cb.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10231e0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f37549b;

    public /* synthetic */ C10231e0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f37548a = i10;
        this.f37549b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37548a) {
            case 0:
                this.f37549b.setValue(Boolean.TRUE);
                return Unit.f64582a;
            default:
                String str = (String) this.f37549b.getValue();
                return Boolean.valueOf(!(str == null || str.length() == 0));
        }
    }
}
