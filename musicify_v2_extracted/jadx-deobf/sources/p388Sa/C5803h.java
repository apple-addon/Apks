package p388Sa;

import com.apple.android.music.library.fragments.C12751h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p803oi.InterfaceC21222a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: Sa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5803h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19541a;

    public /* synthetic */ C5803h(int i10) {
        this.f19541a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19541a) {
            case 0:
                return Unit.f64582a;
            case 1:
                C12751h c12751h = C12751h.f45237a;
                C12751h.f45238b.setValue(null);
                return Unit.f64582a;
            case 2:
                return MediaEntity._init_$_anonymous_();
            case 3:
                C25744w.c.a aVar = new C25744w.c.a();
                C6811m0 c6811m0 = C6811m0.f23115g;
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                C6809l0 c6809l0 = C6809l0.f23112e;
                List list = Collections.EMPTY_LIST;
                C25744w.f.a aVar2 = new C25744w.f.a();
                C25744w.h hVar = C25744w.h.f89030d;
                C25746y.a aVar3 = new C25746y.a();
                aVar3.f89164s = Boolean.FALSE;
                aVar3.f89163r = Boolean.TRUE;
                return new C25744w("ROOT_MEDIA_ITEM", new C25744w.d(aVar), null, new C25744w.f(aVar2), new C25746y(aVar3), hVar);
            case 4:
                return RadioViewModel.mEpoxyBundle_delegate$lambda$3();
            case 5:
                return VerifySMSViewKt.VerifyView$lambda$10$lambda$9();
            default:
                return SocialSharePlaylistViewModel.assignLibraryIds$lambda$3();
        }
    }
}
