package O3;

import H.C1151a;
import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<MediaCodec> f14475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1151a f14476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LoudnessCodecController f14477c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        public a() {
        }

        public final Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            n.this.f14476b.getClass();
            return bundle;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final C1151a f14479n = new C1151a(3);
    }

    public n() {
        C1151a c1151a = b.f14479n;
        this.f14475a = new HashSet<>();
        this.f14476b = c1151a;
    }

    public final void a(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f14475a.remove(mediaCodec) || (loudnessCodecController = this.f14477c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public final void b(int i10) {
        LoudnessCodecController loudnessCodecController = this.f14477c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f14477c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, Zf.h.INSTANCE, new a());
        this.f14477c = loudnessCodecControllerCreate;
        Iterator<MediaCodec> it = this.f14475a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec(it.next())) {
                it.remove();
            }
        }
    }
}
