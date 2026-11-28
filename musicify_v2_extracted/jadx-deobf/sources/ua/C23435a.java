package ua;

import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import com.apple.android.music.playback.renderer.SVAudioRendererV2;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ua.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23435a {

    /* JADX INFO: renamed from: d */
    public static final AtomicInteger f78251d = new AtomicInteger(new Random().nextInt(800) + 100);

    /* JADX INFO: renamed from: a */
    public SVAudioRendererV2 f78252a = null;

    /* JADX INFO: renamed from: b */
    public int f78253b;

    /* JADX INFO: renamed from: c */
    public final SVAudioRendererObserver f78254c;

    public C23435a(SVAudioRendererObserver sVAudioRendererObserver) {
        this.f78253b = 0;
        this.f78253b = f78251d.addAndGet(1);
        this.f78254c = sVAudioRendererObserver;
    }

    /* JADX INFO: renamed from: a */
    public final int m29723a() {
        SVAudioRendererV2 sVAudioRendererV2 = this.f78252a;
        if (sVAudioRendererV2 == null) {
            return -1;
        }
        return sVAudioRendererV2.getAudioSessionId();
    }
}
