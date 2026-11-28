package androidx.car.app.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarAudioCallbackDelegate {
    private final androidx.car.app.media.ICarAudioCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class CarAudioCallbackStub extends androidx.car.app.media.ICarAudioCallback.Stub {
        private final androidx.car.app.media.a mCarAudioCallback;

        public CarAudioCallbackStub() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.mCarAudioCallback = r0
                return
        }

        public CarAudioCallbackStub(androidx.car.app.media.a r1) {
                r0 = this;
                r0.<init>()
                r0.mCarAudioCallback = r1
                return
        }

        @Override // androidx.car.app.media.ICarAudioCallback
        public void onStopRecording() {
                r0 = this;
                androidx.car.app.media.a r0 = r0.mCarAudioCallback
                java.util.Objects.requireNonNull(r0)
                androidx.car.app.media.a r0 = (androidx.car.app.media.a) r0
                r0.onStopRecording()
                return
        }
    }

    private CarAudioCallbackDelegate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCallback = r0
            return
    }

    private CarAudioCallbackDelegate(androidx.car.app.media.a r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.media.CarAudioCallbackDelegate$CarAudioCallbackStub r0 = new androidx.car.app.media.CarAudioCallbackDelegate$CarAudioCallbackStub
            r0.<init>(r2)
            r1.mCallback = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.media.CarAudioCallbackDelegate create(androidx.car.app.media.a r1) {
            androidx.car.app.media.CarAudioCallbackDelegate r0 = new androidx.car.app.media.CarAudioCallbackDelegate
            r0.<init>(r1)
            return r0
    }

    public void onStopRecording() {
            r1 = this;
            androidx.car.app.media.ICarAudioCallback r1 = r1.mCallback     // Catch: android.os.RemoteException -> Lb
            java.util.Objects.requireNonNull(r1)     // Catch: android.os.RemoteException -> Lb
            androidx.car.app.media.ICarAudioCallback r1 = (androidx.car.app.media.ICarAudioCallback) r1     // Catch: android.os.RemoteException -> Lb
            r1.onStopRecording()     // Catch: android.os.RemoteException -> Lb
            return
        Lb:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
    }
}
