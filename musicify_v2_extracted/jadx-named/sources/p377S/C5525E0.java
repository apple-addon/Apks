package p377S;

import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5525E0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18804a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18805b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18806c;

    public /* synthetic */ C5525E0(Object obj, int i10, Object obj2) {
        this.f18804a = i10;
        this.f18805b = obj;
        this.f18806c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18804a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C5528F0 c5528f0 = (C5528F0) this.f18805b;
                boolean z10 = c5528f0.f18814Q;
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) this.f18806c;
                if (z10) {
                    AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, aVar.mo6324x0(c5528f0.f18812L), aVar.mo6324x0(c5528f0.f18813M));
                } else {
                    aVar.m27094h(abstractC20556y0, aVar.mo6324x0(c5528f0.f18812L), aVar.mo6324x0(c5528f0.f18813M), 0.0f);
                }
                return Unit.f64582a;
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1((MediatorLiveData) this.f18805b, (PlayerLyricsViewModel) this.f18806c, (Boolean) obj);
        }
    }
}
