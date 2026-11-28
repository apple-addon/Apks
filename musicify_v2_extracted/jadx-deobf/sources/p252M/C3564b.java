package p252M;

import ai.C8531h;
import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import p660gk.C18804C;
import p803oi.InterfaceC21222a;
import p984z0.C25628v;

/* JADX INFO: renamed from: M.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3564b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11988a;

    public /* synthetic */ C3564b(int i10) {
        this.f11988a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f11988a) {
            case 0:
                return null;
            case 1:
                return Unit.f64582a;
            case 2:
                return new MultiplyFcStructureTypeAdapter();
            case 3:
                return AMSUIKitThemeKt.LocalAMSUIKitConstants$lambda$1();
            case 4:
                return SongCreditsViewModel.epoxyBundle_delegate$lambda$2();
            case 5:
                return C18804C.f60458b;
            case 6:
                return GenericProfileViewModel.mEpoxyBundle_delegate$lambda$1();
            default:
                C25628v.m31961b("Unexpected call to default provider");
                throw new C8531h();
        }
    }
}
