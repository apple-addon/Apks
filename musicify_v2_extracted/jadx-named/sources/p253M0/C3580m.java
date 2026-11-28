package p253M0;

import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3580m implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12044b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12045c;

    public /* synthetic */ C3580m(Object obj, int i10, Object obj2) {
        this.f12043a = i10;
        this.f12044b = obj;
        this.f12045c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f12043a) {
            case 0:
                ((InterfaceC21233l) this.f12044b).invoke(obj);
                ((InterfaceC21233l) this.f12045c).invoke(obj);
                return Unit.f64582a;
            default:
                return AddMusicSuggestionsViewModel.createEditSessionForPlaylist$lambda$9((AddMusicSuggestionsViewModel) this.f12044b, (AbstractC9138H) this.f12045c, (MediaApiResponse) obj);
        }
    }
}
