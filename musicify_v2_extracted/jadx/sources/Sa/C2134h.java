package Sa;

import Uf.l0;
import Uf.m0;
import com.apple.android.music.library.fragments.C3625h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import p509z3.C7059w;

/* JADX INFO: renamed from: Sa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2134h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19294a;

    public /* synthetic */ C2134h(int i10) {
        this.f19294a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19294a) {
            case 0:
                return Unit.f62964a;
            case 1:
                C3625h c3625h = C3625h.f44011a;
                C3625h.f44012b.setValue(null);
                return Unit.f62964a;
            case 2:
                return MediaEntity._init_$_anonymous_();
            case 3:
                C7059w.c.a aVar = new C7059w.c.a();
                m0 m0Var = m0.f22823g;
                Uf.E.b bVar = Uf.E.f22670b;
                l0 l0Var = l0.f22820e;
                List list = Collections.EMPTY_LIST;
                C7059w.f.a aVar2 = new C7059w.f.a();
                C7059w.h hVar = C7059w.h.f87090d;
                z3.y.a aVar3 = new z3.y.a();
                aVar3.f87220s = Boolean.FALSE;
                aVar3.f87219r = Boolean.TRUE;
                return new C7059w("ROOT_MEDIA_ITEM", new C7059w.d(aVar), null, new C7059w.f(aVar2), new p509z3.y(aVar3), hVar);
            case 4:
                return RadioViewModel.mEpoxyBundle_delegate$lambda$3();
            case 5:
                return VerifySMSViewKt.VerifyView$lambda$10$lambda$9();
            default:
                return SocialSharePlaylistViewModel.assignLibraryIds$lambda$3();
        }
    }
}
