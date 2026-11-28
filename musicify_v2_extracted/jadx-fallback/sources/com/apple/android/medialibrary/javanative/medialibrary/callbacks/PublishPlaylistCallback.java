package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class PublishPlaylistCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "PublishPlaylistCallback";
    private Ah.b disposable;
    private p522zh.o<? super p434v6.e> observer;
    private G6.g stateProvider;

    public PublishPlaylistCallback(p522zh.o<? super p434v6.e> r1, Ah.b r2, G6.g r3) {
            r0 = this;
            r0.<init>()
            r0.observer = r1
            r0.disposable = r2
            r0.stateProvider = r3
            r0.allocate()
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4) {
            r2 = this;
            v6.e r0 = new v6.e
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r3 = r3.errorCode()
            r1.<init>(r3)
            r0.<init>()
            r0.f77408a = r1
            r0.f77409b = r4
            java.util.Objects.toString(r1)
            Ah.b r3 = r2.disposable
            if (r3 == 0) goto L20
            boolean r3 = r3.e()
            if (r3 == 0) goto L20
            return
        L20:
            G6.g r3 = r2.stateProvider
            boolean r3 = r3.J()
            if (r3 == 0) goto L2e
            zh.o<? super v6.e> r2 = r2.observer
            r2.onSuccess(r0)
            return
        L2e:
            zh.o<? super v6.e> r2 = r2.observer
            A6.b r3 = new A6.b
            java.lang.String r4 = "ERROR could not report the results canNotifyResult: false"
            r3.<init>(r4)
            r2.onError(r3)
            return
    }
}
