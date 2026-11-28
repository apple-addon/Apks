package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::IdMS::RemoteBag"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IdMSRemoteBag extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IdMSRemoteBag() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public IdMSRemoteBag(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public IdMSRemoteBag(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint created();

    public native com.apple.mediaservices.amskit.bindings.IdMSRemoteBag created(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint expires();

    public native com.apple.mediaservices.amskit.bindings.IdMSRemoteBag expires(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IdMSRemoteBag getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IdMSRemoteBag r0 = new com.apple.mediaservices.amskit.bindings.IdMSRemoteBag
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.IdMSRemoteBag r1 = (com.apple.mediaservices.amskit.bindings.IdMSRemoteBag) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IdMSRemoteBag r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IdMSRemoteBag position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.IdMSRemoteBag r0 = (com.apple.mediaservices.amskit.bindings.IdMSRemoteBag) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IdMSRemoteBag r0 = r0.position(r1)
            return r0
    }
}
