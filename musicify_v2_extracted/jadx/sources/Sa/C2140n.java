package Sa;

import com.apple.android.music.R;
import com.apple.android.music.library.fragments.C3625h;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2140n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19300a;

    public /* synthetic */ C2140n(int i10) {
        this.f19300a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19300a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                C3625h c3625h = C3625h.f44011a;
                C3625h.f44012b.setValue(Integer.valueOf(R.id.action_overflow));
                return Unit.f62964a;
            case 3:
                return WidgetRecommendationsMediaApiRepositoryHolder.instance_delegate$lambda$0();
            case 4:
                return C4.f.h(Boolean.TRUE);
            case 5:
                O0.i iVar = p435v7.E.f77433a;
                return p397t7.b.f76109e;
            default:
                return Unit.f62964a;
        }
    }
}
