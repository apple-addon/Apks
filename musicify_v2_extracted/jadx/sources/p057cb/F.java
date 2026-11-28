package p057cb;

import O1.f;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import kotlin.Unit;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36695a;

    public /* synthetic */ F(int i10) {
        this.f36695a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36695a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return AddMusicSuggestionsViewModel.mTrackSuggestionsResult_delegate$lambda$1();
            case 2:
                return new f(0);
            default:
                return Unit.f62964a;
        }
    }
}
