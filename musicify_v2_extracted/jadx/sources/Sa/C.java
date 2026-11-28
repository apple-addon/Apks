package Sa;

import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19206a;

    public /* synthetic */ C(int i10) {
        this.f19206a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19206a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$3(((Boolean) obj).booleanValue());
            case 1:
                int i10 = AlbumFragment.f38618a0;
                return Unit.f62964a;
            case 2:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i11 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            case 3:
                return Button._init_$lambda$0((gk.g) obj);
            case 4:
                return BagImpl.urlForKey$lambda$2((AMSURL) obj);
            case 5:
                return JSAccountOption.Companion.make$lambda$0((com.apple.mediaservices.amskit.bindings.JSAccountOption) obj);
            case 6:
                return UIKitNavigationBar.Render$lambda$4$lambda$3(((Integer) obj).intValue());
            default:
                return Unit.f62964a;
        }
    }
}
