package Re;

import J4.C1483x;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.concurrent.Callable;
import p338q8.AbstractC5995la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17652c;

    public /* synthetic */ U2(Object obj, int i10, Object obj2) {
        this.f17650a = i10;
        this.f17651b = obj;
        this.f17652c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17650a) {
            case 0:
                AppMeasurementDynamiteService appMeasurementDynamiteService = (AppMeasurementDynamiteService) this.f17652c;
                o4 o4Var = appMeasurementDynamiteService.f54212f.f17602x;
                R0.g(o4Var);
                R0 r10 = appMeasurementDynamiteService.f54212f;
                o4Var.J((InterfaceC4665p0) this.f17651b, r10.f17590d0 != null && r10.f17590d0.booleanValue());
                return;
            case 1:
                Ve.F f10 = (Ve.F) this.f17651b;
                try {
                    f10.r(((Callable) this.f17652c).call());
                    return;
                } catch (Exception e10) {
                    f10.t(e10);
                    return;
                } catch (Throwable th2) {
                    f10.t(new RuntimeException(th2));
                    return;
                }
            default:
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f17652c;
                com.apple.android.music.player.E0 e11 = playerSongViewFragment.f46691c0;
                if (e11 != null) {
                    AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
                    if (abstractC5995la == null) {
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw null;
                    }
                    int i10 = playerSongViewFragment.f46817b.f46307d;
                    C1483x mediaBrowser = playerSongViewFragment.getMediaBrowser();
                    e11.P(abstractC5995la.f72886g0, com.apple.android.music.player.f1.b(i10, mediaBrowser != null ? mediaBrowser.getPlayWhenReady() : false), playerSongViewFragment.f46817b.f46310g);
                    return;
                }
                return;
        }
    }

    public U2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4665p0 interfaceC4665p0) {
        this.f17650a = 0;
        this.f17651b = interfaceC4665p0;
        this.f17652c = appMeasurementDynamiteService;
    }
}
