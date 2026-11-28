package p196J4;

import android.animation.AnimatorSet;
import com.apple.android.music.player.MediaPlaybackService;
import com.google.android.material.search.C17644a;
import com.google.android.material.search.C17648e;
import p047C3.C0550x;
import p196J4.C2754o1.a;
import p217K4.C3211d;

/* JADX INFO: renamed from: J4.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2730k1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8765b;

    public /* synthetic */ RunnableC2730k1(Object obj, int i10) {
        this.f8764a = i10;
        this.f8765b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8765b;
        switch (this.f8764a) {
            case 0:
                C2754o1 c2754o1 = (C2754o1) obj;
                C3211d c3211d = new C3211d(c2754o1.f8947a, c2754o1.f8949c.f9207a.mo4658A(), c2754o1.new a(), c2754o1.f8948b.f8087c.mo4195q0());
                c2754o1.f8956j = c3211d;
                C0550x.m1057b("Connecting to a MediaBrowserService.");
                c3211d.f10659a.f10668b.connect();
                break;
            case 1:
                int i10 = MediaPlaybackService.f47336U;
                MediaPlaybackService mediaPlaybackService = (MediaPlaybackService) obj;
                mediaPlaybackService.stopSelf();
                mediaPlaybackService.onDestroy();
                break;
            default:
                C17648e c17648e = (C17648e) obj;
                AnimatorSet animatorSetM22467d = c17648e.m22467d(true);
                animatorSetM22467d.addListener(new C17644a(c17648e));
                animatorSetM22467d.start();
                break;
        }
    }
}
