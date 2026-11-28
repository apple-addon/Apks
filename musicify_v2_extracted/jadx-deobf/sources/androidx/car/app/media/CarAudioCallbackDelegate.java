package androidx.car.app.media;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarAudioCallbackDelegate {
    private final ICarAudioCallback mCallback;

    private CarAudioCallbackDelegate(InterfaceC8702a interfaceC8702a) {
        this.mCallback = new CarAudioCallbackStub(interfaceC8702a);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static CarAudioCallbackDelegate create(InterfaceC8702a interfaceC8702a) {
        return new CarAudioCallbackDelegate(interfaceC8702a);
    }

    public void onStopRecording() {
        try {
            ICarAudioCallback iCarAudioCallback = this.mCallback;
            Objects.requireNonNull(iCarAudioCallback);
            iCarAudioCallback.onStopRecording();
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CarAudioCallbackStub extends ICarAudioCallback.Stub {
        private final InterfaceC8702a mCarAudioCallback;

        public CarAudioCallbackStub(InterfaceC8702a interfaceC8702a) {
            this.mCarAudioCallback = interfaceC8702a;
        }

        @Override // androidx.car.app.media.ICarAudioCallback
        public void onStopRecording() {
            InterfaceC8702a interfaceC8702a = this.mCarAudioCallback;
            Objects.requireNonNull(interfaceC8702a);
            interfaceC8702a.onStopRecording();
        }

        public CarAudioCallbackStub() {
            this.mCarAudioCallback = null;
        }
    }

    private CarAudioCallbackDelegate() {
        this.mCallback = null;
    }
}
