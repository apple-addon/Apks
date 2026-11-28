package J4;

import C3.C1005x;
import J4.C1441o1.a;
import K4.C1624d;
import android.animation.AnimatorSet;
import com.apple.android.music.player.MediaPlaybackService;

/* JADX INFO: renamed from: J4.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1421k1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8666b;

    public /* synthetic */ RunnableC1421k1(Object obj, int i10) {
        this.f8665a = i10;
        this.f8666b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8666b;
        switch (this.f8665a) {
            case 0:
                C1441o1 c1441o1 = (C1441o1) obj;
                C1624d c1624d = new C1624d(c1441o1.f8842a, c1441o1.f8844c.f9097a.A(), c1441o1.new a(), c1441o1.f8843b.f7996c.q0());
                c1441o1.f8851j = c1624d;
                C1005x.b("Connecting to a MediaBrowserService.");
                c1624d.f10537a.f10546b.connect();
                break;
            case 1:
                int i10 = MediaPlaybackService.f46069U;
                MediaPlaybackService mediaPlaybackService = (MediaPlaybackService) obj;
                mediaPlaybackService.stopSelf();
                mediaPlaybackService.onDestroy();
                break;
            default:
                com.google.android.material.search.e eVar = (com.google.android.material.search.e) obj;
                AnimatorSet animatorSetD = eVar.d(true);
                animatorSetD.addListener(new com.google.android.material.search.a(eVar));
                animatorSetD.start();
                break;
        }
    }
}
