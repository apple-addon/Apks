package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import Ah.b;
import G6.g;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p434v6.e;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class PublishPlaylistCallback extends FunctionPointer {
    private static final String TAG = "PublishPlaylistCallback";
    private b disposable;
    private o<? super e> observer;
    private g stateProvider;

    public PublishPlaylistCallback(o<? super e> oVar, b bVar, g gVar) {
        this.observer = oVar;
        this.disposable = bVar;
        this.stateProvider = gVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @StdString String str) {
        SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
        e eVar = new e();
        eVar.f77408a = sVMediaError;
        eVar.f77409b = str;
        Objects.toString(sVMediaError);
        b bVar = this.disposable;
        if (bVar == null || !bVar.e()) {
            if (this.stateProvider.J()) {
                this.observer.onSuccess(eVar);
            } else {
                this.observer.onError(new A6.b("ERROR could not report the results canNotifyResult: false"));
            }
        }
    }
}
