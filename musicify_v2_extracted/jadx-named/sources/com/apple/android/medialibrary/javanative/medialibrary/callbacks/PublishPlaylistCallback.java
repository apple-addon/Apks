package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;
import p911v6.C23674e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class PublishPlaylistCallback extends FunctionPointer {
    private static final String TAG = "PublishPlaylistCallback";
    private InterfaceC0136b disposable;
    private InterfaceC25929o<? super C23674e> observer;
    private InterfaceC1568g stateProvider;

    public PublishPlaylistCallback(InterfaceC25929o<? super C23674e> interfaceC25929o, InterfaceC0136b interfaceC0136b, InterfaceC1568g interfaceC1568g) {
        this.observer = interfaceC25929o;
        this.disposable = interfaceC0136b;
        this.stateProvider = interfaceC1568g;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @StdString String str) {
        SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
        C23674e c23674e = new C23674e();
        c23674e.f79165a = sVMediaError;
        c23674e.f79166b = str;
        Objects.toString(sVMediaError);
        InterfaceC0136b interfaceC0136b = this.disposable;
        if (interfaceC0136b == null || !interfaceC0136b.mo318e()) {
            if (this.stateProvider.mo2671J()) {
                this.observer.onSuccess(c23674e);
            } else {
                this.observer.onError(new C0076b("ERROR could not report the results canNotifyResult: false"));
            }
        }
    }
}
