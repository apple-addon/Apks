package W3;

import C3.C1005x;
import K3.A;
import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spatializer f24737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f24739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f24740d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Spatializer$OnSpatializerStateChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f24741a;

        public a(Runnable runnable) {
            this.f24741a = runnable;
        }

        public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
            C1005x.b("onSpatializerAvailableChanged() available: " + z10);
            this.f24741a.run();
        }

        public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
            C1005x.b("onSpatializerEnabledChanged() enabled: " + z10);
            this.f24741a.run();
        }
    }

    public j(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerA = context == null ? null : A3.j.a(context);
        if (audioManagerA == null || (bool != null && bool.booleanValue())) {
            this.f24737a = null;
            this.f24738b = false;
            this.f24739c = null;
            this.f24740d = null;
            return;
        }
        Spatializer spatializer = audioManagerA.getSpatializer();
        this.f24737a = spatializer;
        this.f24738b = spatializer.getImmersiveAudioLevel() != 0;
        C1005x.b("SpatializerWrapper() immersiveAudioLevel: " + spatializer.getImmersiveAudioLevel());
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.f24739c = handler;
        a aVar = new a(runnable);
        this.f24740d = aVar;
        spatializer.addOnSpatializerStateChangedListener(new A(handler), aVar);
    }
}
