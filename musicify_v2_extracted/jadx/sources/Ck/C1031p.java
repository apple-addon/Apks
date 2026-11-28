package Ck;

import Ta.C2376a;
import Ta.C2393s;
import Ta.EnumC2382g;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.library2.C3644b;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: Ck.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1031p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2388a;

    public /* synthetic */ C1031p(int i10) {
        this.f2388a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2388a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                return Unit.f62964a;
            case 3:
                C2393s.f21386a.getClass();
                return (EnumC2382g) ((C2376a) C2393s.f21389d.f16135a.getValue()).f21256a;
            case 4:
                int i10 = C3644b.f44237f0;
                return p042bi.o.v(new p160h8.a(R.id.list_container, R.id.label, R.id.app_bar_layout), new p160h8.a(R.id.header_section_linked, R.id.header_title_textview, R.id.app_bar_layout));
            case 5:
                return RadioViewModel.mMediaApi_delegate$lambda$1();
            default:
                return PlaylistPageController.getProfileImageAttributes$lambda$70();
        }
    }
}
