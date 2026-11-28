package p461W3;

import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import p003A3.C0055j;
import p047C3.C0550x;
import p216K3.ExecutorC3153A;

/* JADX INFO: renamed from: W3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7407j {

    /* JADX INFO: renamed from: a */
    public final Spatializer f25062a;

    /* JADX INFO: renamed from: b */
    public final boolean f25063b;

    /* JADX INFO: renamed from: c */
    public final Handler f25064c;

    /* JADX INFO: renamed from: d */
    public final a f25065d;

    /* JADX INFO: renamed from: W3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Spatializer$OnSpatializerStateChangedListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f25066a;

        public a(Runnable runnable) {
            this.f25066a = runnable;
        }

        public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
            C0550x.m1057b("onSpatializerAvailableChanged() available: " + z10);
            this.f25066a.run();
        }

        public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
            C0550x.m1057b("onSpatializerEnabledChanged() enabled: " + z10);
            this.f25066a.run();
        }
    }

    public C7407j(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerM141a = context == null ? null : C0055j.m141a(context);
        if (audioManagerM141a == null || (bool != null && bool.booleanValue())) {
            this.f25062a = null;
            this.f25063b = false;
            this.f25064c = null;
            this.f25065d = null;
            return;
        }
        Spatializer spatializer = audioManagerM141a.getSpatializer();
        this.f25062a = spatializer;
        this.f25063b = spatializer.getImmersiveAudioLevel() != 0;
        C0550x.m1057b("SpatializerWrapper() immersiveAudioLevel: " + spatializer.getImmersiveAudioLevel());
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.f25064c = handler;
        a aVar = new a(runnable);
        this.f25065d = aVar;
        spatializer.addOnSpatializerStateChangedListener(new ExecutorC3153A(handler), aVar);
    }
}
