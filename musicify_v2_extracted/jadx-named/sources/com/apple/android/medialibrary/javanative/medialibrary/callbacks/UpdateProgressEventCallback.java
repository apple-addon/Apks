package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p136G6.InterfaceC1572k;
import p969y6.C25288b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"medialibrarycore"})
public class UpdateProgressEventCallback extends FunctionPointer {
    private static final String TAG = "UpdateProgressEventCallback";
    private final InterfaceC1572k updateLibraryEventHandler;

    public UpdateProgressEventCallback(InterfaceC1572k interfaceC1572k) {
        this.updateLibraryEventHandler = interfaceC1572k;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const double d10) {
        LOG("UpdateProgressEventCallback call() progress: " + d10);
        if (this.updateLibraryEventHandler != null) {
            this.updateLibraryEventHandler.mo1781b(new C25288b(19, d10 * 100.0d));
        }
    }

    private static void LOG(String str) {
    }
}
