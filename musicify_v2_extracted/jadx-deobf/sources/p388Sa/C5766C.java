package p388Sa;

import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p660gk.C18812g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sa.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5766C implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19453a;

    public /* synthetic */ C5766C(int i10) {
        this.f19453a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19453a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$3(((Boolean) obj).booleanValue());
            case 1:
                int i10 = AlbumFragment.f39787a0;
                return Unit.f64582a;
            case 2:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i11 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 3:
                return Button._init_$lambda$0((C18812g) obj);
            case 4:
                return BagImpl.urlForKey$lambda$2((AMSURL) obj);
            case 5:
                return JSAccountOption.Companion.make$lambda$0((com.apple.mediaservices.amskit.bindings.JSAccountOption) obj);
            case 6:
                return UIKitNavigationBar.Render$lambda$4$lambda$3(((Integer) obj).intValue());
            default:
                return Unit.f64582a;
        }
    }
}
