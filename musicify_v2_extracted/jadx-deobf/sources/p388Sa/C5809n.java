package p388Sa;

import com.apple.android.music.R;
import com.apple.android.music.library.fragments.C12751h;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder;
import kotlin.Unit;
import p048C4.C0558f;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p880t7.C23292b;
import p912v7.C23680E;

/* JADX INFO: renamed from: Sa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5809n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19547a;

    public /* synthetic */ C5809n(int i10) {
        this.f19547a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19547a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                C12751h c12751h = C12751h.f45237a;
                C12751h.f45238b.setValue(Integer.valueOf(R.id.action_overflow));
                return Unit.f64582a;
            case 3:
                return WidgetRecommendationsMediaApiRepositoryHolder.instance_delegate$lambda$0();
            case 4:
                return C0558f.m1093h(Boolean.TRUE);
            case 5:
                InterfaceC4280i interfaceC4280i = C23680E.f79190a;
                return C23292b.f77854e;
            default:
                return Unit.f64582a;
        }
    }
}
