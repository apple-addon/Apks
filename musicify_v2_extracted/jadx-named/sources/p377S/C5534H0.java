package p377S;

import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;
import p438V0.AbstractC7014v;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p558b0.C9641U0;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5534H0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18825b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18826c;

    public /* synthetic */ C5534H0(Object obj, int i10, Object obj2) {
        this.f18824a = i10;
        this.f18825b = obj;
        this.f18826c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18824a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C5537I0 c5537i0 = (C5537I0) this.f18825b;
                long j10 = c5537i0.f18834L.invoke(aVar).f14583a;
                boolean z10 = c5537i0.f18835M;
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) this.f18826c;
                if (z10) {
                    AbstractC20556y0.a.m27089l(aVar, abstractC20556y0, (int) (j10 >> 32), (int) (j10 & 4294967295L));
                } else {
                    AbstractC20556y0.a.m27092p(aVar, abstractC20556y0, (int) (j10 >> 32), (int) (j10 & 4294967295L), null, 12);
                }
                return Unit.f64582a;
            case 1:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                interfaceC7566c.mo10035Z1();
                C9641U0 c9641u0 = (C9641U0) this.f18825b;
                if (((Boolean) c9641u0.f34935s.getValue()).booleanValue() || ((Boolean) c9641u0.f34936t.getValue()).booleanValue()) {
                    InterfaceC7568e.m10037J1(interfaceC7566c, (AbstractC7014v) this.f18826c, 0L, 0L, 0.0f, null, null, 0, 126);
                }
                return Unit.f64582a;
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2((MediatorLiveData) this.f18825b, (PlayerLyricsViewModel) this.f18826c, (Boolean) obj);
        }
    }
}
