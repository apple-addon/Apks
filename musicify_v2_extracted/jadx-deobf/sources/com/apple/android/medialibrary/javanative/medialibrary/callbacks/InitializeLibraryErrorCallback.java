package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p006A6.C0075a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class InitializeLibraryErrorCallback extends FunctionPointer {
    public InitializeLibraryErrorCallback() {
        allocate();
    }

    private native void allocate();

    public void call(@ByVal @StdString String str) {
        C0075a c0075a = new C0075a(str);
        c0075a.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(c0075a);
        }
    }
}
