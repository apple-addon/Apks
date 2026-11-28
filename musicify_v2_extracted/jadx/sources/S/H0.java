package S;

import V0.AbstractC2555v;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18585c;

    public /* synthetic */ H0(Object obj, int i10, Object obj2) {
        this.f18583a = i10;
        this.f18584b = obj;
        this.f18585c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18583a) {
            case 0:
                m1.y0.a aVar = (m1.y0.a) obj;
                I0 i10 = (I0) this.f18584b;
                long j10 = i10.f18593L.invoke(aVar).f14400a;
                boolean z10 = i10.f18594M;
                p252m1.y0 y0Var = (p252m1.y0) this.f18585c;
                if (z10) {
                    m1.y0.a.l(aVar, y0Var, (int) (j10 >> 32), (int) (j10 & 4294967295L));
                } else {
                    m1.y0.a.p(aVar, y0Var, (int) (j10 >> 32), (int) (j10 & 4294967295L), null, 12);
                }
                return Unit.f62964a;
            case 1:
                X0.c cVar = (X0.c) obj;
                cVar.Z1();
                p024b0.U0 u9 = (p024b0.U0) this.f18584b;
                if (((Boolean) u9.f34407s.getValue()).booleanValue() || ((Boolean) u9.f34408t.getValue()).booleanValue()) {
                    X0.e.J1(cVar, (AbstractC2555v) this.f18585c, 0L, 0L, 0.0f, null, null, 0, 126);
                }
                return Unit.f62964a;
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2((MediatorLiveData) this.f18584b, (PlayerLyricsViewModel) this.f18585c, (Boolean) obj);
        }
    }
}
