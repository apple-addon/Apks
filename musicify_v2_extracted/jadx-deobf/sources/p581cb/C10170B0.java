package p581cb;

import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10170B0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37244a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f37245b;

    public /* synthetic */ C10170B0(int i10, InterfaceC21222a interfaceC21222a) {
        this.f37244a = i10;
        this.f37245b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37244a) {
            case 0:
                this.f37245b.invoke();
                return Unit.f64582a;
            default:
                return ErrorViewKt.ErrorView$lambda$2$lambda$1$lambda$0(this.f37245b);
        }
    }
}
