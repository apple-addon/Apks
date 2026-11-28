package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import Ah.b;
import G6.g;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.results.c;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class AddToLibraryCallback extends FunctionPointer {
    private static final String TAG = "AddToLibraryCallback";
    private final b disposable;
    private final o<? super c> observer;
    private final g stateProvider;

    public AddToLibraryCallback(o<? super c> oVar, b bVar, g gVar) {
        this.observer = oVar;
        this.disposable = bVar;
        this.stateProvider = gVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaChangeRequestResult.ChangeRequestResult changeRequestResult) {
        LOG("AddItemsToLibraryCallback call() cloudCmdID: " + changeRequestResult.getCloudCommandID());
        b bVar = this.disposable;
        if (bVar != null && bVar.e()) {
            changeRequestResult.getCloudCommandID();
        } else if (!this.stateProvider.J()) {
            this.observer.onError(new A6.b("ERROR could not report the results canNotifyResult: false"));
        } else {
            this.observer.onSuccess(new c(changeRequestResult));
        }
    }

    private static void LOG(String str) {
    }
}
