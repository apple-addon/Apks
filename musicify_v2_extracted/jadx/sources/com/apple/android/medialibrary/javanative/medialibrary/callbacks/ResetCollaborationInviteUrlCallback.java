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
import p472x6.a;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class ResetCollaborationInviteUrlCallback extends FunctionPointer {
    private static final String TAG = "ResetCollaborationInviteUrlCallback";
    private b disposable;
    private o<? super a> observer;
    private g stateProvider;

    public ResetCollaborationInviteUrlCallback(o<? super a> oVar, b bVar, g gVar) {
        this.observer = oVar;
        this.disposable = bVar;
        this.stateProvider = gVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @StdString String str, long j10) {
        SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
        a aVar = new a(sVMediaError);
        aVar.f83001b = str;
        aVar.f83002c = j10;
        Objects.toString(sVMediaError);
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
