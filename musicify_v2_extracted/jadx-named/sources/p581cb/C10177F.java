package p581cb;

import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import kotlin.Unit;
import p295O1.C4292f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10177F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37268a;

    public /* synthetic */ C10177F(int i10) {
        this.f37268a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37268a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return AddMusicSuggestionsViewModel.mTrackSuggestionsResult_delegate$lambda$1();
            case 2:
                return new C4292f(0);
            default:
                return Unit.f64582a;
        }
    }
}
