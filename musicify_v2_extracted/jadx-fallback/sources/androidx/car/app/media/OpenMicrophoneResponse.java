package androidx.car.app.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class OpenMicrophoneResponse {
    private final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;
    private final android.os.ParcelFileDescriptor mCarMicrophoneDescriptor;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private OpenMicrophoneResponse() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCarMicrophoneDescriptor = r0
            r1.mCarAudioCallbackDelegate = r0
            return
    }

    public OpenMicrophoneResponse(androidx.car.app.media.OpenMicrophoneResponse.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public androidx.car.app.media.CarAudioCallbackDelegate getCarAudioCallback() {
            r0 = this;
            androidx.car.app.media.CarAudioCallbackDelegate r0 = r0.mCarAudioCallbackDelegate
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public java.io.InputStream getCarMicrophoneInputStream() {
            r1 = this;
            android.os.ParcelFileDescriptor r1 = r1.mCarMicrophoneDescriptor
            if (r1 != 0) goto L19
            android.os.ParcelFileDescriptor[] r1 = android.os.ParcelFileDescriptor.createReliablePipe()     // Catch: java.io.IOException -> L12
            r0 = 1
            r0 = r1[r0]     // Catch: java.io.IOException -> L12
            r0.close()     // Catch: java.io.IOException -> L12
            r0 = 0
            r1 = r1[r0]     // Catch: java.io.IOException -> L12
            goto L19
        L12:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L19:
            android.os.ParcelFileDescriptor$AutoCloseInputStream r0 = new android.os.ParcelFileDescriptor$AutoCloseInputStream
            r0.<init>(r1)
            return r0
    }
}
