package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class AddToLibraryCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "AddToLibraryCallback";
    private final Ah.b disposable;
    private final p522zh.o<? super com.apple.android.medialibrary.results.c> observer;
    private final G6.g stateProvider;

    public AddToLibraryCallback(p522zh.o<? super com.apple.android.medialibrary.results.c> r1, Ah.b r2, G6.g r3) {
            r0 = this;
            r0.<init>()
            r0.observer = r1
            r0.disposable = r2
            r0.stateProvider = r3
            r0.allocate()
            return
    }

    private static void LOG(java.lang.String r0) {
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AddItemsToLibraryCallback call() cloudCmdID: "
            r0.<init>(r1)
            long r1 = r4.getCloudCommandID()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            LOG(r0)
            Ah.b r0 = r3.disposable
            if (r0 == 0) goto L23
            boolean r0 = r0.e()
            if (r0 == 0) goto L23
            r4.getCloudCommandID()
            return
        L23:
            G6.g r0 = r3.stateProvider
            boolean r0 = r0.J()
            if (r0 == 0) goto L36
            com.apple.android.medialibrary.results.c r0 = new com.apple.android.medialibrary.results.c
            r0.<init>(r4)
            zh.o<? super com.apple.android.medialibrary.results.c> r3 = r3.observer
            r3.onSuccess(r0)
            return
        L36:
            zh.o<? super com.apple.android.medialibrary.results.c> r3 = r3.observer
            A6.b r4 = new A6.b
            java.lang.String r0 = "ERROR could not report the results canNotifyResult: false"
            r4.<init>(r0)
            r3.onError(r4)
            return
    }
}
