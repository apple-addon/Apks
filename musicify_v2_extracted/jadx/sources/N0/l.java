package N0;

import C3.C0984b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12655a;

    public /* synthetic */ l(int i10) {
        this.f12655a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f12655a) {
            case 0:
                E1 e10 = m.f12656a;
                return null;
            case 1:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return "Calling Google Play Age Signals failed";
            case 2:
                return Payload.PayloadType._init_$_anonymous_();
            case 3:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                B9.h hVar = new B9.h();
                hVar.f980a.b("musicAndroid", "");
                C0984b.d(new B9.d(hVar, null));
                C0984b.d(new B9.f(hVar, null));
                return Unit.f62964a;
            default:
                return Float.valueOf(0.0f);
        }
    }
}
