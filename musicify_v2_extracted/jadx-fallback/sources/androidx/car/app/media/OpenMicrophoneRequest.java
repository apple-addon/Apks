package androidx.car.app.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class OpenMicrophoneRequest {
    private final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private OpenMicrophoneRequest() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCarAudioCallbackDelegate = r0
            return
    }

    public OpenMicrophoneRequest(androidx.car.app.media.OpenMicrophoneRequest.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public androidx.car.app.media.CarAudioCallbackDelegate getCarAudioCallbackDelegate() {
            r0 = this;
            androidx.car.app.media.CarAudioCallbackDelegate r0 = r0.mCarAudioCallbackDelegate
            java.util.Objects.requireNonNull(r0)
            return r0
    }
}
