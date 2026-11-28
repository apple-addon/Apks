package p274N0;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p031B9.C0273d;
import p031B9.C0275f;
import p031B9.C0277h;
import p047C3.C0514b;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: N0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3796l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12809a;

    public /* synthetic */ C3796l(int i10) {
        this.f12809a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f12809a) {
            case 0:
                C25519E1 c25519e1 = C3797m.f12810a;
                return null;
            case 1:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return "Calling Google Play Age Signals failed";
            case 2:
                return Payload.PayloadType._init_$_anonymous_();
            case 3:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                C0277h c0277h = new C0277h();
                c0277h.f962a.mo27148b("musicAndroid", "");
                C0514b.m946d(new C0273d(c0277h, null));
                C0514b.m946d(new C0275f(c0277h, null));
                return Unit.f64582a;
            default:
                return Float.valueOf(0.0f);
        }
    }
}
