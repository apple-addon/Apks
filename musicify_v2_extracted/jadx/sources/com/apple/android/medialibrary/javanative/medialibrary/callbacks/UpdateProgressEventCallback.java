package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import G6.k;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p492y6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"medialibrarycore"})
public class UpdateProgressEventCallback extends FunctionPointer {
    private static final String TAG = "UpdateProgressEventCallback";
    private final k updateLibraryEventHandler;

    public UpdateProgressEventCallback(k kVar) {
        this.updateLibraryEventHandler = kVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const double d10) {
        LOG("UpdateProgressEventCallback call() progress: " + d10);
        if (this.updateLibraryEventHandler != null) {
            this.updateLibraryEventHandler.b(new b(19, d10 * 100.0d));
        }
    }

    private static void LOG(String str) {
    }
}
