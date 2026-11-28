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
import p947x6.C24914a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class StartCollaborationCallback extends FunctionPointer {
    private static final String TAG = "StartCollaborationCallback";
    private InterfaceC0136b disposable;
    private InterfaceC25929o<? super C24914a> observer;
    private InterfaceC1568g stateProvider;

    public StartCollaborationCallback(InterfaceC25929o<? super C24914a> interfaceC25929o, InterfaceC0136b interfaceC0136b, InterfaceC1568g interfaceC1568g) {
        this.observer = interfaceC25929o;
        this.disposable = interfaceC0136b;
        this.stateProvider = interfaceC1568g;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const MediaErr.MediaError mediaError, @StdString String str, long j10, long j11) {
        SVMediaError sVMediaError = new SVMediaError(mediaError.errorCode());
        C24914a c24914a = new C24914a(sVMediaError);
        c24914a.f84857d = j11;
        c24914a.f84856c = j10;
        c24914a.f84855b = str;
        Objects.toString(sVMediaError);
        InterfaceC0136b interfaceC0136b = this.disposable;
        if (interfaceC0136b == null || !interfaceC0136b.mo318e()) {
            if (this.stateProvider.mo2671J()) {
                this.observer.onSuccess(c24914a);
            } else {
                this.observer.onError(new C0076b("ERROR could not report the results canNotifyResult: false"));
            }
        }
    }
}
