package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class InitializeLibraryErrorCallback extends org.bytedeco.javacpp.FunctionPointer {
    public InitializeLibraryErrorCallback() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1) {
            r0 = this;
            A6.a r0 = new A6.a
            r0.<init>(r1)
            r0.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r1 == 0) goto L15
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r1.recordException(r0)
        L15:
            return
    }
}
