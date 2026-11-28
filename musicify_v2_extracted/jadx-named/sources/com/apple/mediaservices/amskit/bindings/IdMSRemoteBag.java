package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::IdMS::RemoteBag"})
@Properties(inherit = {NativeLibraryConfig.class})
public class IdMSRemoteBag extends Pointer {
    static {
        Loader.load();
    }

    public IdMSRemoteBag() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByRef
    public native Chrono.TimePoint created();

    public native IdMSRemoteBag created(Chrono.TimePoint timePoint);

    @ByRef
    public native Chrono.TimePoint expires();

    public native IdMSRemoteBag expires(Chrono.TimePoint timePoint);

    public IdMSRemoteBag(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IdMSRemoteBag getPointer(long j10) {
        return (IdMSRemoteBag) new IdMSRemoteBag(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IdMSRemoteBag position(long j10) {
        return (IdMSRemoteBag) super.position(j10);
    }

    public IdMSRemoteBag(Pointer pointer) {
        super(pointer);
    }
}
