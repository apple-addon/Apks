package p297O3;

import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import p150H.C1787a;
import p533Zf.EnumC8288h;

/* JADX INFO: renamed from: O3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4331n {

    /* JADX INFO: renamed from: a */
    public final HashSet<MediaCodec> f14660a;

    /* JADX INFO: renamed from: b */
    public final C1787a f14661b;

    /* JADX INFO: renamed from: c */
    public LoudnessCodecController f14662c;

    /* JADX INFO: renamed from: O3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        public a() {
        }

        public final Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            C4331n.this.f14661b.getClass();
            return bundle;
        }
    }

    /* JADX INFO: renamed from: O3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: n */
        public static final C1787a f14664n = new C1787a(3);
    }

    public C4331n() {
        C1787a c1787a = b.f14664n;
        this.f14660a = new HashSet<>();
        this.f14661b = c1787a;
    }

    /* JADX INFO: renamed from: a */
    public final void m6596a(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f14660a.remove(mediaCodec) || (loudnessCodecController = this.f14662c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* JADX INFO: renamed from: b */
    public final void m6597b(int i10) {
        LoudnessCodecController loudnessCodecController = this.f14662c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f14662c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, EnumC8288h.INSTANCE, new a());
        this.f14662c = loudnessCodecControllerCreate;
        Iterator<MediaCodec> it = this.f14660a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec(it.next())) {
                it.remove();
            }
        }
    }
}
