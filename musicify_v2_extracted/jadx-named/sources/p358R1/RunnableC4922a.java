package p358R1;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.mli.MLIFragment;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.model.notifications.CloudPayload;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.replay.ReplayFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Collections;
import kotlin.jvm.internal.C19981l;
import p262M9.C3671p;
import p791o6.C21057e;
import p905v0.C23616f;
import p943x2.InterfaceC24886h;

/* JADX INFO: renamed from: R1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4922a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16508b;

    public /* synthetic */ RunnableC4922a(Object obj, int i10) {
        this.f16507a = i10;
        this.f16508b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16507a) {
            case 0:
                ((C4923b.p) this.f16508b).invoke();
                return;
            case 1:
                AppBarLayout appBarLayout = ((LibraryDetailsPageFragment) this.f16508b).f45039h0;
                if (appBarLayout != null) {
                    appBarLayout.m22191f(true, true, true);
                    return;
                }
                return;
            case 2:
                MLIFragment mLIFragment = (MLIFragment) this.f16508b;
                mLIFragment.m16949e1();
                ExtensionsKt.m19317w(mLIFragment);
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i(mLIFragment, null);
                String sessionId = mLIFragment.m16948d1().getSessionId();
                if (sessionId != null) {
                    InterfaceC24886h activity = mLIFragment.getActivity();
                    MLIViewModel.InterfaceC13342a interfaceC13342a = activity instanceof MLIViewModel.InterfaceC13342a ? (MLIViewModel.InterfaceC13342a) activity : null;
                    if (interfaceC13342a != null) {
                        mLIFragment.m16948d1().startProgressBanner(sessionId, interfaceC13342a);
                        C3671p.f12515f.mo6950e(new C13394b(R.id.action_pop_to_root, null, EnumC12179z.LIBRARY, null, false, 26));
                        Context context = mLIFragment.getContext();
                        if (context != null) {
                            C3671p.m5687d(context, R.id.action_pop_to_music_content, null, 6);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                String str = PlayerSongViewFragment.f47959t0;
                ((PlayerSongViewFragment) this.f16508b).m17413O1();
                return;
            case 4:
                PushNotificationsService.lambda$onMessageReceived$1((CloudPayload) this.f16508b);
                return;
            case 5:
                C21057e this$0 = (C21057e) this.f16508b;
                C19981l.m26525g(this$0, "this$0");
                synchronized (this$0) {
                    Collections.fill(this$0.f68538d, null);
                }
                return;
            case 6:
                C23616f.setRippleState$lambda$1((C23616f) this.f16508b);
                return;
            default:
                ReplayFragment replayFragment = (ReplayFragment) this.f16508b;
                replayFragment.m18792e1();
                ExtensionsKt.m19317w(replayFragment);
                return;
        }
    }
}
