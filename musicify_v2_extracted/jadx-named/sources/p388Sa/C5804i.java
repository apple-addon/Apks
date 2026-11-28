package p388Sa;

import com.apple.android.music.R;
import com.apple.android.music.browse.C10649m;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import kotlin.Unit;
import mc.C20618O;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5804i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19542a;

    public /* synthetic */ C5804i(int i10) {
        this.f19542a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19542a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                C10649m c10649m = C10649m.f39549a;
                C10649m.f39550b.setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 3:
                return MediaApiRepository.CATALOGUE_TYPE._init_$_anonymous_();
            case 4:
                return Unit.f64582a;
            case 5:
                C20618O.f66915a.getClass();
                C20618O.m27181j();
                return Unit.f64582a;
            default:
                return Integer.valueOf(R.drawable.songcredits_monogram_person);
        }
    }
}
