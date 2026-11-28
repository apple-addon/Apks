package M0;

import androidx.lifecycle.H;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11905c;

    public /* synthetic */ m(Object obj, int i10, Object obj2) {
        this.f11903a = i10;
        this.f11904b = obj;
        this.f11905c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f11903a) {
            case 0:
                ((p308oi.l) this.f11904b).invoke(obj);
                ((p308oi.l) this.f11905c).invoke(obj);
                return Unit.f62964a;
            default:
                return AddMusicSuggestionsViewModel.createEditSessionForPlaylist$lambda$9((AddMusicSuggestionsViewModel) this.f11904b, (H) this.f11905c, (MediaApiResponse) obj);
        }
    }
}
