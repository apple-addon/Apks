package p389Sb;

import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6185z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20853a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f20854b;

    public /* synthetic */ C6185z(int i10, InterfaceC21222a interfaceC21222a) {
        this.f20853a = i10;
        this.f20854b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f20853a) {
            case 0:
                this.f20854b.invoke();
                return Unit.f64582a;
            default:
                return ServiceProductViewKt.ServiceProductView$lambda$8$lambda$7$lambda$6(this.f20854b);
        }
    }
}
