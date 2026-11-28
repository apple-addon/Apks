package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"medialibrarycore"})
public class UpdateProgressEventCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "UpdateProgressEventCallback";
    private final G6.k updateLibraryEventHandler;

    public UpdateProgressEventCallback(G6.k r1) {
            r0 = this;
            r0.<init>()
            r0.updateLibraryEventHandler = r1
            r0.allocate()
            return
    }

    private static void LOG(java.lang.String r0) {
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const double r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UpdateProgressEventCallback call() progress: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            LOG(r0)
            G6.k r0 = r3.updateLibraryEventHandler
            if (r0 == 0) goto L24
            y6.b r0 = new y6.b
            r1 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r1
            r1 = 19
            r0.<init>(r1, r4)
            G6.k r3 = r3.updateLibraryEventHandler
            r3.b(r0)
        L24:
            return
    }
}
