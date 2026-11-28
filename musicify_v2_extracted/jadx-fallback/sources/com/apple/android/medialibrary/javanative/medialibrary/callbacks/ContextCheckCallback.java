package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class ContextCheckCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "ContextCheckCallback";
    private final Ah.b disposable;
    private final p522zh.o<? super p434v6.b> observer;
    private final G6.g stateProvider;

    public ContextCheckCallback(p522zh.o<? super p434v6.b> r1, Ah.b r2, G6.g r3) {
            r0 = this;
            r0.<init>()
            r0.observer = r1
            r0.disposable = r2
            r0.stateProvider = r3
            r0.allocate()
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.Data.DataPtr r7) {
            r5 = this;
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r0 = r6.getMediaErrorCode()
            java.util.Objects.toString(r0)
            r0 = 0
            byte[] r0 = new byte[r0]
            if (r7 == 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r7.get()
            if (r1 == 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r7.get()
            r0.getLength()
            com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r7.get()
            long r0 = r0.getLength()
            int r0 = (int) r0
            byte[] r1 = new byte[r0]
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r7.get()
            org.bytedeco.javacpp.Pointer r2 = r2.getBytes()
            r3 = 0
            org.bytedeco.javacpp.Pointer r2 = r2.position(r3)
            long r3 = (long) r0
            org.bytedeco.javacpp.Pointer r0 = r2.limit(r3)
            java.nio.ByteBuffer r0 = r0.asByteBuffer()
            r0.get(r1)
            r7.deallocate()
            r0 = r1
        L42:
            Ah.b r7 = r5.disposable
            if (r7 == 0) goto L4d
            boolean r7 = r7.e()
            if (r7 == 0) goto L4d
            return
        L4d:
            G6.g r7 = r5.stateProvider
            boolean r7 = r7.J()
            if (r7 == 0) goto L6d
            v6.b r7 = new v6.b
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r6 = r6.errorCode()
            r1.<init>(r6)
            r7.<init>()
            r7.f77400a = r1
            r7.f77401b = r0
            zh.o<? super v6.b> r5 = r5.observer
            r5.onSuccess(r7)
            return
        L6d:
            zh.o<? super v6.b> r5 = r5.observer
            A6.b r6 = new A6.b
            java.lang.String r7 = "ERROR could not report the results canNotifyResult: false"
            r6.<init>(r7)
            r5.onError(r6)
            return
    }
}
