package com.apple.android.mediaservices.javanative.callback;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.lang.ref.WeakReference;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class ErrorReporterCallback extends FunctionPointer {
    private static final String TAG = "ErrorReporterCallback";
    private final WeakReference<FirebaseCrashlytics> weakSubscriber;

    public ErrorReporterCallback(FirebaseCrashlytics firebaseCrashlytics) {
        allocate();
        this.weakSubscriber = new WeakReference<>(firebaseCrashlytics);
    }

    private native void allocate();

    public void call(@ByVal @StdString String str) {
        this.weakSubscriber.get().recordException(new Throwable(str));
    }
}
