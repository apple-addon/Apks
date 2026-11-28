package R1;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mli.MLIFragment;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.model.notifications.CloudPayload;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.replay.ReplayFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Collections;
import p468x2.InterfaceC6764h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16308b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f16307a = i10;
        this.f16308b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16307a) {
            case 0:
                ((b.p) this.f16308b).invoke();
                return;
            case 1:
                AppBarLayout appBarLayout = ((LibraryDetailsPageFragment) this.f16308b).f43813h0;
                if (appBarLayout != null) {
                    appBarLayout.f(true, true, true);
                    return;
                }
                return;
            case 2:
                MLIFragment mLIFragment = (MLIFragment) this.f16308b;
                mLIFragment.e1();
                ExtensionsKt.w(mLIFragment);
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i(mLIFragment, null);
                String sessionId = mLIFragment.d1().getSessionId();
                if (sessionId != null) {
                    InterfaceC6764h activity = mLIFragment.getActivity();
                    MLIViewModel.a aVar = activity instanceof MLIViewModel.a ? (MLIViewModel.a) activity : null;
                    if (aVar != null) {
                        mLIFragment.d1().startProgressBanner(sessionId, aVar);
                        M9.p.f12363f.e(new C3833b(R.id.action_pop_to_root, null, EnumC3570z.LIBRARY, null, false, 26));
                        Context context = mLIFragment.getContext();
                        if (context != null) {
                            M9.p.d(context, R.id.action_pop_to_music_content, null, 6);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                String str = PlayerSongViewFragment.f46687t0;
                ((PlayerSongViewFragment) this.f16308b).O1();
                return;
            case 4:
                PushNotificationsService.lambda$onMessageReceived$1((CloudPayload) this.f16308b);
                return;
            case 5:
                p296o6.e this$0 = (p296o6.e) this.f16308b;
                kotlin.jvm.internal.l.g(this$0, "this$0");
                synchronized (this$0) {
                    Collections.fill(this$0.f66864d, null);
                }
                return;
            case 6:
                p428v0.f.setRippleState$lambda$1((p428v0.f) this.f16308b);
                return;
            default:
                ReplayFragment replayFragment = (ReplayFragment) this.f16308b;
                replayFragment.e1();
                ExtensionsKt.w(replayFragment);
                return;
        }
    }
}
