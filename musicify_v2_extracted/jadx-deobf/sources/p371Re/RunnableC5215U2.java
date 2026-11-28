package p371Re;

import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p452Ve.C7190F;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: Re.U2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5215U2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17880b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17881c;

    public /* synthetic */ RunnableC5215U2(Object obj, int i10, Object obj2) {
        this.f17879a = i10;
        this.f17880b = obj;
        this.f17881c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17879a) {
            case 0:
                AppMeasurementDynamiteService appMeasurementDynamiteService = (AppMeasurementDynamiteService) this.f17881c;
                C5331o4 c5331o4 = appMeasurementDynamiteService.f55657f.f17831x;
                C5198R0.m7583g(c5331o4);
                C5198R0 c5198r0 = appMeasurementDynamiteService.f55657f;
                c5331o4.m7899J((InterfaceC17223p0) this.f17880b, c5198r0.f17818d0 != null && c5198r0.f17818d0.booleanValue());
                return;
            case 1:
                C7190F c7190f = (C7190F) this.f17880b;
                try {
                    c7190f.m9678r(((Callable) this.f17881c).call());
                    return;
                } catch (Exception e10) {
                    c7190f.m9680t(e10);
                    return;
                } catch (Throwable th2) {
                    c7190f.m9680t(new RuntimeException(th2));
                    return;
                }
            default:
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f17881c;
                C13592E0 c13592e0 = playerSongViewFragment.f47963c0;
                if (c13592e0 != null) {
                    AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
                    if (abstractC22519la == null) {
                        C19981l.m26531m("songViewBinding");
                        throw null;
                    }
                    int i10 = playerSongViewFragment.f48089b.f47577d;
                    C2806x mediaBrowser = playerSongViewFragment.getMediaBrowser();
                    c13592e0.m17202P(abstractC22519la.f74594g0, C13658f1.m17309b(i10, mediaBrowser != null ? mediaBrowser.getPlayWhenReady() : false), playerSongViewFragment.f48089b.f47580g);
                    return;
                }
                return;
        }
    }

    public RunnableC5215U2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC17223p0 interfaceC17223p0) {
        this.f17879a = 0;
        this.f17880b = interfaceC17223p0;
        this.f17881c = appMeasurementDynamiteService;
    }
}
