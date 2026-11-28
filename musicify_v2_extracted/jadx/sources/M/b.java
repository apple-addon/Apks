package M;

import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import gk.C;
import kotlin.Unit;
import p020ai.h;
import p506z0.C7003v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11849a;

    public /* synthetic */ b(int i10) {
        this.f11849a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f11849a) {
            case 0:
                return null;
            case 1:
                return Unit.f62964a;
            case 2:
                return new MultiplyFcStructureTypeAdapter();
            case 3:
                return AMSUIKitThemeKt.LocalAMSUIKitConstants$lambda$1();
            case 4:
                return SongCreditsViewModel.epoxyBundle_delegate$lambda$2();
            case 5:
                return C.f58898b;
            case 6:
                return GenericProfileViewModel.mEpoxyBundle_delegate$lambda$1();
            default:
                C7003v.b("Unexpected call to default provider");
                throw new h();
        }
    }
}
