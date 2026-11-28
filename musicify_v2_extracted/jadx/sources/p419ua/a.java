package p419ua;

import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import com.apple.android.music.playback.renderer.SVAudioRendererV2;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicInteger f76503d = new AtomicInteger(new Random().nextInt(800) + 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SVAudioRendererV2 f76504a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SVAudioRendererObserver f76506c;

    public a(SVAudioRendererObserver sVAudioRendererObserver) {
        this.f76505b = 0;
        this.f76505b = f76503d.addAndGet(1);
        this.f76506c = sVAudioRendererObserver;
    }

    public final int a() {
        SVAudioRendererV2 sVAudioRendererV2 = this.f76504a;
        if (sVAudioRendererV2 == null) {
            return -1;
        }
        return sVAudioRendererV2.getAudioSessionId();
    }
}
