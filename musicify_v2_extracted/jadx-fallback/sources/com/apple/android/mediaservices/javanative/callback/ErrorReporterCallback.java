package com.apple.android.mediaservices.javanative.callback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class ErrorReporterCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "ErrorReporterCallback";
    private final java.lang.ref.WeakReference<com.google.firebase.crashlytics.FirebaseCrashlytics> weakSubscriber;

    public ErrorReporterCallback(com.google.firebase.crashlytics.FirebaseCrashlytics r2) {
            r1 = this;
            r1.<init>()
            r1.allocate()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.weakSubscriber = r0
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2) {
            r1 = this;
            java.lang.ref.WeakReference<com.google.firebase.crashlytics.FirebaseCrashlytics> r1 = r1.weakSubscriber
            java.lang.Object r1 = r1.get()
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = (com.google.firebase.crashlytics.FirebaseCrashlytics) r1
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>(r2)
            r1.recordException(r0)
            return
    }
}
