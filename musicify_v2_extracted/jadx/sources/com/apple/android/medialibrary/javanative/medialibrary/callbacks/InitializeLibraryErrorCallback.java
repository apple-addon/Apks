package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import A6.a;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class InitializeLibraryErrorCallback extends FunctionPointer {
    public InitializeLibraryErrorCallback() {
        allocate();
    }

    private native void allocate();

    public void call(@ByVal @StdString String str) {
        a aVar = new a(str);
        aVar.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(aVar);
        }
    }
}
