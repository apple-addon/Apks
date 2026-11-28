package p388Sa;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.impl.C12380b;
import com.apple.android.music.foothill.impl.C12381c;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.mediaservices.amskit.bindings.StdErrorCode;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p048C4.C0558f;
import p152H1.C1865a;
import p344Q8.C4756a;
import p655g7.C18686d;
import p669h8.C18884a;
import p796ob.C21169b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5770G implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19457a;

    public /* synthetic */ C5770G(int i10) {
        this.f19457a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19457a) {
            case 0:
                return Unit.f64582a;
            case 1:
                int i10 = ChildAccountCreationEmailFragment.f44539f;
                return C0558f.m1093h("");
            case 2:
                return Unit.f64582a;
            case 3:
                return SelectPlaylistViewModel.libraryUserPlaylistResultLiveData_delegate$lambda$1();
            case 4:
                int i11 = LibraryRecyclerContentFragment.f45328d0;
                return C10076o.m14392v(new C18884a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 5:
                return ListenNowEpoxyController.mImpressionRecyclerViews_delegate$lambda$9();
            case 6:
                return ListenNowUnsubscribedViewModel.mMarketingItemsResult_delegate$lambda$0();
            case 7:
                return StdErrorCode.errorCodeLookup_delegate$lambda$13();
            case 8:
                return "Error fetching follow requests";
            case 9:
                ((C4756a) C20236f0.m26744z().f15515c.getValue()).getClass();
                C12381c c12381c = new C12381c();
                C12383e c12383eM6895b = C20236f0.m26744z().m6895b("StoreApi");
                C4756a c4756a = (C4756a) C20236f0.m26744z().f15515c.getValue();
                c4756a.getClass();
                C18686d connector = c4756a.f15928a;
                C19981l.m26525g(connector, "connector");
                C12379a c12379a = new C12379a();
                String absolutePath = connector.m24819b().getAbsolutePath();
                ADIInterface.Companion companion = ADIInterface.f44327a;
                C1865a.m3098n(companion.ADISetProvisioningPath(absolutePath));
                C1865a.m3098n(companion.ADILoadLibraryWithPath(absolutePath));
                C1865a.m3098n(companion.ADISetProvisioningPath(absolutePath));
                C4756a c4756a2 = (C4756a) C20236f0.m26744z().f15515c.getValue();
                c4756a2.getClass();
                C21169b c21169b = new C21169b(new C12380b("StoreApi-Basic", c4756a2.f15928a, c4756a2.f15929b), C21169b.a.Basic);
                C4756a c4756a3 = (C4756a) C20236f0.m26744z().f15515c.getValue();
                c4756a3.getClass();
                return new C20307b.b(c12381c, c12383eM6895b, c12379a, c21169b, new C21169b(new C12380b("StoreApi-Full", c4756a3.f15928a, c4756a3.f15929b), C21169b.a.Full));
            default:
                return UUID.randomUUID();
        }
    }
}
