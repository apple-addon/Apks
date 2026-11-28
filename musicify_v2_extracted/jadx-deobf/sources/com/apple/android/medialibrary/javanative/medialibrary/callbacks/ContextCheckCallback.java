package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;
import p911v6.C23671b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class ContextCheckCallback extends FunctionPointer {
    private static final String TAG = "ContextCheckCallback";
    private final InterfaceC0136b disposable;
    private final InterfaceC25929o<? super C23671b> observer;
    private final InterfaceC1568g stateProvider;

    public ContextCheckCallback(InterfaceC25929o<? super C23671b> interfaceC25929o, InterfaceC0136b interfaceC0136b, InterfaceC1568g interfaceC1568g) {
        this.observer = interfaceC25929o;
        this.disposable = interfaceC0136b;
        this.stateProvider = interfaceC1568g;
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
        InterfaceC0136b interfaceC0136b = this.disposable;
        if (interfaceC0136b == null || !interfaceC0136b.mo318e()) {
            if (!this.stateProvider.mo2671J()) {
                this.observer.onError(new C0076b("ERROR could not report the results canNotifyResult: false"));
                return;
            }
            SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
            C23671b c23671b = new C23671b();
            c23671b.f79157a = sVMediaError;
            c23671b.f79158b = bArr;
            this.observer.onSuccess(c23671b);
        }
    }
}
