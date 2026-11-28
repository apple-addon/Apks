package p064Ck;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.library2.C12852b;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;
import p408Ta.C6397a;
import p408Ta.C6429s;
import p408Ta.EnumC6409g;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ck.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0708p implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2387a;

    public /* synthetic */ C0708p(int i10) {
        this.f2387a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2387a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                return Unit.f64582a;
            case 3:
                C6429s.f21652a.getClass();
                return (EnumC6409g) ((C6397a) C6429s.f21655d.f16334a.getValue()).f21521a;
            case 4:
                int i10 = C12852b.f45466f0;
                return C10076o.m14392v(new C18884a(R.id.list_container, R.id.label, R.id.app_bar_layout), new C18884a(R.id.header_section_linked, R.id.header_title_textview, R.id.app_bar_layout));
            case 5:
                return RadioViewModel.mMediaApi_delegate$lambda$1();
            default:
                return PlaylistPageController.getProfileImageAttributes$lambda$70();
        }
    }
}
