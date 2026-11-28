package X3;

import C3.d0;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25555c;

    public /* synthetic */ B(Object obj, int i10, Object obj2) {
        this.f25553a = i10;
        this.f25554b = obj;
        this.f25555c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f25555c;
        Object obj2 = this.f25554b;
        switch (this.f25553a) {
            case 0:
                I i10 = (I) obj2;
                i10.getClass();
                int i11 = d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.q((Exception) obj);
                break;
            case 1:
                androidx.media3.exoplayer.drm.j.a aVar = (androidx.media3.exoplayer.drm.j.a) obj2;
                ((androidx.media3.exoplayer.drm.j) obj).onDrmSessionReleased(aVar.f31941a, aVar.f31942b);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$disabled$6((DecoderCounters) obj);
                break;
        }
    }
}
