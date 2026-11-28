package p449Vb;

import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Vb.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7085A implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24013a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f24014b;

    public /* synthetic */ C7085A(int i10, InterfaceC21222a interfaceC21222a) {
        this.f24013a = i10;
        this.f24014b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f24013a) {
            case 0:
                this.f24014b.invoke();
                return Unit.f64582a;
            default:
                return AppleDialogKt.DialogActionButton$lambda$16$lambda$15(this.f24014b);
        }
    }
}
