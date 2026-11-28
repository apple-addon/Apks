package S;

import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18565c;

    public /* synthetic */ E0(Object obj, int i10, Object obj2) {
        this.f18563a = i10;
        this.f18564b = obj;
        this.f18565c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18563a) {
            case 0:
                m1.y0.a aVar = (m1.y0.a) obj;
                F0 f10 = (F0) this.f18564b;
                boolean z10 = f10.f18573Q;
                p252m1.y0 y0Var = (p252m1.y0) this.f18565c;
                if (z10) {
                    m1.y0.a.k(aVar, y0Var, aVar.x0(f10.f18571L), aVar.x0(f10.f18572M));
                } else {
                    aVar.h(y0Var, aVar.x0(f10.f18571L), aVar.x0(f10.f18572M), 0.0f);
                }
                return Unit.f62964a;
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1((MediatorLiveData) this.f18564b, (PlayerLyricsViewModel) this.f18565c, (Boolean) obj);
        }
    }
}
