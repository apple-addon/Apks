package Sa;

import com.apple.android.music.R;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2135i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19295a;

    public /* synthetic */ C2135i(int i10) {
        this.f19295a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19295a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                com.apple.android.music.browse.m mVar = com.apple.android.music.browse.m.f38382a;
                com.apple.android.music.browse.m.f38383b.setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 3:
                return MediaApiRepository.CATALOGUE_TYPE._init_$_anonymous_();
            case 4:
                return Unit.f62964a;
            case 5:
                p263mc.O.f65263a.getClass();
                p263mc.O.j();
                return Unit.f62964a;
            default:
                return Integer.valueOf(R.drawable.songcredits_monogram_person);
        }
    }
}
