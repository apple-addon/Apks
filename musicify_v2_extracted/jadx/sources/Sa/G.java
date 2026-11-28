package Sa;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.mediaservices.amskit.bindings.StdErrorCode;
import java.util.UUID;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19210a;

    public /* synthetic */ G(int i10) {
        this.f19210a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19210a) {
            case 0:
                return Unit.f62964a;
            case 1:
                int i10 = ChildAccountCreationEmailFragment.f43321f;
                return C4.f.h("");
            case 2:
                return Unit.f62964a;
            case 3:
                return SelectPlaylistViewModel.libraryUserPlaylistResultLiveData_delegate$lambda$1();
            case 4:
                int i11 = LibraryRecyclerContentFragment.f44101d0;
                return p042bi.o.v(new p160h8.a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 5:
                return ListenNowEpoxyController.mImpressionRecyclerViews_delegate$lambda$9();
            case 6:
                return ListenNowUnsubscribedViewModel.mMarketingItemsResult_delegate$lambda$0();
            case 7:
                return StdErrorCode.errorCodeLookup_delegate$lambda$13();
            case 8:
                return "Error fetching follow requests";
            case 9:
                ((Q8.a) C5335f0.z().f15326c.getValue()).getClass();
                com.apple.android.music.foothill.impl.c cVar = new com.apple.android.music.foothill.impl.c();
                com.apple.android.music.foothill.impl.e eVarB = C5335f0.z().b("StoreApi");
                Q8.a aVar = (Q8.a) C5335f0.z().f15326c.getValue();
                aVar.getClass();
                p139g7.d connector = aVar.f15732a;
                kotlin.jvm.internal.l.g(connector, "connector");
                com.apple.android.music.foothill.impl.a aVar2 = new com.apple.android.music.foothill.impl.a();
                String absolutePath = connector.b().getAbsolutePath();
                ADIInterface.Companion companion = ADIInterface.f43113a;
                H1.a.n(companion.ADISetProvisioningPath(absolutePath));
                H1.a.n(companion.ADILoadLibraryWithPath(absolutePath));
                H1.a.n(companion.ADISetProvisioningPath(absolutePath));
                Q8.a aVar3 = (Q8.a) C5335f0.z().f15326c.getValue();
                aVar3.getClass();
                p301ob.b bVar = new p301ob.b(new com.apple.android.music.foothill.impl.b("StoreApi-Basic", aVar3.f15732a, aVar3.f15733b), ob.b.a.Basic);
                Q8.a aVar4 = (Q8.a) C5335f0.z().f15326c.getValue();
                aVar4.getClass();
                return new p243lb.b.C0759b(cVar, eVarB, aVar2, bVar, new p301ob.b(new com.apple.android.music.foothill.impl.b("StoreApi-Full", aVar4.f15732a, aVar4.f15733b), ob.b.a.Full));
            default:
                return UUID.randomUUID();
        }
    }
}
