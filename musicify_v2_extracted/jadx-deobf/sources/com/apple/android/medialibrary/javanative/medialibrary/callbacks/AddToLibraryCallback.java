package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.results.C10516c;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class AddToLibraryCallback extends FunctionPointer {
    private static final String TAG = "AddToLibraryCallback";
    private final InterfaceC0136b disposable;
    private final InterfaceC25929o<? super C10516c> observer;
    private final InterfaceC1568g stateProvider;

    public AddToLibraryCallback(InterfaceC25929o<? super C10516c> interfaceC25929o, InterfaceC0136b interfaceC0136b, InterfaceC1568g interfaceC1568g) {
        this.observer = interfaceC25929o;
        this.disposable = interfaceC0136b;
        this.stateProvider = interfaceC1568g;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaChangeRequestResult.ChangeRequestResult changeRequestResult) {
        LOG("AddItemsToLibraryCallback call() cloudCmdID: " + changeRequestResult.getCloudCommandID());
        InterfaceC0136b interfaceC0136b = this.disposable;
        if (interfaceC0136b != null && interfaceC0136b.mo318e()) {
            changeRequestResult.getCloudCommandID();
        } else if (!this.stateProvider.mo2671J()) {
            this.observer.onError(new C0076b("ERROR could not report the results canNotifyResult: false"));
        } else {
            this.observer.onSuccess(new C10516c(changeRequestResult));
        }
    }

    private static void LOG(String str) {
    }
}
