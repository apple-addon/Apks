package p388Sa;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorViewModel;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.radio2.RadioViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p876t3.C23264a;
import p984z0.C25551T;

/* JADX INFO: renamed from: Sa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5795d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19519a;

    public /* synthetic */ C5795d(int i10) {
        this.f19519a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19519a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return AppleCuratorViewModel._groupingsLiveResult_delegate$lambda$1();
            case 2:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                return C10076o.m14392v(new C18884a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
            case 3:
                return new ArrayList();
            case 4:
                return RadioViewModel.mCompDisposableDelegate$lambda$10();
            case 5:
                return "reload(): MediaApi returned no profile data";
            case 6:
                return Integer.valueOf(R.drawable.placeholder_smartplaylist);
            default:
                C25551T c25551t = C23264a.f77607a;
                return null;
        }
    }
}
