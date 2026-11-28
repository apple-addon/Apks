package A6;

import J4.C1373a3;
import J4.C1452q2;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.Z;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.library.LibraryPrimaryViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements G6.d, C1373a3.g, Dh.e, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f332b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f331a = i10;
        this.f332b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f331a) {
            case 2:
                AbstractC3407a abstractC3407a = (AbstractC3407a) this.f332b;
                abstractC3407a.f40724a.setDownloaded(((Boolean) obj).booleanValue());
                abstractC3407a.setState(1);
                break;
            default:
                ((LibraryPrimaryViewModel) this.f332b).lambda$refresh$1((Throwable) obj);
                break;
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f332b).f8389f.f8095t.I();
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.showEmptyFavoritePlaylistMessage$lambda$97$lambda$94((PlaylistPageController) this.f332b, (Z) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
