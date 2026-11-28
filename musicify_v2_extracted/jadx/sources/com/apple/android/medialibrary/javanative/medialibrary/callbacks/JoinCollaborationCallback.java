package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import Ah.b;
import G6.g;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.results.SVMediaError;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p472x6.a;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class JoinCollaborationCallback extends FunctionPointer {
    private static final String TAG = "JoinCollaborationCallback";
    private b disposable;
    private o<? super a> observer;
    private g stateProvider;

    public JoinCollaborationCallback(o<? super a> oVar, b bVar, g gVar) {
        this.observer = oVar;
        this.disposable = bVar;
        this.stateProvider = gVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @ByRef @Const long j10, @ByRef @Const int i10) {
        a aVar = new a(new SVMediaError(mediaError.errorCode()));
        aVar.f83003d = j10;
        aVar.f83005f = i10;
        b bVar = this.disposable;
        if (bVar == null || !bVar.e()) {
            if (this.stateProvider.J()) {
                this.observer.onSuccess(aVar);
            } else {
                this.observer.onError(new A6.b("ERROR could not report the results canNotifyResult: false"));
            }
        }
    }
}
