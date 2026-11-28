package L0;

import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import p252m1.C5461o;
import p263mc.O;
import p268mh.W;
import p446w0.W1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11343a;

    public /* synthetic */ m(int i10) {
        this.f11343a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f11343a) {
            case 0:
                return new l(0);
            case 1:
                return Unit.f62964a;
            case 2:
                return AMSUIKitThemeKt.LocalAMSUIKitTypograpy$lambda$3();
            case 3:
                return gk.u.f58939b;
            case 4:
                int i10 = ArtistFragment.f47871f;
                return new p220k7.e();
            case 5:
                return GenericProfileViewModel.pushNotificationEnablerError_delegate$lambda$3();
            case 6:
                return new W(10);
            case 7:
                O.f65263a.getClass();
                O.j();
                return Unit.f62964a;
            default:
                C5461o c5461o = W1.f78708a;
                return Boolean.TRUE;
        }
    }
}
