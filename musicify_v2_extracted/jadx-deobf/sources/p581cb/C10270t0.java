package p581cb;

import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10270t0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37720a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f37721b;

    public /* synthetic */ C10270t0(int i10, InterfaceC21222a interfaceC21222a) {
        this.f37720a = i10;
        this.f37721b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37720a) {
            case 0:
                this.f37721b.invoke();
                return Unit.f64582a;
            default:
                return NavigableModalBottomSheetKt.ModalBottomSheetNavigation$lambda$3$lambda$2(this.f37721b);
        }
    }
}
