package L0;

import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import gk.A;
import kotlin.Unit;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11350a;

    public /* synthetic */ p(int i10) {
        this.f11350a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f11350a) {
            case 0:
                E1 e10 = q.f11351a;
                return null;
            case 1:
                return Unit.f62964a;
            case 2:
                return Unit.f62964a;
            case 3:
                return IdMSBagService.Environment.Production;
            case 4:
                return AMSUIKitThemeKt.LocalAMSUIWebContainerTheme$lambda$4();
            case 5:
                return A.f58893b;
            case 6:
                return new O1.f(48);
            default:
                return BaseMediaApiRoomEpoxyController.mCompDisposable_delegate$lambda$0();
        }
    }
}
