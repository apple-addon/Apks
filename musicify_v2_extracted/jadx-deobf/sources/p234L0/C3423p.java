package p234L0;

import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import p295O1.C4292f;
import p660gk.C18802A;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: L0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3423p implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11476a;

    public /* synthetic */ C3423p(int i10) {
        this.f11476a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f11476a) {
            case 0:
                C25519E1 c25519e1 = C3424q.f11477a;
                return null;
            case 1:
                return Unit.f64582a;
            case 2:
                return Unit.f64582a;
            case 3:
                return IdMSBagService.Environment.Production;
            case 4:
                return AMSUIKitThemeKt.LocalAMSUIWebContainerTheme$lambda$4();
            case 5:
                return C18802A.f60453b;
            case 6:
                return new C4292f(48);
            default:
                return BaseMediaApiRoomEpoxyController.mCompDisposable_delegate$lambda$0();
        }
    }
}
