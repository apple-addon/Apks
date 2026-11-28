package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import Ah.b;
import G6.g;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class ContextCheckCallback extends FunctionPointer {
    private static final String TAG = "ContextCheckCallback";
    private final b disposable;
    private final o<? super p434v6.b> observer;
    private final g stateProvider;

    public ContextCheckCallback(o<? super p434v6.b> oVar, b bVar, g gVar) {
        this.observer = oVar;
        this.disposable = bVar;
        this.stateProvider = gVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @ByVal Data.DataPtr dataPtr) {
        Objects.toString(mediaError.getMediaErrorCode());
        byte[] bArr = new byte[0];
        if (dataPtr != null && dataPtr.get() != null) {
            dataPtr.get().getLength();
            int length = (int) dataPtr.get().getLength();
            byte[] bArr2 = new byte[length];
            dataPtr.get().getBytes().position(0L).limit(length).asByteBuffer().get(bArr2);
            dataPtr.deallocate();
            bArr = bArr2;
        }
        b bVar = this.disposable;
        if (bVar == null || !bVar.e()) {
            if (!this.stateProvider.J()) {
                this.observer.onError(new A6.b("ERROR could not report the results canNotifyResult: false"));
                return;
            }
            SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
            p434v6.b bVar2 = new p434v6.b();
            bVar2.f77400a = sVMediaError;
            bVar2.f77401b = bArr;
            this.observer.onSuccess(bVar2);
        }
    }
}
